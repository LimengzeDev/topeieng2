package com.tpln.deepread.utilsremote

import com.tpln.deepread.bean.KnowledgeModel.KnowledgeBean
import java.util.ArrayList

object KnowledgeDataUtils private constructor() {
   @JvmStatic
   public KnowledgeDataUtils INSTANCE = new KnowledgeDataUtils();

   private const val MIN_CLICK_DELAY_TIME2s: Int = 2000
   private final var bookList: ArrayList<String?> = new ArrayList()
   private final var havaKnowledge: Boolean
   private final var json: String = ""
   private final var knowLedgeBeans: List<KnowledgeBean>?
   private final val knowledgeList: ArrayList<Map<String, String?>> = new ArrayList()
   private final var lastClickTime2s: Long
   private final val sentenceCount: ArrayList<Int> = new ArrayList()


   public fun getDataBean(): List<KnowledgeBean>? {
      return null;
   }

   public fun getHavaKnowledge(): Boolean {
      return false;
   }

   public fun getIsKnowledge(text: String, sentencesIndex: String): Boolean {
      return false;
   }

   public fun getKnowledgeList(sentencesIndex: String): ArrayList<Map<String, String?>> {
      return null;
   }

   public fun isFastClick2s(): Boolean {
      return false;
   }

   public fun isKnowledgeDetails(text: String, sentencesIndex: String): Boolean {
      return false;
   }

   public fun setAgainData() {
   }

   public fun setBookList(list: ArrayList<String?>) {
   }

   public fun setDataBean(json: String) {
   }

   public fun setHavaKnowledge(havaKnowledge: Boolean) {
   }
}
