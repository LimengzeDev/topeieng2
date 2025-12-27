package com.alibaba.android.arouter.routes;

import com.alibaba.android.arouter.facade.enums.RouteType;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.RePlugin;
import com.tope365.readapp.bookassist.BookAssistProviderImpl;
import com.tope365.readapp.componentservice.AppControlImpl;
import com.tope365.readapp.logincomponent.contactUtil.DeskTopUpdateProviderImpl;
import com.tope365.readapp.logincomponent.contactUtil.UpdateProviderImplKt;
import com.tope365.readapp.logincomponent.serviceimpl.LoginServiceImpl;
import com.tope365.readapp.maincomponent.provider.GameProviderImpl;
import com.tope365.readapp.maincomponent.serviceimpl.ETPWebLoadServiceImpl;
import com.tope365.readapp.maincomponent.serviceimpl.EtpProviderImpl;
import com.tope365.readapp.maincomponent.serviceimpl.EvaluationProviderImpl;
import com.tope365.readapp.maincomponent.serviceimpl.LexiconProviderImpl;
import com.tope365.readapp.maincomponent.serviceimpl.LoadFragmentServiceImpl;
import com.tope365.readapp.maincomponent.serviceimpl.MainServiceImpl;
import com.tope365.readapp.maincomponent.serviceimpl.RequestServiceImpl;
import com.tope365.readapp.maincomponent.serviceimpl.SmartJumpServiceImpl;
import com.tope365.readapp.maincomponent.serviceimpl.StatisticServiceImpl;
import com.tope365.readapp.plugin.audiovisual.AudioVisualGameProviderImpl;
import com.tope365.readapp.plugin.dub.DubProviderImpl;
import com.tope365.readapp.plugin.utils.PluginProviderImpl;
import com.tope365.readapp.provider.MessageServiceImpl;
import com.tope365.readapp.security.provider.impl.SecurityLoginPwdProviderImpl;
import com.tope365.readapp.security.provider.impl.SecurityProviderImpl;
import com.tpln.module.classwork.TaskProviderImpl;
import com.tpln.module.login.HomeProviderImpl;
import com.tpln.module.orx.EtpMathProviderImpl;
import com.tpln.module.story.TransferSkipProviderImpl;
import java.util.Map;

public class ARouter$$Providers$$refactor implements IProviderGroup {
    public void loadInto(Map<String, RouteMeta> map) {
        RouteType routeType = RouteType.PROVIDER;
        map.put("com.tpln.core.router.provider.GameProvider", RouteMeta.build(routeType, GameProviderImpl.class, "/main/gameimpl", RePlugin.PLUGIN_NAME_MAIN, null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.message.provider.MessageService", RouteMeta.build(routeType, MessageServiceImpl.class, "/main_message/message_service", "main_message", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.IAppControlProvider", RouteMeta.build(routeType, AppControlImpl.class, "/appc/open", "appc", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.SecurityProvider", RouteMeta.build(routeType, SecurityProviderImpl.class, "/security/provider_pwd_box", "security", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tope365.readapp.componentservice.security.SecurityLoginPwdProvider", RouteMeta.build(routeType, SecurityLoginPwdProviderImpl.class, "/security/provider_pwd_box_login", "security", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tope365.readapp.componentservice.login.LoginService", RouteMeta.build(routeType, LoginServiceImpl.class, "/loginservice/login", "loginservice", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tope365.readapp.componentservice.main.MainService", RouteMeta.build(routeType, MainServiceImpl.class, "/mainservice/main", "mainservice", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.LexiconProvider", RouteMeta.build(routeType, LexiconProviderImpl.class, "/lexicon/main", "lexicon", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.IAVPreloadingProvider", RouteMeta.build(routeType, AudioVisualGameProviderImpl.class, "/maincomponent/audiovisual", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.BookAssistProvider", RouteMeta.build(routeType, BookAssistProviderImpl.class, "/maincomponent/bookassistserviceimpl", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.IEtpMatchProvider", RouteMeta.build(routeType, EtpMathProviderImpl.class, "/maincomponent/dub/game/etp/provider", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.DubProvider", RouteMeta.build(routeType, DubProviderImpl.class, "/maincomponent/dub/main/provider", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.tpetp.provider.ETPWebLoadService", RouteMeta.build(routeType, ETPWebLoadServiceImpl.class, "/maincomponent/etp/web/", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.tpetp.provider.EtpProvider", RouteMeta.build(routeType, EtpProviderImpl.class, "/maincomponent/etp_impl", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.smartpush.ui.provider.LoadFragmentService", RouteMeta.build(routeType, LoadFragmentServiceImpl.class, "/maincomponent/loadserviceimpl", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.smartpush.ui.provider.RequestService", RouteMeta.build(routeType, RequestServiceImpl.class, "/maincomponent/requestserviceimpl", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.SmartGoHomeService", RouteMeta.build(routeType, SmartJumpServiceImpl.class, "/maincomponent/smartjumpserviceimpl", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.classwork.TaskProvider", RouteMeta.build(routeType, TaskProviderImpl.class, "/maincomponent/task_impl", "maincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.evaluation.provider.EvaluationProvider", RouteMeta.build(routeType, EvaluationProviderImpl.class, "/enread/evaluation_impl", "enread", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.IHomeProvider", RouteMeta.build(routeType, HomeProviderImpl.class, "/home/homeProviderImpl", "home", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tope365.readapp.logincomponent.contactUtil.DeskTopUpdateProvider", RouteMeta.build(routeType, DeskTopUpdateProviderImpl.class, "/logincomponent/desktop/update", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tope365.readapp.logincomponent.contactUtil.UpdateProvider", RouteMeta.build(routeType, UpdateProviderImplKt.class, "/logincomponent/update", "logincomponent", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.dailystory.provider.TransferSkipProvider", RouteMeta.build(routeType, TransferSkipProviderImpl.class, "/transfer/provider_skip/ProviderImpl", "transfer", null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.PluginProvider", RouteMeta.build(routeType, PluginProviderImpl.class, "/plugin/main/provider", IPluginManager.KEY_PLUGIN, null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.mailbox.provider.PluginSkipProvider", RouteMeta.build(routeType, com.tope365.readapp.plugin.PluginProviderImpl.class, "/plugin/plugin_box/provider_plugin_skip", IPluginManager.KEY_PLUGIN, null, -1, IPluginManager.PROCESS_AUTO));
        map.put("com.tpln.core.router.provider.StatisticService", RouteMeta.build(routeType, StatisticServiceImpl.class, "/statistics/serviceimpl", "statistics", null, -1, IPluginManager.PROCESS_AUTO));
    }
}