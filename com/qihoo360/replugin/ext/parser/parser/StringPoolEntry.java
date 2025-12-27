package com.qihoo360.replugin.ext.parser.parser;

public class StringPoolEntry {
    private int a;
    private long b;

    public StringPoolEntry(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public int a() {
        return this.a;
    }

    public long b() {
        return this.b;
    }
}