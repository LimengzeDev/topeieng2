package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.media.AudioAttributesImplApi21;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({Scope.LIBRARY})
public final class AudioAttributesImplApi21Parcelizer extends androidx.media.AudioAttributesImplApi21Parcelizer {
   public static AudioAttributesImplApi21 read(VersionedParcel var0) {
      return androidx.media.AudioAttributesImplApi21Parcelizer.read(var0);
   }

   public static void write(AudioAttributesImplApi21 var0, VersionedParcel var1) {
      androidx.media.AudioAttributesImplApi21Parcelizer.write(var0, var1);
   }
}
