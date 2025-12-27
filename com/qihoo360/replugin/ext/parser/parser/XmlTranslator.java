package com.qihoo360.replugin.ext.parser.parser;

import com.qihoo360.loader2.PluginManager;
import com.qihoo360.replugin.ext.parser.parser.XmlNamespaces.XmlNamespace;
import com.qihoo360.replugin.ext.parser.struct.xml.Attribute;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNamespaceEndTag;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNamespaceStartTag;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNodeEndTag;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNodeStartTag;
import com.qihoo360.replugin.utils.basic.SimpleArrayMap;
import java.util.List;

public class XmlTranslator implements XmlStreamer {
    private StringBuilder a;
    private int b = 0;
    private XmlNamespaces c;
    private boolean d;

    public void onStartTag(XmlNodeStartTag xmlNodeStartTag) {
        StringBuilder stringBuilder;
        if (this.d) {
            this.a.append(">\n");
        }
        int i = this.b;
        this.b = i + 1;
        a(i);
        this.a.append('<');
        if (xmlNodeStartTag.c() != null) {
            String c = this.c.c(xmlNodeStartTag.c());
            String str = ":";
            if (c != null) {
                stringBuilder = this.a;
                stringBuilder.append(c);
                stringBuilder.append(str);
            } else {
                StringBuilder stringBuilder2 = this.a;
                stringBuilder2.append(xmlNodeStartTag.c());
                stringBuilder2.append(str);
            }
        }
        this.a.append(xmlNodeStartTag.b());
        List<XmlNamespace> b = this.c.b();
        if (!b.isEmpty()) {
            for (XmlNamespace xmlNamespace : b) {
                stringBuilder = this.a;
                stringBuilder.append(" xmlns:");
                stringBuilder.append(xmlNamespace.c());
                stringBuilder.append("=\"");
                stringBuilder.append(xmlNamespace.d());
                stringBuilder.append("\"");
            }
        }
        this.d = true;
        for (Attribute c2 : xmlNodeStartTag.a().b()) {
            c(c2);
        }
    }

    public void onEndTag(XmlNodeEndTag xmlNodeEndTag) {
        int i = this.b - 1;
        this.b = i;
        if (this.d) {
            this.a.append(" />\n");
        } else {
            a(i);
            this.a.append("</");
            if (xmlNodeEndTag.b() != null) {
                StringBuilder stringBuilder = this.a;
                stringBuilder.append(xmlNodeEndTag.b());
                stringBuilder.append(":");
            }
            this.a.append(xmlNodeEndTag.a());
            this.a.append(">\n");
        }
        this.d = false;
    }

    private void c(Attribute attribute) {
        StringBuilder stringBuilder;
        this.a.append(" ");
        SimpleArrayMap c = this.c.c(attribute.b());
        if (c == null) {
            c = attribute.b();
        }
        if (!(c == null || c.isEmpty())) {
            stringBuilder = this.a;
            stringBuilder.append(c);
            stringBuilder.append(':');
        }
        int a = PluginManager.a(attribute.d());
        stringBuilder = this.a;
        stringBuilder.append(attribute.a());
        stringBuilder.append('=');
        stringBuilder.append('\"');
        stringBuilder.append(a);
        stringBuilder.append('\"');
    }

    public XmlTranslator() {
        StringBuilder stringBuilder = new StringBuilder();
        this.a = stringBuilder;
        stringBuilder.append("<?xml version=\"1.0\" encoding=\"utf-8\"?>\n");
        this.c = new XmlNamespaces();
    }

    private void a(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.a.append("\t");
        }
    }

    public String b() {
        return this.a.toString();
    }

    public void onNamespaceEnd(XmlNamespaceEndTag xmlNamespaceEndTag) {
        this.c.d(xmlNamespaceEndTag);
    }

    public void onNamespaceStart(XmlNamespaceStartTag xmlNamespaceStartTag) {
        this.c.a(xmlNamespaceStartTag);
    }
}