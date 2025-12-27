package com.qihoo360.replugin.ext.parser.parser;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.replugin.ext.parser.struct.ChunkHeader;
import com.qihoo360.replugin.ext.parser.struct.StringPool;
import com.qihoo360.replugin.ext.parser.struct.StringPoolHeader;
import com.qihoo360.replugin.ext.parser.struct.xml.Attribute;
import com.qihoo360.replugin.ext.parser.struct.xml.Attributes;
import com.qihoo360.replugin.ext.parser.struct.xml.NullHeader;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlHeader;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNamespaceEndTag;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNamespaceStartTag;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNodeEndTag;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNodeHeader;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNodeStartTag;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlResourceMapHeader;
import com.qihoo360.replugin.ext.parser.utils.Buffers;
import com.qihoo360.replugin.ext.parser.utils.ParseUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class BinaryXmlParser {
    private ByteOrder a = ByteOrder.LITTLE_ENDIAN;
    private StringPool b;
    private String[] c;
    private ByteBuffer d;
    private XmlStreamer e;

    public void a() {
        ChunkHeader c = c();
        if (c != null) {
            if (c.b() == 3 || c.b() == 0) {
                c = c();
                if (c != null) {
                    ParseUtils.a(1, c.b());
                    this.b = ParseUtils.f(this.d, (StringPoolHeader) c);
                    c = c();
                    if (c != null) {
                        if (c.b() == 384) {
                            this.c = new String[h((XmlResourceMapHeader) c).length];
                            c = c();
                        }
                        while (c != null) {
                            long position = (long) this.d.position();
                            switch (c.b()) {
                                case 256:
                                    this.e.onNamespaceStart(e());
                                    break;
                                case 257:
                                    this.e.onNamespaceEnd(d());
                                    break;
                                case 258:
                                    g();
                                    break;
                                case 259:
                                    f();
                                    break;
                                case 260:
                                    break;
                                default:
                                    if (c.b() >= 256 && c.b() <= 383) {
                                        Buffers.f(this.d, c.a());
                                        break;
                                    }
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("Unexpected chunk type:");
                                    stringBuilder.append(c.b());
                                    throw new UniqueKeyTreeMap(stringBuilder.toString());
                            }
                            this.d.position((int) (position + ((long) c.a())));
                            c = c();
                        }
                    }
                }
            }
        }
    }

    private ChunkHeader c() {
        if (!this.d.hasRemaining()) {
            return null;
        }
        long position = (long) this.d.position();
        int e = Buffers.e(this.d);
        int e2 = Buffers.e(this.d);
        long d = Buffers.d(this.d);
        if (e == 0) {
            return new NullHeader(e, e2, d);
        }
        if (e == 1) {
            StringPoolHeader stringPoolHeader = new StringPoolHeader(e, e2, d);
            stringPoolHeader.i(Buffers.d(this.d));
            stringPoolHeader.k(Buffers.d(this.d));
            stringPoolHeader.h(Buffers.d(this.d));
            stringPoolHeader.j(Buffers.d(this.d));
            stringPoolHeader.l(Buffers.d(this.d));
            this.d.position((int) (position + ((long) e2)));
            return stringPoolHeader;
        } else if (e == 3) {
            return new XmlHeader(e, e2, d);
        } else {
            if (e != 384) {
                switch (e) {
                    case 256:
                    case 257:
                    case 258:
                    case 259:
                    case 260:
                        XmlNodeHeader xmlNodeHeader = new XmlNodeHeader(e, e2, d);
                        xmlNodeHeader.e((int) Buffers.d(this.d));
                        xmlNodeHeader.d((int) Buffers.d(this.d));
                        this.d.position((int) (position + ((long) e2)));
                        return xmlNodeHeader;
                    default:
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unexpected chunk type:");
                        stringBuilder.append(e);
                        throw new UniqueKeyTreeMap(stringBuilder.toString());
                }
            }
            this.d.position((int) (position + ((long) e2)));
            return new XmlResourceMapHeader(e, e2, d);
        }
    }

    private XmlNodeStartTag g() {
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        XmlNodeStartTag xmlNodeStartTag = new XmlNodeStartTag();
        if (i > 0) {
            xmlNodeStartTag.f(this.b.a(i));
        }
        xmlNodeStartTag.e(this.b.a(i2));
        Buffers.e(this.d);
        Buffers.e(this.d);
        i = Buffers.e(this.d);
        Buffers.e(this.d);
        Buffers.e(this.d);
        Buffers.e(this.d);
        Attributes cancelableCountDownLatch = new CancelableCountDownLatch(i);
        for (int i3 = 0; i3 < i; i3++) {
            Attribute b = b();
            if (this.e != null) {
                b.h(b.c());
                cancelableCountDownLatch.a(i3, b);
            }
        }
        xmlNodeStartTag.d(cancelableCountDownLatch);
        XmlStreamer xmlStreamer = this.e;
        if (xmlStreamer != null) {
            xmlStreamer.onStartTag(xmlNodeStartTag);
        }
        return xmlNodeStartTag;
    }

    private Attribute b() {
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        Attribute attribute = new Attribute();
        if (i > 0) {
            attribute.f(this.b.a(i));
        }
        attribute.e(this.b.a(i2));
        if (attribute.a().isEmpty()) {
            String[] strArr = this.c;
            if (strArr != null && i2 < strArr.length) {
                attribute.e(strArr[i2]);
            }
        }
        i = this.d.getInt();
        if (i > 0) {
            attribute.g(this.b.a(i));
        }
        ParseUtils.d(this.d, this.b);
        return attribute;
    }

    private XmlNodeEndTag f() {
        XmlNodeEndTag xmlNodeEndTag = new XmlNodeEndTag();
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        if (i > 0) {
            xmlNodeEndTag.d(this.b.a(i));
        }
        xmlNodeEndTag.c(this.b.a(i2));
        XmlStreamer xmlStreamer = this.e;
        if (xmlStreamer != null) {
            xmlStreamer.onEndTag(xmlNodeEndTag);
        }
        return xmlNodeEndTag;
    }

    private XmlNamespaceEndTag d() {
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        XmlNamespaceEndTag xmlNamespaceEndTag = new XmlNamespaceEndTag();
        if (i > 0) {
            xmlNamespaceEndTag.c(this.b.a(i));
        }
        if (i2 > 0) {
            xmlNamespaceEndTag.d(this.b.a(i2));
        }
        return xmlNamespaceEndTag;
    }

    private XmlNamespaceStartTag e() {
        int i = this.d.getInt();
        int i2 = this.d.getInt();
        XmlNamespaceStartTag xmlNamespaceStartTag = new XmlNamespaceStartTag();
        if (i > 0) {
            xmlNamespaceStartTag.c(this.b.a(i));
        }
        if (i2 > 0) {
            xmlNamespaceStartTag.d(this.b.a(i2));
        }
        return xmlNamespaceStartTag;
    }

    public BinaryXmlParser(ByteBuffer byteBuffer) {
        byteBuffer = byteBuffer.duplicate();
        this.d = byteBuffer;
        byteBuffer.order(this.a);
    }

    private long[] h(XmlResourceMapHeader xmlResourceMapHeader) {
        int a = xmlResourceMapHeader.a() / 4;
        long[] jArr = new long[a];
        for (int i = 0; i < a; i++) {
            jArr[i] = Buffers.d(this.d);
        }
        return jArr;
    }

    public void i(XmlStreamer xmlStreamer) {
        this.e = xmlStreamer;
    }
}