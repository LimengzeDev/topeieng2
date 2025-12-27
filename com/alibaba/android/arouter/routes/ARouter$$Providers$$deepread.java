package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.deepread.impl.ReadProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$deepread implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.tpln.deepread.provider.ReadProvider", RouteMeta.build(RouteType.PROVIDER, ReadProviderImpl.class, "/deepread/provider", "deepread", null, -1, IPluginManager.PROCESS_AUTO));
    }
}