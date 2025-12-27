package com.tpln.deepread.alarm

interface OnTimerListener {
   public abstract fun onFinish() {
   }

   public abstract fun onTime(time: Int) {
   }
}
