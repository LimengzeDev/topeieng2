package com.tope365.readapp.maincomponent.ui.activity.help

import android.content.Context
import android.content.Intent
import android.os.Build.VERSION
import android.text.TextUtils
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.ContextCompat
import com.alibaba.android.arouter.facade.annotation.Route
import com.tope365.readapp.maincomponent.model.bean.ProductAccountModel
import com.tope365.readapp.maincomponent.model.bean.ProductTypePower
import com.tpln.core.exts.ImageViewKt
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.CharSpanBuilder
import com.tpln.core.utils.DateUtil
import com.tpln.core.utils.ResourceUtils
import com.tpln.mvvm.activity.PageSourceActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result
import com.tpln.network.entity.Result.Error
import com.tpln.network.entity.Result.Success
import com.tpln.refactor.R.color
import com.tpln.refactor.R.id
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityAccountListInfoBinding
import com.tpln.refactor.databinding.ItemAccountListInfoBinding
import com.tpln.sensors.SensorUtilsKt
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.widget.xrecyclerview.XRecyclerView
import java.text.ParseException
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.util.HashMap
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

@Route(name = "账户信息", path = "/maincomponent/accountinfo_new")
class AccountInfoListActivity : PageSourceActivity<ActivityAccountListInfoBinding, ProductTypePower> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mAccountInfoResultAdapter: BaseRVSimpleAdapter<ProductTypePower, ItemAccountListInfoBinding>
      private final get() {
         return this.mAccountInfoResultAdapter$delegate.getValue() as BaseRVSimpleAdapter<ProductTypePower, ItemAccountListInfoBinding>;
      }

   private final val variableId: Int
   private final val viewModel: AccountInfoListViewModel
      private final get() {
         return this.viewModel$delegate.getValue() as AccountInfoListViewModel;
      }



   private fun addModuleInfo(
      binding: ItemAccountListInfoBinding,
      productTypePower: ProductTypePower,
      validColorResId: Int,
      soonToExpireColorResId: Int,
      expiredColorResId: Int
   ) {
      var var7: View = View.inflate(var1.getRoot().getContext(), layout.item_account_module_info, null);
      var var9: TextView = var7.findViewById(id.tv_module_valid_time) as TextView;
      var var8: Context = var1.getRoot().getContext();
      var var6: Int = var2.isInvalid();
      if (var6 != 1) {
         if (var6 != 2) {
            if (var6 == 3) {
               var9.setTextColor(ContextCompat.getColor(var8, var5));
               if (this.isValidDate(var2.getInvalidTime(), "yyyy-MM-dd HH:mm:ss")) {
                  var9.setText(
                     this.getString(
                        string.module_invalid_day, new Object[]{var2.getProductType(), DateUtil.INSTANCE.timeTransformation(var2.getInvalidTime(), 1), ""}
                     )
                  );
               } else {
                  var9.setText(this.getString(string.module_invalid_day, new Object[]{var2.getProductType(), var2.getInvalidTime(), ""}));
               }
            }
         } else {
            var9.setTextColor(ContextCompat.getColor(var8, var3));
            if (this.isValidDate(var2.getInvalidTime(), "yyyy-MM-dd HH:mm:ss")) {
               var9.setText(
                  this.getString(
                     string.module_invalid_day, new Object[]{var2.getProductType(), DateUtil.INSTANCE.timeTransformation(var2.getInvalidTime(), 1), ""}
                  )
               );
            } else {
               var9.setText(this.getString(string.module_invalid_day, new Object[]{var2.getProductType(), var2.getInvalidTime(), ""}));
            }
         }
      } else {
         var9.setTextColor(ContextCompat.getColor(var8, var4));
         if (this.isValidDate(var2.getInvalidTime(), "yyyy-MM-dd HH:mm:ss")) {
            var9.setText(
               this.getString(
                  string.module_invalid_day,
                  new Object[]{
                     var2.getProductType(), DateUtil.INSTANCE.timeTransformation(var2.getInvalidTime(), 1), this.getString(string.account_info_expired)
                  }
               )
            );
         } else {
            var9.setText(
               this.getString(
                  string.module_invalid_day, new Object[]{var2.getProductType(), var2.getInvalidTime(), this.getString(string.account_info_expired)}
               )
            );
         }
      }

      var1.llModuleContainer.addView(var7);
   }

   private fun handleDescription(binding: ItemAccountListInfoBinding, description: String?) {
      var var3: Boolean;
      if (var2 != null && var2.length() != 0) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (var3) {
         var1.tvTip.setText("");
         var var4: TextView = var1.tvTip;
         Intrinsics.f(var1.tvTip, "binding.tvTip");
         ViewKt.gone(var4);
      } else {
         var1.tvTip.setText(var2);
         var var5: TextView = var1.tvTip;
         Intrinsics.f(var1.tvTip, "binding.tvTip");
         ViewKt.visible(var5);
      }
   }

   @JvmStatic
   fun `initObserve$lambda-1`(var0: AccountInfoListActivity, var1: Result) {
      Intrinsics.g(var0, "this$0");
      if (var1 is Success) {
         var var7: Success = var1 as Success;
         if ((var1 as Success).getData() == null) {
            UIExtsKt.toast$default(var0, var7.getMessage(), 0, 2, null);
         } else {
            var var6: ActivityAccountListInfoBinding = var0.getBinding() as ActivityAccountListInfoBinding;
            var var8: BaseRVSimpleAdapter = var0.getMAccountInfoResultAdapter();
            var var9: ProductAccountModel = var7.getData() as ProductAccountModel;
            var var10: java.util.List;
            if (var9 != null) {
               var10 = var9.getProductTypePowerList();
            } else {
               var10 = null;
            }

            var8.setData(var10);
            var var11: ProductAccountModel = var7.getData() as ProductAccountModel;
            var var2: Boolean = false;
            if (var11 != null) {
               var2 = false;
               if (var11.isTestAccount()) {
                  var2 = true;
               }
            }

            if (var2) {
               var var12: TextView = (var0.getBinding() as ActivityAccountListInfoBinding).tvAccountTest;
               Intrinsics.f(var12, "binding.tvAccountTest");
               ViewKt.visible(var12);
            } else {
               var var13: TextView = (var0.getBinding() as ActivityAccountListInfoBinding).tvAccountTest;
               Intrinsics.f(var13, "binding.tvAccountTest");
               ViewKt.gone(var13);
            }

            var var18: AppCompatImageView = var6.ivAccount;
            Intrinsics.f(var6.ivAccount, "ivAccount");
            var var14: ProductAccountModel = var7.getData() as ProductAccountModel;
            var var15: java.lang.String;
            if (var14 != null) {
               var15 = var14.getPicture();
            } else {
               var15 = null;
            }

            ImageViewKt.showCircleImage(var18, var15);
            var var17: ProductAccountModel = var7.getData() as ProductAccountModel;
            var var16: java.lang.String = null;
            if (var17 != null) {
               var16 = var17.getRuleExplainUrl();
            }

            ViewKt.clickDelay$default(var6.tvRuleDesc, new Function1<TextView, Unit>(var16, var0) {
               final java.lang.String $ruleExplainUrl;
               final AccountInfoListActivity this$0;

               public final void invoke(@NotNull TextView var1) {
               }
            }, 0, 0, false, 14, null);
         }
      } else if (var1 is Error) {
         UIExtsKt.toast$default(var0, (var1 as Error).getMessage(), 0, 2, null);
      }
   }

   private fun setAccountState(binding: ItemAccountListInfoBinding, stateTextResId: Int, stateBackgroundResId: Int, textColorResId: Int) {
      var1.tvAccountState.setText(this.getString(var2));
      var1.tvAccountState.setBackgroundResource(var3);
      var2 = ContextCompat.getColor(var1.getRoot().getContext(), var4);
      var1.tvAccountName.setTextColor(var2);
      var1.tvAccountTime.setTextColor(var2);
      var1.tvTip.setTextColor(var2);
   }

   fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      var var4: java.util.Map = this._$_findViewCache;
      var var3: View = this._$_findViewCache.get(var1);
      var var2: View = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public open fun bindVm(): BaseViewModel {
      return this.getViewModel();
   }

   public open fun bindXRecyclerView(): XRecyclerView {
      var var1: XRecyclerView = (this.getBinding() as ActivityAccountListInfoBinding).rvList;
      Intrinsics.f(var1, "binding.rvList");
      return var1;
   }

   public open fun getLayoutId(): Int {
      return layout.activity_account_list_info;
   }

   public open fun initData() {
      this.getViewModel().getProductPowerDetail();
   }

   public open fun initObserve() {
      this.getViewModel().getAccountInfoDetail().observe(this, new com.tope365.readapp.maincomponent.ui.activity.help.a(this));
   }

   public open fun initView() {
      var var2: ActivityAccountListInfoBinding = this.getBinding() as ActivityAccountListInfoBinding;
      var2.rvList.setAdapter(this.getMAccountInfoResultAdapter());
      var2.rvList.setLoadingMoreEnabled(false);
      var2.rvList.setPullRefreshEnabled(false);
      var var3: TextView = var2.layoutTitle.tvTitle;
      var var1: Int;
      if (AppManagerKt.isInternationChannel()) {
         var1 = string.tclsea_account_info_user;
      } else {
         var1 = string.account_info_user;
      }

      var3.setText(ResourceUtils.getString(var1));
      var var5: Context = (this.getBinding() as ActivityAccountListInfoBinding).tvRuleDesc.getContext();
      Intrinsics.f(var5, "binding.tvRuleDesc.context");
      var var4: java.lang.String = this.getString(string.account_info_rule_desc);
      Intrinsics.f(var4, "getString(R.string.account_info_rule_desc)");
      var var9: CharSpanBuilder = new CharSpanBuilder(var5, var4);
      var var6: java.lang.String = this.getString(string.rule_desc);
      Intrinsics.f(var6, "getString(R.string.rule_desc)");
      var2.tvRuleDesc.setText(var9.first(var6).textColor(color.color_44B6FF));
      ViewKt.clickDelay$default(var2.layoutTitle.linearTitlebarLeft, new Function1<LinearLayout, Unit>(this) {
         final AccountInfoListActivity this$0;

         public final void invoke(@NotNull LinearLayout var1) {
         }
      }, 0, 0, false, 14, null);
      var var8: TPSKV = TPSKV.INSTANCE;
      if (!TextUtils.isEmpty(TPSKV.INSTANCE.getSystemLoginName())) {
         var2.tvAccountInfo.setText(ResourceUtils.stringFormat(string.account_des, var8.getSystemLoginName()));
      }
   }

   public fun isValidDate(dateStr: String, format: String): Boolean {
      Intrinsics.g(var1, "dateStr");
      Intrinsics.g(var2, "format");
      var var4: Boolean = true;
      if (VERSION.SDK_INT >= 26) {
         try {
            LocalDate.parse(var1, DateTimeFormatter.ofPattern(var2));
            return var4;
         } catch (DateTimeParseException var5) {
         }
      } else {
         var var7: SimpleDateFormat = new SimpleDateFormat(var2);
         var7.setLenient(false);

         try {
            var7.parse(var1);
            return var4;
         } catch (ParseException var6) {
         }
      }

      return false;
   }

   public open fun resumeRemoteData() {
      this.getViewModel().getProductPowerDetail();
   }

   public open fun sensorsExposure() {
      SensorUtilsKt.bindTrack$default("1438844519990762433", new HashMap(), null, null, null, 28, null);
   }

   public open fun start(intent: Intent?) {
   }
}
