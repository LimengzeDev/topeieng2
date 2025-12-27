package com.tpln.module.etp

import com.tpln.classwork.entities.StuTaskDetail
import com.tpln.classwork.entities.StudentTaskResponse
import com.tpln.network.entity.BaseModel
import okhttp3.RequestBody
import retrofit2.http.POST

interface ETPApiService {
   @POST("/english-book-web/studentTask/list")
   public abstract suspend fun getStudentTask(requestBody: RequestBody): BaseModel<StudentTaskResponse> {
   }

   @POST("/english-book-web/studentTask/get")
   public abstract suspend fun getStudentTaskDetail(requestBody: RequestBody): BaseModel<StuTaskDetail> {
   }
}
