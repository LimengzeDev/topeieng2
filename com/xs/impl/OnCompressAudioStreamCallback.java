package com.xs.impl;

public interface OnCompressAudioStreamCallback {
    void onCompressAudioStream(byte[] bArr, int i);

    void onCompressAudioStreamEnd();
}