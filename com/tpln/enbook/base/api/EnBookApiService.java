package com.tpln.enbook.base.api;

import com.tpln.enbook.chinese2Eng.bean.TranslationSettlementData;
import com.tpln.enbook.picgame.bean.ExamTestUpdateModel;
import com.tpln.enbook.picgame.bean.InsertModel;
import com.tpln.enbook.picgame.bean.TestBookModel;
import com.tpln.enbook.readBook.bean.CommonListenData;
import com.tpln.enbook.readBook.bean.EnglishPrimaryState;
import com.tpln.enbook.readBook.bean.ListBookFavoriteSentence;
import com.tpln.enbook.readBook.bean.PowerValueReviewModel;
import com.tpln.enbook.readBook.bean.RecommendBook;
import com.tpln.enbook.readBook.bean.RecommendNextBook;
import com.tpln.enbook.readBook.bean.SentenceInsert;
import com.tpln.enbook.readBook.bean.SkipBookInfo;
import com.tpln.enbook.readBook.bean.StudentSkillUnlock;
import com.tpln.enbook.readBook.bean.UpLoadInsert;
import com.tpln.network.entity.BaseModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J'\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J'\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0\u00180\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J+\u0010.\u001a\b\u0012\u0004\u0012\u00020-0\u00032\b\b\u0001\u0010/\u001a\u0002002\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u00101J5\u00102\u001a\b\u0012\u0004\u0012\u00020-0\u00032\b\b\u0001\u00103\u001a\u0002042\b\b\u0001\u0010/\u001a\u0002002\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u00105J!\u00106\u001a\b\u0012\u0004\u0012\u00020-0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u00107\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u00108\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010;\u001a\b\u0012\u0004\u0012\u00020:0\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J!\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00010\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0002\u0004\n\u0002\b\u0019¨\u0006>"}, d2 = {"Lcom/tpln/enbook/base/api/EnBookApiService;", "", "bookListenGHSInsert", "Lcom/tpln/network/entity/BaseModel;", "requestBody", "Lokhttp3/RequestBody;", "(Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exerciseInsert", "Lcom/tpln/enbook/picgame/bean/ExamTestUpdateModel;", "getAppointListen", "Lcom/tpln/enbook/readBook/bean/CommonListenData;", "getClassificationInsert", "getCloseDialog", "getCommonListen", "getEnglishPrimaryState", "Lcom/tpln/enbook/readBook/bean/EnglishPrimaryState;", "getExactRecommendBook", "Lcom/tpln/enbook/readBook/bean/RecommendBook;", "getExercise", "Lcom/tpln/enbook/picgame/bean/TestBookModel;", "getFavoriteBookInsert", "getFavoriteSentenceInsert", "Lcom/tpln/enbook/readBook/bean/SentenceInsert;", "getListBookFavoriteSentence", "", "Lcom/tpln/enbook/readBook/bean/ListBookFavoriteSentence;", "getQuickestFavorite", "getQuickestFavoriteLearn", "getReadBook", "getReadBookFromCollection", "getRecommend", "getRecommendBook", "getRecommendNextBook", "Lcom/tpln/enbook/readBook/bean/RecommendNextBook;", "getReviewSkill", "Lcom/tpln/enbook/readBook/bean/PowerValueReviewModel;", "getSkipBookInfo", "Lcom/tpln/enbook/readBook/bean/SkipBookInfo;", "getSkipBookInsert", "getStudentSkillUnlock", "Lcom/tpln/enbook/readBook/bean/StudentSkillUnlock;", "getUpdateStep", "getUploadReadLogInsert", "Lcom/tpln/enbook/readBook/bean/UpLoadInsert;", "insertAvTranslationEnglish", "Lcom/tpln/enbook/chinese2Eng/bean/TranslationSettlementData;", "insertAvTranslationEnglishNew", "audioVisualVersion", "", "(Ljava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertAvTranslationEnglishNewMed", "sourceModule", "", "(ILjava/lang/String;Lokhttp3/RequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertTranslationEnglish", "intensiveReadGetVideoPlayAuth", "jump", "pushBookInsert", "Lcom/tpln/enbook/picgame/bean/InsertModel;", "throughBookInsert", "updateByStudentId", "uploadVideoMsg", "enbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: EnBookApiService.kt */
public interface EnBookApiService {
    @POST("/english-book-web/pushBook/insertHearken")
    @Nullable
    Object bookListenGHSInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/studentAnswerPaper/insert")
    @Nullable
    Object exerciseInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<ExamTestUpdateModel>> continuation);

    @POST("/english-book-web/pushIntensiveListen/getAppointListen")
    @Nullable
    Object getAppointListen(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<CommonListenData>> continuation);

    @POST("/english-book-web/classification/insert")
    @Nullable
    Object getClassificationInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/tope-student-web/studentPop/updateStep")
    @Nullable
    Object getCloseDialog(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/pushIntensiveListen/getCommonListen")
    @Nullable
    Object getCommonListen(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<CommonListenData>> continuation);

    @POST("/english-book-web/englishPrimary/getEnglishPrimaryState")
    @Nullable
    Object getEnglishPrimaryState(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<EnglishPrimaryState>> continuation);

    @POST("/english-book-web/studentRead/getExactRecommendBook")
    @Nullable
    Object getExactRecommendBook(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<RecommendBook>> continuation);

    @POST("/english-book-web/readBook/getExercise")
    @Nullable
    Object getExercise(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<TestBookModel>> continuation);

    @POST("/english-book-web/studentFavoriteBook/insert")
    @Nullable
    Object getFavoriteBookInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/studentFavoriteSentence/insert")
    @Nullable
    Object getFavoriteSentenceInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<SentenceInsert>> continuation);

    @POST("/english-book-web/studentFavoriteSentence/listBookFavoriteSentence")
    @Nullable
    Object getListBookFavoriteSentence(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<List<ListBookFavoriteSentence>>> continuation);

    @POST("/english-book-web/scStudentFavoriteBook/insert")
    @Nullable
    Object getQuickestFavorite(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/quickest/favoriteLearn")
    @Nullable
    Object getQuickestFavoriteLearn(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<RecommendBook>> continuation);

    @POST("/english-book-web/readBook/get")
    @Nullable
    Object getReadBook(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<RecommendBook>> continuation);

    @POST("/english-book-web/readBook/readFavoriteBook")
    @Nullable
    Object getReadBookFromCollection(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<RecommendBook>> continuation);

    @POST("/english-book-web/quickest/getRecommend")
    @Nullable
    Object getRecommend(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<RecommendBook>> continuation);

    @POST("/english-book-web/pushBook/getRecommendBook")
    @Nullable
    Object getRecommendBook(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<RecommendBook>> continuation);

    @POST("/english-book-web/pushBook/getRecommendNextBook")
    @Nullable
    Object getRecommendNextBook(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<List<RecommendNextBook>>> continuation);

    @POST("/english-book-web/reviewLevelSkill/getReviewSkill")
    @Nullable
    Object getReviewSkill(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<PowerValueReviewModel>> continuation);

    @POST("/english-book-web/skipBook/getSkipBookInfo")
    @Nullable
    Object getSkipBookInfo(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<SkipBookInfo>> continuation);

    @POST("/english-book-web/skipBook/insert")
    @Nullable
    Object getSkipBookInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/studentSkill/getStudentSkillUnlock")
    @Nullable
    Object getStudentSkillUnlock(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<StudentSkillUnlock>> continuation);

    @POST("/tope-student-web/studentPop/updateStep")
    @Nullable
    Object getUpdateStep(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/uploadNewReadLog/insert")
    @Nullable
    Object getUploadReadLogInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<UpLoadInsert>> continuation);

    @POST("/english-audio-visual-web/studentListeningComprehension/settlementListeningComprehension")
    @Nullable
    Object insertAvTranslationEnglish(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<TranslationSettlementData>> continuation);

    @POST("/english-audio-visual-web/studentListeningComprehension/settlementListeningComprehension")
    @Nullable
    Object insertAvTranslationEnglishNew(@NotNull @Header("audioVisualVersion") String str, @NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<TranslationSettlementData>> continuation);

    @POST("/english-audio-visual-web/studentListeningComprehension/settlementListeningComprehension")
    @Nullable
    Object insertAvTranslationEnglishNewMed(@Header("sourceModule") int i, @NotNull @Header("audioVisualVersion") String str, @NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<TranslationSettlementData>> continuation);

    @POST("/english-book-web/pushBook/insertTranslationEnglish")
    @Nullable
    Object insertTranslationEnglish(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<TranslationSettlementData>> continuation);

    @Nullable
    @POST("english-book-web/intensiveRead/getVideoPlayAuth")
    @Headers({"apiServiceBusName:user"})
    Object intensiveReadGetVideoPlayAuth(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/pushBook/skipPairedVideo")
    @Nullable
    Object jump(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/pushBook/insertTreasure")
    @Nullable
    Object pushBookInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<InsertModel>> continuation);

    @POST("/english-book-web/throughBook/insert")
    @Nullable
    Object throughBookInsert(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<InsertModel>> continuation);

    @POST("/english-book-web/studentRead/updateByStudentId")
    @Nullable
    Object updateByStudentId(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);

    @POST("/english-book-web/pushBook/insertPairedVideo")
    @Nullable
    Object uploadVideoMsg(@NotNull @Body RequestBody requestBody, @NotNull Continuation<? super BaseModel<Object>> continuation);
}