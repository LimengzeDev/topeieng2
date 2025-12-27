package com.tpln.dub.utils

import com.tpln.core.router.provider.DubProvider

object WebUrlConfigUtil private constructor() {
   @JvmStatic
   public WebUrlConfigUtil INSTANCE = new WebUrlConfigUtil();

   private final var requesting: Boolean


   public fun getWebUrlConfig(dubProvider: DubProvider?, webUrlCallback: ((WebUrlBean?) -> Unit)?) {
   }
}
