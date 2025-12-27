package com.tpln.core.router.provider

import android.app.Activity
import android.os.Bundle
import com.alibaba.android.arouter.facade.template.IProvider

interface DubProvider : IProvider {
   public var isLastSenNum: Boolean
      internal final set
   public val isPlayNotifycation: Boolean

   public abstract fun checkReadStatusJson(studentId: String): String? {
   }

   public abstract fun delReadPass() {
   }

   public abstract fun delReadStatus(studentId: String) {
   }

   public abstract fun getETPGameUrl(name: String, paramGameUrl: String, paramZipUrl: String, paramVersion: String, paramModuleCode: String): String {
   }

   public abstract fun getReadPass(): String {
   }

   public abstract fun getWebUrlConfig(): String {
   }

   public abstract fun isGameBook(): Boolean {
   }

   public abstract fun isGameVideo(): Boolean {
   }

   public abstract fun loginOut() {
   }

   public abstract fun matchJumpBook(activity: Activity) {
   }

   public abstract fun mathJumpVideo(activity: Activity) {
   }

   public abstract fun openETPGame(gameUrl: String, serverId: String) {
   }

   public abstract fun reCheckReadStatus() {
   }

   public abstract fun resetbookStartReadSentenceIndex() {
   }

   public abstract fun returnBook(activity: Activity) {
   }

   public abstract fun returnVideo(activity: Activity) {
   }

   public abstract fun setBookStartReadSentenceIndex() {
   }

   public abstract fun setCurrentPlayingStory(educationOpinionID: String, postion: Int) {
   }

   public abstract fun setReadPass(pass: String) {
   }

   public abstract fun setWebUrlConfig(toJson: String) {
   }

   public abstract fun showMainDialog(activity: Activity, tabId: String, confirm: ((String) -> Unit)?): Boolean {
   }

   public abstract fun showStudyCenterDialog(activity: Activity, tabId: Int, confirm: ((Int) -> Unit)?): Boolean {
   }

   public abstract fun toDubBook(bundle: Bundle, isFromMath: Boolean) {
   }

   public abstract fun toDubMain() {
   }

   public abstract fun toDubOtherMain(attentionId: String) {
   }

   public abstract fun toDubVideo(bundle: Bundle, isFromMath: Boolean) {
   }

   public abstract fun updateReadStatus(putReadStatusJson: String, thisSentencesTime: Long, isComplete: Boolean) {
   }
}
