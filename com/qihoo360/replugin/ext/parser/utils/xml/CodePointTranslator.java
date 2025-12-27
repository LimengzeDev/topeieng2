package com.qihoo360.replugin.ext.parser.utils.xml;

import java.io.IOException;
import java.io.Writer;

abstract class CodePointTranslator extends CharSequenceTranslator {
    public final int a(CharSequence charSequence, int i, Writer writer) throws IOException {
        return d(Character.codePointAt(charSequence, i), writer);
    }

    CodePointTranslator() {
    }

    public abstract boolean d(int i, Writer writer) throws IOException;
}