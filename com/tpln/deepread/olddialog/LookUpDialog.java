package com.tpln.deepread.olddialog

import android.content.Context
import android.content.DialogInterface
import android.os.Handler
import android.view.View
import android.view.animation.Animation
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ListView
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.deepread.bean.base.LookUpModel
import com.tpln.deepread.common.adapter.LookUpSentenceAdapter

class LookUpDialog(mContext: Context?) : BaseDialogMoreBt {
   private final val KString: String
   private final val KTypeOne: Int
   private final val KTypeThree: Int
   private final val KTypeTwo: Int
   private final val KWhatOne: Int
   private final val KWhatTwo: Int
   public open val contentViewId: Int
      public open get() {
         return 0;
      }

   private final var mAdapter: LookUpSentenceAdapter?
   private final val mAnimation: Animation?
   private final val mContext: Context?
   private final var mFootView: View?
   private final val mHandler: Handler?
   private final var mHeaderView: View?
   private final val mHornIvs: IntArray
   private final var mIvLoading: ImageView?
   private final var mIvUK: ImageView?
   private final var mIvUS: ImageView?
   private final var mLayoutLoading: LinearLayout?
   private final var mListView: ListView?
   private final var mListener: com.tpln.deepread.olddialog.LookUpDialog.onStatusChangeListener?
   private final var mModel: LookUpModel?
   private final var mTvBtnOne: TextView?
   private final var mTvBtnThree: TextView?
   private final var mTvBtnTwo: TextView?
   private final var mTvError: TextView?
   private final var mTvFive: TextView?
   private final var mTvFootViewWord: TextView?
   private final var mTvFour: TextView?
   private final var mTvOne: TextView?
   private final var mTvThree: TextView?
   private final var mTvTwo: TextView?
   private final var mTvUKPronounceLeft: TextView?
   private final var mTvUKPronounceRight: TextView?
   private final var mTvUSPronounceLeft: TextView?
   private final var mTvUSPronounceRight: TextView?
   private final var mTvWord: TextView?
   private final var position: Int


   @JvmStatic
   fun `setViewsValue$lambda-0`(var0: LookUpDialog, var1: DialogInterface) {
   }

   @JvmStatic
   fun `setViewsValue$lambda-1`(var0: LookUpDialog, var1: DialogInterface) {
   }

   protected override fun dialogShow() {
   }

   public override fun findViews() {
   }

   public override fun initData() {
   }

   public fun notifyData(position: Int) {
   }

   @SensorsDataInstrumented
   public override fun onClick(v: View) {
   }

   public fun setBtnStatus(tvView: TextView?, vararg tvs: TextView) {
   }

   public fun setData(model: LookUpModel) {
   }

   public fun setError(error: String?) {
   }

   public fun setHornImg(iv: ImageView?, what: Int) {
   }

   public fun setOnStatusChangeListener(listener: com.tpln.deepread.olddialog.LookUpDialog.onStatusChangeListener?) {
   }

   public override fun setViewsValue() {
   }

   public fun showDict() {
   }

   interface onStatusChangeListener {
      public abstract fun cancel() {
      }
   }
}
