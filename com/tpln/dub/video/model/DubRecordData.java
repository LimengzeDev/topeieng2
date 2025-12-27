package com.tpln.dub.video.model

import com.tpln.dub.book.model.DubStatisticsBean
import java.io.Serializable

class DubRecordData : Serializable {
   public final val recordList: MutableList<DubStatisticsBean>

}
