package com.tpln.dub.studycircle.model

import com.tpln.dub.book.model.DubSecLevelForListBaseResponse
import java.util.ArrayList

class EbookFavouriteListData : DubSecLevelForListBaseResponse {
   public final var records: ArrayList<EbookFavouriteListModel>?
      internal set

}
