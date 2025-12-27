package com.tpln.module.planner

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity

interface PlanHandler {
   public abstract fun gotoPlannerRecommendHome() {
   }

   public abstract fun initPlannerFirst() {
   }

   public abstract fun initPlannerListener(target: AppCompatActivity?, callback: () -> Unit) {
   }

   public abstract fun onResumeLoadTask() {
   }

   public abstract fun switchTabNoticePlanner(intent: Intent) {
   }
}
