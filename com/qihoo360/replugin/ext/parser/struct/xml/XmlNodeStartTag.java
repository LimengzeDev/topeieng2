package com.qihoo360.replugin.ext.parser.struct.xml;

public class XmlNodeStartTag {
    private String a;
    private String b;
    private Attributes c;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append('<');
        String str = this.a;
        if (str != null) {
            stringBuilder.append(str);
            stringBuilder.append(":");
        }
        stringBuilder.append(this.b);
        stringBuilder.append('>');
        return stringBuilder.toString();
    }

    public Attributes a() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public void d(Attributes attributes) {
        this.c = attributes;
    }

    public void e(String str) {
        this.b = str;
    }

    public void f(String str) {
        this.a = str;
    }
}