package com.tpln.dub.seg.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.animation.Animation
import android.widget.ImageView
import android.widget.ListView
import android.widget.ProgressBar
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.book.adapter.BasicListAdapter
import com.tpln.dub.seg.mode.DubSegStatisticsBean
import com.tpln.dub.seg.mode.SegItemViewBean

class DubSegAdapter(context: Context, list: List<SegItemViewBean>?, bookPath: String) : BasicListAdapter<SegItemViewBean> {
   @JvmStatic
   public DubSegAdapter.Companion Companion = new DubSegAdapter.Companion(null);
   @JvmStatic
   private int VIEWTYPE_COUNT = 3;
   @JvmStatic
   private int VIEWTYPE_MORE = 2;
   @JvmStatic
   private int VIEWTYPE_NO_TARGET = 1;
   @JvmStatic
   private int VIEWTYPE_TARGET = 0;

   private final val bookPath: String
   private final var ivPlayRecordHalo: ImageView?
   public final var listener: com.tpln.dub.seg.adapter.DubSegAdapter.onClickListener?
      internal set
   private final val mInflater: LayoutInflater?
   private final val pageSize: Int
   private final var playRecordAnimation: Animation?
   public final var staList: MutableList<DubSegStatisticsBean>?
      internal set
   public final var targetTotal: Int
      internal set


   private fun checkHasFile(position: Int): Boolean {
      return false;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-1`(var0: DubSegAdapter, var1: BaseHolder, var2: Int, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-2`(var0: DubSegAdapter, var1: Int, var2: BaseHolder, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-3`(var0: DubSegAdapter, var1: BaseHolder, var2: Int, var3: View) {
   }

   private fun getHolder(convertView: View, viewType: Int): BaseHolder {
      return null;
   }

   private fun setItemXML(viewType: Int): Int {
      return 0;
   }

   public fun addInfoList(list: MutableList<SegItemViewBean>?, staList: MutableList<DubSegStatisticsBean>, sentenceNum: Int) {
   }

   public fun canclePlayRecordAnimation() {
   }

   @SuppressLint(["SetTextI18n"])
   protected open fun fillData(baseHolder: BaseHolder?, item: SegItemViewBean, position: Int) {
   }

   public override fun getCount(): Int {
      return 0;
   }

   protected override fun getHolder(convertView: View?): BaseHolder? {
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
      return 3;
   }

   protected override fun setItemXML(): Int {
      return 0;
   }

   public fun updateSingleRow(listView: ListView?, id: Int): View? {
      return null;
   }

   companion object Companion private constructor() {
      private const val VIEWTYPE_COUNT: Int
      private const val VIEWTYPE_MORE: Int
      private const val VIEWTYPE_NO_TARGET: Int
      private const val VIEWTYPE_TARGET: Int

   }

   class DubSegNoTargetHolder(rootView: View) : BaseHolder {
      public final var tvEn: TextView
         private set

   }

   class DubSegTargetHolder(rootView: View) : BaseHolder {
      public final var ivPlay: ImageView
         private set
      public final var ivPlayRecord: ImageView
         private set
      public final var ivPlayRecordHalo: ImageView
         private set
      public final var ivRecord: ImageView
         private set
      public final var ivRecordHalo: ImageView
         private set
      public final var ivSkip: ImageView
         private set
      public final var pbRecord: ProgressBar
         private set
      public final var tvDuration: TextView
         private set
      public final var tvEn: TextView
         private set
      public final var tvLowScore: TextView
         private set
      public final var tvPosition: TextView
         private set

   }

   interface onClickListener {
      public abstract fun play(v: View?, position: Int) {
      }

      public abstract fun playback(v: View?, position: Int, path: String?, ivPlayRecord: ImageView?): Boolean {
      }

      public abstract fun record(v: View?, position: Int, progressBar: ProgressBar?, ivButton: ImageView?, ivRecordHalo: ImageView?): Boolean {
      }
   }
}
