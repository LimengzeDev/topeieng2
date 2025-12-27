package com.tpln.player.interfaces

interface IRenderPlayerView : IPlayerView {
   public abstract fun onVideoRendered(timeMs: Long, pts: Long) {
   }
}
