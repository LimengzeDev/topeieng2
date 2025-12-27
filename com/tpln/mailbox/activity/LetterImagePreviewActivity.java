package com.tpln.mailbox.activity

import android.content.Intent
import android.view.View
import android.view.View.OnClickListener
import com.alibaba.android.arouter.facade.annotation.Route
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.mailbox.databinding.LetterActivityImagePreviewBinding
import com.tpln.mvvm.activity.UiStateActivity
import com.tpln.mvvm.viewmodel.BaseViewModel

@Route(name = "图片预览", path = "/letterbox/mail/image_preview")
class LetterImagePreviewActivity : UiStateActivity<LetterActivityImagePreviewBinding> {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final val imagePath: String
      private final get() {
         return null;
      }

   private final val isEdit: Boolean
      private final get() {
         return false;
      }

   private final val mOnClickListener: OnClickListener
   private final var newImagePath: String


   @SensorsDataInstrumented
   @JvmStatic
   fun `mOnClickListener$lambda-1`(var0: LetterImagePreviewActivity, var1: View) {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public open fun bindVm(): BaseViewModel? {
      return null;
   }

   public open fun getLayoutId(): Int {
      return 0;
   }

   public fun init() {
   }

   public open fun initData() {
   }

   public open fun initObserve() {
   }

   public open fun initView() {
   }

   protected open fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
   }
}
