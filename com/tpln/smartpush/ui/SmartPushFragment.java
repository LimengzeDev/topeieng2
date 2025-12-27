package com.tpln.smartpush.ui

import android.content.Context
import android.content.Intent
import android.text.TextUtils
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentTransaction
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.router.provider.StatisticService
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.net.NetworkUtilsKt
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success
import com.tpln.sensors.SensorUtilsKt
import com.tpln.smartpush.R
import com.tpln.smartpush.databinding.FragmentPushBinding
import com.tpln.smartpush.ui.bean.PushResultBean
import com.tpln.smartpush.ui.provider.LoadFragmentService
import com.tpln.smartpush.ui.provider.RequestService
import com.tpln.smartpush.ui.viewmodel.PushViewModel
import com.tpln.view.dialog.DialogButtonType
import com.tpln.view.dialog.DialogEnCommonInput
import com.tpln.view.dialog.DialogEnCommonType
import com.tpln.view.dialog.EnCommonTipsDialog
import com.tpln.view.theme.ThemeExpandKt
import java.util.Arrays
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import kotlin.jvm.internal.StringCompanionObject
import org.jetbrains.annotations.NotNull

class SmartPushFragment : UiStateFragment<FragmentPushBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   public final var bean: PushResultBean?
      internal set
   private final var initTime: Long
   private final var lazyLoad: Boolean
   public final var rService: RequestService?
      private set
   public final var sService: StatisticService?
      private set
   public final var service: LoadFragmentService?
      private set
   public final var sonFragment: Fragment?
      internal set
   private final val viewModel: PushViewModel
      private final get() {
         return this.viewModel$delegate.getValue() as PushViewModel;
      }



   private fun loadRecommendPage(flag: Int?) {
      var var6: PushResultBean = this.bean;
      if (this.bean != null) {
         if (this.bean.isPlannerUser() == 1) {
            var var5: Intent = new Intent();
            var5.setAction("switch_tab_get_planner_task_msg");
            if (!TPSKV.INSTANCE.getIsPlannerUser()) {
               var5.putExtra("needInitIm", true);
            }

            var var7: FragmentActivity = this.getActivity();
            var var11: Boolean;
            if (var7 != null && !var7.isFinishing()) {
               var11 = true;
            } else {
               var11 = false;
            }

            if (var11) {
               var7 = this.getActivity();
               if (var7 != null) {
                  var7.sendBroadcast(var5);
               }
            }
         }

         var var13: TPSKV = TPSKV.INSTANCE;
         var var3: Boolean;
         if (var6.isPlannerUser() == 1) {
            var3 = true;
         } else {
            var3 = false;
         }

         var13.setIsPlannerUser(var3);
         var var8: Fragment;
         if (var1 == null) {
            var8 = this.switchPage(var6.getModule_type());
         } else {
            var8 = this.switchPage(var1);
         }

         if (var8 != null) {
            (this.getBinding() as FragmentPushBinding).netError.setVisibility(8);
            if (this.sonFragment == null) {
               this.sonFragment = var8;
               var var18: FragmentTransaction = this.getChildFragmentManager().l();
               var18.s(R.id.rootLayout, var8);
               var18.j();
            } else {
               label55: {
                  if (this.sonFragment != null) {
                     var var15: Class = this.sonFragment.getClass();
                     if (var15 != null) {
                        var16 = var15.getName();
                        break label55;
                     }
                  }

                  var16 = null;
               }

               if (!Intrinsics.b(var16, var8.getClass().getName())) {
                  this.sonFragment = var8;
                  var var17: FragmentTransaction = this.getChildFragmentManager().l();
                  var17.s(R.id.rootLayout, var8);
                  var17.j();
               }
            }

            if (this.service != null) {
               this.service.saveSmartPushInfo(var6);
            }

            if (var6.isSkipButton() == 1) {
               var3 = true;
            } else {
               var3 = false;
            }

            this.updateJumpBtnStatus(var3);
            var var10: StatisticService = this.sService;
            if (this.sService != null) {
               this.sService.clearLocalPushInfo();
               var10.startTime(0, null);
            }
         }
      }
   }

   private fun loadRecommendType(clickJump: Int?) {
      if (!NetworkUtilsKt.isNetConnected()) {
         (this.getBinding() as FragmentPushBinding).netError.setVisibility(0);
      } else {
         (this.getBinding() as FragmentPushBinding).netError.setVisibility(8);
         var var9: RequestService = this.rService;
         if (this.rService != null) {
            if (!TextUtils.isEmpty(this.rService.getStudentId())) {
               var var2: Int;
               var var8: PushViewModel;
               var var10: java.lang.String;
               label46: {
                  var8 = this.getViewModel();
                  var10 = var9.getStudentId();
                  if (var1 != null && var1 == -1) {
                     if (this.bean != null) {
                        var var12: java.lang.String = this.bean.getPass_upper_number();
                        if (var12 != null) {
                           var2 = Integer.parseInt(var12);
                           break label46;
                        }
                     }
                  } else if (!AppManagerKt.isIEnglish()) {
                     var2 = var9.getPass();
                     break label46;
                  }

                  var2 = 0;
               }

               var var5: Int = var9.getModuleType();
               var var6: Long;
               if (!AppManagerKt.isIEnglish()) {
                  var6 = var9.getUseTime();
               } else {
                  var6 = 0L;
               }

               var var4: Int = var9.getAge();
               var var3: Int;
               if (var1 != null) {
                  var3 = var1;
               } else {
                  var3 = 0;
               }

               var8.getPushResult(var10, var2, var5, var6, var4, var3);
            } else {
               UIExtsKt.toast(this, R.string.AppName);
            }
         }
      }
   }

   @JvmStatic
   fun `onAttach$lambda-3$lambda-2`(var0: PushViewModel, var1: SmartPushFragment, var2: Result) {
      Intrinsics.g(var0, "$this_run");
      Intrinsics.g(var1, "this$0");
      var var3: Boolean = var2 is Success;
      var var4: Unit = null;
      if (var3) {
         var var5: PushResultBean = (var2 as Success).getData() as PushResultBean;
         if (var5 != null) {
            var1.bean = var5;
            var1.loadRecommendPage(null);
            var4 = Unit.a;
         }

         if (var4 == null) {
            UIExtsKt.toast(var1, var1.getResources().getString(R.string.data_is_null), 16);
         }
      } else if (var2 is Error) {
         (var1.getBinding() as FragmentPushBinding).netError.setVisibility(0);
         UIExtsKt.toast$default(var1, (var2 as Error).getMessage(), 0, 2, null);
      }
   }

   private fun switchPage(flag: Int): Fragment? {
      var var3: Fragment;
      if (this.service != null) {
         var3 = this.service.getRecommendFragment(var1);
      } else {
         var3 = null;
      }

      return var3;
   }

   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.getView();
         if (var2 != null) {
            var2 = var2.findViewById(var1);
            if (var2 != null) {
               var4.put(var1, var2);
               return var2;
            }
         }

         var2 = null;
      }

      return var2;
   }

   public open fun bindVm(): BaseViewModel? {
      return this.getViewModel();
   }

   public fun countPlusOne() {
      var var1: RequestService = this.rService;
      if (this.rService != null) {
         this.getViewModel().countPlusOne(var1.getStudentId(), var1.getModuleType(), var1.getAge());
      }
   }

   public open fun getLayoutId(): Int {
      return R.layout.fragment_push;
   }

   public open fun initArgus() {
      super.initArgus();
      ARouter.getInstance().inject(this);
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      ViewKt.clickDelay$default((this.getBinding() as FragmentPushBinding).tvRetry, new Function1<TextView, Unit>(this) {
         final SmartPushFragment this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull TextView var1) {
            Intrinsics.g(var1, "it");
            SmartPushFragment.loadRecommendType$default(this.this$0, null, 1, null);
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default((this.getBinding() as FragmentPushBinding).jumpView, new Function1<ImageView, Unit>(this) {
         final SmartPushFragment this$0;

         {
            super(1);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull ImageView var1) {
            Intrinsics.g(var1, "it");
            this.this$0.showJumpDialog();
         }
      }, 0, 0, false, 14, null);
      var var1: ImageView = (this.getBinding() as FragmentPushBinding).ivNetError;
      Intrinsics.f(var1, "binding.ivNetError");
      ThemeExpandKt.setViewThemeIcon$default(var1, "theme_common_icon_bg_iv_net_error", true, false, 4, null);
      var var2: TextView = (this.getBinding() as FragmentPushBinding).tvErrormsg;
      Intrinsics.f(var2, "binding.tvErrormsg");
      ThemeExpandKt.setViewThemeColor(var2, "theme_common_color_net_error_tv");
      var var3: TextView = (this.getBinding() as FragmentPushBinding).tvRetry;
      Intrinsics.f(var3, "binding.tvRetry");
      ThemeExpandKt.setViewThemeIcon$default(var3, "theme_common_icon_btn_net_error", false, false, 4, null);
      var1 = (this.getBinding() as FragmentPushBinding).jumpView;
      Intrinsics.f(var1, "binding.jumpView");
      ThemeExpandKt.setViewThemeIcon$default(var1, "theme_smartpush_icon_btn_jump", false, false, 4, null);
   }

   public open fun onAttach(context: Context) {
      Intrinsics.g(var1, "context");
      super.onAttach(var1);
      var var2: PushViewModel = this.getViewModel();
      var2.getPushResultCache().observe(this, new com.tpln.smartpush.ui.a(var2, this));
   }

   public open fun onResume() {
      super.onResume();
      this.initTime = System.currentTimeMillis();
      if (this.bean != null) {
         SensorUtilsKt.bindTrack$default(
            "1407897046094057472", SensorUtilsKt.createSensorMap(new Pair[]{TuplesKt.a("module_type", this.bean.getModule())}), null, null, null, 28, null
         );
      }

      if (this.lazyLoad) {
         loadRecommendType$default(this, null, 1, null);
         this.lazyLoad = false;
      }
   }

   public open fun onStop() {
      super.onStop();
      this.lazyLoad = true;
      var var2: TPSKV = TPSKV.INSTANCE;
      SensorUtilsKt.bindTrack$default(
         "1414802100470288384",
         MapsKt.l(
            new Pair[]{
               TuplesKt.a("module_type_from", TPSKV.INSTANCE.getJumpRecommendType()),
               TuplesKt.a("module_type_to", var2.getRecommendJumpToModule()),
               TuplesKt.a("stay_seconds", (System.currentTimeMillis() - this.initTime) / (long)1000)
            }
         ),
         null,
         null,
         null,
         28,
         null
      );
      var var1: Fragment = this.sonFragment;
      if (this.sonFragment != null && !Intrinsics.b(var2.getJumpRecommendType(), "新书籍")) {
         var var3: FragmentTransaction = this.getChildFragmentManager().l();
         var3.r(var1);
         var3.j();
         this.sonFragment = null;
      }
   }

   public fun reloadData() {
      loadRecommendType$default(this, null, 1, null);
   }

   public fun resetLazyLoad() {
      this.lazyLoad = true;
   }

   public fun showJumpDialog() {
      var var3: FragmentActivity;
      var var4: DialogEnCommonType;
      var var5: java.lang.String;
      var var6: java.lang.String;
      var var8: java.lang.String;
      label11: {
         var3 = this.requireActivity();
         Intrinsics.f(var3, "requireActivity()");
         var4 = DialogEnCommonType.TWO;
         var5 = ResourceUtils.getString(R.string.prompt);
         var var1: StringCompanionObject = StringCompanionObject.a;
         var6 = ResourceUtils.getString(R.string.tip_jump_module);
         Intrinsics.d(var6);
         if (this.bean != null) {
            var var2: java.lang.String = this.bean.getModule();
            var8 = var2;
            if (var2 != null) {
               break label11;
            }
         }

         var8 = "";
      }

      var8 = java.lang.String.format(var6, Arrays.copyOf(new Object[]{var8}, 1));
      Intrinsics.f(var8, "format(format, *args)");
      var var10: DialogEnCommonInput = new DialogEnCommonInput(
         var4, var5, var8, null, ResourceUtils.getString(R.string.skip), ResourceUtils.getString(R.string.cancel), 8, null
      );
      var10.setContentGravity(17);
      var10.setCanceledOnTouchOutside(false);
      var10.setCancelable(false);
      new EnCommonTipsDialog(var3, var10, new Function2<EnCommonTipsDialog, DialogButtonType, Unit>(this) {
         final SmartPushFragment this$0;

         {
            super(2);
            this.this$0 = var1;
         }

         public final void invoke(@NotNull EnCommonTipsDialog var1, @NotNull DialogButtonType var2) {
            Intrinsics.g(var1, "<anonymous parameter 0>");
            Intrinsics.g(var2, "dbt");
            if (WhenMappings.$EnumSwitchMapping$0[var2.ordinal()] == 2) {
               SmartPushUtilsKt.setClickedJump(TPSKV.INSTANCE, true);
               this.this$0.updateJumpBtnStatus(false);
               SmartPushFragment.access$loadRecommendType(this.this$0, -1);
            }
         }
      }).show();
   }

   public fun switchAudioVisualList() {
      var var1: Fragment = this.switchPage(1);
      if (var1 != null) {
         this.sonFragment = var1;
         var var2: FragmentTransaction = this.getChildFragmentManager().l();
         var2.s(R.id.rootLayout, var1);
         var2.j();
      }
   }

   public fun updateJumpBtnStatus(isShow: Boolean) {
      var var2: Byte;
      if (var1) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      (this.getBinding() as FragmentPushBinding).jumpView.setVisibility(var2);
   }
}
