package com.tpln.module.devLog.xsengine

import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result

class LogRepository : BaseRepository<LogNetService> {
   public suspend fun uploadAuth(): Result<UploadAuthBean> {
      return null;
   }
}
