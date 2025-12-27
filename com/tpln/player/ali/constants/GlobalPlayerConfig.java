package com.tpln.player.ali.constants;

import com.aliyun.player.IPlayer.MirrorMode;
import com.aliyun.player.IPlayer.RotateMode;
import java.io.File;

public class GlobalPlayerConfig {
   public static boolean AUTH_TYPE_CHECKED = false;
   public static final String CACHE_DIR_PATH;
   public static final String DOWNLOAD_DIR_PATH;
   public static final String ENCRYPT_DIR_PATH;
   public static boolean IS_BARRAGE = true;
   public static boolean IS_MARQUEE = false;
   public static boolean IS_PICTRUE = false;
   public static boolean IS_TRAILER = false;
   public static boolean IS_VIDEO = false;
   public static boolean IS_WATERMARK = false;
   public static boolean LIVE_STS_TYPE_CHECKED = false;
   public static boolean MPS_TYPE_CHECKED = false;
   public static final String SNAP_SHOT_PATH;
   public static boolean STS_TYPE_CHECKED = false;
   public static boolean URL_TYPE_CHECKED = false;
   public static GlobalPlayerConfig.PLAYTYPE mCurrentPlayType = GlobalPlayerConfig.PLAYTYPE.DEFAULT;
   public static boolean mEnableHardDecodeType = true;
   public static String mLiveExpiration = "";
   public static String mLiveStsAccessKeyId = "";
   public static String mLiveStsAccessKeySecret = "";
   public static String mLiveStsApp = "";
   public static String mLiveStsDomain = "";
   public static String mLiveStsSecurityToken = "";
   public static String mLiveStsStream = "";
   public static String mLiveStsUrl = "";
   public static MirrorMode mMirrorMode = MirrorMode.MIRROR_MODE_NONE;
   public static String mMpsAccessKeyId = "";
   public static String mMpsAccessKeySecret = "";
   public static String mMpsAuthInfo = "";
   public static String mMpsHlsUriToken = "";
   public static String mMpsRegion = "";
   public static String mMpsSecurityToken = "";
   public static String mPlayAuth = "";
   public static int mPreviewTime = -1;
   public static String mRegion = "cn-shanghai";
   public static RotateMode mRotateMode = RotateMode.ROTATE_0;
   public static String mStsAccessKeyId = "STS.NUQDZjeMA3eRPFjKN8V7jBUA4";
   public static String mStsAccessKeySecret = "BqJPznH3JNHU2Wp8xbTrVCY8uMK2TjyFA6otSFuaV1WJ";
   public static String mStsSecurityToken = "CAISggJ1q6Ft5B2yfSjIr5bkD+DeiJJghKe5UmDbr05tWrhGrZDq1jz2IHlMenVuB+8ftvQ2lW1R5/YelrhvRoRZAFfJdtBx6ZIS9wqkbtJUVzt1TvpW5qe+EE2/VjTdvqaLEcSbIfrZfvCyESem8gZ43br9cxi7QlWhKufnoJV7b9MRLGbaACRBCIUUXHwAzvUXLnzML/2gHwf3i27LdipStxF7lHl05NbUoKTeyGKH0QSkk7NM/NqrfMD0P5U9BvolDYfpht4RX7HazStd5yJN8KpLl6Fe8V/FxIrEWwcNvUvZarKEq4wydV4pOrJcEqpFveX6i/p0//DejJjncovGj0vg404agAEGisc0nXwSCkuqXx2gFLjJmBCczpZqby7Zguc9mEnhuIx8y4fCJPvJwc4S9HRezYe7ejTjbEGYjWIfSNrbW8QRTdNlhiWRo6N8qdOwc1JcbaHZDhC8xyHNBeqZbx2xrdbtnYyqUJMXL7s4gHAf7cnpNhlweilGd84iyKvt6U6z2w==";
   public static String mUrlPath = "";
   public static String mVid = "";

   static {
      StringBuilder var1 = new StringBuilder();
      var1.append("snapShot");
      String var0 = File.separator;
      var1.append(var0);
      SNAP_SHOT_PATH = var1.toString();
      var1 = new StringBuilder();
      var1.append("cache");
      var1.append(var0);
      CACHE_DIR_PATH = var1.toString();
      var1 = new StringBuilder();
      var1.append("download");
      var1.append(var0);
      DOWNLOAD_DIR_PATH = var1.toString();
      var1 = new StringBuilder();
      var1.append("encrypt");
      var1.append(var0);
      ENCRYPT_DIR_PATH = var1.toString();
   }

   public static class Intent_Key {
      public static final String LOCAL_VIDEO_PATH = "local_video_path";
      public static final String NEED_ONLY_FULL_SCREEN = "need_only_full_screen";
   }

   public static enum PLAYTYPE {
      AUTH,
      DEFAULT,
      LIVE_STS,
      MPS,
      STS,
      URL;
      private static final GlobalPlayerConfig.PLAYTYPE[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         GlobalPlayerConfig.PLAYTYPE var2 = new GlobalPlayerConfig.PLAYTYPE();
         DEFAULT = var2;
         GlobalPlayerConfig.PLAYTYPE var3 = new GlobalPlayerConfig.PLAYTYPE();
         URL = var3;
         GlobalPlayerConfig.PLAYTYPE var4 = new GlobalPlayerConfig.PLAYTYPE();
         STS = var4;
         GlobalPlayerConfig.PLAYTYPE var5 = new GlobalPlayerConfig.PLAYTYPE();
         MPS = var5;
         GlobalPlayerConfig.PLAYTYPE var0 = new GlobalPlayerConfig.PLAYTYPE();
         AUTH = var0;
         GlobalPlayerConfig.PLAYTYPE var1 = new GlobalPlayerConfig.PLAYTYPE();
         LIVE_STS = var1;
         $VALUES = new GlobalPlayerConfig.PLAYTYPE[]{var2, var3, var4, var5, var0, var1};
      }
   }

   public static class PlayCacheConfig {
      public static final boolean DEFAULT_ENABLE_CACHE = false;
      public static final int DEFAULT_MAX_DURATION_S = 100;
      public static final int DEFAULT_MAX_SIZE_MB = 200;
      public static String mDir;
      public static boolean mEnableCache;
      public static int mMaxDurationS;
      public static int mMaxSizeMB;
   }

   public static class PlayConfig {
      public static final boolean DEFAULT_ENABLE_CLEAR_WHEN_STOP = false;
      public static final boolean DEFAULT_ENABLE_SEI = false;
      public static final int DEFAULT_HIGH_BUFFER_DURATION;
      public static final int DEFAULT_MAX_BUFFER_DURATION;
      public static final int DEFAULT_MAX_DELAY_TIME;
      public static final int DEFAULT_NETWORK_RETRY_COUNT = 2;
      public static final int DEFAULT_NETWORK_TIMEOUT = 15000;
      public static final int DEFAULT_PROBE_SIZE = -1;
      public static final int DEFAULT_START_BUFFER_DURATION;
      private static final boolean IS_ARTC_URL;
      private static final boolean IS_ARTP_URL;
      private static int MAX_DELAY_TIME_RESULT;
      public static boolean mAutoSwitchOpen;
      public static boolean mEnableAccurateSeekModule;
      public static boolean mEnableClearWhenStop;
      public static boolean mEnablePlayBackground;
      public static boolean mEnableSei;
      public static int mHighBufferDuration;
      public static String mHttpProxy;
      public static int mMaxBufferDuration;
      public static int mMaxDelayTime;
      public static int mMaxProbeSize;
      public static int mNetworkRetryCount;
      public static int mNetworkTimeout;
      public static String mReferrer;
      public static int mStartBufferDuration;

      static {
         GlobalPlayerConfig.PLAYTYPE var6 = GlobalPlayerConfig.mCurrentPlayType;
         GlobalPlayerConfig.PLAYTYPE var7 = GlobalPlayerConfig.PLAYTYPE.URL;
         boolean var4;
         if (var6 == var7 && GlobalPlayerConfig.mUrlPath.startsWith("artc")) {
            var4 = true;
         } else {
            var4 = false;
         }

         IS_ARTC_URL = var4;
         boolean var5;
         if (GlobalPlayerConfig.mCurrentPlayType == var7 && GlobalPlayerConfig.mUrlPath.startsWith("artp")) {
            var5 = true;
         } else {
            var5 = false;
         }

         IS_ARTP_URL = var5;
         if (var4) {
            MAX_DELAY_TIME_RESULT = 0;
         } else if (var5) {
            MAX_DELAY_TIME_RESULT = 100;
         } else {
            MAX_DELAY_TIME_RESULT = 5000;
         }

         short var1 = 10;
         short var0;
         if (var4) {
            var0 = 10;
         } else {
            var0 = 500;
         }

         DEFAULT_START_BUFFER_DURATION = var0;
         if (!var4) {
            var1 = 3000;
         }

         DEFAULT_HIGH_BUFFER_DURATION = var1;
         char var2;
         if (var4) {
            var2 = 150;
         } else {
            var2 = '썐';
         }

         DEFAULT_MAX_BUFFER_DURATION = var2;
         int var3 = MAX_DELAY_TIME_RESULT;
         DEFAULT_MAX_DELAY_TIME = var3;
         mStartBufferDuration = var0;
         mHighBufferDuration = var1;
         mMaxBufferDuration = var2;
         mMaxDelayTime = var3;
         mMaxProbeSize = -1;
         mNetworkTimeout = 15000;
         mNetworkRetryCount = 2;
         mEnableSei = false;
         mEnableClearWhenStop = false;
         mAutoSwitchOpen = false;
         mEnableAccurateSeekModule = true;
         mEnablePlayBackground = false;
      }
   }
}
