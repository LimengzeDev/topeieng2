package com.qihoo360.mobilesafe.parser.manifest;

import android.content.IntentFilter;
import android.os.PatternMatcher;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.mobilesafe.parser.manifest.bean.ComponentBean;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.basic.ArraySet;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

public enum ManifestParser {
    INS;
    
    public static final String TAG = "ms-parser";
    private Map<String, Set<String>> mActivityActionPluginsMap;
    private Map<String, Map<String, List<IntentFilter>>> mPluginActivityInfoMap;
    private Map<String, Map<String, List<IntentFilter>>> mPluginReceiverInfoMap;
    private Map<String, Map<String, List<IntentFilter>>> mPluginServiceInfoMap;
    private Map<String, Set<String>> mServiceActionPluginsMap;

    private String intentFilterStr(List<IntentFilter> list) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[");
        for (IntentFilter intentFilter : list) {
            String str;
            String str2;
            stringBuilder.append("{");
            int countActions = intentFilter.countActions();
            if (countActions > 0) {
                stringBuilder.append("action:{");
            }
            while (true) {
                str = "}";
                str2 = ",";
                if (countActions <= 0) {
                    break;
                }
                stringBuilder.append(intentFilter.getAction(countActions - 1));
                stringBuilder.append(str2);
                countActions--;
                if (countActions == 0) {
                    stringBuilder.append(str);
                }
            }
            countActions = intentFilter.countCategories();
            if (countActions > 0) {
                stringBuilder.append(", category:{");
            }
            while (countActions > 0) {
                stringBuilder.append(intentFilter.getCategory(countActions - 1));
                stringBuilder.append(str2);
                countActions--;
                if (countActions == 0) {
                    stringBuilder.append(str);
                }
            }
            countActions = intentFilter.countDataSchemes();
            if (countActions > 0) {
                stringBuilder.append(", data-scheme:{");
            }
            while (countActions > 0) {
                stringBuilder.append(intentFilter.getDataScheme(countActions - 1));
                stringBuilder.append(str2);
                countActions--;
                if (countActions == 0) {
                    stringBuilder.append(str);
                }
            }
            countActions = intentFilter.countDataPaths();
            if (countActions > 0) {
                stringBuilder.append(", data-path:{");
            }
            while (countActions > 0) {
                PatternMatcher dataPath = intentFilter.getDataPath(countActions - 1);
                stringBuilder.append(dataPath.getPath());
                stringBuilder.append(str2);
                stringBuilder.append(dataPath.getType());
                countActions--;
                if (countActions == 0) {
                    stringBuilder.append(str);
                }
            }
            countActions = intentFilter.countDataTypes();
            if (countActions > 0) {
                stringBuilder.append(", data-type:{");
            }
            while (countActions > 0) {
                stringBuilder.append(intentFilter.getDataType(countActions - 1));
                stringBuilder.append(str2);
                countActions--;
                if (countActions == 0) {
                    stringBuilder.append(str);
                }
            }
            stringBuilder.append("}, ");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    private void printFilters(Map<String, List<IntentFilter>> map, Map<String, List<IntentFilter>> map2, Map<String, List<IntentFilter>> map3) {
        String str;
        String str2;
        boolean isEmpty = map.entrySet().isEmpty();
        String str3 = TAG;
        if (!isEmpty) {
            PluginServiceManager.a(str3, "\n打印 Activity - IntentFilter");
        }
        Iterator it = map.entrySet().iterator();
        while (true) {
            str = "; val:";
            str2 = "key:";
            if (!it.hasNext()) {
                break;
            }
            Entry entry = (Entry) it.next();
            List list = (List) entry.getValue();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append((String) entry.getKey());
            stringBuilder.append(str);
            stringBuilder.append(intentFilterStr(list));
            PluginServiceManager.a(str3, stringBuilder.toString());
        }
        if (!map2.entrySet().isEmpty()) {
            PluginServiceManager.a(str3, "\n打印 Service - IntentFilter");
        }
        for (Entry entry2 : map2.entrySet()) {
            List list2 = (List) entry2.getValue();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str2);
            stringBuilder2.append((String) entry2.getKey());
            stringBuilder2.append(str);
            stringBuilder2.append(intentFilterStr(list2));
            PluginServiceManager.a(str3, stringBuilder2.toString());
        }
        if (!map3.entrySet().isEmpty()) {
            PluginServiceManager.a(str3, "\n打印 Receiver - IntentFilter");
        }
        for (Entry entry22 : map3.entrySet()) {
            List list3 = (List) entry22.getValue();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str2);
            stringBuilder3.append((String) entry22.getKey());
            stringBuilder3.append(str);
            stringBuilder3.append(intentFilterStr(list3));
            PluginServiceManager.a(str3, stringBuilder3.toString());
        }
    }

    public void parse(PluginInfo pluginInfo, String str) {
        XmlHandler parseManifest = parseManifest(str);
        HashMap hashMap = new HashMap();
        putToMap(this.mPluginActivityInfoMap, hashMap, pluginInfo);
        parseComponent(pluginInfo.getName(), hashMap, parseManifest.a(), this.mActivityActionPluginsMap);
        HashMap hashMap2 = new HashMap();
        putToMap(this.mPluginServiceInfoMap, hashMap2, pluginInfo);
        parseComponent(pluginInfo.getName(), hashMap2, parseManifest.c(), this.mServiceActionPluginsMap);
        HashMap hashMap3 = new HashMap();
        putToMap(this.mPluginReceiverInfoMap, hashMap3, pluginInfo);
        parseComponent(pluginInfo.getName(), hashMap3, parseManifest.b(), null);
        if (LogDebug.a) {
            printFilters(hashMap, hashMap2, hashMap3);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001f A:{SYNTHETIC, Splitter: B:10:0x001f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private XmlHandler parseManifest(String str) {
        XMLReader xMLReader;
        Throwable th;
        Throwable th2;
        XmlHandler xmlHandler = new XmlHandler();
        AbstractApkParser abstractApkParser = null;
        try {
            xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            try {
                xMLReader.setContentHandler(xmlHandler);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            xMLReader = null;
            th.printStackTrace();
            if (xMLReader != null) {
            }
            return xmlHandler;
        }
        if (xMLReader != null) {
            try {
                StringReader uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
                try {
                    xMLReader.parse(new InputSource(uniqueKeyTreeMap));
                    uniqueKeyTreeMap.close();
                } catch (Throwable th5) {
                    th2 = th5;
                    abstractApkParser = uniqueKeyTreeMap;
                    try {
                        th2.printStackTrace();
                        return xmlHandler;
                    } finally {
                        if (abstractApkParser != null) {
                            abstractApkParser.close();
                        }
                    }
                }
            } catch (Throwable th6) {
                th2 = th6;
                th2.printStackTrace();
                return xmlHandler;
            }
        }
        return xmlHandler;
    }

    private void doFillActionPlugins(String str, ComponentBean componentBean, Map<String, Set<String>> map) {
        if (map != null) {
            List<IntentFilter> list = componentBean.b;
            if (list != null) {
                for (IntentFilter actionsIterator : list) {
                    Iterator actionsIterator2 = actionsIterator.actionsIterator();
                    while (actionsIterator2.hasNext()) {
                        String str2 = (String) actionsIterator2.next();
                        Set set = (Set) map.get(str2);
                        if (set == null) {
                            set = new HashSet();
                            map.put(str2, set);
                        }
                        set.add(str);
                    }
                }
            }
        }
    }

    private void doFillFilters(ComponentBean componentBean, Map<String, List<IntentFilter>> map) {
        String str = componentBean.a;
        ArraySet arraySet = (List) map.get(str);
        if (arraySet == null) {
            arraySet = new ArrayList();
            map.put(str, arraySet);
        }
        List list = componentBean.b;
        if (list != null) {
            arraySet.addAll(list);
        }
    }

    private void parseComponent(String str, Map<String, List<IntentFilter>> map, List<ComponentBean> list, Map<String, Set<String>> map2) {
        if (list != null) {
            for (ComponentBean componentBean : list) {
                doFillFilters(componentBean, map);
                doFillActionPlugins(str, componentBean, map2);
            }
        }
    }

    private void putToMap(Map<String, Map<String, List<IntentFilter>>> map, Map<String, List<IntentFilter>> map2, PluginInfo pluginInfo) {
        map.put(pluginInfo.getPackageName(), map2);
        map.put(pluginInfo.getAlias(), map2);
    }

    public Map<String, List<IntentFilter>> getActivityFilterMap(String str) {
        return (Map) this.mPluginActivityInfoMap.get(str);
    }

    public Set<String> getPluginsByActionWhenStartActivity(String str) {
        return (Set) this.mActivityActionPluginsMap.get(str);
    }

    public Set<String> getPluginsByActionWhenStartService(String str) {
        return (Set) this.mServiceActionPluginsMap.get(str);
    }

    public Map<String, List<IntentFilter>> getReceiverFilterMap(String str) {
        return (Map) this.mPluginReceiverInfoMap.get(str);
    }

    public Map<String, List<IntentFilter>> getServiceFilterMap(String str) {
        return (Map) this.mPluginServiceInfoMap.get(str);
    }
}