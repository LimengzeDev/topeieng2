package com.qihoo360.replugin.ext.parser.parser;

import com.qihoo360.replugin.ext.parser.struct.xml.XmlNamespaceEndTag;
import com.qihoo360.replugin.ext.parser.struct.xml.XmlNamespaceStartTag;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class XmlNamespaces {
    private List<XmlNamespace> a = new ArrayList();
    private List<XmlNamespace> b = new ArrayList();

    public static class XmlNamespace {
        private String a;
        private String b;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null) {
                if (XmlNamespace.class == obj.getClass()) {
                    XmlNamespace xmlNamespace = (XmlNamespace) obj;
                    String str = this.a;
                    if (str == null && xmlNamespace.a != null) {
                        return false;
                    }
                    if (this.b == null && xmlNamespace.b != null) {
                        return false;
                    }
                    if (str != null && !str.equals(xmlNamespace.a)) {
                        return false;
                    }
                    str = this.b;
                    return str == null || str.equals(xmlNamespace.b);
                }
            }
            return false;
        }

        private XmlNamespace(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        /* synthetic */ XmlNamespace(String str, String str2, AnonymousClass1 anonymousClass1) {
            super(str, str2);
        }

        public String c() {
            return this.a;
        }

        public String d() {
            return this.b;
        }
    }

    public List<XmlNamespace> b() {
        if (this.b.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b);
        this.b.clear();
        return arrayList;
    }

    public void a(XmlNamespaceStartTag xmlNamespaceStartTag) {
        XmlNamespace xmlNamespace = new XmlNamespace(xmlNamespaceStartTag.a(), xmlNamespaceStartTag.b(), null);
        this.a.add(xmlNamespace);
        this.b.add(xmlNamespace);
    }

    public String c(String str) {
        if (str == null) {
            return null;
        }
        for (XmlNamespace xmlNamespace : this.a) {
            if (xmlNamespace.b.equals(str)) {
                return xmlNamespace.a;
            }
        }
        return null;
    }

    public void d(XmlNamespaceEndTag xmlNamespaceEndTag) {
        XmlNamespace xmlNamespace = new XmlNamespace(xmlNamespaceEndTag.a(), xmlNamespaceEndTag.b(), null);
        this.a.remove(xmlNamespace);
        this.b.remove(xmlNamespace);
    }
}