package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.RePlugin;
import java.util.Map;

public class ARouter$$Root$$refactor implements IRouteRoot {
    public void loadInto(Map<String, Class<? extends IRouteGroup>> map) {
        map.put("appc", ARouter$$Group$$appc.class);
        map.put("enread", ARouter$$Group$$enread.class);
        map.put("error", ARouter$$Group$$error.class);
        map.put("flashCard", ARouter$$Group$$flashCard.class);
        map.put("highgrammar", ARouter$$Group$$highgrammar.class);
        map.put("home", ARouter$$Group$$home.class);
        map.put("its", ARouter$$Group$$its.class);
        map.put("lexicon", ARouter$$Group$$lexicon.class);
        map.put("logincomponent", ARouter$$Group$$logincomponent.class);
        map.put("loginservice", ARouter$$Group$$loginservice.class);
        map.put(RePlugin.PLUGIN_NAME_MAIN, ARouter$$Group$$main.class);
        map.put("main_message", ARouter$$Group$$main_message.class);
        map.put("maincomponent", ARouter$$Group$$maincomponent.class);
        map.put("mainmoudlehome", ARouter$$Group$$mainmoudlehome.class);
        map.put("mainservice", ARouter$$Group$$mainservice.class);
        map.put("market", ARouter$$Group$$market.class);
        map.put("mine", ARouter$$Group$$mine.class);
        map.put(IPluginManager.KEY_PLUGIN, ARouter$$Group$$plugin.class);
        map.put("scan", ARouter$$Group$$scan.class);
        map.put("security", ARouter$$Group$$security.class);
        map.put("silentread", ARouter$$Group$$silentread.class);
        map.put("statistics", ARouter$$Group$$statistics.class);
        map.put("timeZone", ARouter$$Group$$timeZone.class);
        map.put("transfer", ARouter$$Group$$transfer.class);
        map.put("video", ARouter$$Group$$video.class);
    }
}