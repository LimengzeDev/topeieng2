package com.tpln.dub.video.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.View
import android.view.animation.Animation
import android.widget.ImageView
import android.widget.ListView
import android.widget.ProgressBar
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.book.adapter.BaseHolder
import com.tpln.dub.book.adapter.BasicListAdapter
import com.tpln.dub.video.adapter.holder.SpokenIpeiyinListHolder
import com.tpln.dub.video.model.SpokenIpeiyinModel
import com.tpln.dub.video.model.SpokenIpeiyinModel.SentenceListBean
import java.util.ArrayList

class SpokenIpeiyinAdapter(context: Context, list: List<SentenceListBean?>?, bookPath: String) : BasicListAdapter<SpokenIpeiyinModel.SentenceListBean> {
   private final val bookPath: String
   private final var ivPlayRecordHalo: ImageView?
   public final var listIsHighScore: ArrayList<Boolean>
      internal set
   public final var listener: com.tpln.dub.video.adapter.SpokenIpeiyinAdapter.onClickListener?
      internal set
   private final var playRecordAnimation: Animation?


   private fun checkHasFile(position: Int): Boolean {
      return false;
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-1`(var0: SpokenIpeiyinAdapter, var1: SpokenIpeiyinListHolder, var2: Int, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-2`(var0: SpokenIpeiyinAdapter, var1: Int, var2: SpokenIpeiyinListHolder, var3: View) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `fillData$lambda-3`(var0: SpokenIpeiyinAdapter, var1: SpokenIpeiyinListHolder, var2: Int, var3: View) {
   }

   public fun canclePlayRecordAnimation() {
   }

   @SuppressLint(["SetTextI18n"])
   protected open fun fillData(baseHolder: BaseHolder?, item: SentenceListBean?, position: Int) {
   }

   protected override fun getHolder(convertView: View?): BaseHolder? {
      return null;
   }

   protected override fun setItemXML(): Int {
      return 0;
   }

   public fun updateSingleRow(listView: ListView?, id: Int): View? {
      return null;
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
