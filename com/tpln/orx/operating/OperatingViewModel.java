package com.tpln.orx.operating

import com.tpln.mvvm.viewmodel.PageViewModel
import com.tpln.network.entity.Result
import com.tpln.orx.operating.bean.OperatingActivitiesItem
import com.tpln.orx.operating.net.OperatingRepository
import com.tpln.orx.race.bean.GameModel
import com.tpln.orx.race.net.RaceRepository
import okhttp3.RequestBody

class OperatingViewModel(repository: OperatingRepository, raceRepository: RaceRepository) : PageViewModel<java.util.List<? extends OperatingActivitiesItem>> {
   private final val emptyDrawable: Int?
   private final val emptyText: Int?
   private final val raceRepository: RaceRepository
   private final val repository: OperatingRepository

   fun OperatingViewModel() {
   }


   public fun getETPStatus(back: (GameModel?) -> Unit) {
   }

   public override fun getPageSize(): Int {
      return 0;
   }

   public override suspend fun remoteApiByPost(requestBody: RequestBody): Result<List<OperatingActivitiesItem>> {
      return null;
   }
}
