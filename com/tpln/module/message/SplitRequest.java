package com.tpln.module.message;

import android.content.Context;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener2;
import com.readapp.basecommonnet.retrofit.RetrofitToolSplit;
import io.reactivex.Observable;
import retrofit2.Retrofit;

public class SplitRequest {
   private SplitRequestService requestService;
   public Retrofit retrofit;
   public RetrofitToolSplit retrofitToolSplit;

   public static SplitRequest getInstance() {
      return null;
   }

   public void addSentenceTags(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void dayExerciseList(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void doRequest(Context var1, Observable var2, int var3, OnServerResponseListener var4) {
   }

   public void doRequest2(Context var1, Observable var2, int var3, OnServerResponseListener2 var4) {
   }

   public void favoriteBookList(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void getCheckLoginName(Context var1, String var2, OnServerResponseListener2 var3) {
   }

   public void getDetailBook(Context var1, String var2, OnServerResponseListener var3, String var4) {
   }

   public void postStudentFavoriteOralList(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void sentenceTagAdd(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void sentenceTagEdit(Context var1, String var2, String var3, OnServerResponseListener var4) {
   }

   public void studentAnswerPaperList(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentExerciseGetByStudentId(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentFavoriteBookDelete(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentFavoriteOralDelete(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentFavoriteSentenceDelete(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentFavoriteSentenceEdit(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentFavoriteSentenceList(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentSentenceTagDelete(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentSentenceTagList(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentSentenceTagRemoveTagSen(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void studentSentenceTagUpdate(Context var1, String var2, OnServerResponseListener var3) {
   }

   public void throughBookInsert(Context var1, String var2, OnServerResponseListener var3) {
   }

   private static class Holder {
      static SplitRequest INSTANCE = new SplitRequest();
   }
}
