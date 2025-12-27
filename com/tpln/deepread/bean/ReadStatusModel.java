package com.tpln.deepread.bean

import java.io.Serializable

class ReadStatusModel : Serializable {
   public final var aloudScore: Int
      internal set
   public final var bookBranch: String?
      internal set
   public final var bookId: String
      internal set
   public final var bookKind: String?
      internal set
   public final var bookLevel: String?
      public final get() {
         return null;
      }

      internal set
   public final var bookName: String?
      internal set
   public final var bookScoringStandards: Int
      internal set
   public final var bookSource: String?
      internal set
   public final var bookVersion: String?
      public final get() {
         return null;
      }

      internal set
   public final var checkPoint: com.tpln.deepread.bean.ReadStatusModel.CheckPointEntity?
      internal set
   public final var coverUrl: String?
      internal set
   public final var createTime: String?
      internal set
   public final var desk: String?
      internal set
   public final var downloadPath: String
      internal set
   public final var evaluationKind: String?
      internal set
   public final var exerciseContent: String?
      internal set
   private final var exitProgress: Int?
   public final var firstSubtractScore: Int
      internal set
   public final var hasExercise: String?
      internal set
   public final var imageType: String?
      internal set
   public final var isAgain: Boolean
      internal set
   public final var isCenter: Int
      internal set
   public final var isFavorite: Int
      internal set
   public final var isReadComplete: String?
      internal set
   public final var isTap: String?
      internal set
   public final var isThroughReward: String?
      internal set
   public final var isTime: String?
      internal set
   public final var isUpgrade: String?
      internal set
   public final var items: Int
      internal set
   public final var knowledgeUrl: String?
      internal set
   public final var lastProgress: Int
      internal set
   public final var oldBookName: String?
      internal set
   public final var playDomainInternation: String?
      internal set
   public final var pwd: String
      internal set
   public final var retellScore: Int
      internal set
   public final var score: Int
      internal set
   public final var secondSubtractScore: Int
      internal set
   public final var senNum: Int
      internal set
   public final var seniorScore: Int
      internal set
   public final var silenceReadGuide: Boolean?
      internal set
   public final var silenceReadTimeLimit: Int
      internal set
   public final var skillId: String?
      internal set
   public final var stayTime: Long
      internal set
   public final var studentTaskBookId: String?
      internal set
   public final var studentTaskId: String?
      internal set
   public final var taskBookType: String?
      internal set
   public final var teacherTaskId: String?
      internal set
   public final var throughBookOperation: Int
      internal set
   public final var tipContent: String?
      internal set
   public final var topLevel: Int
      internal set
   public final var treasureBookVo: com.tpln.deepread.bean.ReadStatusModel.TreasureBookVoBean?
      internal set
   public final var videoId: String?
      internal set


   public fun getExitProgress(): Int {
      return 0;
   }

   public fun setExitProgress(exitProgress: Int) {
   }

   public fun setExitProgress(exitProgress: Int?) {
   }

   class CheckPointEntity {
      public final var checkPointId: Long
         internal set

   }

   class TreasureBookVoBean {
      public final var firstTreasure: Boolean
         internal set
      public final var firstTreasureAnswerHow: Boolean
         internal set
      public final var firstTreasureAnswerRight: Boolean
         internal set
      public final var firstTreasureAnswerRule: Boolean
         internal set
      public final var firstTreasureAnswerWrong: Boolean
         internal set
      public final var firstTreasurePreview: Boolean
         internal set
      public final var firstTreasureSuccess: Boolean
         internal set
      public final var firstTreasureTimes: Boolean
         internal set
      public final var isFavoriteTreasure: Boolean
         internal set
      public final var passValue: Int
         internal set
      public final var treasureTimes: Int
         internal set

   }
}
