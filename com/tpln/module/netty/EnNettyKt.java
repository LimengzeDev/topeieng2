package com.tpln.module.netty

import com.tpln.gold.ext.GoldGlobalConstants
import com.tpln.module.netty.listener.EnNettyAvPreloadTaskCallback
import com.tpln.module.netty.listener.EnNettyConnectListener
import com.tpln.module.netty.listener.EnNettyETPHeadSetCallback
import com.tpln.module.netty.listener.EnNettyIndividuationCallback
import com.tpln.module.netty.listener.EnNettyMsgRespCallback
import com.tpln.module.netty.listener.EnNettyPlannerDeleteTaskCallback
import com.tpln.module.netty.listener.EnNettyPlannerFinishTaskCallback
import com.tpln.module.netty.listener.EnNettyPlannerNewTaskCallback
import com.tpln.module.netty.listener.EnNettyRewardGoldCallback
import com.tpln.module.netty.listener.EnNettyStealGoldCallback
import com.tpln.module.netty.listener.EnNettyTaskListRespCallback
import com.tpln.netty.TpNetty

private final val mNettyAvPreloadTaskCallback: EnNettyAvPreloadTaskCallback = new EnNettyAvPreloadTaskCallback()
private final val mNettyConnectListener: EnNettyConnectListener = new EnNettyConnectListener()
private final val mNettyEtpHeadsetConfigCallback: EnNettyETPHeadSetCallback = new EnNettyETPHeadSetCallback()
private final val mNettyIndividuationCallback: EnNettyIndividuationCallback = new EnNettyIndividuationCallback()
private final val mNettyMsgModelRespCallBack: EnNettyMsgRespCallback = new EnNettyMsgRespCallback()
private final val mNettyPlannerDeleteTaskCallBack: EnNettyPlannerDeleteTaskCallback = new EnNettyPlannerDeleteTaskCallback()
private final val mNettyPlannerFishTaskCallBack: EnNettyPlannerFinishTaskCallback = new EnNettyPlannerFinishTaskCallback()
private final val mNettyPlannerNewTaskCallBack: EnNettyPlannerNewTaskCallback = new EnNettyPlannerNewTaskCallback()
private final val mNettyRewardGoldCallBack: EnNettyRewardGoldCallback = new EnNettyRewardGoldCallback()
private final val mNettyStealGoldCallBack: EnNettyStealGoldCallback = new EnNettyStealGoldCallback()
private final val mNettyTaskListRespCallBack: EnNettyTaskListRespCallback = new EnNettyTaskListRespCallback()

public fun destroyEnNetty() {
   mNettyConnectListener.resetNettyConnectTime();
   var var0: TpNetty = TpNetty.INSTANCE;
   TpNetty.INSTANCE.removeRespListener(10, mNettyTaskListRespCallBack);
   var0.removeRespListener(10, mNettyRewardGoldCallBack);
   var0.removeRespListener(10, mNettyStealGoldCallBack);
   var0.removeRespListener(10, mNettyPlannerNewTaskCallBack);
   var0.removeRespListener(10, mNettyPlannerFishTaskCallBack);
   var0.removeRespListener(10, mNettyIndividuationCallback);
   var0.removeRespListener(10, mNettyAvPreloadTaskCallback);
   var0.removeRespListener(10, mNettyEtpHeadsetConfigCallback);
   GoldGlobalConstants.INSTANCE.clearStealGold();
}

public fun initEnNetty() {
   var var0: TpNetty = TpNetty.INSTANCE;
   TpNetty.init$default(TpNetty.INSTANCE, "common", 10, mNettyConnectListener, 0, 8, null);
   var0.addRespListener(10, mNettyTaskListRespCallBack);
   var0.addRespListener(10, mNettyRewardGoldCallBack);
   var0.addRespListener(10, mNettyStealGoldCallBack);
   var0.addRespListener(10, mNettyPlannerNewTaskCallBack);
   var0.addRespListener(10, mNettyPlannerDeleteTaskCallBack);
   var0.addRespListener(10, mNettyPlannerFishTaskCallBack);
   var0.addRespListener(10, mNettyIndividuationCallback);
   var0.addRespListener(10, mNettyAvPreloadTaskCallback);
   var0.addRespListener(10, mNettyEtpHeadsetConfigCallback);
}

