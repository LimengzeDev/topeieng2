package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.silentread.ui.CollectionResultActivity;
import com.tope365.readapp.silentread.ui.FirstResultFailedActivity;
import com.tope365.readapp.silentread.ui.FirstResultSuccessActivity;
import com.tope365.readapp.silentread.ui.RankActivity;
import com.tope365.readapp.silentread.ui.RetryResultActivity;
import java.util.Map;

public class ARouter$$Group$$silentread implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/silentread/collectionresult", RouteMeta.build(routeType, CollectionResultActivity.class, "/silentread/collectionresult", "silentread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/silentread/firstresultfailed", RouteMeta.build(routeType, FirstResultFailedActivity.class, "/silentread/firstresultfailed", "silentread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/silentread/firstresultsuccess", RouteMeta.build(routeType, FirstResultSuccessActivity.class, "/silentread/firstresultsuccess", "silentread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/silentread/rank", RouteMeta.build(routeType, RankActivity.class, "/silentread/rank", "silentread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/silentread/retryresult", RouteMeta.build(routeType, RetryResultActivity.class, "/silentread/retryresult", "silentread", null, -1, IPluginManager.PROCESS_AUTO));
    }
}