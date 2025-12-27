package com.tpln.module.planner

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.os.Environment
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.LifecycleOwnerKt
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequest
import androidx.work.WorkManager
import androidx.work.WorkRequest
import androidx.work.Worker
import androidx.work.WorkerParameters
import androidx.work.ListenableWorker.Result
import androidx.work.PeriodicWorkRequest.Builder
import com.crash.EnCrashUtils
import com.crash.EnBaseCrash.AppPlannerTaskCrash
import com.readapp.basecommon.commonutils.AppUtils
import com.readapp.basecommon.widget.DiaLogType
import com.readapp.basecommon.widget.DialogManger
import com.readapp.basecommon.widget.DialogTag
import com.tope365.readapp.maincomponent.ext.ActivityExtKt
import com.tpln.core.base.constants.HomeFunType
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.DateUtil
import com.tpln.core.utils.L
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.PadType
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.mailbox.dialog.DialogLifecycleObserver
import com.tpln.message.util.ViewModelUtil
import com.tpln.module.exts.TpskvSpExtKt
import com.tpln.module.home.HomeViewModel
import com.tpln.module.planner.model.PlannerFinishOneTaskModel
import com.tpln.module.planner.model.PlannerTask
import com.tpln.module.planner.model.PlannerTaskModel
import com.tpln.module.planner.model.TaskStatus
import com.tpln.refactor.R.string
import java.io.File
import java.util.Calendar
import java.util.concurrent.TimeUnit
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.functions.Function3
import kotlin.jvm.functions.Function4
import kotlin.jvm.internal.Intrinsics
import kotlinx.coroutines.CoroutineScope
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

class PlanHandlerImpl : PlanHandler {
   private final var activity: AppCompatActivity?
   private final var compeltePlanId: String?
   private final var completePlanModel: PlannerFinishOneTaskModel?
   private final var deletePlanModel: PlannerTaskModel?
   private final var gotoCallback: () -> Unit = <unrepresentable>.INSTANCE
   private final var lastPlannerDismissTime: Long
   private final var mPlannerDialogShowing: Boolean
   private final var newPlanModel: PlannerTaskModel?
   private final var plannerFinishAllTaskDialog: PlannerCompleteTaskDialog?
   private final var plannerTaskDialog: PlannerListTaskDialog?


   private fun <T> List<T>.allBeforeElementSatisfyCondition(element: T, condition: (T) -> Boolean): Boolean {
      var var4: Int = var1.indexOf(var2);
      if (var4 == -1) {
         return false;
      } else {
         var1 = CollectionsKt.L0(var1, var4);
         if (var1 !is java.util.Collection || !var1.isEmpty()) {
            var var7: java.util.Iterator = var1.iterator();

            while (var7.hasNext()) {
               if (!var3.invoke(var7.next()) as java.lang.Boolean) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private fun checkNeedResetTime(operationSource: OperationSource) {
      if (var1.getMode() > 0) {
         var var2: TPSKV = TPSKV.INSTANCE;
         var var3: StringBuilder = new StringBuilder();
         var3.append("switch_tab_get_planner_task");
         var3.append(var2.getStudentId());
         var2.setLastDayTime(var3.toString(), "");
      }
   }

   private fun completeOnePlannerTask(finishOneTaskModel: PlannerFinishOneTaskModel?) {
      if (InternationalConfig.getStatus("planner") && var1 != null) {
         var var5: TPSKV = TPSKV.INSTANCE;
         var var3: Int = var1.getFinishAllModel();
         var var2: Int = 0;
         var var4: Boolean;
         if (var3 == 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         var5.setIsPlannerUser(var4);
         var var8: Int = var1.getRecommendMode();
         if (var8 != null) {
            var2 = var8;
         }

         var3 = var1.getFinishAllModel();
         var var9: java.lang.String = var1.getPlanId();
         var var6: java.lang.String = var9;
         if (var9 == null) {
            var6 = "";
         }

         this.imTellFinishOneOrderlyTask(var2, var3, var6);
      }
   }

   private fun convertTaskData(operationSource: OperationSource, it: List<PlannerTaskModel>?, isSuccess: Boolean, planId: String, copywritingPrompt: String) {
      var var32: <unrepresentable> = <unrepresentable>.INSTANCE;
      var var28: Any = null;
      if (var3) {
         var var6: Boolean;
         if (var2 != null && !var2.isEmpty()) {
            var6 = 0;
         } else {
            var6 = 1;
         }

         if (!var6) {
            var var31: java.util.List = PlannerParseHelper.INSTANCE.conversionDatas(var2);

            var var23: Any;
            label436: {
               for (var23 : var31) {
                  if ((var23 as PlannerTask).getCompletedAll() == 0) {
                     var6 = (boolean)1;
                  } else {
                     var6 = (boolean)0;
                  }

                  if (var6) {
                     break label436;
                  }
               }

               var23 = null;
            }

            var23 = var23 as PlannerTask;
            if (var31.isEmpty()) {
               var var123: TPSKV = TPSKV.INSTANCE;
               TpskvSpExtKt.setCurrentRecommendMode(TPSKV.INSTANCE, 0);
               var123.setIsPlannerUser(false);
               var32.invoke();
            } else {
               LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_CHECK_CONNECT", "");
               if (var23 != null) {
                  TpskvSpExtKt.setCurrentRecommendMode(TPSKV.INSTANCE, ((PlannerTask)var23).getRecommendMode());
               }

               if (var23 != null && ((PlannerTask)var23).getCompletedAll() == 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               TPSKV.INSTANCE.setIsPlannerUser(var3);
            }

            var var7: Boolean;
            label488: {
               if (var2 !is java.util.Collection || !var2.isEmpty()) {
                  for (PlannerTaskModel var124 : var2) {
                     label490: {
                        var var34: Int = var124.getCompletedAll();
                        if (var34 == null || var34 != 1) {
                           var var125: Int = var124.getCompletedAll();
                           if (var125 == null || var125 != 2) {
                              var6 = (boolean)0;
                              break label490;
                           }
                        }

                        var6 = (boolean)1;
                     }

                     if (!var6) {
                        var7 = 0;
                        break label488;
                     }
                  }
               }

               var7 = 1;
            }

            var var8: Int = PlanHandlerImpl.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()];
            var6 = -1;
            switch (var8) {
               case 1:
               case 2:
                  if (var7) {
                     var32.invoke();
                     return;
                  }

                  var7 = 0;
                  if (var31.isEmpty() xor true) {
                     var var62: java.util.Iterator = var31.iterator();
                     var7 = 0;

                     while (true) {
                        var8 = var6;
                        if (!var62.hasNext()) {
                           break;
                        }

                        var var115: Boolean;
                        if ((var62.next() as PlannerTask).getCompletedAll() == 0) {
                           var115 = true;
                        } else {
                           var115 = false;
                        }

                        if (var115) {
                           var8 = var7;
                           break;
                        }

                        var7++;
                     }

                     var var75: Int = var8;
                     var var87: Boolean;
                     if (var75.intValue() >= 0) {
                        var87 = true;
                     } else {
                        var87 = false;
                     }

                     var var63: Int = null;
                     if (var87) {
                        var63 = var75;
                     }

                     var7 = 0;
                     if (var63 != null) {
                        var7 = var63;
                     }
                  }

                  createPlannerNoticeDialog$default(this, var1, (PlannerTask)var23, false, var31, var7, null, 32, null);
                  break;
               case 3:
                  if (this.deletePlanModel != null) {
                     var7 = 0;
                     if (var31.isEmpty() xor true) {
                        var var76: java.util.Iterator = var31.iterator();
                        var7 = 0;

                        while (true) {
                           var8 = var6;
                           if (!var76.hasNext()) {
                              break;
                           }

                           var4 = (var76.next() as PlannerTask).getPlanId();
                           var var58: java.lang.String;
                           if (this.deletePlanModel != null) {
                              var58 = this.deletePlanModel.getEffectiveId();
                           } else {
                              var58 = null;
                           }

                           if (Intrinsics.b(var4, var58)) {
                              var8 = var7;
                              break;
                           }

                           var7++;
                        }

                        var var73: Int = var8;
                        var var86: Boolean;
                        if (var73.intValue() >= 0) {
                           var86 = true;
                        } else {
                           var86 = false;
                        }

                        var var59: Int = null;
                        if (var86) {
                           var59 = var73;
                        }

                        var7 = 0;
                        if (var59 != null) {
                           var7 = var59;
                        }
                     }

                     label252: {
                        var74 = var31.get(var7) as PlannerTask;
                        if (this.deletePlanModel != null) {
                           var61 = this.deletePlanModel.getCopywritingPrompt();
                           if (var61 != null) {
                              break label252;
                           }
                        }

                        var61 = "";
                     }

                     this.createPlannerNoticeDialog(var1, var74, true, var31, var7, var61);
                     return;
                  }

                  var23 = var31.iterator();

                  do {
                     if (!var23.hasNext()) {
                        var47 = null;
                        break;
                     }

                     var47 = var23.next();
                  } while (!Intrinsics.b(((PlannerTask)var47).getPlanId(), var4));

                  var var119: PlannerTask = var47 as PlannerTask;
                  var var48: java.util.Iterator = var31.iterator();
                  var7 = 0;

                  while (true) {
                     if (!var48.hasNext()) {
                        var7 = -1;
                        break;
                     }

                     if (Intrinsics.b((var48.next() as PlannerTask).getPlanId(), var4)) {
                        break;
                     }

                     var7++;
                  }

                  var7 = RangesKt.b(var7, 0);
                  var var49: TaskStatus;
                  if (var119 != null) {
                     var49 = var119.getStatus();
                  } else {
                     var49 = null;
                  }

                  if (var49 === TaskStatus.EXPIRED) {
                     var7 = 0;
                     if (var31.isEmpty() xor true) {
                        var var55: java.util.Iterator = var31.iterator();
                        var7 = 0;

                        while (true) {
                           var8 = var6;
                           if (!var55.hasNext()) {
                              break;
                           }

                           var var120: PlannerTask = var55.next() as PlannerTask;
                           var var112: Boolean;
                           if (Intrinsics.b(var120.getPlanId(), var4) && var120.getStatus() === TaskStatus.EXPIRED) {
                              var112 = true;
                           } else {
                              var112 = false;
                           }

                           if (var112) {
                              var8 = var7;
                              break;
                           }

                           var7++;
                        }

                        var var71: Int = var8;
                        var var85: Boolean;
                        if (var71.intValue() >= 0) {
                           var85 = true;
                        } else {
                           var85 = false;
                        }

                        var var56: Int = null;
                        if (var85) {
                           var56 = var71;
                        }

                        var7 = 0;
                        if (var56 != null) {
                           var7 = var56;
                        }
                     }

                     this.createPlannerNoticeDialog(var1, var31.get(var7) as PlannerTask, true, var31, var7, var5);
                  } else if (this.allBeforeElementSatisfyCondition(var31, var119, <unrepresentable>.INSTANCE)) {
                     this.createPlannerNoticeDialog(var1, var119, true, var31, var7, var5);
                  } else {
                     var var50: TaskStatus;
                     if (var119 != null) {
                        var50 = var119.getStatus();
                     } else {
                        var50 = null;
                     }

                     if (var50 === TaskStatus.NEW) {
                        var7 = 0;
                        if (var31.isEmpty() xor true) {
                           var var53: java.util.Iterator = var31.iterator();
                           var7 = 0;

                           while (true) {
                              var8 = var6;
                              if (!var53.hasNext()) {
                                 break;
                              }

                              var var69: PlannerTask = var53.next() as PlannerTask;
                              var var110: Boolean;
                              if (var69.getStatus() != TaskStatus.COMPLETED && var69.getStatus() != TaskStatus.EXPIRED && var69.getCompletedAll() != 2) {
                                 var110 = true;
                              } else {
                                 var110 = false;
                              }

                              if (var110) {
                                 var8 = var7;
                                 break;
                              }

                              var7++;
                           }

                           var var70: Int = var8;
                           var var84: Boolean;
                           if (var70.intValue() >= 0) {
                              var84 = true;
                           } else {
                              var84 = false;
                           }

                           var var54: Int = null;
                           if (var84) {
                              var54 = var70;
                           }

                           var7 = 0;
                           if (var54 != null) {
                              var7 = var54;
                           }
                        }

                        this.createPlannerNoticeDialog(var1, var31.get(var7) as PlannerTask, true, var31, var7, var5);
                     } else {
                        var7 = 0;
                        if (var31.isEmpty() xor true) {
                           var var67: java.util.Iterator = var31.iterator();
                           var7 = 0;

                           while (true) {
                              var8 = var6;
                              if (!var67.hasNext()) {
                                 break;
                              }

                              var var51: PlannerTask = var67.next() as PlannerTask;
                              var var108: Boolean;
                              if (var51.getStatus() != TaskStatus.COMPLETED && var51.getCompletedAll() != 2) {
                                 var108 = true;
                              } else {
                                 var108 = false;
                              }

                              if (var108) {
                                 var8 = var7;
                                 break;
                              }

                              var7++;
                           }

                           var var68: Int = var8;
                           var var83: Boolean;
                           if (var68.intValue() >= 0) {
                              var83 = true;
                           } else {
                              var83 = false;
                           }

                           var var52: Int = null;
                           if (var83) {
                              var52 = var68;
                           }

                           var7 = 0;
                           if (var52 != null) {
                              var7 = var52;
                           }
                        }

                        this.createPlannerNoticeDialog(var1, var31.get(var7) as PlannerTask, false, var31, var7, var5);
                     }
                  }
                  break;
               case 4:
                  var7 = 0;
                  if (var31.isEmpty() xor true) {
                     var var45: java.util.Iterator = var31.iterator();
                     var7 = 0;

                     while (true) {
                        var8 = var6;
                        if (!var45.hasNext()) {
                           break;
                        }

                        var var65: PlannerTask = var45.next() as PlannerTask;
                        var var106: Boolean;
                        if (var65.getStatus() != TaskStatus.COMPLETED && var65.getStatus() != TaskStatus.EXPIRED && var65.getCompletedAll() != 2) {
                           var106 = true;
                        } else {
                           var106 = false;
                        }

                        if (var106) {
                           var8 = var7;
                           break;
                        }

                        var7++;
                     }

                     var var66: Int = var8;
                     var var82: Boolean;
                     if (var66.intValue() >= 0) {
                        var82 = true;
                     } else {
                        var82 = false;
                     }

                     var var46: Int = null;
                     if (var82) {
                        var46 = var66;
                     }

                     var7 = 0;
                     if (var46 != null) {
                        var7 = var46;
                     }
                  }

                  this.createPlannerNoticeDialog(var1, var31.get(var7) as PlannerTask, true, var31, var7, var5);
                  break;
               case 5:
               case 6:
                  var7 = 0;
                  if (var31.isEmpty() xor true) {
                     var var42: java.util.Iterator = var31.iterator();
                     var7 = 0;

                     while (true) {
                        var8 = var6;
                        if (!var42.hasNext()) {
                           break;
                        }

                        if (Intrinsics.b((var42.next() as PlannerTask).getPlanId(), var4)) {
                           var8 = var7;
                           break;
                        }

                        var7++;
                     }

                     var var43: Int = var8;
                     var var81: Boolean;
                     if (var43.intValue() >= 0) {
                        var81 = true;
                     } else {
                        var81 = false;
                     }

                     if (!var81) {
                        var43 = null;
                     }

                     var7 = 0;
                     if (var43 != null) {
                        var7 = var43;
                     }
                  }

                  var23 = var31.iterator();

                  do {
                     var44 = var28;
                     if (!var23.hasNext()) {
                        break;
                     }

                     var44 = var23.next();
                  } while (!Intrinsics.b(((PlannerTask)var44).getPlanId(), var4));

                  this.createPlannerNoticeDialog(var1, var44 as PlannerTask, true, var31, var7, var5);
                  break;
               default:
                  var32.invoke();
            }
         } else {
            var var40: TPSKV = TPSKV.INSTANCE;
            TpskvSpExtKt.setCurrentRecommendMode(TPSKV.INSTANCE, 0);
            var40.setIsPlannerUser(false);
            var32.invoke();
         }
      } else {
         this.checkNeedResetTime(var1);
         var32.invoke();
         if (var1 === OperationSource.DISCORD_TASK_COMPLETED) {
            UIExtsKt.toast$default(this.activity, ResourceUtils.getString(string.error_data), 0, 2, null);
         }
      }
   }

   private fun createPlannerNoticeDialog(
      operationSource: OperationSource,
      task: PlannerTask?,
      needShowNextModuleInfo: Boolean,
      plannerData: List<PlannerTask>,
      position: Int,
      newcopywritingPrompt: String
   ) {
      var var10: DialogTag = new DialogTag(DiaLogType.GHS_TASK);
      if (AppUtils.getSystemTime() - this.lastPlannerDismissTime < 6000L) {
         DialogManger.INSTANCE.notifySkip(var10);
      } else if (AppManagerKt.getDeviceType() != PadType.QCH && AppManagerKt.getDeviceType() != PadType.P80) {
         var var9: PlannerListTaskDialog = this.plannerTaskDialog;
         if (this.plannerTaskDialog == null) {
            var var19: PlannerListTaskDialog;
            if (this.activity == null) {
               var19 = null;
            } else {
               var9 = new PlannerListTaskDialog(this.activity, new Function1<java.lang.String, Unit>(this.activity) {
                  final AppCompatActivity $it;

                  {
                     super(1);
                     this.$it = var1;
                  }

                  public final void invoke(@NotNull java.lang.String var1) {
                     Intrinsics.g(var1, "planId");
                     var var2: ViewModelUtil = ViewModelUtil.INSTANCE;
                     var var3: ViewModel = new ViewModelProvider(this.$it).get(HomeViewModel.class);
                     Intrinsics.f(var3, "ViewModelProvider(owner)[T::class.java]");
                     (var3 as HomeViewModel).updatePlanReadStatus(var1);
                  }
               }, new Function3<java.lang.String, Integer, Integer, Unit>(this) {
                  final PlanHandlerImpl this$0;

                  {
                     super(3);
                     this.this$0 = var1;
                  }

                  public final void invoke(@NotNull java.lang.String var1, int var2, int var3) {
                     Intrinsics.g(var1, "planId");
                     PlanHandlerImpl.access$userSelectPlannerTask(this.this$0, var1, var2, var3, "");
                  }
               });
               var9.setTopViewContent(var2);
               if (var1 === OperationSource.DISCORD_TASK_COMPLETED || var1 === OperationSource.ORDER_TASK_COMPLETED || var3) {
                  var9.setPromptContent(var3, var6, var1);
               }

               if (var1 === OperationSource.PUSH_TASK && var3) {
                  var var7: Boolean;
                  if (var6 != null && var6.length() != 0) {
                     var7 = false;
                  } else {
                     var7 = true;
                  }

                  if (!var7) {
                     var9.setPromptContent(true, var6, var1);
                  }
               }

               var9.setTaskData(var4, new Function4<java.lang.String, Integer, Integer, java.lang.String, Unit>(this) {
                  final PlanHandlerImpl this$0;

                  {
                     super(4);
                     this.this$0 = var1;
                  }

                  public final void invoke(@NotNull java.lang.String var1, int var2, int var3, @Nullable java.lang.String var4) {
                     Intrinsics.g(var1, "planId");
                     PlanHandlerImpl.access$userSelectPlannerTask(this.this$0, var1, var2, var3, var4);
                  }
               }, var5);
               var9.setDismissClick(new Function0<Unit>(this, var10) {
                  final DialogTag $ghsDialogTag;
                  final PlanHandlerImpl this$0;

                  {
                     super(0);
                     this.this$0 = var1;
                     this.$ghsDialogTag = var2;
                  }

                  public final void invoke() {
                     PlanHandlerImpl.access$setLastPlannerDismissTime$p(this.this$0, AppUtils.getSystemTime());
                     PlanHandlerImpl.access$setMPlannerDialogShowing$p(this.this$0, false);
                     DialogManger.INSTANCE.notifyDismiss(this.$ghsDialogTag);
                  }
               });
               var19 = var9;
            }

            this.plannerTaskDialog = var19;
         } else if (this.plannerTaskDialog != null) {
            this.plannerTaskDialog.setTopViewContent(var2);
            if (var1 === OperationSource.DISCORD_TASK_COMPLETED || var1 === OperationSource.ORDER_TASK_COMPLETED || var3) {
               var9.setPromptContent(var3, var6, var1);
            }

            if (var1 === OperationSource.PUSH_TASK && var3) {
               var var25: Boolean;
               if (var6 != null && var6.length() != 0) {
                  var25 = false;
               } else {
                  var25 = true;
               }

               if (!var25) {
                  var9.setPromptContent(true, var6, var1);
               }
            }

            var9.setTaskData(var4, new Function4<java.lang.String, Integer, Integer, java.lang.String, Unit>(this) {
               final PlanHandlerImpl this$0;

               {
                  super(4);
                  this.this$0 = var1;
               }

               public final void invoke(@NotNull java.lang.String var1, int var2, int var3, @Nullable java.lang.String var4) {
                  Intrinsics.g(var1, "planId");
                  PlanHandlerImpl.access$userSelectPlannerTask(this.this$0, var1, var2, var3, var4);
               }
            }, var5);
         }

         var var10000: Exception;
         label156: {
            try {
               var20 = this.activity;
            } catch (Exception var16) {
               var10000 = var16;
               break label156;
            }

            var24 = false;
            label102:
            if (var20 != null) {
               var24 = false;

               try {
                  if (var20.isFinishing()) {
                     break label102;
                  }
               } catch (Exception var15) {
                  var10000 = var15;
                  break label156;
               }

               var24 = true;
            }

            label95:
            if (var24) {
               label90: {
                  try {
                     var21 = new DialogTag(DiaLogType.HOME_WORK);
                     if (var1 === OperationSource.FIRST_LOGIN) {
                        DialogManger.INSTANCE.disable(var21);
                        break label90;
                     }
                  } catch (Exception var13) {
                     var10000 = var13;
                     break label95;
                  }

                  try {
                     DialogManger.INSTANCE.enable(var21);
                  } catch (Exception var12) {
                     var10000 = var12;
                     break label95;
                  }
               }

               try {
                  var10.setShowAction(new Function0<Unit>(this) {
                     final PlanHandlerImpl this$0;

                     {
                        super(0);
                        this.this$0 = var1;
                     }

                     public final void invoke() {
                        var var3: AppCompatActivity = PlanHandlerImpl.access$getActivity$p(this.this$0);
                        var var1: Boolean = false;
                        if (var3 != null) {
                           var1 = false;
                           if (!var3.isFinishing()) {
                              var1 = true;
                           }
                        }

                        if (var1) {
                           PlanHandlerImpl.access$setMPlannerDialogShowing$p(this.this$0, true);
                           PlanHandlerImpl.access$setDeletePlanModel$p(this.this$0, null);
                           PlanHandlerImpl.access$setNewPlanModel$p(this.this$0, null);
                           PlanHandlerImpl.access$setCompletePlanModel$p(this.this$0, null);
                           PlanHandlerImpl.access$setCompeltePlanId$p(this.this$0, null);
                           var var4: PlannerListTaskDialog = PlanHandlerImpl.access$getPlannerTaskDialog$p(this.this$0);
                           if (var4 != null) {
                              var4.show();
                           }
                        }
                     }
                  });
                  DialogManger.INSTANCE.showDialog(var10);
                  return;
               } catch (Exception var11) {
                  var10000 = var11;
               }
            } else {
               try {
                  DialogManger.INSTANCE.notifySkip(var10);
                  return;
               } catch (Exception var14) {
                  var10000 = var14;
               }
            }
         }

         DialogManger.INSTANCE.notifySkip(var10);
         var var23: EnCrashUtils = EnCrashUtils.a;
         var var22: StringBuilder = new StringBuilder();
         var22.append("规划师弹窗异常");
         var22.append(var10000.getMessage());
         var23.c("UNK003", var22.toString(), new AppPlannerTaskCrash());
      } else {
         if (var1 === OperationSource.FIRST_LOGIN) {
            DialogManger.INSTANCE.notifySkip(var10);
         }
      }
   }

   private fun customCheckPlannerTask(operationSource: OperationSource, planId: String, copywritingPrompt: String) {
      if (InternationalConfig.getStatus("planner")) {
         if (this.activity != null) {
            var var4: ViewModelUtil = ViewModelUtil.INSTANCE;
            var var7: ViewModel = new ViewModelProvider(this.activity).get(HomeViewModel.class);
            Intrinsics.f(var7, "ViewModelProvider(owner)[T::class.java]");
            (var7 as HomeViewModel)
               .getStudentPlanDetail(
                  new Function2<java.util.List<? extends PlannerTaskModel>, java.lang.Boolean, Unit>(var1, this, var2, var3) {
                     final java.lang.String $copywritingPrompt;
                     final OperationSource $operationSource;
                     final java.lang.String $planId;
                     final PlanHandlerImpl this$0;

                     {
                        super(2);
                        this.$operationSource = var1;
                        this.this$0 = var2;
                        this.$planId = var3;
                        this.$copywritingPrompt = var4;
                     }

                     public final void invoke(@Nullable java.util.List<PlannerTaskModel> var1, boolean var2) {
                        var var6: Boolean = true;
                        var var3: Int = 0;
                        if (this.$operationSource === OperationSource.TASK_ALL_COMPLETED) {
                           if (var1 == null) {
                              var3 = 0;
                           } else {
                              var var23: java.lang.String = this.$planId;
                              var var17: java.util.Iterator = var1.iterator();
                              var3 = 0;

                              while (true) {
                                 if (!var17.hasNext()) {
                                    var3 = -1;
                                    break;
                                 }

                                 if (Intrinsics.b((var17.next() as PlannerTaskModel).getEffectiveId(), var23)) {
                                    break;
                                 }

                                 var3++;
                              }

                              var3 = RangesKt.b(var3, 0);
                           }

                           var var19: java.lang.Boolean;
                           if (var1 == null) {
                              var19 = null;
                           } else {
                              var var5: Boolean;
                              if (var1 is java.util.Collection && var1.isEmpty()) {
                                 var5 = true;
                              } else {
                                 var var18: java.util.Iterator = var1.iterator();

                                 while (true) {
                                    var5 = var6;
                                    if (!var18.hasNext()) {
                                       break;
                                    }

                                    var var4: Boolean;
                                    label170: {
                                       var var24: PlannerTaskModel = var18.next() as PlannerTaskModel;
                                       var var9: Int = var24.getCompletedAll();
                                       if (var9 == null || var9 != 1) {
                                          var var25: Int = var24.getCompletedAll();
                                          if (var25 == null || var25 != 2) {
                                             var4 = false;
                                             break label170;
                                          }
                                       }

                                       var4 = true;
                                    }

                                    if (!var4) {
                                       var5 = false;
                                       break;
                                    }
                                 }
                              }

                              var19 = var5;
                           }

                           PlanHandlerImpl.access$showFinishAllPlannerDialog(
                              this.this$0,
                              var19,
                              var3,
                              new Function0<Unit>(this.this$0, var1, var2, var19, this.$operationSource, this.$planId, var3) {
                                 final java.lang.Boolean $completed;
                                 final int $current;
                                 final boolean $isSuccess;
                                 final OperationSource $operationSource;
                                 final java.lang.String $planId;
                                 final java.util.List<PlannerTaskModel> $taskModel;
                                 final PlanHandlerImpl this$0;

                                 {
                                    super(0);
                                    this.this$0 = var1;
                                    this.$taskModel = var2;
                                    this.$isSuccess = var3;
                                    this.$completed = var4;
                                    this.$operationSource = var5;
                                    this.$planId = var6;
                                    this.$current = var7;
                                 }

                                 public final void invoke() {
                                    if (PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0) != null) {
                                       var var2: Boolean;
                                       var var5: java.util.List;
                                       var var6: OperationSource;
                                       var var7: PlanHandlerImpl;
                                       var var10: java.lang.String;
                                       label61: {
                                          var7 = this.this$0;
                                          var6 = OperationSource.PUSH_TASK;
                                          var5 = this.$taskModel;
                                          var2 = this.$isSuccess;
                                          var var3: PlannerTaskModel = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                                          if (var3 != null) {
                                             var10 = var3.getEffectiveId();
                                             if (var10 != null) {
                                                break label61;
                                             }
                                          }

                                          var10 = "";
                                       }

                                       var var16: java.lang.String;
                                       label56: {
                                          var var4: PlannerTaskModel = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                                          if (var4 != null) {
                                             var16 = var4.getCopywritingPrompt();
                                             if (var16 != null) {
                                                break label56;
                                             }
                                          }

                                          var16 = "";
                                       }

                                       PlanHandlerImpl.access$convertTaskData(var7, var6, var5, var2, var10, var16);
                                    } else {
                                       var var1: Int;
                                       if (this.$taskModel != null) {
                                          var1 = this.$taskModel.size();
                                       } else {
                                          var1 = 0;
                                       }

                                       if (var1 > 1 && Intrinsics.b(this.$completed, java.lang.Boolean.FALSE)) {
                                          PlanHandlerImpl.access$setMPlannerDialogShowing$p(this.this$0, false);
                                          if (PlanHandlerImpl.access$getNewPlanModel$p(this.this$0) != null) {
                                             var var9: Boolean;
                                             var var13: java.lang.String;
                                             var var17: OperationSource;
                                             var var18: PlanHandlerImpl;
                                             var var19: java.util.List;
                                             var var20: java.lang.String;
                                             label45: {
                                                var18 = this.this$0;
                                                var17 = this.$operationSource;
                                                var19 = this.$taskModel;
                                                var9 = this.$isSuccess;
                                                var20 = this.$planId;
                                                var var12: PlannerTaskModel = PlanHandlerImpl.access$getNewPlanModel$p(this.this$0);
                                                if (var12 != null) {
                                                   var13 = var12.getCopywritingPrompt();
                                                   if (var13 != null) {
                                                      break label45;
                                                   }
                                                }

                                                var13 = "";
                                             }

                                             PlanHandlerImpl.access$convertTaskData(var18, var17, var19, var9, var20, var13);
                                          } else {
                                             var var15: java.lang.String;
                                             label40: {
                                                var1 = this.$current;
                                                var var14: AppCompatActivity = PlanHandlerImpl.access$getActivity$p(this.this$0);
                                                if (var14 != null) {
                                                   var15 = var14.getString(string.planner_finish_part_task, new Object[]{java.lang.String.valueOf(var1 + 1)});
                                                   if (var15 != null) {
                                                      break label40;
                                                   }
                                                }

                                                var15 = "";
                                             }

                                             PlanHandlerImpl.access$convertTaskData(
                                                this.this$0, this.$operationSource, this.$taskModel, this.$isSuccess, this.$planId, var15
                                             );
                                          }
                                       } else {
                                          this.this$0.gotoPlannerRecommendHome();
                                       }
                                    }
                                 }
                              }
                           );
                        } else if (this.$operationSource === OperationSource.ORDER_TASK_COMPLETED) {
                           if (PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0) != null) {
                              var var10: PlanHandlerImpl;
                              var var35: OperationSource;
                              label90: {
                                 var10 = this.this$0;
                                 var35 = OperationSource.PUSH_TASK;
                                 var var13: PlannerTaskModel = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                                 if (var13 != null) {
                                    var var27: java.lang.String = var13.getEffectiveId();
                                    var14 = var27;
                                    if (var27 != null) {
                                       break label90;
                                    }
                                 }

                                 var14 = "";
                              }

                              var var11: PlannerTaskModel = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                              var var28: java.lang.String = "";
                              if (var11 != null) {
                                 var28 = var11.getCopywritingPrompt();
                                 if (var28 == null) {
                                    var28 = "";
                                 }
                              }

                              PlanHandlerImpl.access$customCheckPlannerTask(var10, var35, var14, var28);
                           } else {
                              if (var1 != null) {
                                 var3 = var1.size();
                              }

                              if (var3 > 1) {
                                 PlanHandlerImpl.access$convertTaskData(this.this$0, this.$operationSource, var1, var2, this.$planId, this.$copywritingPrompt);
                              } else {
                                 PlanHandlerImpl.access$convertTaskData(this.this$0, this.$operationSource, var1, var2, this.$planId, this.$copywritingPrompt);
                                 this.this$0.gotoPlannerRecommendHome();
                              }
                           }
                        } else if (this.$operationSource === OperationSource.DISCORD_TASK_COMPLETED) {
                           if (PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0) != null) {
                              var var30: java.lang.String;
                              var var39: PlanHandlerImpl;
                              var var42: OperationSource;
                              label96: {
                                 var39 = this.this$0;
                                 var42 = OperationSource.PUSH_TASK;
                                 var var29: PlannerTaskModel = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                                 if (var29 != null) {
                                    var30 = var29.getEffectiveId();
                                    if (var30 != null) {
                                       break label96;
                                    }
                                 }

                                 var30 = "";
                              }

                              var var12: PlannerTaskModel = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                              var var36: java.lang.String = "";
                              if (var12 != null) {
                                 var36 = var12.getCopywritingPrompt();
                                 if (var36 == null) {
                                    var36 = "";
                                 }
                              }

                              PlanHandlerImpl.access$convertTaskData(var39, var42, var1, var2, var30, var36);
                           } else {
                              PlanHandlerImpl.access$convertTaskData(this.this$0, this.$operationSource, var1, var2, this.$planId, this.$copywritingPrompt);
                           }
                        } else if (PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0) != null) {
                           var var32: java.lang.String;
                           var var40: OperationSource;
                           var var43: PlanHandlerImpl;
                           label102: {
                              var43 = this.this$0;
                              var40 = OperationSource.PUSH_TASK;
                              var var31: PlannerTaskModel = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                              if (var31 != null) {
                                 var32 = var31.getEffectiveId();
                                 if (var32 != null) {
                                    break label102;
                                 }
                              }

                              var32 = "";
                           }

                           var var45: PlannerTaskModel = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                           var var37: java.lang.String = "";
                           if (var45 != null) {
                              var37 = var45.getCopywritingPrompt();
                              if (var37 == null) {
                                 var37 = "";
                              }
                           }

                           PlanHandlerImpl.access$convertTaskData(var43, var40, var1, var2, var32, var37);
                        } else {
                           var var22: java.lang.String;
                           var var38: OperationSource;
                           var var41: PlanHandlerImpl;
                           var var44: java.lang.String;
                           label107: {
                              var41 = this.this$0;
                              var38 = this.$operationSource;
                              var44 = this.$planId;
                              var var21: PlannerTaskModel = PlanHandlerImpl.access$getNewPlanModel$p(this.this$0);
                              if (var21 != null) {
                                 var var33: java.lang.String = var21.getCopywritingPrompt();
                                 var22 = var33;
                                 if (var33 != null) {
                                    break label107;
                                 }
                              }

                              var22 = this.$copywritingPrompt;
                           }

                           PlanHandlerImpl.access$convertTaskData(var41, var38, var1, var2, var44, var22);
                        }
                     }
                  }
               );
         }
      } else {
         DialogManger.INSTANCE.notifySkip(new DialogTag(DiaLogType.GHS_TASK));
      }
   }

   private fun imTellFinishOneOrderlyTask(recommendMode: Int, finishAllModel: Int?, planId: String) {
      if (TpskvSpExtKt.homeIsInRecommend() && InternationalConfig.getStatus("planner")) {
         if (var2 == null || var2 != 0) {
            var var10: java.lang.String = "";
            if (this.completePlanModel != null) {
               var10 = this.completePlanModel.getCopywritingPrompt();
               if (var10 == null) {
                  var10 = "";
               }
            }

            this.customCheckPlannerTask(OperationSource.TASK_ALL_COMPLETED, var3, var10);
         } else if (var1 == 1) {
            if (this.activity != null) {
               this.activity.sendBroadcast(new Intent("planner_action_finish_orderly_task"));
            }

            var var8: java.lang.String = "";
            if (this.completePlanModel != null) {
               var8 = this.completePlanModel.getCopywritingPrompt();
               if (var8 == null) {
                  var8 = "";
               }
            }

            this.customCheckPlannerTask(OperationSource.ORDER_TASK_COMPLETED, var3, var8);
         } else {
            var var9: java.lang.String = "";
            if (this.completePlanModel != null) {
               var9 = this.completePlanModel.getCopywritingPrompt();
               if (var9 == null) {
                  var9 = "";
               }
            }

            this.customCheckPlannerTask(OperationSource.DISCORD_TASK_COMPLETED, var3, var9);
         }
      }
   }

   private fun latestPlannerTaskPush(plannerTaskModel: PlannerTaskModel?) {
      if (InternationalConfig.getStatus("planner") && var1 != null) {
         var var5: OperationSource = OperationSource.PUSH_TASK;
         var var4: java.lang.String = var1.getEffectiveId();
         var var2: java.lang.String = var4;
         if (var4 == null) {
            var2 = "";
         }

         var var6: java.lang.String = var1.getCopywritingPrompt();
         if (var6 == null) {
            var6 = "";
         }

         this.customCheckPlannerTask(var5, var2, var6);
      }
   }

   private fun scheduleMidnightTask(context: Context) {
      var var7: Calendar = Calendar.getInstance();
      var var6: Calendar = Calendar.getInstance();
      var6.set(11, 0);
      var6.set(12, 0);
      var6.set(13, 0);
      var6.set(14, 0);
      var6.add(5, 1);
      var var8: WorkRequest = (new Builder(PlanHandlerImpl.MidnightTaskWorker.class, 1L, TimeUnit.DAYS)
            .g(var6.getTimeInMillis() - var7.getTimeInMillis(), TimeUnit.MILLISECONDS) as Builder)
         .b();
      Intrinsics.f(var8, "PeriodicWorkRequestBuild…NDS)\n            .build()");
      WorkManager.d(var1).c("MidnightTask", ExistingPeriodicWorkPolicy.REPLACE, var8 as PeriodicWorkRequest);
   }

   private fun showFinishAllPlannerDialog(completed: Boolean?, current: Int, callback: () -> Unit) {
      var var6: DialogTag = new DialogTag(DiaLogType.GHS_TASK);
      if (AppUtils.getSystemTime() - this.lastPlannerDismissTime < 6000L) {
         DialogManger.INSTANCE.notifySkip(var6);
      } else {
         if (InternationalConfig.getStatus("planner") && AppManagerKt.getDeviceType() != PadType.QCH && AppManagerKt.getDeviceType() != PadType.P80) {
            var var5: PlannerCompleteTaskDialog = this.plannerFinishAllTaskDialog;
            if (this.plannerFinishAllTaskDialog == null) {
               var var8: AppCompatActivity = this.activity;
               var var13: PlannerCompleteTaskDialog;
               if (this.activity != null) {
                  var5 = new PlannerCompleteTaskDialog(this.activity);
                  var8.getLifecycle().addObserver(new DialogLifecycleObserver(new Function0<Unit>(var5) {
                     final Dialog $this_lifecycleOwner;

                     {
                        super(0);
                        this.$this_lifecycleOwner = var1;
                     }

                     public final void invoke() {
                        if (this.$this_lifecycleOwner.isShowing()) {
                           this.$this_lifecycleOwner.dismiss();
                        }
                     }
                  }));
                  var5.setTopViewContent(var1, var2);
                  var5.setAcceptContent(new Function0<Unit>(var3) {
                     final Function0<Unit> $callback;

                     {
                        super(0);
                        this.$callback = var1;
                     }

                     public final void invoke() {
                        this.$callback.invoke();
                     }
                  });
                  var5.setDismissClick(new Function0<Unit>(this) {
                     final PlanHandlerImpl this$0;

                     {
                        super(0);
                        this.this$0 = var1;
                     }

                     public final void invoke() {
                        PlanHandlerImpl.access$setCompeltePlanId$p(this.this$0, null);
                        PlanHandlerImpl.access$setMPlannerDialogShowing$p(this.this$0, false);
                     }
                  });
                  var13 = var5;
               } else {
                  var13 = null;
               }

               this.plannerFinishAllTaskDialog = var13;
            } else if (this.plannerFinishAllTaskDialog != null) {
               this.plannerFinishAllTaskDialog.setTopViewContent(var1, var2);
               var5.setAcceptContent(new Function0<Unit>(var3) {
                  final Function0<Unit> $callback;

                  {
                     super(0);
                     this.$callback = var1;
                  }

                  public final void invoke() {
                     this.$callback.invoke();
                  }
               });
               var5.setDismissClick(new Function0<Unit>(this) {
                  final PlanHandlerImpl this$0;

                  {
                     super(0);
                     this.this$0 = var1;
                  }

                  public final void invoke() {
                     PlanHandlerImpl.access$setCompeltePlanId$p(this.this$0, null);
                     PlanHandlerImpl.access$setMPlannerDialogShowing$p(this.this$0, false);
                  }
               });
            }

            var var10000: Exception;
            label69: {
               try {
                  var14 = this.activity;
               } catch (Exception var12) {
                  var10000 = var12;
                  break label69;
               }

               var17 = false;
               label55:
               if (var14 != null) {
                  var17 = false;

                  try {
                     if (var14.isFinishing()) {
                        break label55;
                     }
                  } catch (Exception var11) {
                     var10000 = var11;
                     break label69;
                  }

                  var17 = true;
               }

               if (var17) {
                  try {
                     var6.setShowAction(new Function0<Unit>(this) {
                        final PlanHandlerImpl this$0;

                        {
                           super(0);
                           this.this$0 = var1;
                        }

                        public final void invoke() {
                           var var3: AppCompatActivity = PlanHandlerImpl.access$getActivity$p(this.this$0);
                           var var1: Boolean = false;
                           if (var3 != null) {
                              var1 = false;
                              if (!var3.isFinishing()) {
                                 var1 = true;
                              }
                           }

                           if (var1) {
                              PlanHandlerImpl.access$setMPlannerDialogShowing$p(this.this$0, true);
                              var var4: PlannerCompleteTaskDialog = PlanHandlerImpl.access$getPlannerFinishAllTaskDialog$p(this.this$0);
                              if (var4 != null) {
                                 var4.show();
                              }
                           }
                        }
                     });
                     DialogManger.INSTANCE.showDialog(var6);
                     return;
                  } catch (Exception var9) {
                     var10000 = var9;
                  }
               } else {
                  try {
                     DialogManger.INSTANCE.notifySkip(var6);
                     return;
                  } catch (Exception var10) {
                     var10000 = var10;
                  }
               }
            }

            var var18: EnCrashUtils = EnCrashUtils.a;
            var var16: StringBuilder = new StringBuilder();
            var16.append("规划师完成所有任务弹窗异常");
            var16.append(var10000.getMessage());
            var18.c("UNK003", var16.toString(), new AppPlannerTaskCrash());
         }
      }
   }

   private fun userSelectPlannerTask(planId: String, completedAll: Int, moduleType: Int, title: String?) {
      if (NetworkUtilsKt.isNetConnected()) {
         if (var2 == 2) {
            label53: {
               var var10000: Exception;
               label58: {
                  try {
                     var13 = this.activity;
                  } catch (Exception var12) {
                     var10000 = var12;
                     break label58;
                  }

                  var16 = false;
                  label48:
                  if (var13 != null) {
                     var16 = false;

                     try {
                        if (var13.isFinishing()) {
                           break label48;
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        break label58;
                     }

                     var16 = true;
                  }

                  if (!var16) {
                     break label53;
                  }

                  try {
                     var14 = this.plannerTaskDialog;
                  } catch (Exception var10) {
                     var10000 = var10;
                     break label58;
                  }

                  if (var14 == null) {
                     break label53;
                  }

                  try {
                     var14.dismiss();
                     break label53;
                  } catch (Exception var9) {
                     var10000 = var9;
                  }
               }

               var var17: EnCrashUtils = EnCrashUtils.a;
               var var7: StringBuilder = new StringBuilder();
               var7.append("规划师弹窗异常");
               var7.append(var10000.getMessage());
               var17.c("UNK003", var7.toString(), new AppPlannerTaskCrash());
            }

            this.gotoPlannerRecommendHome();
         } else if (this.activity != null) {
            var var18: ViewModelUtil = ViewModelUtil.INSTANCE;
            var var19: ViewModel = new ViewModelProvider(this.activity).get(HomeViewModel.class);
            Intrinsics.f(var19, "ViewModelProvider(owner)[T::class.java]");
            (var19 as HomeViewModel).updateStudentPlaning(var1, var3, var4, new Function2<java.lang.String, java.lang.Boolean, Unit>(this) {
               final PlanHandlerImpl this$0;

               {
                  super(2);
                  this.this$0 = var1;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               public final void invoke(@Nullable java.lang.String var1, boolean var2) {
                  var var5: AppCompatActivity = PlanHandlerImpl.access$getActivity$p(this.this$0);
                  var var3: Boolean;
                  if (var5 != null && ActivityExtKt.activityIsMain(var5)) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (var3) {
                     if (var2) {
                        label57: {
                           var var10000: Exception;
                           label68: {
                              try {
                                 var11 = PlanHandlerImpl.access$getActivity$p(this.this$0);
                              } catch (Exception var10) {
                                 var10000 = var10;
                                 break label68;
                              }

                              label52: {
                                 label51: {
                                    if (var11 != null) {
                                       try {
                                          if (!var11.isFinishing()) {
                                             break label51;
                                          }
                                       } catch (Exception var9) {
                                          var10000 = var9;
                                          break label68;
                                       }
                                    }

                                    var3 = false;
                                    break label52;
                                 }

                                 var3 = true;
                              }

                              if (!var3) {
                                 break label57;
                              }

                              try {
                                 var12 = PlanHandlerImpl.access$getPlannerTaskDialog$p(this.this$0);
                              } catch (Exception var8) {
                                 var10000 = var8;
                                 break label68;
                              }

                              if (var12 == null) {
                                 break label57;
                              }

                              try {
                                 var12.dismiss();
                                 break label57;
                              } catch (Exception var7) {
                                 var10000 = var7;
                              }
                           }

                           var var6: EnCrashUtils = EnCrashUtils.a;
                           var var13: StringBuilder = new StringBuilder();
                           var13.append("规划师弹窗异常");
                           var13.append(var10000.getMessage());
                           var6.c("UNK003", var13.toString(), new AppPlannerTaskCrash());
                        }

                        this.this$0.gotoPlannerRecommendHome();
                     } else if (var1 != null) {
                        UIExtsKt.toast$default(PlanHandlerImpl.access$getActivity$p(this.this$0), var1, 0, 2, null);
                     }
                  }
               }
            });
         }
      } else {
         UIExtsKt.toast$default(this.activity, ResourceUtils.getString(string.spoken_upload_error_1), 0, 2, null);
      }
   }

   public override fun gotoPlannerRecommendHome() {
      L.dl("PlanHandlerImpl", "gotoPlannerRecommendHome执行");
      this.gotoCallback.invoke();
      var var1: Intent = new Intent();
      var1.setAction("ld_bus_key_to_change_home_fragment");
      var1.putExtra("toHome", HomeFunType.RECOMMEND);
      var1.putExtra("forceRefreshRecommend", true);
      if (this.activity != null) {
         this.activity.sendBroadcast(var1);
      }
   }

   public override fun initPlannerFirst() {
      if (InternationalConfig.getStatus("planner")) {
         if (new File(Environment.getExternalStorageDirectory().getAbsolutePath(), "ghs").exists()) {
            var var1: TPSKV = TPSKV.INSTANCE;
            var var2: StringBuilder = new StringBuilder();
            var2.append("switch_tab_get_planner_task");
            var2.append(var1.getStudentId());
            var1.setLastDayTime(var2.toString(), "");
         }

         var var5: DateUtil = DateUtil.INSTANCE;
         var var3: StringBuilder = new StringBuilder();
         var3.append("switch_tab_get_planner_task");
         var3.append(TPSKV.INSTANCE.getStudentId());
         if (!var5.isSameDay(var3.toString())) {
            customCheckPlannerTask$default(this, OperationSource.FIRST_LOGIN, null, null, 6, null);
         } else {
            customCheckPlannerTask$default(this, OperationSource.ONLY_TASK_INFO, null, null, 6, null);
         }
      } else {
         DialogManger.INSTANCE.notifySkip(new DialogTag(DiaLogType.GHS_TASK));
      }
   }

   public override fun initPlannerListener(target: AppCompatActivity?, callback: () -> Unit) {
      Intrinsics.g(var2, "callback");
      this.activity = var1;
      this.gotoCallback = var2;
      var var4: LDBus = LDBus.INSTANCE;
      LDBus.INSTANCE.multiObservers(var1, "switch_tab_get_planner_task_msg", new Function1<Object, Unit>(this) {
         final PlanHandlerImpl this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull Object var1) {
            Intrinsics.g(var1, "it");
            if (InternationalConfig.getStatus("planner") && NetworkUtilsKt.isNetConnected()) {
               var1 = DateUtil.INSTANCE;
               var var2: StringBuilder = new StringBuilder();
               var2.append("switch_tab_get_planner_task");
               var2.append(TPSKV.INSTANCE.getStudentId());
               if (!var1.isSameDay(var2.toString())) {
                  PlanHandlerImpl.customCheckPlannerTask$default(this.this$0, OperationSource.CHANGE_TAB_OR_TURN, null, null, 6, null);
               }
            }
         }
      });
      var4.multiObservers(
         var1,
         "LD_BUS_NETTY_MSG_PLANNER_NEW_TASK",
         new Function1<Object, Unit>(this, var1) {
            final AppCompatActivity $target;
            final PlanHandlerImpl this$0;

            {
               super(1);
               this.this$0 = var1;
               this.$target = var2;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               if (var1 is java.lang.String) {
                  PlanHandlerImpl.access$setNewPlanModel$p(
                     this.this$0, JsonUtil.INSTANCE.fromJson(var1 as java.lang.String, PlannerTaskModel.class) as PlannerTaskModel
                  );
                  L.el("NEW_TASK", java.lang.String.valueOf(var1));
                  if (this.$target != null) {
                     var1 = LifecycleOwnerKt.getLifecycleScope(this.$target);
                     if (var1 != null) {
                        var1.launchWhenResumed(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                           int label;
                           final PlanHandlerImpl this$0;

                           {
                              super(2, var2);
                              this.this$0 = var1;
                           }

                           @NotNull
                           public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                              return new <anonymous constructor>(this.this$0, var2);
                           }

                           @Nullable
                           public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                              return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                           }

                           @Nullable
                           public final Object invokeSuspend(@NotNull Object var1) {
                              IntrinsicsKt.d();
                              if (this.label != 0) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              } else {
                                 ResultKt.b(var1);
                                 if (PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0) == null) {
                                    var1 = PlanHandlerImpl.access$getCompeltePlanId$p(this.this$0);
                                    var var2: Boolean;
                                    if (var1 != null && var1.length() != 0) {
                                       var2 = false;
                                    } else {
                                       var2 = true;
                                    }

                                    if (var2) {
                                       PlanHandlerImpl.access$latestPlannerTaskPush(this.this$0, PlanHandlerImpl.access$getNewPlanModel$p(this.this$0));
                                       return Unit.a;
                                    }
                                 }

                                 return Unit.a;
                              }
                           }
                        });
                     }
                  }
               }
            }
         }
      );
      var4.multiObservers(
         var1,
         "LD_BUS_NETTY_MSG_PLANNER_DELETE_TASK",
         new Function1<Object, Unit>(this, var1) {
            final AppCompatActivity $target;
            final PlanHandlerImpl this$0;

            {
               super(1);
               this.this$0 = var1;
               this.$target = var2;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               if (var1 is java.lang.String) {
                  PlanHandlerImpl.access$setDeletePlanModel$p(
                     this.this$0, JsonUtil.INSTANCE.fromJson(var1 as java.lang.String, PlannerTaskModel.class) as PlannerTaskModel
                  );
                  L.el("DELETE_TASK", java.lang.String.valueOf(var1));
                  if (this.$target != null) {
                     var1 = LifecycleOwnerKt.getLifecycleScope(this.$target);
                     if (var1 != null) {
                        var1.launchWhenResumed(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null) {
                           int label;
                           final PlanHandlerImpl this$0;

                           {
                              super(2, var2);
                              this.this$0 = var1;
                           }

                           @NotNull
                           public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                              return new <anonymous constructor>(this.this$0, var2);
                           }

                           @Nullable
                           public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                              return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                           }

                           @Nullable
                           public final Object invokeSuspend(@NotNull Object var1) {
                              IntrinsicsKt.d();
                              if (this.label != 0) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              } else {
                                 ResultKt.b(var1);
                                 var1 = PlanHandlerImpl.access$getCompeltePlanId$p(this.this$0);
                                 var var2: Boolean;
                                 if (var1 != null && var1.length() != 0) {
                                    var2 = false;
                                 } else {
                                    var2 = true;
                                 }

                                 if (!var2) {
                                    return Unit.a;
                                 } else {
                                    PlanHandlerImpl.access$latestPlannerTaskPush(this.this$0, PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0));
                                    return Unit.a;
                                 }
                              }
                           }
                        });
                     }
                  }
               }
            }
         }
      );
      var4.multiObservers(
         var1,
         "LD_BUS_NETTY_MSG_PLANNER_FINISH_TASK",
         new Function1<Object, Unit>(this, var1) {
            final AppCompatActivity $target;
            final PlanHandlerImpl this$0;

            {
               super(1);
               this.this$0 = var1;
               this.$target = var2;
            }

            public final void invoke(@NotNull Object var1) {
               Intrinsics.g(var1, "it");
               if (var1 is java.lang.String) {
                  var var5: PlannerFinishOneTaskModel = JsonUtil.INSTANCE.fromJson(var1 as java.lang.String, PlannerFinishOneTaskModel.class) as PlannerFinishOneTaskModel;
                  var var2: Boolean = false;
                  if (var5 != null) {
                     var2 = false;
                     if (var5.getFinishAllModel() == 0) {
                        var2 = true;
                     }
                  }

                  if (!var2) {
                     var var4: java.lang.String;
                     if (var5 != null) {
                        var4 = var5.getPlanId();
                     } else {
                        var4 = null;
                     }

                     PlanHandlerImpl.access$setCompeltePlanId$p(this.this$0, var4);
                  }

                  L.el("FINISH_TASK", java.lang.String.valueOf(var1));
                  PlanHandlerImpl.access$setCompletePlanModel$p(this.this$0, var5);
                  if (this.$target != null) {
                     var1 = LifecycleOwnerKt.getLifecycleScope(this.$target);
                     if (var1 != null) {
                        var1.launchWhenResumed(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, this.this$0, null) {
                           final PlannerFinishOneTaskModel $plannerFinishOneTaskModel;
                           int label;
                           final PlanHandlerImpl this$0;

                           {
                              super(2, var3);
                              this.$plannerFinishOneTaskModel = var1;
                              this.this$0 = var2;
                           }

                           @NotNull
                           public final Continuation<Unit> create(@Nullable Object var1, @NotNull Continuation<?> var2) {
                              return new <anonymous constructor>(this.$plannerFinishOneTaskModel, this.this$0, var2);
                           }

                           @Nullable
                           public final Object invoke(@NotNull CoroutineScope var1, @Nullable Continuation<? super Unit> var2) {
                              return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.a);
                           }

                           @Nullable
                           public final Object invokeSuspend(@NotNull Object var1) {
                              IntrinsicsKt.d();
                              if (this.label != 0) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              } else {
                                 ResultKt.b(var1);
                                 var var2: Boolean;
                                 if (this.$plannerFinishOneTaskModel != null && this.$plannerFinishOneTaskModel.getFinishAllModel() == 0) {
                                    var2 = true;
                                 } else {
                                    var2 = false;
                                 }

                                 if (var2) {
                                    var1 = PlanHandlerImpl.access$getDeletePlanModel$p(this.this$0);
                                    var var6: java.lang.String;
                                    if (var1 != null) {
                                       var6 = var1.getEffectiveId();
                                    } else {
                                       var6 = null;
                                    }

                                    var2 = true;
                                    if (var6 != null) {
                                       if (var6.length() == 0) {
                                          var2 = true;
                                       } else {
                                          var2 = false;
                                       }
                                    }

                                    if (!var2 || PlanHandlerImpl.access$getNewPlanModel$p(this.this$0) != null) {
                                       return Unit.a;
                                    }
                                 }

                                 PlanHandlerImpl.access$completeOnePlannerTask(this.this$0, PlanHandlerImpl.access$getCompletePlanModel$p(this.this$0));
                                 return Unit.a;
                              }
                           }
                        });
                     }
                  }
               }
            }
         }
      );
      if (this.activity != null) {
         this.scheduleMidnightTask(this.activity);
      }
   }

   public override fun onResumeLoadTask() {
   }

   public override fun switchTabNoticePlanner(intent: Intent) {
      Intrinsics.g(var1, "intent");
      if (InternationalConfig.getStatus("planner") && NetworkUtilsKt.isNetConnected()) {
         var var2: DateUtil = DateUtil.INSTANCE;
         var var3: StringBuilder = new StringBuilder();
         var3.append("switch_tab_get_planner_task");
         var3.append(TPSKV.INSTANCE.getStudentId());
         if (!var2.isSameDay(var3.toString())) {
            customCheckPlannerTask$default(this, OperationSource.CHANGE_TAB_OR_TURN, null, null, 6, null);
         } else if (var1.getBooleanExtra("needInitIm", false)) {
            LDBus.INSTANCE.sendSpecial("LD_BUS_NETTY_CHECK_CONNECT", "");
         }
      }
   }

   inner class MidnightTaskWorker(appContext: Context, workerParams: WorkerParameters) : Worker {
      PlanHandlerImpl this$0;

      init {
         Intrinsics.g(var2, "appContext");
         Intrinsics.g(var3, "workerParams");
         this.this$0 = var1;
         super(var2, var3);
      }

      public open fun doWork(): Result {
         PlanHandlerImpl.access$setDeletePlanModel$p(this.this$0, null);
         PlanHandlerImpl.access$setNewPlanModel$p(this.this$0, null);
         PlanHandlerImpl.access$setCompletePlanModel$p(this.this$0, null);
         PlanHandlerImpl.access$setCompeltePlanId$p(this.this$0, null);
         var var1: Result = Result.c();
         Intrinsics.f(var1, "success()");
         return var1;
      }
   }
}
