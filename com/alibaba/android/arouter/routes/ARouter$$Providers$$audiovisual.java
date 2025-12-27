package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.audiovisual.AudioVisualGameProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$audiovisual implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.tpln.core.router.provider.IAudioVisualGameProvider", RouteMeta.build(routeType, AudioVisualGameProviderImpl.class, "/audiovisual/audiovisual_service", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.IAVTempProvider", RouteMeta.build(routeType, AudioVisualGameProviderImpl.class, "/audiovisual/audiovisual_service", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.IAVWebViewProvider", RouteMeta.build(routeType, AudioVisualGameProviderImpl.class, "/audiovisual/audiovisual_service", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.IAVNodeDownloadProvider", RouteMeta.build(routeType, AudioVisualGameProviderImpl.class, "/audiovisual/audiovisual_service", "audiovisual", null, -1, IPluginManager.PROCESS_AUTO));
    }
}