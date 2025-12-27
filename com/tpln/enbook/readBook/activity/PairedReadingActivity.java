package com.tpln.enbook.readBook.activity

import androidx.fragment.app.FragmentTransaction
import com.tpln.enbook.R
import com.tpln.enbook.databinding.EnbookActivityPairedReadingBinding
import com.tpln.enbook.databinding.EnbookFragmentGuideVideoBinding
import com.tpln.enbook.readBook.fragment.PairedReadingFragment
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel
import com.tpln.player.ali.utils.AliyunScreenMode
import kotlin.jvm.functions.Function1

class PairedReadingActivity : UiStateActivity<EnbookActivityPairedReadingBinding> {
   public final var mBookId: String
      internal set
   public final var mGuideVideoFragment: PairedReadingFragment?
      internal set
   public final var mPairedVideoId: String = ""
      internal set
   public final var mPairedVideoName: String = ""
      internal set
   public final var mPlayDomainInternation: String
      internal set
   public final var mStudentLevel: Int
      internal set


   private fun showGuideVideoFragment() {
      var var1: PairedReadingFragment = PairedReadingFragment.Companion
         .newInstance(this.mPairedVideoId, this.mPairedVideoName, 2, this.mBookId, this.mPlayDomainInternation);
      this.mGuideVideoFragment = var1;
      if (var1 != null) {
         var1.setCallBack(new Function1<Integer, Unit>(this) {
            final PairedReadingActivity this$0;

            public final void invoke(int var1) {
            }
         });
      }

      var1 = this.mGuideVideoFragment;
      if (this.mGuideVideoFragment != null) {
         var var2: FragmentTransaction = this.getSupportFragmentManager().l();
         var2.b(R.id.contentLayout, var1, "guideVideoActivity");
         var2.j();
      }
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return R.layout.enbook_activity_paired_reading;
   }

   public open fun initData() {
      this.mStudentLevel = this.getIntent().getIntExtra("studentLevel", 0);
      var var3: java.lang.String = this.getIntent().getStringExtra("pairedVideoId");
      var var1: java.lang.String = var3;
      if (var3 == null) {
         var1 = "";
      }

      this.mPairedVideoId = var1;
      var3 = this.getIntent().getStringExtra("pairedVideoName");
      var1 = var3;
      if (var3 == null) {
         var1 = "";
      }

      this.mPairedVideoName = var1;
      var3 = this.getIntent().getStringExtra("bookId");
      var1 = var3;
      if (var3 == null) {
         var1 = "";
      }

      this.mBookId = var1;
      var1 = this.getIntent().getStringExtra("playDomainInternation");
      if (var1 == null) {
         var1 = "";
      }

      this.mPlayDomainInternation = var1;
      this.showGuideVideoFragment();
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   public open fun isKeepScreenOn(): Boolean {
      return true;
   }

   public open fun keepScreenOnSpaceTime(): Long {
      return 3600000L;
   }

   public open fun onBackPressed() {
      var var5: AliyunScreenMode;
      label31: {
         if (this.mGuideVideoFragment != null) {
            var var3: EnbookFragmentGuideVideoBinding = this.mGuideVideoFragment.getBinding() as EnbookFragmentGuideVideoBinding;
            if (var3 != null && var3.videoPlayer != null) {
               var5 = var3.videoPlayer.getScreenMode();
               break label31;
            }
         }

         var5 = null;
      }

      var var1: Boolean;
      if (var5 === AliyunScreenMode.Full) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         if (this.mGuideVideoFragment != null) {
            var var7: EnbookFragmentGuideVideoBinding = this.mGuideVideoFragment.getBinding() as EnbookFragmentGuideVideoBinding;
            if (var7 != null && var7.videoPlayer != null) {
               var7.videoPlayer.changedToPortrait(var1);
            }
         }
      } else {
         super.onBackPressed();
      }
   }
}
