package com.tope365.readapp.maincomponent.ui.activity

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.view.View
import android.widget.LinearLayout
import com.alibaba.android.arouter.facade.annotation.Route
import com.readapp.basecommon.AppConstant
import com.tpln.core.exts.FileExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.utils.AppManagerKt
import com.tpln.core.utils.L
import com.tpln.core.utils.ResourceUtils
import com.tpln.core.utils.download.DownloadUnZipUtil
import com.tpln.enbook.chinese2Eng.activity.Chinese2EngActivity
import com.tpln.mvvm.activity.StateLessActivity
import com.tpln.refactor.R.layout
import com.tpln.refactor.R.string
import com.tpln.refactor.databinding.ActivityListeningToMeaningHomeBinding
import com.tpln.view.dialog.BaseLoadingDialog
import kotlin.jvm.functions.Function1
import org.jetbrains.annotations.NotNull

@Route(name = "视听-识音知意", path = "/maincomponent/av/listeningToMeaning")
class ListeningToMeaningHomeActivity : StateLessActivity<ActivityListeningToMeaningHomeBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var baseLoadingDialog: BaseLoadingDialog?
   private final var bookId: String?
   private final var bookPath: String?
   private final var bookPwd: String?
   private final var bookVersion: Int?
   private final var downPath: String?
   private final var handler: Handler
   private final var isAvGame: Int
   private final var mResourceType: Int?
   private final var mSeasonId: String?
   private final var mSeasonName: String?
   private final var mSeriesName: String?
   private final var mShowSkipGuide: Boolean?
   private final var mSingleSkip: Int?
   private final var mSkipAll: Int?
   private final var optionType: Int?


   private fun downloadTransBook() {
      (this.getBinding() as ActivityListeningToMeaningHomeBinding).bookFragmentLlNetError.setVisibility(8);
      this.handler.sendEmptyMessage(1);
      var var1: java.lang.String;
      if (AppManagerKt.isIEnglish()) {
         var1 = AppConstant.GLocalReadDataPath;
      } else {
         var1 = AppConstant.GLocalReadDataTrans;
      }

      FileExtsKt.deleteFiles(var1);
      var var5: DownloadUnZipUtil = new DownloadUnZipUtil();
      var1 = this.downPath;
      if (this.downPath == null) {
         var1 = "";
      }

      var var7: java.lang.String = this.bookPwd;
      if (this.bookPwd == null) {
         var7 = "";
      }

      var var8: java.lang.String = this.bookPath;
      if (this.bookPath == null) {
         var8 = "";
      }

      var5.downloadUnZipToString(var1, var7, var8, "translation.json", new Function1<Integer, Unit>(this) {
         final ListeningToMeaningHomeActivity this$0;

         public final void invoke(int var1) {
         }
      }, new Function1<java.lang.String, Unit>(this) {
         final ListeningToMeaningHomeActivity this$0;

         public final void invoke(@NotNull java.lang.String var1) {
         }
      }, new Function1<java.lang.String, Unit>(this) {
         final ListeningToMeaningHomeActivity this$0;

         public final void invoke(@NotNull java.lang.String var1) {
         }
      });
   }

   private fun showLoadDialog(string: String) {
      if (this.baseLoadingDialog == null) {
         this.baseLoadingDialog = new BaseLoadingDialog(this);
      }

      var var2: Boolean = true;
      if (this.baseLoadingDialog == null || !this.baseLoadingDialog.isShowing()) {
         var2 = false;
      }

      if (var2) {
         if (this.baseLoadingDialog != null) {
            this.baseLoadingDialog.updateText(var1);
         }
      } else if (this.baseLoadingDialog != null) {
         this.baseLoadingDialog.show(var1, false);
      }
   }

   private fun toChinese2English() {
      var var8: Intent = new Intent(this, Chinese2EngActivity::class.java);
      var var7: Bundle = new Bundle();
      var7.putString("EnBook_bookId", this.bookId);
      var7.putString("EnBook_bookPath", this.bookPath);
      var7.putString("EnBook_av_seasonId", this.mSeasonId);
      var7.putString("EnBook_av_seasonName", this.mSeasonName);
      var7.putString("EnBook_av_seriesName", this.mSeriesName);
      var var1: Int;
      if (this.mResourceType != null) {
         var1 = this.mResourceType;
      } else {
         var1 = 2;
      }

      var7.putInt("EnBook_av_resourceType", var1);
      var1 = 2;
      if (this.optionType != null) {
         var1 = this.optionType;
      }

      var7.putInt("EnBook_optionType", var1);
      var var6: java.lang.String = this.getIntent().getStringExtra("Enbook_av_senIndex");
      var var13: java.lang.String = var6;
      if (var6 == null) {
         var13 = "";
      }

      var7.putString("Enbook_av_senIndex", var13);
      var7.putInt("isAvGame", this.isAvGame);
      var var3: Boolean = false;
      if (this.mSingleSkip != null) {
         var1 = this.mSingleSkip;
      } else {
         var1 = 0;
      }

      var7.putInt("singleSkip", var1);
      if (this.mSkipAll != null) {
         var1 = this.mSkipAll;
      } else {
         var1 = 0;
      }

      var7.putInt("skipAll", var1);
      if (this.mShowSkipGuide != null) {
         var3 = this.mShowSkipGuide;
      }

      var7.putBoolean("showSkipGuide", var3);
      var13 = this.getIntent().getStringExtra("fromPackage");
      if (var13 == null) {
         var13 = "";
      }

      var7.putString("fromPackage", var13);
      var8.putExtras(var7);
      this.startActivity(var8);
      this.finish();
   }

   private fun updateProgressDialog(progress: Int) {
      var var2: Boolean = true;
      if (this.baseLoadingDialog == null || !this.baseLoadingDialog.isShowing()) {
         var2 = false;
      }

      if (var2) {
         var var5: BaseLoadingDialog = this.baseLoadingDialog;
         if (this.baseLoadingDialog != null) {
            var var4: StringBuilder = new StringBuilder();
            var4.append(ResourceUtils.getString(string.loading_resources_tip));
            var4.append(var1);
            var4.append('%');
            var5.updateText(var4.toString());
         }
      }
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

   public open fun getLayoutId(): Int {
      return layout.activity_listening_to_meaning_home;
   }

   public open fun initArgus() {
      super.initArgus();
      var var1: Bundle = this.getIntent().getExtras();
      var var4: java.lang.String;
      if (var1 != null) {
         var4 = var1.getString("downPath");
      } else {
         var4 = null;
      }

      this.downPath = var4;
      var1 = this.getIntent().getExtras();
      var var6: java.lang.String;
      if (var1 != null) {
         var6 = var1.getString("bookId");
      } else {
         var6 = null;
      }

      this.bookId = var6;
      var1 = this.getIntent().getExtras();
      var var8: Int;
      if (var1 != null) {
         var8 = var1.getInt("bookVersion");
      } else {
         var8 = null;
      }

      this.bookVersion = var8;
      var1 = this.getIntent().getExtras();
      var var10: java.lang.String;
      if (var1 != null) {
         var10 = var1.getString("bookPwd");
      } else {
         var10 = null;
      }

      this.bookPwd = var10;
      var1 = this.getIntent().getExtras();
      var var12: Int;
      if (var1 != null) {
         var12 = var1.getInt("optionType");
      } else {
         var12 = null;
      }

      this.optionType = var12;
      var1 = this.getIntent().getExtras();
      var var14: java.lang.String;
      if (var1 != null) {
         var14 = var1.getString("EnBook_av_seasonId");
      } else {
         var14 = null;
      }

      this.mSeasonId = var14;
      var1 = this.getIntent().getExtras();
      var var16: java.lang.String;
      if (var1 != null) {
         var16 = var1.getString("EnBook_av_seasonName");
      } else {
         var16 = null;
      }

      this.mSeasonName = var16;
      var1 = this.getIntent().getExtras();
      var var18: java.lang.String;
      if (var1 != null) {
         var18 = var1.getString("EnBook_av_seriesName");
      } else {
         var18 = null;
      }

      this.mSeriesName = var18;
      var1 = this.getIntent().getExtras();
      var var20: Int;
      if (var1 != null) {
         var20 = var1.getInt("EnBook_av_resourceType");
      } else {
         var20 = null;
      }

      this.mResourceType = var20;
      var var3: StringBuilder = new StringBuilder();
      var var21: java.lang.String;
      if (AppManagerKt.isIEnglish()) {
         var21 = AppConstant.GLocalReadDataPath;
      } else {
         var21 = AppConstant.GLocalReadDataTrans;
      }

      var3.append(var21);
      var3.append(this.bookId);
      var3.append('-');
      var3.append(this.bookVersion);
      var3.append('/');
      this.bookPath = var3.toString();
      var1 = this.getIntent().getExtras();
      var var23: Int;
      if (var1 != null) {
         var23 = var1.getInt("singleSkip");
      } else {
         var23 = null;
      }

      this.mSingleSkip = var23;
      var1 = this.getIntent().getExtras();
      var var25: Int;
      if (var1 != null) {
         var25 = var1.getInt("skipAll");
      } else {
         var25 = null;
      }

      this.mSkipAll = var25;
      var var28: Bundle = this.getIntent().getExtras();
      var var26: java.lang.Boolean = null;
      if (var28 != null) {
         var26 = var28.getBoolean("showSkipGuide");
      }

      this.mShowSkipGuide = var26;
      var var27: StringBuilder = new StringBuilder();
      var27.append("downPath: ");
      var27.append(this.downPath);
      var27.append(" -- bookId: ");
      var27.append(this.bookId);
      var27.append(" -- bookVersion: ");
      var27.append(this.bookVersion);
      var27.append(" -- bookPwd: ");
      var27.append(this.bookPwd);
      var27.append(" -- isAvGame: ");
      var27.append(this.isAvGame);
      var27.append(" -- optionType: ");
      var27.append(this.optionType);
      var27.append(" -- bookPath: ");
      var27.append(this.bookPath);
      L.i(var27.toString());
   }

   public open fun initData() {
      this.downloadTransBook();
   }

   public open fun initObserve() {
   }

   public open fun initView() {
      ViewKt.clickDelay$default((this.getBinding() as ActivityListeningToMeaningHomeBinding).bookFragmentLlNetError, new Function1<LinearLayout, Unit>(this) {
         final ListeningToMeaningHomeActivity this$0;

         public final void invoke(@NotNull LinearLayout var1) {
         }
      }, 0, 0, false, 14, null);
   }

   protected open fun onDestroy() {
      super.onDestroy();
      this.getMHandler().removeCallbacksAndMessages(null);
   }

   protected open fun onPause() {
      super.onPause();
      if (this.baseLoadingDialog != null) {
         this.baseLoadingDialog.dismiss();
      }
   }
}
