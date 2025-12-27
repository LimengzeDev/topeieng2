package com.tpln.core.router.provider

import androidx.fragment.app.Fragment
import com.alibaba.android.arouter.facade.template.IProvider

interface IAudioVisualGameProvider : IProvider {
   public abstract fun getChildEntranceClass(): Class<out Fragment> {
   }

   public abstract fun getEntranceClass(): Class<out Fragment> {
   }

   public abstract fun getNextEpisodeCallBackForJS(map: Map<String, Any?>, dataProcessingSucceeded: (Boolean) -> Unit) {
   }

   public abstract fun getNextProcessCallBackForJS(map: Map<String, Any?>, dataProcessingSucceeded: (Boolean) -> Unit) {
   }

   public abstract fun reStartCurrentGameCallBackForJS(map: Map<String, Any?>, dataProcessingSucceeded: (Boolean) -> Unit) {
   }

   public abstract fun reStartEpisodeGameCallBackForJS(map: Map<String, Any?>, dataProcessingSucceeded: (Boolean) -> Unit) {
   }

   public abstract fun setNextHighlightEpisode(currEpisode: Int) {
   }

   public abstract fun updateGuideResource(zipUrl: String, success: () -> Unit, error: () -> Unit) {
   }
}
