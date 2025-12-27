package com.qihoo360.replugin.ext.parser.utils.xml;

import java.io.IOException;
import java.io.Writer;

class UnicodeUnpairedSurrogateRemover extends CodePointTranslator {
    UnicodeUnpairedSurrogateRemover() {
    }

    public boolean d(int i, Writer writer) throws IOException {
        return i >= 55296 && i <= 57343;
    }
}