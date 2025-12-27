package com.tpln.enbook.base.utils

import android.text.TextUtils
import com.tpln.core.utils.L
import com.tpln.core.utils.gson.JsonUtil
import com.tpln.enbook.chinese2Eng.bean.BookRepeatJson
import com.tpln.enbook.chinese2Eng.bean.Question
import kotlin.jvm.internal.Intrinsics

public final var currentBookIsRepeat: Int = 0
   internal set
public final var currentBookRepeatContent: String = ""
   internal set
public final var questionList: List<Question>?
   internal set

public fun getCurrentSentenceRepeatContent(currentSentence: Int): String {
   var var2: java.lang.String = "";
   if (currentBookIsRepeat == 1) {
      currentBookRepeatContent = "";
      if (questionList != null) {
         for (Question var3 : var4) {
            if (var3.getSenIndex() == var0) {
               if (!TextUtils.isEmpty(var3.getSenContentEn())) {
                  currentBookRepeatContent = var3.getSenContentEn();
               }
               break;
            }
         }
      }

      var2 = currentBookRepeatContent;
   }

   return var2;
}

public fun setBookRepeatData(json: String) {
   Intrinsics.g(var0, "json");
   var var1: StringBuilder = new StringBuilder();
   var1.append("repeatContent setBookRepeatData json:");
   var1.append(var0);
   L.i(var1.toString());
   if (!TextUtils.isEmpty(var0)) {
      currentBookIsRepeat = 1;
      var var3: BookRepeatJson = JsonUtil.INSTANCE.fromJson(StringsKt.E(var0, "&nbsp;", "_", false, 4, null), BookRepeatJson.class) as BookRepeatJson;
      var var4: java.util.List;
      if (var3 != null) {
         var4 = var3.getQuestionList();
      } else {
         var4 = null;
      }

      questionList = var4;
   } else {
      currentBookIsRepeat = 0;
   }
}

