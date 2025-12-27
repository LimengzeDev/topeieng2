package com.tpln.module.message;

import com.readapp.basecommonnet.retrofit.BaseModel;
import com.readapp.basecommonnet.retrofit.newModel.DayInfoModel;
import com.readapp.basecommonnet.retrofit.newModel.DrOptionBookDetail;
import com.readapp.basecommonnet.retrofit.newModel.FavoriteModel;
import com.readapp.basecommonnet.retrofit.newModel.FavoriteSentenceModel;
import com.readapp.basecommonnet.retrofit.newModel.InfoData;
import com.readapp.basecommonnet.retrofit.newModel.InsertModel;
import com.readapp.basecommonnet.retrofit.newModel.LableEditEntityModel;
import com.readapp.basecommonnet.retrofit.newModel.SentenceDetailModel;
import com.readapp.basecommonnet.retrofit.newModel.StudentSentenceTagModel;
import com.readapp.basecommonnet.retrofit.newModel.UserInfoModel;
import io.reactivex.Observable;
import okhttp3.RequestBody;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Url;

public interface SplitRequestService {
   @POST("/english-book-web/studentFavoriteSentence/update")
   Observable<BaseModel> addSentenceTags(@Body RequestBody var1);

   @POST("/english-book-web/dayExercise/list")
   Observable<BaseModel<DayInfoModel>> dayExerciseList(@Body RequestBody var1);

   @POST("/english-book-web/dayRead/list")
   Observable<BaseModel<DayInfoModel>> dayReadList(@Body RequestBody var1);

   @POST("/english-book-web/dayItem/getDayItem")
   Observable<BaseModel<InfoData>> dayRealExamList(@Body RequestBody var1);

   @POST("/english-book-web/studentFavoriteBook/list")
   Observable<BaseModel<FavoriteModel>> favoriteBookList(@Body RequestBody var1);

   @POST("/tope-student-web/studentAccount/getByLoginName")
   Observable<BaseModel> getCheckLoginName(@Body RequestBody var1);

   @POST("/english-book-web/intensiveBook/getByIntensiveBookId/{intensiveBookId}")
   Observable<BaseModel<DrOptionBookDetail>> getOptionBookDetail(@Path("intensiveBookId") String var1);

   @POST("/english-book-web/monthExercise/list")
   Observable<BaseModel<DayInfoModel>> monthExerciseList(@Body RequestBody var1);

   @POST("/english-book-web/monthRead/list")
   Observable<BaseModel<DayInfoModel>> monthReadList(@Body RequestBody var1);

   @POST("/english-book-web/monthItem/getMonthItem")
   Observable<BaseModel<InfoData>> monthRealExamList(@Body RequestBody var1);

   @POST("/english-book-web/studentSentenceTag/addTagSen")
   Observable<BaseModel> postSentenceTagAdd(@Body RequestBody var1);

   @POST
   Observable<BaseModel> postSentenceTagEdit(@Url String var1, @Body RequestBody var2);

   @POST("/english-oral-web/studentFavoriteOral/list")
   Observable<BaseModel<FavoriteModel>> postStudentFavoriteOralList(@Body RequestBody var1);

   @POST("/english-oral-web/studentOral/getByStudentId")
   Observable<BaseModel<UserInfoModel>> postStudentOralGetByStudentId(@Body RequestBody var1);

   @POST("/english-oral-web/weekOral/list")
   Observable<BaseModel> postWeekOralList(@Body RequestBody var1);

   @POST("/english-book-web/pushBook/insertTreasure")
   Observable<BaseModel<InsertModel>> pushBookInsert(@Body RequestBody var1);

   @POST("/english-book-web/studentAnswerPaper/list")
   Observable<BaseModel<SentenceDetailModel>> studentAnswerPaperList(@Body RequestBody var1);

   @POST("/english-book-web/studentExercise/getByStudentId")
   Observable<BaseModel<UserInfoModel>> studentExerciseGetByStudentId(@Body RequestBody var1);

   @POST("/english-book-web/studentFavoriteBook/delete")
   Observable<BaseModel> studentFavoriteBookDelete(@Body RequestBody var1);

   @POST("/english-oral-web/studentFavoriteOral/delete")
   Observable<BaseModel> studentFavoriteOralDelete(@Body RequestBody var1);

   @POST("/english-book-web/studentFavoriteSentence/delete")
   Observable<BaseModel> studentFavoriteSentenceDelete(@Body RequestBody var1);

   @POST("/english-book-web/studentFavoriteSentence/edit")
   Observable<BaseModel<LableEditEntityModel>> studentFavoriteSentenceEdit(@Body RequestBody var1);

   @POST("/english-book-web/studentFavoriteSentence/list")
   Observable<BaseModel<FavoriteSentenceModel>> studentFavoriteSentenceList(@Body RequestBody var1);

   @POST("/english-book-web/studentRead/getByStudentId")
   Observable<BaseModel<UserInfoModel>> studentReadGetByStudentId(@Body RequestBody var1);

   @POST("/english-book-web/studentSentenceTag/delete")
   Observable<BaseModel> studentSentenceTagDelete(@Body RequestBody var1);

   @POST("/english-book-web/studentSentenceTag/list")
   Observable<BaseModel<StudentSentenceTagModel>> studentSentenceTagList(@Body RequestBody var1);

   @POST("/english-book-web/studentSentenceTag/removeTagSen")
   Observable<BaseModel> studentSentenceTagRemoveTagSen(@Body RequestBody var1);

   @POST("/english-book-web/studentSentenceTag/update")
   Observable<BaseModel> studentSentenceTagUpdate(@Body RequestBody var1);

   @POST("/english-book-web/throughBook/insert")
   Observable<BaseModel<InsertModel>> throughBookInsert(@Body RequestBody var1);
}
