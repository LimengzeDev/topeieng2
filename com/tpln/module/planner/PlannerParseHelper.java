package com.tpln.module.planner

import android.text.TextUtils
import com.tpln.core.utils.ResourceUtils
import com.tpln.module.planner.model.ChildContentItemBean
import com.tpln.module.planner.model.ChildTitleItemBean
import com.tpln.module.planner.model.GroupTitleItemBean
import com.tpln.module.planner.model.NormalItemBean
import com.tpln.module.planner.model.PlanModelVo
import com.tpln.module.planner.model.PlannerItemBean
import com.tpln.module.planner.model.PlannerTask
import com.tpln.module.planner.model.PlannerTaskModel
import com.tpln.module.planner.model.TaskStatus
import com.tpln.module.planner.model.TcPlanModelDetail
import com.tpln.refactor.R.string
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

object PlannerParseHelper private constructor() {
   @JvmStatic
   public PlannerParseHelper INSTANCE = new PlannerParseHelper();

   private const val MODEL_CODE_VIDEO: String = "17"
   private final val normalDatas: List<NormalItemBean>
      private final get() {
         var var4: ArrayList = new ArrayList();

         for (int var1 = 1; var1 < 10; var1++) {
            var var2: NormalItemBean = new NormalItemBean();
            var2.setItemId(java.lang.String.valueOf(var1));
            var2.setSpecifyContent(false);
            var2.setItemType(0);
            var var3: StringBuilder = new StringBuilder();
            var3.append("Normal: ");
            var3.append(var1);
            var2.setTitle(var3.toString());
            var4.add(var2);
         }

         return var4;
      }



   private fun generateCustomContent(planModel: PlanModelVo): String {
      label26: {
         if (Intrinsics.b(var1.getModelCode(), "20")) {
            var var4: Int = var1.getLearningMode();
            if (var4 != null && var4 == 2) {
               var5 = ResourceUtils.getString(string.person_info_extensive_listen);
               break label26;
            }

            if (var4 != null && var4 == 1) {
               var5 = ResourceUtils.getString(string.person_info_intensively_listen);
               break label26;
            }
         }

         var5 = "";
      }

      if (var5 == null) {
         var5 = "";
      }

      return var5;
   }

   private fun parseDatas(planModelVoList: List<PlanModelVo>?): List<PlannerItemBean> {
      var var5: ArrayList = new ArrayList();
      var var2: Boolean;
      if (var1 != null && !var1.isEmpty()) {
         var2 = 0;
      } else {
         var2 = 1;
      }

      if (var2) {
         return var5;
      } else {
         for (PlanModelVo var7 : var1) {
            var var11: Int = var7.getLearningRequirements();
            if (var11 != null && var11 == 3) {
               var var20: GroupTitleItemBean = new GroupTitleItemBean(null, 1, null);
               var20.setItemId(var7.getModelCode());
               var20.setTitle(var7.getModelName());
               var20.setSpecifyContent(true);
               var var30: Int = var7.getCompleted();
               if (var30 != null) {
                  var2 = var30;
               } else {
                  var2 = 0;
               }

               var20.setItemStatus(var2);
               var30 = var7.getCompleteState();
               if (var30 != null) {
                  var2 = var30;
               } else {
                  var2 = 0;
               }

               var20.setItemCompleteStatus(var2);
               var30 = var7.getLearningMode();
               if (var30 != null) {
                  var2 = var30;
               } else {
                  var2 = 0;
               }

               var20.setLearningMode(var2);
               if (!TextUtils.isEmpty(var7.getRemark())) {
                  var20.setDescription(var7.getRemark());
               }

               var20.setItemType(1);
               var5.add(var20);
               var var33: java.util.List = var7.getTcPlanModelDetailList();
               if (var33 != null) {
                  var2 = var33.size();
               } else {
                  var2 = 0;
               }

               var var34: java.util.List = var7.getTcPlanModelDetailList();
               if (var34 != null) {
                  var var35: java.util.Iterator = var34.iterator();

                  for (int var3 = 0; var35.hasNext(); var3++) {
                     var var36: TcPlanModelDetail = (TcPlanModelDetail)var35.next();
                     if (var3 < 0) {
                        CollectionsKt.u();
                        throw null;
                     }

                     var36 = var36;
                     if (!Intrinsics.b(var20.getItemId(), "17")) {
                        var var10: ChildTitleItemBean = new ChildTitleItemBean(null, null, 3, null);
                        var var9: java.lang.String = var36.getSearchLabel();
                        if (var9 != null) {
                           var10.setTitle(StringsKt.E(StringsKt.E(var9, ",", "-", false, 4, null), "，", "-", false, 4, null));
                        }

                        var10.setSpecifyContent(false);
                        var10.setItemType(2);
                        var10.setGroupTitleId(var7.getModelCode());
                        var10.setItemId(var7.getModelCode());
                        var5.add(var10);
                     }

                     var var38: ChildContentItemBean = new ChildContentItemBean(null, 1, null);
                     var38.setTitle(var36.getResourceName());
                     var38.setSpecifyContent(false);
                     var38.setChildContentNumber(var36.getLearningTimes());
                     if (var3 == var2 - 1) {
                        var38.setItemType(4);
                     } else {
                        var38.setItemType(3);
                     }

                     var38.setChildTitleId(var7.getModelCode());
                     var38.setItemId(var7.getModelCode());
                     var5.add(var38);
                  }
               }
            } else {
               var var8: NormalItemBean = new NormalItemBean();
               var8.setItemId(var7.getModelCode());
               var8.setTitle(var7.getModelName());
               var8.setSpecifyContent(false);
               var var12: Int = var7.getCompleted();
               if (var12 != null) {
                  var2 = var12;
               } else {
                  var2 = 0;
               }

               var8.setItemStatus(var2);
               var var13: Int = var7.getCompleteState();
               if (var13 != null) {
                  var2 = var13;
               } else {
                  var2 = 0;
               }

               var8.setItemCompleteStatus(var2);
               var var14: Int = var7.getLearningMode();
               if (var14 != null) {
                  var2 = var14;
               } else {
                  var2 = 0;
               }

               var8.setLearningMode(var2);
               var var15: Int = var7.getLearningRequirements();
               if (var15 != null) {
                  var2 = var15;
               } else {
                  var2 = 0;
               }

               if (var2 != 1) {
                  if (var2 == 2) {
                     var var4: Int = var7.getLearningTimes();
                     var var16: Int = var4;
                     if (var4 == null) {
                        var16 = 0;
                     }

                     var8.setPassUpperNumber(var16);
                     var var17: java.lang.String = var7.getModelUnit();
                     if (var17 != null) {
                        var8.setPassUpperNumberUnit(var17);
                     }
                  }
               } else {
                  var var18: Int = var7.getLearningDuration();
                  if (var18 != null) {
                     var2 = var18;
                  } else {
                     var2 = 0;
                  }

                  if (var2 > 0) {
                     var var19: StringBuilder = new StringBuilder();
                     var19.append(var2 / 60);
                     var19.append(ResourceUtils.getString(string.learning_circle_minute));
                     var8.setUpperTime(var19.toString());
                  }
               }

               if (!TextUtils.isEmpty(var7.getRemark())) {
                  var8.setDescription(var7.getRemark());
               }

               var8.setExtendedContent(INSTANCE.generateCustomContent(var7));
               var8.setItemType(0);
               var5.add(var8);
            }
         }

         return var5;
      }
   }

   public fun conversionDatas(planModelVoList: List<PlannerTaskModel>?): List<PlannerTask> {
      var var7: java.lang.Boolean = java.lang.Boolean.FALSE;
      var var8: ArrayList = new ArrayList();
      if (var1 != null) {
         for (PlannerTaskModel var11 : var1) {
            var var9: java.util.List = INSTANCE.parseDatas(var11.getPlanModelVoList());
            var var17: Int = var11.getPlanStatus();
            var var18: TaskStatus;
            if (var17 != null && var17 == 0) {
               if (Intrinsics.b(var11.isRead(), var7)) {
                  var18 = TaskStatus.NEW;
               } else {
                  var18 = TaskStatus.UNSTART;
               }
            } else if (var17 != null && var17 == 1) {
               if (Intrinsics.b(var11.isRead(), var7)) {
                  var18 = TaskStatus.NEW;
               } else {
                  var18 = TaskStatus.DOING;
               }
            } else if (var17 != null && var17 == 2) {
               var18 = TaskStatus.END;
            } else if (var17 != null && var17 == 3) {
               var18 = TaskStatus.COMPLETED;
            } else if (var17 != null && var17 == 4) {
               var18 = TaskStatus.EXPIRED;
            } else {
               var18 = TaskStatus.UNSTART;
            }

            var var12: java.lang.String = var11.getChineseWord();
            var var15: java.lang.String = var11.getEnglishWord();
            var var13: java.lang.String = var11.getAuthor();
            var var14: java.lang.String = var11.getCopywritingPrompt();
            var var5: Int = var11.getRecommendMode();
            var var16: Int = var11.getCompletedAll();
            var var2: Int;
            if (var16 != null) {
               var2 = var16;
            } else {
               var2 = 0;
            }

            var16 = var11.getPlanStatus();
            var var3: Int;
            if (var16 != null) {
               var3 = var16;
            } else {
               var3 = 0;
            }

            var var21: java.lang.Boolean = var11.isRead();
            var var6: Boolean;
            if (var21 != null) {
               var6 = var21;
            } else {
               var6 = false;
            }

            var var22: java.lang.String = var11.getEffectiveId();
            var var19: java.util.List = var11.getPlanModelVoList();
            var var4: Int;
            if (var19 != null) {
               var4 = var19.size();
            } else {
               var4 = 0;
            }

            var8.add(new PlannerTask(var18, var12, var15, var13, var14, var5, var2, var9, var3, var6, var22, var4));
         }
      }

      return var8;
   }
}
