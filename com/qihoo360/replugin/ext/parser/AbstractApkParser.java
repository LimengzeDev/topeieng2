package com.qihoo360.replugin.ext.parser;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.ext.parser.parser.BinaryXmlParser;
import com.qihoo360.replugin.ext.parser.parser.XmlStreamer;
import com.qihoo360.replugin.ext.parser.parser.XmlTranslator;
import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;

public abstract class AbstractApkParser implements Closeable {
    private String a;

    private void c() throws IOException {
        XmlTranslator xmlTranslator = new XmlTranslator();
        int a = a("AndroidManifest.xml");
        if (a != 0) {
            d(a, xmlTranslator);
            this.a = xmlTranslator.b();
            return;
        }
        throw new UniqueKeyTreeMap("Manifest file not found");
    }

    private void d(byte[] bArr, XmlStreamer xmlStreamer) throws IOException {
        BinaryXmlParser binaryXmlParser = new BinaryXmlParser(ByteBuffer.wrap(bArr));
        binaryXmlParser.i(xmlStreamer);
        binaryXmlParser.a();
    }

    public String b() throws IOException {
        if (this.a == null) {
            c();
        }
        return this.a;
    }

    public abstract int a(String str) throws IOException;

    public void close() throws IOException {
    }
}