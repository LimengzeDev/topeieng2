package com.qihoo360.replugin.ext.parser.utils.xml;

import java.io.IOException;
import java.io.Writer;

class AggregateTranslator extends CharSequenceTranslator {
    private final CharSequenceTranslator[] a;

    public AggregateTranslator(CharSequenceTranslator... charSequenceTranslatorArr) {
        this.a = charSequenceTranslatorArr;
    }

    public int a(CharSequence charSequence, int i, Writer writer) throws IOException {
        for (CharSequenceTranslator a : this.a) {
            int a2 = a.a(charSequence, i, writer);
            if (a2 != 0) {
                return a2;
            }
        }
        return 0;
    }
}