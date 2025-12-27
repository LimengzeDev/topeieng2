package android.support.v4.app;

import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.core.app.RemoteActionCompat;
import androidx.versionedparcelable.VersionedParcel;

@RestrictTo({Scope.LIBRARY})
public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
   public static RemoteActionCompat read(VersionedParcel var0) {
      return androidx.core.app.RemoteActionCompatParcelizer.read(var0);
   }

   public static void write(RemoteActionCompat var0, VersionedParcel var1) {
      androidx.core.app.RemoteActionCompatParcelizer.write(var0, var1);
   }
}
