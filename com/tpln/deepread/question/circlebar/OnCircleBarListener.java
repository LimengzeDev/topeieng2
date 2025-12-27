package com.tpln.deepread.question.circlebar

interface OnCircleBarListener {
   public abstract fun onFinish() {
   }

   public abstract fun onProgress(progress: Int) {
   }
}
