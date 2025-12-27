package com.tpln.deepread.question.line

interface OnLineMatchListener {
   public abstract fun onComplete(isComplete: Boolean, answer: String?) {
   }

   public abstract fun onMatch(arrayMatches: String?) {
   }
}
