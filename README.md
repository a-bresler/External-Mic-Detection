# External Mic Detection

This project is a simple Android application that demonstrates how to detect whether the audio input is coming from the built-in microphone or an external microphone (e.g., a headset).

## Purpose

The main goal of this project is to provide a clear and concise example of using the `AudioRecord` API to determine the current audio input source. This can be useful in applications that need to adapt their behaviour based on the connected audio peripherals.

## How it works

The application requests the `RECORD_AUDIO` permission and then uses an `AudioRecord` instance to query the current audio routing. The UI then displays whether the built-in or an external microphone is in use.