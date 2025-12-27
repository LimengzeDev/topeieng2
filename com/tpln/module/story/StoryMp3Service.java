package com.tpln.module.story

import android.annotation.SuppressLint
import android.content.ComponentName
import android.content.ServiceConnection
import android.media.MediaPlayer
import android.os.Bundle
import android.os.IBinder
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import com.tpln.core.exts.UIExtsKt
import com.tpln.core.exts.ViewKt
import com.tpln.core.storage.TPSKV
import com.tpln.core.utils.ResourceUtils
import com.tpln.dailystory.serivce.PlayStoryMP3Service.MyBinder
import com.tpln.dailystory.serivce.PlayStoryMP3Service.OnProgressListener
import com.tpln.refactor.R.drawable
import com.tpln.refactor.R.id
import com.tpln.refactor.R.string
import java.text.SimpleDateFormat
import java.util.TimeZone
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.NotNull

class StoryMp3Service(rlStoryPlay: ConstraintLayout, back: (String, Bundle) -> Unit) : ServiceConnection {
   private final var educationOpinionID: String
   private final var isPlaying: Boolean
   private final var isPrepared: Boolean
   private final var ivPlayStory: ImageView
   private final var ivStoryStop: ImageView
   private final var myStoryMP3Service: MyBinder?
   private final val rlStoryPlay: ConstraintLayout
   private final val simpleDateFormat: SimpleDateFormat
   private final var storyListener: com.tpln.module.story.StoryMp3Service.StoryListener?
   private final var tvStoryTime: TextView
   private final var tvStoryTitle: TextView

   init {
      Intrinsics.g(var1, "rlStoryPlay");
      Intrinsics.g(var2, "back");
      super();
      this.rlStoryPlay = var1;
      this.educationOpinionID = "-1";
      var var3: View = var1.findViewById(id.tv_story_time);
      Intrinsics.f(var3, "rlStoryPlay.findViewById(R.id.tv_story_time)");
      this.tvStoryTime = var3 as TextView;
      var3 = var1.findViewById(id.tv_story_title);
      Intrinsics.f(var3, "rlStoryPlay.findViewById(R.id.tv_story_title)");
      this.tvStoryTitle = var3 as TextView;
      var3 = var1.findViewById(id.iv_play_story);
      Intrinsics.f(var3, "rlStoryPlay.findViewById(R.id.iv_play_story)");
      this.ivPlayStory = var3 as ImageView;
      var3 = var1.findViewById(id.iv_story_stop);
      Intrinsics.f(var3, "rlStoryPlay.findViewById(R.id.iv_story_stop)");
      this.ivStoryStop = var3 as ImageView;
      ViewKt.clickDelay$default(this.ivPlayStory, new Function1<ImageView, Unit>(this) {
         final StoryMp3Service this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(this.ivStoryStop, new Function1<ImageView, Unit>(this) {
         final StoryMp3Service this$0;

         public final void invoke(@NotNull ImageView var1) {
         }
      }, 0, 0, false, 14, null);
      ViewKt.clickDelay$default(var1, new Function1<ConstraintLayout, Unit>(this, var2) {
         final Function2<java.lang.String, Bundle, Unit> $back;
         final StoryMp3Service this$0;

         public final void invoke(@NotNull ConstraintLayout var1) {
         }
      }, 0, 0, false, 14, null);
      var var4: SimpleDateFormat = new SimpleDateFormat("mm:ss");
      var4.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
      this.simpleDateFormat = var4;
   }

   private fun closeStory() {
      if (this.myStoryMP3Service != null) {
         this.myStoryMP3Service.destroy();
      }

      this.isPrepared = false;
      this.isPlaying = false;
      this.rlStoryPlay.setVisibility(8);
   }

   private fun playStory() {
      var var1: java.lang.String = "播放异常";
      if (this.myStoryMP3Service == null) {
         var var5: java.lang.String = ResourceUtils.getString(string.book_media_error);
         if (var5 != null) {
            var1 = var5;
         }

         UIExtsKt.globalToast$default(var1, 0, 2, null);
      } else if (this.myStoryMP3Service != null) {
         if (!this.isPrepared) {
            var var6: java.lang.String = ResourceUtils.getString(string.learning_circle_audio_connection);
            if (var6 != null) {
               var1 = var6;
            }

            UIExtsKt.globalToast$default(var1, 0, 2, null);
         } else if (this.myStoryMP3Service.isPlaying()) {
            this.isPlaying = false;
            if (this.myStoryMP3Service != null) {
               this.myStoryMP3Service.pause();
            }

            this.ivPlayStory.setBackgroundResource(drawable.icon_story_start_new);
         } else {
            this.isPlaying = true;
            if (this.myStoryMP3Service != null) {
               this.myStoryMP3Service.play();
            }

            this.ivPlayStory.setBackgroundResource(drawable.icon_story_pause_new);
         }
      }
   }

   public fun checkPlayStatus() {
      this.educationOpinionID = "-1";
      var var1: Boolean;
      if (this.myStoryMP3Service != null && this.myStoryMP3Service.isPlaying()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         var var6: java.lang.String;
         label25: {
            this.isPlaying = true;
            this.isPrepared = true;
            if (this.myStoryMP3Service != null) {
               var6 = this.myStoryMP3Service.getMp3Title();
               if (var6 != null) {
                  break label25;
               }
            }

            var6 = "unknown";
         }

         this.tvStoryTitle.setText(var6);
         var6 = "-1";
         if (this.myStoryMP3Service != null) {
            var6 = this.myStoryMP3Service.getEducationOpinionID();
            if (var6 == null) {
               var6 = "-1";
            }
         }

         this.educationOpinionID = var6;
         this.ivPlayStory.setBackgroundResource(drawable.icon_story_pause_new);
         this.tvStoryTime.setText("00:00");
         this.rlStoryPlay.setVisibility(0);
      } else {
         this.rlStoryPlay.setVisibility(8);
      }
   }

   public fun getService(): MyBinder? {
      return this.myStoryMP3Service;
   }

   @SuppressLint(["SetTextI18n"])
   public open fun onServiceConnected(name: ComponentName?, service: IBinder?) {
      if (var2 is MyBinder) {
         this.myStoryMP3Service = var2 as MyBinder;
         var var3: StoryMp3Service.StoryListener = new StoryMp3Service.StoryListener(this);
         this.storyListener = var3;
         if (this.myStoryMP3Service != null) {
            this.myStoryMP3Service.setOnProgressListener(var3);
         }
      }

      this.checkPlayStatus();
   }

   public open fun onServiceDisconnected(name: ComponentName?) {
      this.closeStory();
      this.myStoryMP3Service = null;
   }

   public fun stopStoryMp3() {
      var var1: Boolean = true;
      if (this.myStoryMP3Service == null || !this.myStoryMP3Service.isPlaying()) {
         var1 = false;
      }

      if (var1 && this.myStoryMP3Service != null) {
         this.myStoryMP3Service.destroy();
      }

      this.isPlaying = false;
      this.rlStoryPlay.setVisibility(8);
   }

   inner class StoryListener : OnProgressListener {
      StoryMp3Service this$0;


      public open fun onBufferingUpdate(percent: Int, duration: Int) {
      }

      public open fun onCompletion() {
      }

      public open fun onError(mp: MediaPlayer?, what: Int, extra: Int) {
      }

      public open fun onPrepared() {
      }

      public open fun onProgress(currentPosition: Int, duration: Int) {
      }
   }
}
