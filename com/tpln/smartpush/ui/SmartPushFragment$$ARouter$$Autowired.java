package com.tpln.smartpush.ui;

import com.alibaba.android.arouter.facade.service.SerializationService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.smartpush.ui.provider.LoadFragmentService;
import com.tpln.smartpush.ui.provider.RequestService;

public class SmartPushFragment$$ARouter$$Autowired implements ISyringe {
   private SerializationService serializationService;

   public void inject(Object var1) {
      this.serializationService = (SerializationService)ARouter.getInstance().navigation(SerializationService.class);
      var1 = var1;
      var1.service = (LoadFragmentService)ARouter.getInstance().navigation(LoadFragmentService.class);
      var1.sService = (StatisticService)ARouter.getInstance().navigation(StatisticService.class);
      var1.rService = (RequestService)ARouter.getInstance().navigation(RequestService.class);
   }
}
