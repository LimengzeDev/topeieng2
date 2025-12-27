package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.tpetp.dict.DictProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$etp implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("com.tpln.tpetp.dict.DictProvider", RouteMeta.build(RouteType.PROVIDER, DictProviderImpl.class, "/etp/dict_impl", "etp", null, -1, IPluginManager.PROCESS_AUTO));
    }
}