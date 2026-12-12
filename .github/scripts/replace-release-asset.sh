#!/usr/bin/env bash
# Replaces one asset of an existing GitHub release.
#
# The new file is uploaded under a temporary name first; only after that upload has
# succeeded is the old asset deleted and the new one renamed. A failed upload therefore
# leaves the old asset in place, and the asset is missing for about a second at most.
#
# Usage: replace-release-asset.sh <owner/repo> <release tag> <file> <asset name>
# GH_TOKEN must be able to write the repository's contents.
set -euo pipefail

if [ "$#" -ne 4 ]; then
    echo "usage: $0 <owner/repo> <release tag> <file> <asset name>" >&2
    exit 2
fi

repo=$1
tag=$2
file=$3
name=$4

if [ -z "${GH_TOKEN:-}" ]; then
    echo "GH_TOKEN is not set: no token can write to $repo." >&2
    exit 1
fi
if [ ! -f "$file" ]; then
    echo "$file does not exist." >&2
    exit 1
fi

staging_prefix="${name}.uploading-"
staged="${staging_prefix}${GITHUB_RUN_ID:-local}-${GITHUB_RUN_ATTEMPT:-1}"

release_id=$(gh api "repos/$repo/releases/tags/$tag" --jq '.id')

# Prints "<id> <name>" for every asset of the release.
list_assets() {
    gh api "repos/$repo/releases/$release_id/assets?per_page=100" --jq '.[] | "\(.id) \(.name)"'
}

# A run that was cancelled between upload and rename leaves its staged copy behind.
assets=$(list_assets)
while read -r id asset; do
    if [[ -n "$id" && "$asset" == "$staging_prefix"* ]]; then
        echo "Removing $asset, left over from an earlier run."
        gh api --method DELETE "repos/$repo/releases/assets/$id"
    fi
done <<< "$assets"

echo "Uploading $file to $repo release $tag as $staged."
if ! uploaded=$(curl --silent --show-error --fail-with-body --request POST \
    --header "Authorization: Bearer $GH_TOKEN" \
    --header 'Accept: application/vnd.github+json' \
    --header 'X-GitHub-Api-Version: 2022-11-28' \
    --header 'Content-Type: application/octet-stream' \
    --data-binary "@$file" \
    "https://uploads.github.com/repos/$repo/releases/$release_id/assets?name=$staged"); then
    echo "Upload failed; $name was left unchanged. GitHub answered: $uploaded" >&2
    exit 1
fi
read -r new_id new_size new_state < <(jq -r '"\(.id) \(.size) \(.state)"' <<< "$uploaded")

expected_size=$(wc -c < "$file" | tr -d ' ')
if [ "$new_state" != "uploaded" ] || [ "$new_size" != "$expected_size" ]; then
    echo "Upload of $staged is incomplete (state $new_state, $new_size of $expected_size bytes); $name was left unchanged." >&2
    gh api --method DELETE "repos/$repo/releases/assets/$new_id" || true
    exit 1
fi

assets=$(list_assets)
while read -r id asset; do
    if [[ -n "$id" && "$asset" == "$name" ]]; then
        gh api --method DELETE "repos/$repo/releases/assets/$id"
    fi
done <<< "$assets"

gh api --method PATCH "repos/$repo/releases/assets/$new_id" --raw-field "name=$name" --jq '.browser_download_url'
