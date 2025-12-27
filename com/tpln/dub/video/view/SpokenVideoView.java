package com.tpln.dub.video.view

import android.app.Activity
import android.content.Context
import android.graphics.SurfaceTexture
import android.media.MediaPlayer
import android.util.AttributeSet
import android.view.TextureView
import android.view.View
import android.view.TextureView.SurfaceTextureListener
import android.widget.ImageView
import android.widget.RelativeLayout
import android.widget.SeekBar
import android.widget.TextView
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.dub.seg.mode.EpisodeSegmentModel
import com.tpln.dub.seg.mode.SegItemViewBean
import com.tpln.dub.seg.mode.SegSentenceBean
import com.tpln.dub.view.MyStrokeTextView
import java.util.Timer
import java.util.TimerTask

class SpokenVideoView : RelativeLayout, SurfaceTextureListener, ISpokenVideoView {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var activity: Activity?
   private final var allSrtList: MutableList<SegSentenceBean>?
   private final var controlPlay: Boolean
   private final var coverPath: String?
   private final val curCallBackWrapper: com.tpln.dub.video.view.SpokenVideoView.CallBackWrapper
   public final var duration: Int
      internal set
   private final var isPlaying: Boolean
   private final var isPrepared: Boolean
   private final var isSeeking: Boolean
   private final var isShowSrt: Boolean
   private final var listener: VideoStatusListener?
   private final var mBgCoverView: ImageView?
   private final var mControlDuration: TextView?
   private final var mControlPlay: ImageView?
   private final var mControlPosition: TextView?
   private final var mControlSeekBar: SeekBar?
   private final var mControlView: View?
   private final var mIvControlOption: ImageView?
   private final var mPlayer: MediaPlayer?
   private final var pathType: Int
   private final var preloadMode: Boolean
   private final var preloadPlayCompetedCallback: (() -> Unit)?
   private final var progressTemp: Int
   private final var seekCallBack: (() -> Unit)?
   private final var seekEndAllowed: Int
   private final var seekStartAllowed: Int
   private final var srtLayout: View?
   private final var srtmode: SRTMODE
   private final var task: TimerTask?
   private final var textureView: TextureView?
   private final var timer: Timer?
   private final var tvSrt: MyStrokeTextView?
   private final var userSeekPosition: Int




   private fun addSubView(view: View?, index: Int) {
   }

   private fun controlBarPosition() {
   }

   private fun initBgCoverView() {
   }

   private fun initControlView() {
   }

   private fun initSrtView() {
   }

   private fun initSurfaceView() {
   }

   @JvmStatic
   fun `initVideo$lambda-3`(var0: SpokenVideoView, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `initVideo$lambda-4`(var0: SpokenVideoView, var1: Boolean, var2: MediaPlayer) {
   }

   @JvmStatic
   fun `initVideo$lambda-5`(var0: SpokenVideoView, var1: MediaPlayer, var2: Int, var3: Int): Boolean {
      return false;
   }

   @JvmStatic
   fun `initVideo$lambda-6`(var0: SpokenVideoView, var1: MediaPlayer) {
   }

   @JvmStatic
   fun `initVideo$lambda-7`(var0: SpokenVideoView, var1: MediaPlayer, var2: Int) {
   }

   @JvmStatic
   fun `initVideo$lambda-8`(var0: MediaPlayer, var1: Int, var2: Int): Boolean {
      return false;
   }

   private fun initVideoView(context: Context?) {
   }

   private fun setLocalUrl(path: String) {
   }

   private fun setNetUrl(urlPath: String?) {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `setPlayVisible$lambda-2`(var0: SpokenVideoView, var1: View) {
   }

   private fun stopTimer() {
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun getIvOption(): ImageView? {
      return null;
   }

   public override fun getProgress(): Int? {
      return null;
   }

   public override fun initVideo(canSeek: Boolean) {
   }

   public override fun isPlaying(): Boolean {
      return false;
   }

   public override fun isShowPlayBtn(isShow: Boolean) {
   }

   public override fun onDestroy() {
   }

   public open fun onSurfaceTextureAvailable(surface: SurfaceTexture, width: Int, height: Int) {
   }

   public open fun onSurfaceTextureDestroyed(surface: SurfaceTexture): Boolean {
      return false;
   }

   public open fun onSurfaceTextureSizeChanged(surface: SurfaceTexture, width: Int, height: Int) {
   }

   public open fun onSurfaceTextureUpdated(surface: SurfaceTexture) {
   }

   public override fun pause() {
   }

   public override fun seekTo(position: Int) {
   }

   public fun seekToExt(position: Int, wordPhrase: String?, autoPlay: Boolean?, callback: (() -> Unit)?) {
   }

   public override fun setCirclePlay(circlePlay: Boolean) {
   }

   public override fun setCoverPath(path: String?) {
   }

   public override fun setListener(listener: VideoStatusListener?) {
   }

   public override fun setMuteMode(mode: Boolean) {
   }

   public override fun setPath(path: String) {
   }

   public override fun setPlayVisible() {
   }

   public fun setSeeking(seeking: Boolean) {
   }

   public fun setShowIvOption(isShow: Boolean) {
   }

   public override fun setVideoControl(controlPlay: Boolean, preloadMode: Boolean, start: Int, end: Int, preloadPlayCompetedCallback: () -> Unit) {
   }

   public fun showSrt(targetList: MutableList<SegItemViewBean>?, bookPath: String?, segmentMode: EpisodeSegmentModel?) {
   }

   public override fun start() {
   }

   public override fun stop() {
   }

   public fun switchSrtMode(mode: SRTMODE) {
   }

   private class CallBackWrapper {
      public final var autoPlay: Boolean?
         internal set
      public final var callback: (() -> Unit)?
         internal set
      public final var postion: Int
         internal set
      public final var wordPhrase: String?
         internal set

   }
}
