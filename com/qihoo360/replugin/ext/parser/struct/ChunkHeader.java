package com.qihoo360.replugin.ext.parser.struct;

public class ChunkHeader {
    private int a;
    private int b;
    private long c;

    public ChunkHeader(int i, int i2, long j) {
        this.a = i;
        this.b = i2;
        this.c = j;
    }

    public int a() {
        return (int) (this.c - ((long) this.b));
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.b;
    }
}