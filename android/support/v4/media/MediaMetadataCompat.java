package android.support.v4.media;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.Creator;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.RestrictTo;
import androidx.annotation.RestrictTo.Scope;
import androidx.collection.ArrayMap;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Set;

public final class MediaMetadataCompat implements Parcelable {
   public static final Creator<MediaMetadataCompat> CREATOR = new Creator<MediaMetadataCompat>() {
      public MediaMetadataCompat createFromParcel(Parcel var1) {
         return new MediaMetadataCompat(var1);
      }

      public MediaMetadataCompat[] newArray(int var1) {
         return new MediaMetadataCompat[var1];
      }
   };
   static final ArrayMap<String, Integer> METADATA_KEYS_TYPE;
   public static final String METADATA_KEY_ADVERTISEMENT = "android.media.metadata.ADVERTISEMENT";
   public static final String METADATA_KEY_ALBUM = "android.media.metadata.ALBUM";
   public static final String METADATA_KEY_ALBUM_ART = "android.media.metadata.ALBUM_ART";
   public static final String METADATA_KEY_ALBUM_ARTIST = "android.media.metadata.ALBUM_ARTIST";
   public static final String METADATA_KEY_ALBUM_ART_URI = "android.media.metadata.ALBUM_ART_URI";
   public static final String METADATA_KEY_ART = "android.media.metadata.ART";
   public static final String METADATA_KEY_ARTIST = "android.media.metadata.ARTIST";
   public static final String METADATA_KEY_ART_URI = "android.media.metadata.ART_URI";
   public static final String METADATA_KEY_AUTHOR = "android.media.metadata.AUTHOR";
   public static final String METADATA_KEY_BT_FOLDER_TYPE = "android.media.metadata.BT_FOLDER_TYPE";
   public static final String METADATA_KEY_COMPILATION = "android.media.metadata.COMPILATION";
   public static final String METADATA_KEY_COMPOSER = "android.media.metadata.COMPOSER";
   public static final String METADATA_KEY_DATE = "android.media.metadata.DATE";
   public static final String METADATA_KEY_DISC_NUMBER = "android.media.metadata.DISC_NUMBER";
   public static final String METADATA_KEY_DISPLAY_DESCRIPTION = "android.media.metadata.DISPLAY_DESCRIPTION";
   public static final String METADATA_KEY_DISPLAY_ICON = "android.media.metadata.DISPLAY_ICON";
   public static final String METADATA_KEY_DISPLAY_ICON_URI = "android.media.metadata.DISPLAY_ICON_URI";
   public static final String METADATA_KEY_DISPLAY_SUBTITLE = "android.media.metadata.DISPLAY_SUBTITLE";
   public static final String METADATA_KEY_DISPLAY_TITLE = "android.media.metadata.DISPLAY_TITLE";
   public static final String METADATA_KEY_DOWNLOAD_STATUS = "android.media.metadata.DOWNLOAD_STATUS";
   public static final String METADATA_KEY_DURATION = "android.media.metadata.DURATION";
   public static final String METADATA_KEY_GENRE = "android.media.metadata.GENRE";
   public static final String METADATA_KEY_MEDIA_ID = "android.media.metadata.MEDIA_ID";
   public static final String METADATA_KEY_MEDIA_URI = "android.media.metadata.MEDIA_URI";
   public static final String METADATA_KEY_NUM_TRACKS = "android.media.metadata.NUM_TRACKS";
   public static final String METADATA_KEY_RATING = "android.media.metadata.RATING";
   public static final String METADATA_KEY_TITLE = "android.media.metadata.TITLE";
   public static final String METADATA_KEY_TRACK_NUMBER = "android.media.metadata.TRACK_NUMBER";
   public static final String METADATA_KEY_USER_RATING = "android.media.metadata.USER_RATING";
   public static final String METADATA_KEY_WRITER = "android.media.metadata.WRITER";
   public static final String METADATA_KEY_YEAR = "android.media.metadata.YEAR";
   static final int METADATA_TYPE_BITMAP = 2;
   static final int METADATA_TYPE_LONG = 0;
   static final int METADATA_TYPE_RATING = 3;
   static final int METADATA_TYPE_TEXT = 1;
   private static final String[] PREFERRED_BITMAP_ORDER = new String[]{
      "android.media.metadata.DISPLAY_ICON", "android.media.metadata.ART", "android.media.metadata.ALBUM_ART"
   };
   private static final String[] PREFERRED_DESCRIPTION_ORDER = new String[]{
      "android.media.metadata.TITLE",
      "android.media.metadata.ARTIST",
      "android.media.metadata.ALBUM",
      "android.media.metadata.ALBUM_ARTIST",
      "android.media.metadata.WRITER",
      "android.media.metadata.AUTHOR",
      "android.media.metadata.COMPOSER"
   };
   private static final String[] PREFERRED_URI_ORDER = new String[]{
      "android.media.metadata.DISPLAY_ICON_URI", "android.media.metadata.ART_URI", "android.media.metadata.ALBUM_ART_URI"
   };
   private static final String TAG = "MediaMetadata";
   final Bundle mBundle;
   private MediaDescriptionCompat mDescription;
   private Object mMetadataObj;

   static {
      ArrayMap var4 = new ArrayMap();
      METADATA_KEYS_TYPE = var4;
      Integer var3 = 1;
      var4.put("android.media.metadata.TITLE", var3);
      var4.put("android.media.metadata.ARTIST", var3);
      Integer var1 = 0;
      var4.put("android.media.metadata.DURATION", var1);
      var4.put("android.media.metadata.ALBUM", var3);
      var4.put("android.media.metadata.AUTHOR", var3);
      var4.put("android.media.metadata.WRITER", var3);
      var4.put("android.media.metadata.COMPOSER", var3);
      var4.put("android.media.metadata.COMPILATION", var3);
      var4.put("android.media.metadata.DATE", var3);
      var4.put("android.media.metadata.YEAR", var1);
      var4.put("android.media.metadata.GENRE", var3);
      var4.put("android.media.metadata.TRACK_NUMBER", var1);
      var4.put("android.media.metadata.NUM_TRACKS", var1);
      var4.put("android.media.metadata.DISC_NUMBER", var1);
      var4.put("android.media.metadata.ALBUM_ARTIST", var3);
      Integer var2 = 2;
      var4.put("android.media.metadata.ART", var2);
      var4.put("android.media.metadata.ART_URI", var3);
      var4.put("android.media.metadata.ALBUM_ART", var2);
      var4.put("android.media.metadata.ALBUM_ART_URI", var3);
      Integer var0 = 3;
      var4.put("android.media.metadata.USER_RATING", var0);
      var4.put("android.media.metadata.RATING", var0);
      var4.put("android.media.metadata.DISPLAY_TITLE", var3);
      var4.put("android.media.metadata.DISPLAY_SUBTITLE", var3);
      var4.put("android.media.metadata.DISPLAY_DESCRIPTION", var3);
      var4.put("android.media.metadata.DISPLAY_ICON", var2);
      var4.put("android.media.metadata.DISPLAY_ICON_URI", var3);
      var4.put("android.media.metadata.MEDIA_ID", var3);
      var4.put("android.media.metadata.BT_FOLDER_TYPE", var1);
      var4.put("android.media.metadata.MEDIA_URI", var3);
      var4.put("android.media.metadata.ADVERTISEMENT", var1);
      var4.put("android.media.metadata.DOWNLOAD_STATUS", var1);
   }

   MediaMetadataCompat(Bundle var1) {
      var1 = new Bundle(var1);
      this.mBundle = var1;
      MediaSessionCompat.ensureClassLoader(var1);
   }

   MediaMetadataCompat(Parcel var1) {
      this.mBundle = var1.readBundle(MediaSessionCompat.class.getClassLoader());
   }

   public static MediaMetadataCompat fromMediaMetadata(Object var0) {
      if (var0 != null && VERSION.SDK_INT >= 21) {
         Parcel var1 = Parcel.obtain();
         MediaMetadataCompatApi21.writeToParcel(var0, var1, 0);
         var1.setDataPosition(0);
         MediaMetadataCompat var2 = (MediaMetadataCompat)CREATOR.createFromParcel(var1);
         var1.recycle();
         var2.mMetadataObj = var0;
         return var2;
      } else {
         return null;
      }
   }

   public boolean containsKey(String var1) {
      return this.mBundle.containsKey(var1);
   }

   public int describeContents() {
      return 0;
   }

   public Bitmap getBitmap(String var1) {
      try {
         var3 = (Bitmap)this.mBundle.getParcelable(var1);
      } catch (Exception var2) {
         Log.w("MediaMetadata", "Failed to retrieve a key as Bitmap.", var2);
         var3 = null;
      }

      return var3;
   }

   public Bundle getBundle() {
      return new Bundle(this.mBundle);
   }

   public MediaDescriptionCompat getDescription() {
      MediaDescriptionCompat var4 = this.mDescription;
      if (var4 != null) {
         return var4;
      } else {
         String var7 = this.getString("android.media.metadata.MEDIA_ID");
         CharSequence[] var8 = new CharSequence[3];
         CharSequence var13 = this.getText("android.media.metadata.DISPLAY_TITLE");
         if (!TextUtils.isEmpty(var13)) {
            var8[0] = var13;
            var8[1] = this.getText("android.media.metadata.DISPLAY_SUBTITLE");
            var8[2] = this.getText("android.media.metadata.DISPLAY_DESCRIPTION");
         } else {
            int var3 = 0;
            int var1 = 0;

            while (var3 < 3) {
               String[] var14 = PREFERRED_DESCRIPTION_ORDER;
               if (var1 >= var14.length) {
                  break;
               }

               CharSequence var15 = this.getText(var14[var1]);
               int var2 = var3;
               if (!TextUtils.isEmpty(var15)) {
                  var8[var3] = var15;
                  var2 = var3 + 1;
               }

               var1++;
               var3 = var2;
            }
         }

         int var10 = 0;

         Uri var6;
         while (true) {
            String[] var16 = PREFERRED_BITMAP_ORDER;
            int var12 = var16.length;
            var6 = null;
            if (var10 >= var12) {
               var17 = null;
               break;
            }

            var17 = this.getBitmap(var16[var10]);
            if (var17 != null) {
               break;
            }

            var10++;
         }

         var10 = 0;

         Uri var21;
         while (true) {
            String[] var5 = PREFERRED_URI_ORDER;
            if (var10 >= var5.length) {
               var21 = null;
               break;
            }

            String var20 = this.getString(var5[var10]);
            if (!TextUtils.isEmpty(var20)) {
               var21 = Uri.parse(var20);
               break;
            }

            var10++;
         }

         String var9 = this.getString("android.media.metadata.MEDIA_URI");
         if (!TextUtils.isEmpty(var9)) {
            var6 = Uri.parse(var9);
         }

         MediaDescriptionCompat.Builder var22 = new MediaDescriptionCompat.Builder();
         var22.setMediaId(var7);
         var22.setTitle(var8[0]);
         var22.setSubtitle(var8[1]);
         var22.setDescription(var8[2]);
         var22.setIconBitmap(var17);
         var22.setIconUri(var21);
         var22.setMediaUri(var6);
         Bundle var18 = new Bundle();
         if (this.mBundle.containsKey("android.media.metadata.BT_FOLDER_TYPE")) {
            var18.putLong("android.media.extra.BT_FOLDER_TYPE", this.getLong("android.media.metadata.BT_FOLDER_TYPE"));
         }

         if (this.mBundle.containsKey("android.media.metadata.DOWNLOAD_STATUS")) {
            var18.putLong("android.media.extra.DOWNLOAD_STATUS", this.getLong("android.media.metadata.DOWNLOAD_STATUS"));
         }

         if (!var18.isEmpty()) {
            var22.setExtras(var18);
         }

         var4 = var22.build();
         this.mDescription = var4;
         return var4;
      }
   }

   public long getLong(String var1) {
      return this.mBundle.getLong(var1, 0L);
   }

   public Object getMediaMetadata() {
      if (this.mMetadataObj == null && VERSION.SDK_INT >= 21) {
         Parcel var1 = Parcel.obtain();
         this.writeToParcel(var1, 0);
         var1.setDataPosition(0);
         this.mMetadataObj = MediaMetadataCompatApi21.createFromParcel(var1);
         var1.recycle();
      }

      return this.mMetadataObj;
   }

   public RatingCompat getRating(String var1) {
      try {
         if (VERSION.SDK_INT >= 19) {
            var3 = RatingCompat.fromRating(this.mBundle.getParcelable(var1));
         } else {
            var3 = (RatingCompat)this.mBundle.getParcelable(var1);
         }
      } catch (Exception var2) {
         Log.w("MediaMetadata", "Failed to retrieve a key as Rating.", var2);
         var3 = null;
      }

      return var3;
   }

   public String getString(String var1) {
      CharSequence var2 = this.mBundle.getCharSequence(var1);
      return var2 != null ? var2.toString() : null;
   }

   public CharSequence getText(String var1) {
      return this.mBundle.getCharSequence(var1);
   }

   public Set<String> keySet() {
      return this.mBundle.keySet();
   }

   public int size() {
      return this.mBundle.size();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var1.writeBundle(this.mBundle);
   }

   @Retention(RetentionPolicy.SOURCE)
   @RestrictTo({Scope.LIBRARY_GROUP})
   public @interface BitmapKey {
   }

   public static final class Builder {
      private final Bundle mBundle;

      public Builder() {
         this.mBundle = new Bundle();
      }

      public Builder(MediaMetadataCompat var1) {
         Bundle var2 = new Bundle(var1.mBundle);
         this.mBundle = var2;
         MediaSessionCompat.ensureClassLoader(var2);
      }

      @RestrictTo({Scope.LIBRARY_GROUP})
      public Builder(MediaMetadataCompat var1, int var2) {
         this(var1);

         for (String var5 : this.mBundle.keySet()) {
            Object var4 = this.mBundle.get(var5);
            if (var4 instanceof Bitmap) {
               var4 = (Bitmap)var4;
               if (var4.getHeight() > var2 || var4.getWidth() > var2) {
                  this.putBitmap(var5, this.scaleBitmap((Bitmap)var4, var2));
               }
            }
         }
      }

      private Bitmap scaleBitmap(Bitmap var1, int var2) {
         float var3 = (float)var2;
         var3 = Math.min(var3 / (float)var1.getWidth(), var3 / (float)var1.getHeight());
         var2 = (int)((float)var1.getHeight() * var3);
         return Bitmap.createScaledBitmap(var1, (int)((float)var1.getWidth() * var3), var2, true);
      }

      public MediaMetadataCompat build() {
         return new MediaMetadataCompat(this.mBundle);
      }

      public MediaMetadataCompat.Builder putBitmap(String var1, Bitmap var2) {
         ArrayMap var3 = MediaMetadataCompat.METADATA_KEYS_TYPE;
         if (var3.containsKey(var1) && (Integer)var3.get(var1) != 2) {
            StringBuilder var4 = new StringBuilder();
            var4.append("The ");
            var4.append(var1);
            var4.append(" key cannot be used to put a Bitmap");
            throw new IllegalArgumentException(var4.toString());
         } else {
            this.mBundle.putParcelable(var1, var2);
            return this;
         }
      }

      public MediaMetadataCompat.Builder putLong(String var1, long var2) {
         ArrayMap var4 = MediaMetadataCompat.METADATA_KEYS_TYPE;
         if (var4.containsKey(var1) && (Integer)var4.get(var1) != 0) {
            StringBuilder var5 = new StringBuilder();
            var5.append("The ");
            var5.append(var1);
            var5.append(" key cannot be used to put a long");
            throw new IllegalArgumentException(var5.toString());
         } else {
            this.mBundle.putLong(var1, var2);
            return this;
         }
      }

      public MediaMetadataCompat.Builder putRating(String var1, RatingCompat var2) {
         ArrayMap var3 = MediaMetadataCompat.METADATA_KEYS_TYPE;
         if (var3.containsKey(var1) && (Integer)var3.get(var1) != 3) {
            StringBuilder var4 = new StringBuilder();
            var4.append("The ");
            var4.append(var1);
            var4.append(" key cannot be used to put a Rating");
            throw new IllegalArgumentException(var4.toString());
         } else {
            if (VERSION.SDK_INT >= 19) {
               this.mBundle.putParcelable(var1, (Parcelable)var2.getRating());
            } else {
               this.mBundle.putParcelable(var1, var2);
            }

            return this;
         }
      }

      public MediaMetadataCompat.Builder putString(String var1, String var2) {
         ArrayMap var3 = MediaMetadataCompat.METADATA_KEYS_TYPE;
         if (var3.containsKey(var1) && (Integer)var3.get(var1) != 1) {
            StringBuilder var4 = new StringBuilder();
            var4.append("The ");
            var4.append(var1);
            var4.append(" key cannot be used to put a String");
            throw new IllegalArgumentException(var4.toString());
         } else {
            this.mBundle.putCharSequence(var1, var2);
            return this;
         }
      }

      public MediaMetadataCompat.Builder putText(String var1, CharSequence var2) {
         ArrayMap var3 = MediaMetadataCompat.METADATA_KEYS_TYPE;
         if (var3.containsKey(var1) && (Integer)var3.get(var1) != 1) {
            StringBuilder var4 = new StringBuilder();
            var4.append("The ");
            var4.append(var1);
            var4.append(" key cannot be used to put a CharSequence");
            throw new IllegalArgumentException(var4.toString());
         } else {
            this.mBundle.putCharSequence(var1, var2);
            return this;
         }
      }
   }

   @Retention(RetentionPolicy.SOURCE)
   @RestrictTo({Scope.LIBRARY_GROUP})
   public @interface LongKey {
   }

   @Retention(RetentionPolicy.SOURCE)
   @RestrictTo({Scope.LIBRARY_GROUP})
   public @interface RatingKey {
   }

   @Retention(RetentionPolicy.SOURCE)
   @RestrictTo({Scope.LIBRARY_GROUP})
   public @interface TextKey {
   }
}
