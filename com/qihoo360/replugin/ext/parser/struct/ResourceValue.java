package com.qihoo360.replugin.ext.parser.struct;

public abstract class ResourceValue {

    private static class RawValue extends ResourceValue {
        private RawValue(int i, short s) {
            super(i);
        }
    }

    protected ResourceValue(int i) {
    }

    public static ResourceValue a(int i, short s) {
        return new RawValue(i, s);
    }
}