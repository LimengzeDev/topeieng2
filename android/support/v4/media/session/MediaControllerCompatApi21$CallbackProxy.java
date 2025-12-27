package android.support.v4.media.session;

import android.media.MediaMetadata;
import android.media.session.PlaybackState;
import android.media.session.MediaController.Callback;
import android.media.session.MediaController.PlaybackInfo;
import android.media.session.MediaSession.QueueItem;
import android.os.Bundle;
import java.util.List;

class MediaControllerCompatApi21$CallbackProxy<T extends MediaControllerCompatApi21$Callback> extends Callback {
   protected final T mCallback;

   public MediaControllerCompatApi21$CallbackProxy(T var1) {
      this.mCallback = (T)var1;
   }

   public void onAudioInfoChanged(PlaybackInfo var1) {
      this.mCallback
         .onAudioInfoChanged(
            var1.getPlaybackType(),
            MediaControllerCompatApi21$PlaybackInfo.getLegacyAudioStream(var1),
            var1.getVolumeControl(),
            var1.getMaxVolume(),
            var1.getCurrentVolume()
         );
   }

   public void onExtrasChanged(Bundle var1) {
      MediaSessionCompat.ensureClassLoader(var1);
      this.mCallback.onExtrasChanged(var1);
   }

   public void onMetadataChanged(MediaMetadata var1) {
      this.mCallback.onMetadataChanged(var1);
   }

   public void onPlaybackStateChanged(PlaybackState var1) {
      this.mCallback.onPlaybackStateChanged(var1);
   }

   public void onQueueChanged(List<QueueItem> var1) {
      this.mCallback.onQueueChanged(var1);
   }

   public void onQueueTitleChanged(CharSequence var1) {
      this.mCallback.onQueueTitleChanged(var1);
   }

   public void onSessionDestroyed() {
      this.mCallback.onSessionDestroyed();
   }

   public void onSessionEvent(String var1, Bundle var2) {
      MediaSessionCompat.ensureClassLoader(var2);
      this.mCallback.onSessionEvent(var1, var2);
   }
}
