# Voice Chat Quick Setup

A small client-side Fabric addon for [Simple Voice Chat](https://github.com/henkelmax/simple-voice-chat) by henkelmax. One key switches these settings, with no menu or restart.

| Press | Automatic voice activation | Activation threshold | Noise suppression |
|---|---|---|---|
| Quick setup on | Off | -127 dB (lowest) | Off |
| Quick setup off | On | Unchanged (not used) | On |

The default key is `;`. Change it in Options > Controls, under "Voice Chat Quick Setup". Changes are saved to `voicechat-client.properties`.

At -127 dB your microphone transmits almost constantly, including background noise. The settings only matter in voice activation mode, not push-to-talk.

## Requirements

- Minecraft 26.3
- Fabric Loader 0.19.5 or newer
- Fabric API
- Simple Voice Chat 2.6.28 or newer, below 2.7

## Install

Download the jar from [Releases](https://github.com/Scrongler/voicechat-quick-setup/releases) and put it in your `mods` folder.

## Build

With JDK 25 as `JAVA_HOME`:

```
./gradlew build
```

On Windows use `.\gradlew.bat build`. The jar is written to `build/libs`.

## Note

Simple Voice Chat's public API can only read its client config, so this mod writes to its internal `CLIENT_CONFIG`. A future Simple Voice Chat update may break it.

This is an unofficial addon, not affiliated with henkelmax.
