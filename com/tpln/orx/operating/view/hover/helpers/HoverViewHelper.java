package com.tpln.orx.operating.view.hover.helpers

import android.app.Application
import android.content.pm.ApplicationInfo
import android.content.res.Resources
import android.os.Message
import android.widget.AbsListView
import android.widget.AbsListView.OnScrollListener
import androidx.recyclerview.widget.RecyclerView
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.LDBus
import com.tpln.core.utils.ResourceUtils
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.Ref.BooleanRef
import org.jetbrains.annotations.NotNull
import org.jetbrains.annotations.Nullable

object HoverViewHelper private constructor() {
   @JvmStatic
   public HoverViewHelper INSTANCE = new HoverViewHelper();

   public const val TAB_ID_STUDY_CENTER: Int = 1
   private final var fastDragTime: Long
   private final var lastVisibleItem: Int
   private final val list: LimitedQueueHelper<Long> = new LimitedQueueHelper(10)


   public fun checkTabIdToHoverViewEvent(id: Int) {
      var var2: Boolean;
      label103: {
         var var4: Application = AppManagerKt.getApplication();
         if (var4 != null) {
            var var6: Resources = var4.getResources();
            if (var6 != null) {
               var4 = AppManagerKt.getApplication();
               var var14: java.lang.String;
               if (var4 != null) {
                  var14 = var4.getPackageName();
               } else {
                  var14 = null;
               }

               if (var1 == var6.getIdentifier("constact_group", "id", var14)) {
                  var2 = true;
                  break label103;
               }
            }
         }

         var2 = false;
      }

      var var8: Boolean;
      if (var2) {
         var8 = true;
      } else {
         label94: {
            var var15: Application = AppManagerKt.getApplication();
            if (var15 != null) {
               var var26: Resources = var15.getResources();
               if (var26 != null) {
                  var15 = AppManagerKt.getApplication();
                  var var17: java.lang.String;
                  if (var15 != null) {
                     var17 = var15.getPackageName();
                  } else {
                     var17 = null;
                  }

                  if (var1 == var26.getIdentifier("constact_all", "id", var17)) {
                     var2 = true;
                     break label94;
                  }
               }
            }

            var2 = false;
         }

         if (var2) {
            var8 = true;
         } else {
            label86: {
               var var18: Application = AppManagerKt.getApplication();
               if (var18 != null) {
                  var var27: Resources = var18.getResources();
                  if (var27 != null) {
                     var18 = AppManagerKt.getApplication();
                     var var20: java.lang.String;
                     if (var18 != null) {
                        var20 = var18.getPackageName();
                     } else {
                        var20 = null;
                     }

                     if (var1 == var27.getIdentifier("constact_etp", "id", var20)) {
                        var2 = true;
                        break label86;
                     }
                  }
               }

               var2 = false;
            }

            if (var2) {
               var8 = true;
            } else {
               label78: {
                  var var21: Application = AppManagerKt.getApplication();
                  if (var21 != null) {
                     var var28: Resources = var21.getResources();
                     if (var28 != null) {
                        var21 = AppManagerKt.getApplication();
                        var var23: java.lang.String;
                        if (var21 != null) {
                           var23 = var21.getPackageName();
                        } else {
                           var23 = null;
                        }

                        if (var1 == var28.getIdentifier("constact_med", "id", var23)) {
                           var2 = true;
                           break label78;
                        }
                     }
                  }

                  var2 = false;
               }

               if (var2) {
                  var8 = true;
               } else {
                  label70: {
                     var var24: Application = AppManagerKt.getApplication();
                     if (var24 != null) {
                        var var29: Resources = var24.getResources();
                        if (var29 != null) {
                           var var7: Application = AppManagerKt.getApplication();
                           var var25: java.lang.String = null;
                           if (var7 != null) {
                              var25 = var7.getPackageName();
                           }

                           if (var1 == var29.getIdentifier("constact_qim", "id", var25)) {
                              var8 = true;
                              break label70;
                           }
                        }
                     }

                     var8 = false;
                  }

                  if (var8) {
                     var8 = true;
                  } else {
                     var8 = false;
                  }
               }
            }
         }
      }

      if (var8) {
         this.sendHoverViewEvent();
      }
   }

   public fun fastDrag(): Boolean {
      var var2: Long = System.currentTimeMillis();
      var var1: Boolean;
      if (Math.abs(var2 - fastDragTime) < 800L) {
         var1 = true;
      } else {
         var1 = false;
      }

      fastDragTime = var2;
      return var1;
   }

   public fun getListViewOnScrollListener(): OnScrollListener {
      return new OnScrollListener(new BooleanRef()) {
         final BooleanRef $isScrolling;

         {
            this.$isScrolling = var1;
         }

         public void onScroll(@Nullable AbsListView var1, int var2, int var3, int var4) {
            if (HoverViewHelper.access$getLastVisibleItem$p() > var2) {
               LDBus.INSTANCE.sendSpecial("action.main_show_or_hide_bottom_bar", java.lang.Boolean.TRUE);
            }

            var var5: HoverViewHelper = HoverViewHelper.INSTANCE;
            HoverViewHelper.access$setLastVisibleItem$p(var2);
         }

         public void onScrollStateChanged(@Nullable AbsListView var1, int var2) {
            if (var2 != 0) {
               if (var2 == 1 && !this.$isScrolling.element) {
                  LDBus.INSTANCE.sendSpecial("hover_event_key_start_scroll", "");
                  this.$isScrolling.element = true;
               }
            } else if (this.$isScrolling.element) {
               LDBus.INSTANCE.sendSpecial("hover_event_key_stop_scroll", "");
               this.$isScrolling.element = false;
            }
         }
      };
   }

   public fun getMessage(msgArgs: Int): Message {
      var var2: Message = new Message();
      var2.what = 1;
      var2.arg1 = var1;
      return var2;
   }

   public fun getRecyclerViewOnScrollListener(): androidx.recyclerview.widget.RecyclerView.OnScrollListener {
      return new androidx.recyclerview.widget.RecyclerView.OnScrollListener(new BooleanRef()) {
         final BooleanRef $isScrolling;

         {
            this.$isScrolling = var1;
         }

         public void onScrollStateChanged(@NotNull RecyclerView var1, int var2) {
            Intrinsics.g(var1, "recyclerView");
            super.onScrollStateChanged(var1, var2);
            if (var2 != 0) {
               if (var2 == 1 && !this.$isScrolling.element) {
                  LDBus.INSTANCE.sendSpecial("hover_event_key_start_scroll", "");
                  this.$isScrolling.element = true;
               }
            } else if (this.$isScrolling.element) {
               LDBus.INSTANCE.sendSpecial("hover_event_key_stop_scroll", "");
               this.$isScrolling.element = false;
            }
         }
      };
   }

   public fun getScreenPortrait(): Boolean {
      var var5: Application;
      try {
         var5 = AppManagerKt.getApplication();
      } catch (Exception var12) {
         return true;
      }

      var var2: ApplicationInfo = null;
      if (var5 != null) {
         try {
            var17 = var5.getPackageManager();
         } catch (Exception var11) {
            return true;
         }

         var2 = null;
         if (var17 != null) {
            var var16: Application;
            try {
               var16 = AppManagerKt.getApplication();
            } catch (Exception var10) {
               return true;
            }

            var var13: java.lang.String = null;
            if (var16 != null) {
               try {
                  var13 = var16.getPackageName();
               } catch (Exception var9) {
                  return true;
               }
            }

            var var15: java.lang.String = var13;
            if (var13 == null) {
               var15 = "";
            }

            try {
               var2 = var17.getApplicationInfo(var15, 128);
            } catch (Exception var8) {
               return true;
            }
         }
      }

      if (var2 == null) {
         return false;
      } else {
         try {
            var14 = var2.metaData;
         } catch (Exception var7) {
            return true;
         }

         if (var14 == null) {
            return false;
         } else {
            try {
               return var14.getBoolean("SCREENPORTRAIT");
            } catch (Exception var6) {
               return true;
            }
         }
      }
   }

   public fun queryHistoryIsMalice(dragTime: Long): Boolean {
      var var3: LimitedQueueHelper = list;
      list.add(var1);
      if (var3.size() < 10) {
         return false;
      } else {
         var1 = (var3.getLast() as java.lang.Number).longValue();
         var var4: Any = var3.getFirst();
         Intrinsics.f(var4, "list.first");
         if (var1 - (var4 as java.lang.Number).longValue() < 30000L) {
            var3.clear();
            return true;
         } else {
            return false;
         }
      }
   }

   public fun sendHoverViewEvent() {
      LDBus.INSTANCE.sendSpecial("hover_event_key_change_tab", "hover_event_key_clicked_top_tab");
   }

   public fun setOnBottomTabChanged(tabId: String) {
      var var2: Int;
      label51: {
         Intrinsics.g(var1, "tabId");
         var var4: Application = AppManagerKt.getApplication();
         if (var4 != null) {
            var var6: Resources = var4.getResources();
            if (var6 != null) {
               var4 = AppManagerKt.getApplication();
               var var11: java.lang.String;
               if (var4 != null) {
                  var11 = var4.getPackageName();
               } else {
                  var11 = null;
               }

               var2 = var6.getIdentifier("study_center", "string", var11);
               break label51;
            }
         }

         var2 = 0;
      }

      if (Intrinsics.b(var1, ResourceUtils.getString(var2))) {
         LDBus.INSTANCE.sendSpecial("hover_event_key_change_tab", "hover_event_key_clicked_tab_1");
      } else {
         label44: {
            var var12: Application = AppManagerKt.getApplication();
            if (var12 != null) {
               var var17: Resources = var12.getResources();
               if (var17 != null) {
                  var12 = AppManagerKt.getApplication();
                  var var14: java.lang.String;
                  if (var12 != null) {
                     var14 = var12.getPackageName();
                  } else {
                     var14 = null;
                  }

                  var2 = var17.getIdentifier("personal_center", "string", var14);
                  break label44;
               }
            }

            var2 = 0;
         }

         if (Intrinsics.b(var1, ResourceUtils.getString(var2))) {
            LDBus.INSTANCE.sendSpecial("hover_event_key_change_tab", "hover_event_key_clicked_tab_2");
         } else {
            var var15: Application = AppManagerKt.getApplication();
            var2 = 0;
            if (var15 != null) {
               var var18: Resources = var15.getResources();
               var2 = 0;
               if (var18 != null) {
                  var var7: Application = AppManagerKt.getApplication();
                  var var16: java.lang.String = null;
                  if (var7 != null) {
                     var16 = var7.getPackageName();
                  }

                  var2 = var18.getIdentifier("message", "string", var16);
               }
            }

            if (Intrinsics.b(var1, ResourceUtils.getString(var2))) {
               LDBus.INSTANCE.sendSpecial("hover_event_key_change_tab", "hover_event_key_clicked_tab_4");
            }
         }
      }
   }
}
