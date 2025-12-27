package com.tpln.deepread.fill

import java.util.ArrayList

interface OnCompleteListener {
   public abstract fun onComplete(isComplete: Boolean, listAns: ArrayList<String>?) {
   }
}
