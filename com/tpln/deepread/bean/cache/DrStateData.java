package com.tpln.deepread.bean.cache

import com.tpln.deepread.bean.StateAnswer

class DrStateData {
   public final var bookID: String?
      internal set
   public final var stateAnswers: MutableList<StateAnswer>?
      internal set
   public final var videoTotalDuration: Long
      internal set

}
