#!/usr/bin/env bash
# Finds the version tag (vMAJOR.MINOR) of a commit, for the release of its jar.
#
# - A commit that already has version tags keeps the highest of them, so a re-run never
#   makes a second version of the same commit.
# - Any other commit gets the highest version tag of the repository with its minor number
#   raised by one: v0.12 gives v0.13, v0.13 gives v0.14. A repository with no version tag
#   starts at v0.1. To start a new major version, tag a commit v1.0 by hand; the next
#   commit then gets v1.1.
#
# Tags of another form (alpha, test, v1, v0.12-rc) are ignored. The tags are read from the
# remote, so a shallow checkout sees all of them.
#
# Usage: version-tag.sh <commit SHA> [remote]
# Prints GitHub step outputs:
#   tag=<the tag of the commit>
#   exists=<true when the tag already points at the commit, false when it is to be created>
#   previous=<the highest version tag before it, empty if there is none>
set -euo pipefail

if [ "$#" -lt 1 ] || [ "$#" -gt 2 ]; then
    echo "usage: $0 <commit SHA> [remote]" >&2
    exit 2
fi

commit=$1
remote=${2:-origin}

if ! [[ "$commit" =~ ^[0-9a-f]{40}$ ]]; then
    echo "$commit is not a full commit SHA." >&2
    exit 2
fi

# "<commit> <tag>" for every version tag. An annotated tag is listed twice, once as the tag
# object and once peeled to its commit ("v0.12^{}"); the peeled line names the commit.
listing=$(git ls-remote --tags "$remote" 'refs/tags/v*')
tags=$(awk '{
    name = $2
    sub(/^refs\/tags\//, "", name)
    sub(/\^\{\}$/, "", name)
    if (name ~ /^v[0-9]+\.[0-9]+$/) print $1, name
}' <<< "$listing")

# Highest version first: compares the major number (after the "v"), then the minor number.
by_version() {
    sort -u -t . -k 1.2,1nr -k 2,2nr
}

latest=$(cut -d ' ' -s -f 2 <<< "$tags" | by_version | head -n 1)
at_commit=$(awk -v commit="$commit" '$1 == commit { print $2 }' <<< "$tags" | by_version | head -n 1)

if [ -n "$at_commit" ]; then
    # The highest tag below this one, for the release notes.
    previous=$(cut -d ' ' -s -f 2 <<< "$tags" | by_version | awk -v tag="$at_commit" 'found { print; exit } $0 == tag { found = 1 }')
    echo "tag=$at_commit"
    echo "exists=true"
    echo "previous=$previous"
elif [ -n "$latest" ]; then
    major=${latest%%.*}
    minor=${latest#*.}
    echo "tag=$major.$((10#$minor + 1))"
    echo "exists=false"
    echo "previous=$latest"
else
    echo "tag=v0.1"
    echo "exists=false"
    echo "previous="
fi
