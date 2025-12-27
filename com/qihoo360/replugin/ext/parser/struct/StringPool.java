package com.qihoo360.replugin.ext.parser.struct;

public class StringPool {
    private String[] a;

    public StringPool(int i) {
        this.a = new String[i];
    }

    public String a(int i) {
        return this.a[i];
    }

    public void b(int i, String str) {
        this.a[i] = str;
    }
}