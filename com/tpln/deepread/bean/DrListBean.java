package com.tpln.deepread.bean

import java.util.ArrayList

class DrListBean(bookLevel: Int, detailReadBookInfoVOList: ArrayList<IntensiveMessageVo>?, throughStatus: Int, lockStatus: Int?) {
   public final var bookLevel: Int
      internal set
   public final var detailReadBookInfoVOList: ArrayList<IntensiveMessageVo>?
      internal set
   public final var lockStatus: Int?
      internal set
   public final var throughStatus: Int
      internal set

   fun DrListBean() {
   }

}
