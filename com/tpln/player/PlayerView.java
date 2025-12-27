package com.tpln.player

import android.content.Context
import android.util.AttributeSet
import android.view.View
import android.view.Window
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.RelativeLayout
import android.widget.TextView
import com.aliyun.player.source.VidSts
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented
import com.tpln.player.ali.widget.AliyunVodPlayerView
import com.tpln.player.ali.widget.AliyunVodPlayerView.OnScreenBrightnessListener
import com.tpln.player.interfaces.IPlayerView

class PlayerView @JvmOverloads  public constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : RelativeLayout {
   open public java.util.Map<Integer, View> _$_findViewCache;

   private final var aliyunVodPlayerView: AliyunVodPlayerView?
   private final lateinit var frameLayout: FrameLayout
   private final var iPlayerView: IPlayerView?
   private final lateinit var ivGuideView: ImageView
   private final lateinit var ivPlayView: ImageView
   private final lateinit var ivPlayViewBack: ImageView
   private final lateinit var llTimeView: LinearLayout
   private final var playerType: PlayerType
   private final lateinit var rlGuideView: RelativeLayout
   private final lateinit var tvVideoTime: TextView
   private final lateinit var tvVideoUseTime: TextView

   @JvmOverloads
   fun PlayerView(var1: Context, var2: AttributeSet?) {
   }


   private fun addAliListener() {
   }

   private fun aliPlayer() {
   }

   @SensorsDataInstrumented
   @JvmStatic
   fun `aliPlayer$lambda-1`(var0: PlayerView, var1: View) {
   }

   private fun createView() {
   }

   private fun defaultPlayer() {
   }

   private fun getVidSts(vid: String, stsAccessKeyId: String, stsSecurityToken: String, stsAccessKeySecret: String): VidSts? {
      return null;
   }

   private fun isStrangePhone(): Boolean {
      return false;
   }

   fun `_$_clearFindViewByIdCache`() {
   }

   fun `_$_findCachedViewById`(var1: Int): View? {
      return null;
   }

   public fun backClick() {
   }

   public fun createPlayerView(type: PlayerType) {
   }

   public fun getCurrentDuration(): Long? {
      return null;
   }

   public fun hideCenterPlayer() {
   }

   public fun hideDefaultImage() {
   }

   public fun onDestroy() {
   }

   public fun pause() {
   }

   public fun playAli(vid: String, stsAccessKeyId: String, stsSecurityToken: String, stsAccessKeySecret: String) {
   }

   public fun playBtnShowOrHide(isShow: Boolean) {
   }

   public fun rePlay() {
   }

   public fun resume() {
   }

   public fun seekTo(position: Long) {
   }

   public fun setAutoPlay(isAuto: Boolean) {
   }

   public fun setIPlayViewListener(iPlayerView: IPlayerView?) {
   }

   public fun setOnScreenBrightness(listener: OnScreenBrightnessListener) {
   }

   public fun setTitleView(title: String) {
   }

   public fun showGuide(url: String?) {
   }

   public fun showGuideTime(duration: String, useTime: String) {
   }

   public fun updatePlayerView(window: Window) {
   }

   public fun videoTimeShowOrHide(isShow: Boolean) {
   }
}
