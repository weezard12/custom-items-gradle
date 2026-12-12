## Create a release
To create a release, you should simply push all your changes to GitHub, which will cause a
GitHub Actions workflow to produce everything. Unlike the development build, this will
work on all minecraft versions supported by this plug-in. Everything will be put in a
`releases.zip` artifact for the commit, which contains the following files:
- `CustomItems.jar`: the jar file that should be put in the `plugins` folder of the server
- `Editor.jar` the 'raw' Editor: people with a Java installation can double-click it to run
  the Editor.
- `editor-linux.zip`: Linux users without Java installation can download this, extract
  the contents, and double-click `editor` to run the Editor
- `editor-macosx.zip`: Mac users without Java installation should be able to run the
  Editor using this file, but I'm not exactly sure how since I don't have a Mac
- `editor-windows.zip`: Windows users without Java installation can download this,
  extract the contents, and double-click `editor.exe` to run the Editor

The primary advantage of the 'raw' `Editor.jar` over the native editors is that it is significantly smaller since
it doesn't need to bundle a complete JRE.

Note: you should increment the plug-in version in
`shared-code/src/main/resources/plugin.yml` before pushing.

Once you downloaded the `releases.zip`, you can create a
release via the GitHub UI, and publish CustomItems.jar and
Editor.jar on BukkitDev, SpigotMC, and PolyMart.

## Automatic publishing (EndCrystal fork)
`.github/workflows/publish-custom-items.yml` tests and builds the plug-in for Minecraft 26.x
(`-PonlyVersions=26.1,26.2,26.3,26.4`, the same jar that used to be built and uploaded by hand)
and publishes `CustomItems.jar`:

- **Every push to `testing`**, so every merged pull request:
  - replaces `CustomItems.jar` on the `alpha` release of `weezard12/EndCrystalResources`, the URL
    the EndCrystal generator downloads. The new file is uploaded under a temporary name first, so a
    failed upload leaves the old jar in place. The run's summary records the commit and the SHA-256
    of what was published.
  - makes the next version: the highest `vMAJOR.MINOR` tag of this repository with its minor number
    raised by one (`v0.12`, then `v0.13`, `v0.14`, ...), tagged on the merged commit, with a release
    in this repository that holds the same jar and the pull requests merged since the previous
    version. JitPack builds the library from the same tag. A commit that already has a version tag
    keeps it, so re-running a run never makes a second version. To start a new major version, tag
    a commit `v1.0` by hand; the merge after it gets `v1.1`.
  - Only the head of `testing` is published: when two pull requests are merged in quick succession,
    the run of the later one publishes both, under one version.
- **A version tag made by hand** (for example `v1.0`, pushed or made in GitHub's release form) attaches the same jar to that tag's release,
  and creates the release when the tag has none.
- **Every pull request into `testing`** only tests and builds, so a change that would break the
  published jar fails before it is merged.

Publishing runs in its own job, after the build, so no Gradle code runs with a token that can write.

Publishing to EndCrystalResources needs the repository secret `END_CRYSTAL_RESOURCES_TOKEN`: a
fine-grained personal access token whose only repository is `weezard12/EndCrystalResources`, with
the repository permission **Contents: Read and write**. Versions and releases in this repository
need no secret: they use the workflow's own token.

Older Minecraft versions are not in this jar, because their modules compile against BuildTools
output that only the container jobs of `build-releases.yml` have. To change the versions, edit
`MINECRAFT_VERSIONS` in the workflow.
