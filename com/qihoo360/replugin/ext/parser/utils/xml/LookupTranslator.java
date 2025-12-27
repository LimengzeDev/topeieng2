package com.qihoo360.replugin.ext.parser.utils.xml;

import java.io.IOException;
import java.io.Writer;
import java.util.HashMap;

class LookupTranslator extends CharSequenceTranslator {
    private final HashMap<String, CharSequence> a = new HashMap();
    private final int b;
    private final int c;

    public LookupTranslator(CharSequence[]... charSequenceArr) {
        int i = 0;
        int i2 = Integer.MAX_VALUE;
        if (charSequenceArr != null) {
            int i3 = 0;
            for (CharSequence[] charSequenceArr2 : charSequenceArr) {
                this.a.put(charSequenceArr2[0].toString(), charSequenceArr2[1]);
                int length = charSequenceArr2[0].length();
                if (length < i2) {
                    i2 = length;
                }
                if (length > i3) {
                    i3 = length;
                }
            }
            i = i3;
        }
        this.b = i2;
        this.c = i;
    }

    public int a(CharSequence charSequence, int i, Writer writer) throws IOException {
        int i2 = this.c;
        if (i + i2 > charSequence.length()) {
            i2 = charSequence.length() - i;
        }
        while (i2 >= this.b) {
            CharSequence charSequence2 = (CharSequence) this.a.get(charSequence.subSequence(i, i + i2).toString());
            if (charSequence2 != null) {
                writer.write(charSequence2.toString());
                return i2;
            }
            i2--;
        }
        return 0;
    }
}