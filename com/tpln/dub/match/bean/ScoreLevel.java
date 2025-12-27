package com.tpln.dub.match.bean

import java.io.Serializable

class ScoreLevel(avaCode: Int) : Serializable {
   public final val avaCode: Int
   public final lateinit var hintMsg: String
      internal set
   public final var levelIcon: Int?
      internal set
   public final lateinit var scoreLevel: String
      internal set

}
