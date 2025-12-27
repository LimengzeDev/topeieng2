package com.qihoo360.replugin.ext.parser.struct;

public class StringPoolHeader extends ChunkHeader {
    private long d;
    private long e;
    private long f;
    private long g;

    public StringPoolHeader(int i, int i2, long j) {
        super(i, i2, j);
    }

    public long d() {
        return this.f;
    }

    public long e() {
        return this.d;
    }

    public long f() {
        return this.g;
    }

    public long g() {
        return this.e;
    }

    public void h(long j) {
        this.f = j;
    }

    public void i(long j) {
        this.d = j;
    }

    public void j(long j) {
        this.g = j;
    }

    public void k(long j) {
        this.e = j;
    }

    public void l(long j) {
    }
}