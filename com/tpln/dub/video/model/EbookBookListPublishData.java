package com.tpln.dub.video.model

import com.tpln.dub.book.model.DubSecLevelForListBaseResponse
import com.tpln.dub.studycircle.model.EbookBookListPublishModel
import java.util.ArrayList

class EbookBookListPublishData : DubSecLevelForListBaseResponse {
   public final var records: ArrayList<EbookBookListPublishModel>?
      internal set

}
