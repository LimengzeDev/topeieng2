package com.tpln.dub.seg.mode

import java.io.Serializable

class RoleSegSentenceList : Serializable {
   public final var roleName: String?
      internal set
   public final var sentenceInfo: TargetSegSentenceList?
      internal set

}
