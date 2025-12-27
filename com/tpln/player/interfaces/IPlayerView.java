package com.tpln.player.interfaces

import com.tpln.player.ali.utils.AliyunScreenMode

interface IPlayerView {
   public abstract fun onClickBack() {
   }

   public abstract fun onClickPlay() {
   }

   public abstract fun onCompletion() {
   }

   public abstract fun onError(message: String, exception: Exception) {
   }

   public abstract fun onPositionChange(position: Long) {
   }

   public abstract fun onPrepare() {
   }

   public abstract fun onScreenMode(mode: AliyunScreenMode) {
   }

   public abstract fun onSeek(position: Int) {
   }

   public abstract fun onStatusChange(state: Int) {
   }

   public abstract fun retry(code: Int) {
   }
}
