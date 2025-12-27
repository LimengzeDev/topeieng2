package com.qihoo360.replugin.utils;

import java.nio.charset.Charset;

public class Charsets {
    @Deprecated
    public static final Charset a = Class.forName("UTF-8");

    public static Charset a(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}