package com.tpln.dub.video.view

interface VideoStatusListener {
   public abstract fun onCompletion() {
   }

   public abstract fun onError() {
   }

   public abstract fun onPlayClick(isPlay: Boolean) {
   }

   public abstract fun onPrepared() {
   }

   public abstract fun onSeekTo(position: Int) {
   }
}
