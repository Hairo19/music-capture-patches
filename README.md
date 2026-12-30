# 👋🧩 Morphe Patches template

Template repository for Morphe Patches.

## ❓ About

Patches for apps I like.

<!-- TODO: Update this about section with a brief introduction/summary about this repo and what it offers. -->

### How to use these patches

Click the button below, or manually add this repo url to Morphe Manager: https://github.com/Hairo19/morphe-capture-patches-

<a href="https://morphe.software/add-source?github=Hairo19/morphe-capture-patches-">
  <img src=".github/assets/add-to-morphe.svg" alt="Add to Morphe" height="48">
</a>

## 🩹 Patches list

<!-- PATCHES_START -->
> **[v1.0.1](https://github.com/Hairo19/music-capture-patches/releases/tag/v1.0.1)**&nbsp;&nbsp;&middot;&nbsp;&nbsp;`main`&nbsp;&nbsp;&middot;&nbsp;&nbsp;**3 patches** across **1 app**&nbsp;&nbsp;&middot;&nbsp;&nbsp;[Full details](PATCHES.md)

| # | App | Patches | Version | Package |
|---|---|---|---|---|
| 1 | [**Messenger**](PATCHES.md#messenger-comfacebookorca) | 3 | `591.1.0.72.94` | [`com.facebook.orca`](https://play.google.com/store/apps/details?id=com.facebook.orca) |
<!-- PATCHES_END -->

### 🛠️ Building locally

- Run `./gradlew buildAndroid`
- The built patches .mpp file is found in `patches/build/libs/patches-*.mpp`
- Patch the mpp file using [Morphe-Desktop](https://github.com/MorpheApp/morphe-desktop)
  like any other patch bundle.

See the [Morphe documentation](https://github.com/MorpheApp/morphe-documentation) for more information.

## 📜 License

UserXYZ Patches are licensed under the [GNU General Public License v3.0](LICENSE)


## Messenger Music Capture + Hush clone

This bundle includes HushMessenger's clone-install and install-beside-Meta-apps patches,
configured for the existing clone package `com.facebook.orca.hush`. The music capture
patch is limited to Messenger 591.1.0.72.94, ARMv7 build 348119580. Captures append to
`Download/MessengerMusicCaptures/music-captures.log`. On Android 9, grant the clone
Storage permission in App info if the log file is not created.
