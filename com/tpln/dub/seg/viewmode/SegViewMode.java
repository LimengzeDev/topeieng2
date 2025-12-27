package com.tpln.dub.seg.viewmode

import androidx.lifecycle.LiveData
import com.tpln.dub.seg.mode.SegDubResModel
import com.tpln.dub.seg.mode.SettlementReadingResultModel
import com.tpln.dub.video.net.VideoRepository
import com.tpln.dub.video.viewmode.VideoViewMode
import com.tpln.network.entity.Result

class SegViewMode(videoRepository: VideoRepository) : VideoViewMode {
   @JvmStatic
   public SegViewMode.Companion Companion = new SegViewMode.Companion(null);
   @JvmStatic
   public java.lang.String GET_SEGMENT_BYID = "getSegmentById";

   private final val videoRepository: VideoRepository

   fun SegViewMode() {
   }


   public fun getSegmentById(segmentId: String?) {
   }

   public fun getSegmentByIdData(): LiveData<Result<SegDubResModel>> {
      return null;
   }

   public fun readingOperationData(): LiveData<Result<SettlementReadingResultModel>> {
      return null;
   }

   companion object Companion private constructor() {
      public const val GET_SEGMENT_BYID: String

   }
}
