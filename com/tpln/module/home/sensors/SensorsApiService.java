package com.tpln.module.home.sensors

import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface SensorsApiService {
   @POST("english-audio-visual-web/studentAudioVisual/getStudentBurialPoint")
   public abstract suspend fun getStudentBurialPoint(audioVisualVersion: String, body: RequestBody): BaseModel<Map<String, Any?>> {
   }
}
