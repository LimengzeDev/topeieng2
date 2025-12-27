package com.qihoo360.replugin.ext.parser.struct.xml;

public class XmlNodeEndTag {
    private String a;
    private String b;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("</");
        String str = this.a;
        if (str != null) {
            stringBuilder.append(str);
            stringBuilder.append(":");
        }
        stringBuilder.append(this.b);
        stringBuilder.append('>');
        return stringBuilder.toString();
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.a;
    }

    public void c(String str) {
        this.b = str;
    }

    public void d(String str) {
        this.a = str;
    }
}