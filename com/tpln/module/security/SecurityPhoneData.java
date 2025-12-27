package com.tpln.module.security

import com.readapp.basecommon.utils.bean.RegionCountryBean
import java.io.Serializable

class SecurityPhoneData : Serializable {
   public final var current: String?
      internal set
   public final var hitCount: Boolean
      internal set
   public final var pages: String?
      internal set
   public final var records: MutableList<RegionCountryBean?>?
      internal set
   public final var searchCount: Boolean
      internal set
   public final var size: String?
      internal set
   public final var total: Int
      internal set

}
