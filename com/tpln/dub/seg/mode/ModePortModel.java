package com.tpln.dub.seg.mode

import java.io.Serializable

class ModePortModel(index: Int, name: String?, clickable: Boolean) : Serializable {
   public final var clickable: Boolean
      internal set
   public final var index: Int
      internal set
   public final var name: String?
      internal set

}
