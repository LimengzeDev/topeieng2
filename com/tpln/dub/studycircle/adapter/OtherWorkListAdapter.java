package com.tpln.dub.studycircle.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.book.adapter.BasicListAdapter
import com.tpln.dub.studycircle.adapter.holder.WorkListTopHolder
import com.tpln.dub.studycircle.adapter.holder.WorkListTopHolder.OnSpecialClickListener
import com.tpln.dub.studycircle.model.EBookSepicallModel
import com.tpln.dub.studycircle.model.EbookBookListPublishModel
import com.tpln.dub.view.PeiYinTabView.ITabViewSelect

class OtherWorkListAdapter(context: Context, list: List<EbookBookListPublishModel?>?, ebookType: Int, mCanMore: Boolean)
   : BasicListAdapter<EbookBookListPublishModel> {
   @JvmStatic
   public OtherWorkListAdapter.Companion Companion = new OtherWorkListAdapter.Companion(null);
   @JvmStatic
   public int HEADS_COUNT = 2;
   @JvmStatic
   private int VIEWTYPE_COUNT = 4;
   @JvmStatic
   private int VIEWTYPE_MORE = 3;
   @JvmStatic
   private int VIEWTYPE_SECOND = 1;
   @JvmStatic
   private int VIEWTYPE_TOP = 0;
   @JvmStatic
   private int VIEWTYPE_VIEW = 2;

   private final val ebookType: Int
   private final var isPublish: Boolean
   private final var listener: com.tpln.dub.studycircle.adapter.OtherWorkListAdapter.onClickListener?
   private final val mCanMore: Boolean
   private final val mInflater: LayoutInflater?
   private final var mItemListener: com.tpln.dub.studycircle.adapter.OtherWorkListAdapter.OnItemClickListener?
   private final var mListener: OnSpecialClickListener?
   private final var mPublishListener: ITabViewSelect?
   private final var mSortListener: ITabViewSelect?
   private final var mTopHolder: WorkListTopHolder?
   private final val pageSize: Int
   public final var top: List<EBookSepicallModel>?
      private set


   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-0`(var0: OtherWorkListAdapter, var1: EbookBookListPublishModel, var2: Int, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-1`(var0: OtherWorkListAdapter, var1: EbookBookListPublishModel, var2: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-2`(var0: OtherWorkListAdapter, var1: EbookBookListPublishModel, var2: Int, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-3`(var0: OtherWorkListAdapter, var1: EbookBookListPublishModel, var2: View) {
   }

   private fun getHolder(convertView: View, viewType: Int): BaseHolder? {
      return null;
   }

   private fun setItemXML(viewType: Int): Int {
      return 0;
   }

   @SuppressLint(["SetTextI18n"])
   protected open fun fillData(baseHolder: BaseHolder?, item: EbookBookListPublishModel?, position: Int) {
   }

   public override fun getCount(): Int {
      return 0;
   }

   protected override fun getHolder(convertView: View?): BaseHolder? {
      return null;
   }

   public open fun getItem(position: Int): EbookBookListPublishModel? {
      return null;
   }

   public override fun getItemViewType(position: Int): Int {
      return 0;
   }

   @SuppressLint(["InflateParams"])
   public override fun getView(position: Int, convertView1: View?, parent: ViewGroup?): View {
      return null;
   }

   public override fun getViewTypeCount(): Int {
      return 4;
   }

   protected override fun setItemXML(): Int {
      return 0;
   }

   public fun setOnClickListener(listener: com.tpln.dub.studycircle.adapter.OtherWorkListAdapter.onClickListener?) {
   }

   public fun setOnItemClickListener(listener: com.tpln.dub.studycircle.adapter.OtherWorkListAdapter.OnItemClickListener?) {
   }

   public fun setSepcialListener(listener: OnSpecialClickListener?) {
   }

   public fun setSortListener(sortListener: ITabViewSelect?) {
   }

   public fun setTopMode(top: List<EBookSepicallModel>?) {
   }

   companion object Companion private constructor() {
      public const val HEADS_COUNT: Int
      private const val VIEWTYPE_COUNT: Int
      private const val VIEWTYPE_MORE: Int
      private const val VIEWTYPE_SECOND: Int
      private const val VIEWTYPE_TOP: Int
      private const val VIEWTYPE_VIEW: Int

   }

   interface OnItemClickListener {
      public abstract fun toDetailPage(model: EbookBookListPublishModel?) {
      }
   }

   interface onClickListener {
      public abstract fun showPopWindow(studentEbookID: String?, position: Int) {
      }
   }
}
