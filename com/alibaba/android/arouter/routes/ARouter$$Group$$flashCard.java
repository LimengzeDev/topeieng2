package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.maincomponent.ui.fragment.FlashCardFragment;
import java.util.Map;

public class ARouter$$Group$$flashCard implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/flashCard/flashcardfragment", RouteMeta.build(RouteType.FRAGMENT, FlashCardFragment.class, "/flashcard/flashcardfragment", "flashcard", null, -1, IPluginManager.PROCESS_AUTO));
    }
}