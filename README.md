# care-offline-visitors — offline queue and sync for visitors

Works with no signal at the reception and syncs decision results to your server whenever a connection appears.

Still being filled in. The roadmap below is what I intend to do next.

## Run it

`app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android. You need a licence key. The machine code comes from `FaceSdk.machineCode(context)`; put the key you get back in `local.properties` as `face.license`. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync. Plug in an arm64 phone and run the `app` configuration. Identify a photo with airplane mode on, then turn it off and watch the queue drain.

## Before you use this for real

- [ ] Get consent and write down how long you keep each visitor's face
- [ ] Measure the threshold on your own devices and lighting (the numbers here are a first guess)
- [ ] Provide a path for people the camera fails; a face check should never be the only way in
- [ ] Remove `allowBackup`-style leaks: check where the gallery and logs end up on the device
- [ ] Re-test after every SDK update, and pin the aar version you ship
- [ ] Residents' families are not technical. Make the screen large, slow and forgiving.

## Credits

Uses the FaceOnLive Android SDK for detection, templates, liveness and the on-device gallery. SDK repo: https://github.com/FaceOnLive/Face-Recognition-SDK-Android

Need the document step as well? See [idv-agent](https://github.com/faceonlive/idv-agent), an identity-verification agent from FaceOnLive that runs document, liveness and face match as one flow.
