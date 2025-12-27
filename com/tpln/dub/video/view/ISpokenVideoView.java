package com.tpln.dub.video.view

interface ISpokenVideoView {
   public abstract fun getProgress(): Int? {
   }

   public abstract fun initVideo(canSeek: Boolean) {
   }

   public abstract fun isPlaying(): Boolean {
   }

   public abstract fun isShowPlayBtn(isShow: Boolean) {
   }

   public abstract fun onDestroy() {
   }

   public abstract fun pause() {
   }

   public abstract fun seekTo(position: Int) {
   }

   public abstract fun setCirclePlay(circlePlay: Boolean) {
   }

   public abstract fun setCoverPath(path: String?) {
   }

   public abstract fun setListener(listener: VideoStatusListener?) {
   }

   public abstract fun setMuteMode(mode: Boolean) {
   }

   public abstract fun setPath(path: String) {
   }

   public abstract fun setPlayVisible() {
   }

   public abstract fun setVideoControl(controlPlay: Boolean, preloadMode: Boolean, start: Int, end: Int, preloadVideoPlayCompetedCallback: () -> Unit) {
   }

   public abstract fun start() {
   }

   public abstract fun stop() {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
   }
}
