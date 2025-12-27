package com.tpln.dub.match.net

import com.tpln.dub.match.bean.GameModel
import com.tpln.mvvm.repo.BaseRepository
import com.tpln.network.entity.Result

object VprRepository private constructor() : BaseRepository<MatchApiService> {
   @JvmStatic
   public VprRepository INSTANCE = new VprRepository();


   public suspend fun getRaceInfo(): Result<GameModel> {
      return null;
   }
}
