package com.tpln.core.utils.download

enum class DownloadState {
   @JvmStatic
   DOING(1, "进行中"),
   @JvmStatic
   DONE(2, "已完成"),
   @JvmStatic
   PAUSE(3, "已暂停"),
   @JvmStatic
   RETRY(4, "待重试"),
   @JvmStatic
   TO_BE_STARTED(0, "未开始");
   @JvmStatic
   private DownloadState[] $VALUES = $values();

}
