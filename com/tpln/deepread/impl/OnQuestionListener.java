package com.tpln.deepread.impl

import com.tpln.deepread.bean.StateAnswer

interface OnQuestionListener {
   public abstract fun isComplete(isComplete: Boolean, stateAnswer: StateAnswer?) {
   }
}
