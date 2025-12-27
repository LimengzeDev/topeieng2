package com.qihoo360.mobilesafe.parser.manifest;

import android.content.IntentFilter;
import android.content.IntentFilter.MalformedMimeTypeException;
import android.text.TextUtils;
import com.alibaba.android.arouter.utils.Consts;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.mobilesafe.parser.manifest.bean.ComponentBean;
import com.qihoo360.mobilesafe.parser.manifest.bean.DataBean;
import java.util.ArrayList;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;

class XmlHandler extends DefaultHandler {
    private ArrayList<ComponentBean> a;
    private ArrayList<ComponentBean> b;
    private ArrayList<ComponentBean> c;
    private String d;
    private ComponentBean e;
    private IntentFilter f;
    private List<IntentFilter> g;
    private List<String> h;
    private List<String> i;
    private List<DataBean> j;

    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        super.startElement(str, str2, str3, attributes);
        str3.hashCode();
        Object obj = -1;
        switch (str3.hashCode()) {
            case -1655966961:
                if (!str3.equals(IPluginManager.KEY_ACTIVITY)) {
                    break;
                }
                obj = null;
                break;
            case -1422950858:
                if (!str3.equals("action")) {
                    break;
                }
                obj = 1;
                break;
            case -1029793847:
                if (!str3.equals("intent-filter")) {
                    break;
                }
                obj = 2;
                break;
            case -808719889:
                if (!str3.equals("receiver")) {
                    break;
                }
                obj = 3;
                break;
            case 3076010:
                if (!str3.equals("data")) {
                    break;
                }
                obj = 4;
                break;
            case 50511102:
                if (!str3.equals("category")) {
                    break;
                }
                obj = 5;
                break;
            case 130625071:
                if (!str3.equals("manifest")) {
                    break;
                }
                obj = 6;
                break;
            case 1984153269:
                if (!str3.equals("service")) {
                    break;
                }
                obj = 7;
                break;
            default:
                break;
        }
        str = "android:name";
        ArrayList arrayList;
        ComponentBean componentBean;
        switch (obj) {
            case null:
                if (this.a == null) {
                    this.a = new ArrayList();
                }
                this.e = new ComponentBean();
                arrayList = new ArrayList();
                this.g = arrayList;
                componentBean = this.e;
                componentBean.b = arrayList;
                componentBean.a = d(attributes.getValue(str));
                return;
            case 1:
                if (this.h == null) {
                    this.h = new ArrayList();
                }
                this.h.add(attributes.getValue(str));
                return;
            case 2:
                IntentFilter intentFilter = new IntentFilter();
                this.f = intentFilter;
                this.g.add(intentFilter);
                return;
            case 3:
                if (this.c == null) {
                    this.c = new ArrayList();
                }
                this.e = new ComponentBean();
                arrayList = new ArrayList();
                this.g = arrayList;
                componentBean = this.e;
                componentBean.b = arrayList;
                componentBean.a = d(attributes.getValue(str));
                return;
            case 4:
                if (this.j == null) {
                    this.j = new ArrayList();
                }
                DataBean dataBean = new DataBean();
                dataBean.a = attributes.getValue("android:scheme");
                dataBean.d = attributes.getValue("android:mimeType");
                dataBean.b = attributes.getValue("android:host");
                dataBean.c = attributes.getValue("android:port");
                dataBean.e = attributes.getValue("android:path");
                dataBean.f = attributes.getValue("android:pathPattern");
                dataBean.g = attributes.getValue("android:pathPrefix");
                this.j.add(dataBean);
                return;
            case 5:
                if (this.i == null) {
                    this.i = new ArrayList();
                }
                this.i.add(attributes.getValue(str));
                return;
            case 6:
                this.d = attributes.getValue("package");
                return;
            case 7:
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                this.e = new ComponentBean();
                arrayList = new ArrayList();
                this.g = arrayList;
                componentBean = this.e;
                componentBean.b = arrayList;
                componentBean.a = d(attributes.getValue(str));
                return;
            default:
                return;
        }
    }

    public void endElement(String str, String str2, String str3) throws SAXException {
        super.endElement(str, str2, str3);
        str3.hashCode();
        Object obj = -1;
        switch (str3.hashCode()) {
            case -1655966961:
                if (!str3.equals(IPluginManager.KEY_ACTIVITY)) {
                    break;
                }
                obj = null;
                break;
            case -1029793847:
                if (!str3.equals("intent-filter")) {
                    break;
                }
                obj = 1;
                break;
            case -808719889:
                if (!str3.equals("receiver")) {
                    break;
                }
                obj = 2;
                break;
            case 1984153269:
                if (!str3.equals("service")) {
                    break;
                }
                obj = 3;
                break;
            default:
                break;
        }
        switch (obj) {
            case null:
                this.a.add(this.e);
                return;
            case 1:
                List<String> list = this.h;
                if (list != null) {
                    for (String str22 : list) {
                        this.f.addAction(str22);
                    }
                }
                list = this.i;
                if (list != null) {
                    for (String str222 : list) {
                        this.f.addCategory(str222);
                    }
                }
                List<DataBean> list2 = this.j;
                if (list2 != null) {
                    for (DataBean dataBean : list2) {
                        if (!TextUtils.isEmpty(dataBean.a)) {
                            this.f.addDataScheme(dataBean.a);
                        }
                        if (!(TextUtils.isEmpty(dataBean.b) || TextUtils.isEmpty(dataBean.c))) {
                            this.f.addDataAuthority(dataBean.b, dataBean.c);
                        }
                        if (!TextUtils.isEmpty(dataBean.e)) {
                            this.f.addDataPath(dataBean.e, dataBean.a());
                        }
                        try {
                            if (!TextUtils.isEmpty(dataBean.d)) {
                                this.f.addDataType(dataBean.d);
                            }
                        } catch (MalformedMimeTypeException e) {
                            e.printStackTrace();
                        }
                    }
                }
                this.h = null;
                this.i = null;
                this.j = null;
                return;
            case 2:
                this.c.add(this.e);
                return;
            case 3:
                this.b.add(this.e);
                return;
            default:
                return;
        }
    }

    private String d(String str) {
        if (!str.startsWith(Consts.DOT)) {
            return str;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.d);
        stringBuilder.append(str);
        return stringBuilder.toString().intern();
    }

    XmlHandler() {
    }

    public List<ComponentBean> a() {
        return this.a;
    }

    public List<ComponentBean> b() {
        return this.c;
    }

    public List<ComponentBean> c() {
        return this.b;
    }
}