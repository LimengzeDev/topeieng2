package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.core.router.provider.test.KTestProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$core implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.tpln.core.router.provider.test.IKTestProvider", RouteMeta.build(RouteType.PROVIDER, KTestProviderImpl.class, "/test/test", "test", null, -1, IPluginManager.PROCESS_AUTO));
    }
}