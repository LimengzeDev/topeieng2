package com.tpln.message.fragment

import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import android.widget.RelativeLayout
import androidx.fragment.app.FragmentTransaction
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.alibaba.android.arouter.launcher.ARouter
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.MyUtilsKt
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.international.InternationalConfig
import com.tpln.message.R
import com.tpln.message.activity.GoldMessageListActivity
import com.tpln.message.activity.MessageListActivity
import com.tpln.message.databinding.MsgFragmentMessageBinding
import com.tpln.message.databinding.MsgItemMainMessageBinding
import com.tpln.message.model.MainMesssage
import com.tpln.message.model.MsgTypeModel
import com.tpln.message.provider.MessageService
import com.tpln.message.viewmodel.MessageViewModel
import com.tpln.mvvm.fragment.UiStateFragment
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.network.entity.Result.Success
import com.tpln.view.adapter.BaseRVSimpleAdapter
import com.tpln.view.theme.ThemeExpandKt
import com.tpln.view.widget.iv.round.RoundImageView
import com.umeng.analytics.MobclickAgent
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

open class CMMessageFragment : UiStateFragment<MsgFragmentMessageBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val mAdapter: BaseRVSimpleAdapter<MainMesssage, MsgItemMainMessageBinding>
      private final get() {
         return this.mAdapter$delegate.getValue() as BaseRVSimpleAdapter<MainMesssage, MsgItemMainMessageBinding>;
      }

   private final val mEmptyFragment: EmptyFragment
      private final get() {
         return this.mEmptyFragment$delegate.getValue() as EmptyFragment;
      }

   private final val mMessageProvider: MessageService?
      private final get() {
         return this.mMessageProvider$delegate.getValue() as MessageService;
      }

   private final val viewModel: MessageViewModel
      private final get() {
         return this.viewModel$delegate.getValue() as MessageViewModel;
      }



   private fun getMessageResource(messageTitle: String): Int {
      var var2: Int;
      if (TextUtils.equals(var1, this.getString(R.string.message_info_sys))) {
         var2 = R.drawable.icon_main_xiaoxi0;
      } else if (TextUtils.equals(var1, this.getString(R.string.message_info_act))) {
         var2 = R.drawable.icon_main_xiaoxi1;
      } else if (TextUtils.equals(var1, this.getString(R.string.message_info_jinbi))) {
         var2 = R.drawable.icon_main_xiaoxi2;
      } else {
         var2 = 0;
      }

      return var2;
   }

   private fun hideEmpty() {
      if (this.isAdded()) {
         try {
            var var1: EmptyFragment = this.getMEmptyFragment();
            var var2: FragmentTransaction = var1.getChildFragmentManager().l();
            var2.r(var1);
            var2.j();
         } catch (Exception var3) {
            var3.printStackTrace();
         }
      }
   }

   @JvmStatic
   fun `initObserve$lambda-2`(var0: CMMessageFragment, var1: Success) {
      Intrinsics.g(var0, "this$0");
      if (var0.isAdded()) {
         var var10: MsgTypeModel = var1.getData() as MsgTypeModel;
         if (var10 != null) {
            var var13: Array<java.lang.String>;
            if (InternationalConfig.getStatus("activityMsg")) {
               var13 = ResourceUtils.getStringArray(R.array.message_array);
            } else {
               var13 = ResourceUtils.getStringArray(R.array.message_array_no_activity);
            }

            var var9: ArrayList = new ArrayList();
            var var11: MainMesssage = new MainMesssage(null, 0, null, null, null, 0, 0, 0, 0, 0, null, 2047, null);
            var var4: Int = 0;
            var var5: java.lang.String;
            if (var13 != null) {
               var5 = var13[0];
            } else {
               var5 = null;
            }

            var11.setTitle(var5);
            var11.setNumCount(var10.getSystemMessage());
            var var3: Int = var11.getNumCount() + 0;
            var var8: java.lang.String = var11.getTitle();
            var5 = var8;
            if (var8 == null) {
               var5 = "";
            }

            var11.setImageResId(var0.getMessageResource(var5));
            var11.setThemeIcon("theme_message_icon_main_xiaoxi0");
            var9.add(var11);
            if (var13 != null) {
               var5 = var13[1];
            } else {
               var5 = null;
            }

            var var2: Int;
            if (Intrinsics.b(var5, var0.getString(R.string.message_info_act))) {
               var2 = var3;
               if (InternationalConfig.getStatus("activityMsg")) {
                  var11 = new MainMesssage(null, 0, null, null, null, 0, 0, 0, 0, 0, null, 2047, null);
                  var11.setTitle(var13[1]);
                  var11.setNumCount(var10.getActivityMessage());
                  var2 = var3 + var11.getNumCount();
                  var8 = var11.getTitle();
                  var5 = var8;
                  if (var8 == null) {
                     var5 = "";
                  }

                  var11.setImageResId(var0.getMessageResource(var5));
                  var11.setThemeIcon("theme_message_icon_icon_main_xiaoxi1");
                  var9.add(var11);
               }
            } else {
               var11 = new MainMesssage(null, 0, null, null, null, 0, 0, 0, 0, 0, null, 2047, null);
               if (var13 != null) {
                  var5 = var13[1];
               } else {
                  var5 = null;
               }

               var11.setTitle(var5);
               var8 = var11.getTitle();
               var5 = var8;
               if (var8 == null) {
                  var5 = "";
               }

               var11.setImageResId(var0.getMessageResource(var5));
               var11.setNumCount(var10.getGoldMessage());
               var11.setThemeIcon("theme_message_icon_main_xiaoxi2");
               var2 = var3 + var11.getNumCount();
               var9.add(var11);
            }

            if (var13 != null) {
               var4 = var13.length;
            }

            var3 = var2;
            if (var4 > 2) {
               var var25: MainMesssage = new MainMesssage(null, 0, null, null, null, 0, 0, 0, 0, 0, null, 2047, null);
               var5 = null;
               if (var13 != null) {
                  var5 = var13[2];
               }

               var25.setTitle(var5);
               var var14: java.lang.String = var25.getTitle();
               if (var14 == null) {
                  var14 = "";
               }

               var25.setImageResId(var0.getMessageResource(var14));
               var25.setNumCount(var10.getGoldMessage());
               var25.setThemeIcon("theme_message_icon_main_xiaoxi2");
               var3 = var2 + var25.getNumCount();
               var9.add(var25);
            }

            var var15: MessageService = var0.getMMessageProvider();
            if (var15 != null) {
               var15.readNun(var3);
            }

            try {
               if (AppManagerKt.isFrenchChannel() || TPSKV.INSTANCE.isSchoolChannel()) {
                  var9.remove(1);
               }
            } catch (Exception var12) {
               var12.printStackTrace();
            }

            var0.getMAdapter().setData(var9);
            var0.hideEmpty();
            if (var0.getMAdapter().getItemCount() == 0) {
               showEmpty$default(var0, R.id.rel_content, -1, var0.getString(R.string.empty_data), 0, 0, 24, null);
            }
         }
      }
   }

   private fun openInteractiveMessage(likeMessage: Int, attentionMessage: Int, influenceMessage: Int) {
      var var4: Bundle = new Bundle();
      var4.putInt("likeMessage", var1);
      var4.putInt("influenceMessage", var3);
      var4.putInt("attentionMessage", var2);
      var4.putInt("fromEnglish", 1);
      var4.putString("token", TPSKV.INSTANCE.getToken());
      var4.putBoolean("isInsure", true);
      ARouter.getInstance().build("/tpmessage/interactivemessage_activity").with(var4).navigation();
   }

   private fun showEmpty(res: Int, bgColor: Int, emptyDesc: String?, emptyType: Int, emptyRes: Int) {
      try {
         if (!this.isAdded()) {
            return;
         }

         if (this.getMEmptyFragment().isAdded()) {
            var var6: FragmentTransaction = this.getChildFragmentManager().l();
            var6.r(this.getMEmptyFragment());
            var6.j();
            this.getChildFragmentManager().d0();
         }

         this.getMEmptyFragment().setEmptyDesc(var2, var3, var4, var5);
         var var8: FragmentTransaction = this.getChildFragmentManager().l();
         var8.s(var1, this.getMEmptyFragment());
         var8.j();
      } catch (Exception var7) {
         var7.printStackTrace();
      }
   }

   open fun `_$_clearFindViewByIdCache`() {
      this._$_findViewCache.clear();
   }

   open fun `_$_findCachedViewById`(var1: Int): View? {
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

   public open fun getLayoutId(): Int {
      return R.layout.msg_fragment_message;
   }

   public open fun initData() {
      this.getViewModel().listUnreadCount();
   }

   public open fun initObserve() {
      this.getViewModel().getUnreadMsgList().observe(this, new com.tpln.message.fragment.a(this));
   }

   public open fun initView() {
      (this.getBinding() as MsgFragmentMessageBinding).recyclerView.setLayoutManager(new LinearLayoutManager(this.getContext()));
      (this.getBinding() as MsgFragmentMessageBinding).recyclerView.setAdapter(this.getMAdapter());
      var var2: RecyclerView = (this.getBinding() as MsgFragmentMessageBinding).recyclerView;
      Intrinsics.f(var2, "binding.recyclerView");
      ThemeExpandKt.setViewThemeIcon$default(var2, "theme_common_icon_bg_personal_cir_list.9", false, false, 6, null);
      var var3: RelativeLayout = (this.getBinding() as MsgFragmentMessageBinding).relContent;
      Intrinsics.f(var3, "binding.relContent");
      ThemeExpandKt.setViewThemeIcon$default(var3, "theme_common_icon_bg_home", false, false, 6, null);
      var var4: RoundImageView = (this.getBinding() as MsgFragmentMessageBinding).ivTitleBg;
      Intrinsics.f(var4, "binding.ivTitleBg");
      ThemeExpandKt.setViewThemeIcon$default(var4, "theme_message_icon_msg_bg_fragment", false, false, 6, null);
   }

   public fun onClickItem(position: Int) {
      var var2: Int;
      var2 = var1;
      label26:
      if (MyUtilsKt.isFastClick()) {
         if (!AppManagerKt.isFrenchChannel()) {
            var2 = var1;
            if (!TPSKV.INSTANCE.isSchoolChannel()) {
               break label26;
            }
         }

         var2 = var1;
         if (var1 == 1) {
            var2 = 2;
         }
      }

      if (InternationalConfig.getStatus("activityMsg")) {
         if (var2 == 2) {
            this.startActivity(new Intent(this.getActivity(), GoldMessageListActivity::class.java));
         } else {
            var var3: Bundle = new Bundle();
            var3.putInt("position", var2);
            var var4: Intent = new Intent(this.getActivity(), MessageListActivity::class.java);
            var4.putExtras(var3);
            this.startActivity(var4);
         }
      } else if (var2 == 1) {
         this.startActivity(new Intent(this.getActivity(), GoldMessageListActivity::class.java));
      } else {
         var var6: Bundle = new Bundle();
         var6.putInt("position", var2);
         var var5: Intent = new Intent(this.getActivity(), MessageListActivity::class.java);
         var5.putExtras(var6);
         this.startActivity(var5);
      }
   }

   public open fun onDestroyView() {
      this.hideEmpty();
      super.onDestroyView();
      this._$_clearFindViewByIdCache();
   }

   public open fun onPause() {
      super.onPause();

      try {
         MobclickAgent.onPageEnd(this.getClass().getSimpleName());
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   public open fun onResume() {
      super.onResume();

      try {
         MobclickAgent.onPageStart(this.getClass().getSimpleName());
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      var var1: MessageService = this.getMMessageProvider();
      if (var1 != null) {
         var1.sendRecommend();
      }
   }

   public open fun resumeRemoteData() {
      super.resumeRemoteData();
      this.getViewModel().listUnreadCount();
   }
}
