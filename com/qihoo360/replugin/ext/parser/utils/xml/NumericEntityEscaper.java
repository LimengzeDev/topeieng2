package com.qihoo360.replugin.ext.parser.utils.xml;

import java.io.IOException;
import java.io.Writer;

class NumericEntityEscaper extends CodePointTranslator {
    private final int a;
    private final int b;
    private final boolean c;

    public boolean d(int i, Writer writer) throws IOException {
        if (this.c) {
            if (i < this.a || i > this.b) {
                return false;
            }
        } else if (i >= this.a && i <= this.b) {
            return false;
        }
        writer.write("&#");
        writer.write(Integer.toString(i, 10));
        writer.write(59);
        return true;
    }

    private NumericEntityEscaper(int i, int i2, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = z;
    }

    public static NumericEntityEscaper e(int i, int i2) {
        return new NumericEntityEscaper(i, i2, true);
    }
}