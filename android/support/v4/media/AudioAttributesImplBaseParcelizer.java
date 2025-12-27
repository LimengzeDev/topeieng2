package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.media.AudioAttributesImplBase;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({Scope.LIBRARY})
public final class AudioAttributesImplBaseParcelizer extends androidx.media.AudioAttributesImplBaseParcelizer {
   public static AudioAttributesImplBase read(VersionedParcel var0) {
      return androidx.media.AudioAttributesImplBaseParcelizer.read(var0);
   }

   public static void write(AudioAttributesImplBase var0, VersionedParcel var1) {
      androidx.media.AudioAttributesImplBaseParcelizer.write(var0, var1);
   }
}
