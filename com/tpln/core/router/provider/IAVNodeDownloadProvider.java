package com.tpln.core.router.provider

import com.alibaba.android.arouter.facade.template.IProvider

interface IAVNodeDownloadProvider : IProvider {
   public abstract fun downloadResAndCallback(audioVisualEpisodeId: Long, jsonArrayStr: String?) {
   }

   public abstract fun getDownloadResourceList(audioVisualEpisodeId: Long, jsonArrayStr: String?): String {
   }

   public abstract fun getJsonArrayByNodeNames(nodeNameJsonStr: String): String {
   }

   public abstract fun getResExistsByAbsPath(fileAbsPath: String): Boolean {
   }

   public abstract fun getResPathByName(audioVisualEpisodeId: Long, jsonStr: String?): String {
   }

   public abstract fun preloadResInvalid(audioVisualEpisodeId: Long, jsonStr: String?) {
   }

   public abstract fun stopAvPartDownloadService() {
   }
}
