package com.qihoo360.replugin.ext.parser.utils.xml;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;

abstract class CharSequenceTranslator {
    public final void c(CharSequence charSequence, Writer writer) throws IOException {
        if (writer == null) {
            throw new UniqueKeyTreeMap("The Writer must not be null");
        } else if (charSequence != null) {
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int a = a(charSequence, i, writer);
                if (a == 0) {
                    char[] toChars = Character.toChars(Character.codePointAt(charSequence, i));
                    writer.write(toChars);
                    i += toChars.length;
                } else {
                    for (int i2 = 0; i2 < a; i2++) {
                        i += Character.charCount(Character.codePointAt(charSequence, i));
                    }
                }
            }
        }
    }

    public final String b(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        try {
            StringWriter cancelableCountDownLatch = new CancelableCountDownLatch(charSequence.length() * 2);
            c(charSequence, cancelableCountDownLatch);
            return cancelableCountDownLatch.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    CharSequenceTranslator() {
    }

    public abstract int a(CharSequence charSequence, int i, Writer writer) throws IOException;
}