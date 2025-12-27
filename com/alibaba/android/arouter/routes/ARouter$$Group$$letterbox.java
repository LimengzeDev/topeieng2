package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.qihoo360.i.IPluginManager;
import com.tpln.mailbox.activity.LetterDetailActivity;
import com.tpln.mailbox.activity.LetterImagePreviewActivity;
import com.tpln.mailbox.activity.LetterListActivity;
import com.tpln.mailbox.activity.LetterWriteActivity;
import com.tpln.mailbox.activity.LetterboxActivity;
import java.util.Map;

public class ARouter$$Group$$letterbox implements IRouteGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.ACTIVITY;
        map.put("/letterbox/mail/image_preview", RouteMeta.build(routeType, LetterImagePreviewActivity.class, "/letterbox/mail/image_preview", "letterbox", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/letterbox/mail/main", RouteMeta.build(routeType, LetterboxActivity.class, "/letterbox/mail/main", "letterbox", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/letterbox/mail_detail", RouteMeta.build(routeType, LetterDetailActivity.class, "/letterbox/mail_detail", "letterbox", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/letterbox/mail_list", RouteMeta.build(routeType, LetterListActivity.class, "/letterbox/mail_list", "letterbox", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("/letterbox/mail_write", RouteMeta.build(routeType, LetterWriteActivity.class, "/letterbox/mail_write", "letterbox", null, -1, IPluginManager.PROCESS_AUTO));
    }
}