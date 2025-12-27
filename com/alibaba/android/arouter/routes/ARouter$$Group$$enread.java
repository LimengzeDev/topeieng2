package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tope365.readapp.books.listen.ListenBookActivity;
import com.tope365.readapp.maincomponent.serviceimpl.EvaluationProviderImpl;
import com.tope365.readapp.maincomponent.ui.activity.ExamSilentReadActivity;
import com.tope365.readapp.silentread.ui.MatchActivity;
import com.tope365.readapp.silentread.ui.PkFriendsActivity;
import com.tope365.readapp.skilllevel.cn.PowerRepeatTestActivity;
import java.util.Map;

public class ARouter$$Group$$enread implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        map.put("/enread/evaluation_impl", RouteMeta.build(RouteType.PROVIDER, EvaluationProviderImpl.class, "/enread/evaluation_impl", "enread", null, -1, IPluginManager.PROCESS_AUTO));
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/enread/friends", RouteMeta.build(routeType, PkFriendsActivity.class, "/enread/friends", "enread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/enread/listenbook", RouteMeta.build(routeType, ListenBookActivity.class, "/enread/listenbook", "enread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/enread/powerrepeattest", RouteMeta.build(routeType, PowerRepeatTestActivity.class, "/enread/powerrepeattest", "enread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/enread/randommatch", RouteMeta.build(routeType, MatchActivity.class, "/enread/randommatch", "enread", null, -1, IPluginManager.PROCESS_AUTO));
        String str = "/enread/silentexam";
        map.put(str, RouteMeta.build(routeType, ExamSilentReadActivity.class, "/enread/silentexam", "enread", null, -1, IPluginManager.PROCESS_AUTO));
    }
}