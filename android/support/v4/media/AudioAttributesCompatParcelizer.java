package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.media.AudioAttributesCompat;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({Scope.LIBRARY})
public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
   public static AudioAttributesCompat read(VersionedParcel var0) {
      return androidx.media.AudioAttributesCompatParcelizer.read(var0);
   }

   public static void write(AudioAttributesCompat var0, VersionedParcel var1) {
      androidx.media.AudioAttributesCompatParcelizer.write(var0, var1);
   }
}
