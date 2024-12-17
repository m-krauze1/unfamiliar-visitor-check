# Care home visitor log: step-up check

## The problem

Records which approved visitors came and went without anyone writing in a book. Residents' families are not technical. Make the screen large, slow and forgiving.

## What this does

Asks a visitor for a face check only when a risk rule fires, so most sessions are never interrupted.

`RiskRules.needsFace` looks at the event (amount, new device, unusual hour, location jump). If it fires, the `StepUpViewModel` moves to `NeedFace`, runs identify with liveness, and only clears the session when the face matches the account that is signed in.

FaceOnLive provides the engine ([Android](https://github.com/FaceOnLive/Face-Recognition-SDK-Android), [liveness](https://github.com/FaceOnLive/Face-Liveness-Detection-SDK-Android)); this project is the use-case code on top of it.

## Try it

`app/libs/` needs the FaceOnLive aar; it comes from https://github.com/FaceOnLive/Face-Recognition-SDK-Android. Request a licence with your device's machine code (`FaceSdk.machineCode(context)`), then add `face.license=...` to `local.properties`. Open the folder in Android Studio (Hedgehog or newer, JDK 17) and let Gradle sync. Deploy to a phone, not an emulator. Press the two buttons: a small action clears at once, the big one from a new device asks for a face check.

## FAQ

**Do I need consent?**
Almost certainly. Biometric data is special-category in many jurisdictions, so get explicit consent and tell people how to opt out.

**Where do the rules come from?**
They are my guess at sensible defaults. Replace them with whatever your fraud team actually sees.

## More from FaceOnLive

Part of a bigger onboarding flow? There is a server-side agent for the whole thing: [FaceOnLive/idv-agent](https://github.com/faceonlive/idv-agent). More on-device and server SDKs are at https://solutions.faceonlive.si.
