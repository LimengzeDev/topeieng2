package com.tope365.readapp.maincomponent.ui.activity;

import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.commonutils.CommonUtils;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.MdmUtils.Companion;
import com.tpln.refactor.R.drawable;
import com.tpln.refactor.R.id;
import com.tpln.refactor.R.layout;
import com.tpln.refactor.R.string;
import com.tpln.sensors.SensorUtilsKt;
import java.util.HashMap;

@Route(
   name = "护眼设置",
   path = "/maincomponent/eyesetting"
)
public class EyeSettingActivity extends BaseMvcActivity implements OnClickListener {
   private String TAG = "EyeSettingActivity";
   private ImageView ivEyeSetting1;
   private ImageView ivEyeSetting2;
   private RelativeLayout rlEyeSetting1;
   private RelativeLayout rlEyeSetting2;
   private RelativeLayout rlTitle;
   private TextView tvTitle1;
   private TextView tvTitle2;

   private void assignViews() {
      this.rlTitle = (RelativeLayout)this.findViewById(id.rl_title);
      this.rlEyeSetting1 = (RelativeLayout)this.findViewById(id.rl_eye_setting1);
      this.tvTitle1 = (TextView)this.findViewById(id.tv_title_1);
      this.ivEyeSetting1 = (ImageView)this.findViewById(id.iv_eye_setting1);
      this.rlEyeSetting2 = (RelativeLayout)this.findViewById(id.rl_eye_setting2);
      this.tvTitle2 = (TextView)this.findViewById(id.tv_title_2);
      this.ivEyeSetting2 = (ImageView)this.findViewById(id.iv_eye_setting2);
      this.rlTitle.setOnClickListener(this);
      this.rlEyeSetting1.setOnClickListener(this);
      this.rlEyeSetting2.setOnClickListener(this);
   }

   private String getEyeCareVideo() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: new java/io/File
      // 003: astore 2
      // 004: new java/lang/StringBuilder
      // 007: astore 3
      // 008: aload 3
      // 009: invokespecial java/lang/StringBuilder.<init> ()V
      // 00c: aload 3
      // 00d: getstatic com/readapp/basecommon/AppConstant.GLocalDataDirPath Ljava/lang/String;
      // 010: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 013: pop
      // 014: aload 3
      // 015: ldc "eyecare.mp4"
      // 017: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01a: pop
      // 01b: aload 2
      // 01c: aload 3
      // 01d: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 020: invokespecial java/io/File.<init> (Ljava/lang/String;)V
      // 023: aload 2
      // 024: invokevirtual java/io/File.exists ()Z
      // 027: ifeq 03b
      // 02a: aload 2
      // 02b: invokevirtual java/io/File.length ()J
      // 02e: lconst_0
      // 02f: lcmp
      // 030: ifne 036
      // 033: goto 03b
      // 036: aconst_null
      // 037: astore 3
      // 038: goto 09a
      // 03b: aload 0
      // 03c: invokevirtual androidx/appcompat/app/AppCompatActivity.getResources ()Landroid/content/res/Resources;
      // 03f: invokevirtual android/content/res/Resources.getAssets ()Landroid/content/res/AssetManager;
      // 042: ldc "mp4/eyecare.mp4"
      // 044: invokevirtual android/content/res/AssetManager.open (Ljava/lang/String;)Ljava/io/InputStream;
      // 047: astore 6
      // 049: aload 2
      // 04a: invokevirtual java/io/File.getParentFile ()Ljava/io/File;
      // 04d: invokevirtual java/io/File.mkdir ()Z
      // 050: pop
      // 051: aload 2
      // 052: invokevirtual java/io/File.createNewFile ()Z
      // 055: pop
      // 056: goto 05e
      // 059: astore 3
      // 05a: aload 3
      // 05b: invokevirtual java/io/IOException.printStackTrace ()V
      // 05e: sipush 2048
      // 061: newarray 8
      // 063: astore 7
      // 065: new java/io/FileOutputStream
      // 068: astore 5
      // 06a: aload 5
      // 06c: aload 2
      // 06d: invokespecial java/io/FileOutputStream.<init> (Ljava/io/File;)V
      // 070: aload 5
      // 072: astore 4
      // 074: aload 5
      // 076: astore 2
      // 077: aload 6
      // 079: aload 7
      // 07b: invokevirtual java/io/InputStream.read ([B)I
      // 07e: istore 1
      // 07f: aload 5
      // 081: astore 3
      // 082: iload 1
      // 083: bipush -1
      // 084: if_icmple 09a
      // 087: aload 5
      // 089: astore 4
      // 08b: aload 5
      // 08d: astore 2
      // 08e: aload 5
      // 090: aload 7
      // 092: bipush 0
      // 093: iload 1
      // 094: invokevirtual java/io/FileOutputStream.write ([BII)V
      // 097: goto 070
      // 09a: aload 3
      // 09b: astore 4
      // 09d: aload 3
      // 09e: astore 2
      // 09f: new java/lang/StringBuilder
      // 0a2: astore 5
      // 0a4: aload 3
      // 0a5: astore 4
      // 0a7: aload 3
      // 0a8: astore 2
      // 0a9: aload 5
      // 0ab: invokespecial java/lang/StringBuilder.<init> ()V
      // 0ae: aload 3
      // 0af: astore 4
      // 0b1: aload 3
      // 0b2: astore 2
      // 0b3: aload 5
      // 0b5: getstatic com/readapp/basecommon/AppConstant.GLocalDataDirPath Ljava/lang/String;
      // 0b8: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0bb: pop
      // 0bc: aload 3
      // 0bd: astore 4
      // 0bf: aload 3
      // 0c0: astore 2
      // 0c1: aload 5
      // 0c3: ldc "eyecare.mp4"
      // 0c5: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0c8: pop
      // 0c9: aload 3
      // 0ca: astore 4
      // 0cc: aload 3
      // 0cd: astore 2
      // 0ce: aload 5
      // 0d0: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 0d3: astore 5
      // 0d5: aload 3
      // 0d6: ifnull 0e7
      // 0d9: aload 3
      // 0da: invokevirtual java/io/FileOutputStream.close ()V
      // 0dd: goto 0e7
      // 0e0: astore 2
      // 0e1: aload 2
      // 0e2: invokevirtual java/lang/Exception.printStackTrace ()V
      // 0e5: aconst_null
      // 0e6: areturn
      // 0e7: aload 5
      // 0e9: areturn
      // 0ea: astore 3
      // 0eb: goto 0f9
      // 0ee: astore 2
      // 0ef: aconst_null
      // 0f0: astore 4
      // 0f2: goto 11a
      // 0f5: astore 3
      // 0f6: aconst_null
      // 0f7: astore 4
      // 0f9: aload 4
      // 0fb: astore 2
      // 0fc: aload 3
      // 0fd: invokevirtual java/lang/Exception.printStackTrace ()V
      // 100: aload 4
      // 102: ifnull 112
      // 105: aload 4
      // 107: invokevirtual java/io/FileOutputStream.close ()V
      // 10a: goto 112
      // 10d: astore 2
      // 10e: aload 2
      // 10f: invokevirtual java/lang/Exception.printStackTrace ()V
      // 112: aconst_null
      // 113: areturn
      // 114: astore 3
      // 115: aload 2
      // 116: astore 4
      // 118: aload 3
      // 119: astore 2
      // 11a: aload 4
      // 11c: ifnull 12e
      // 11f: aload 4
      // 121: invokevirtual java/io/FileOutputStream.close ()V
      // 124: goto 12e
      // 127: astore 2
      // 128: aload 2
      // 129: invokevirtual java/lang/Exception.printStackTrace ()V
      // 12c: aconst_null
      // 12d: areturn
      // 12e: aload 2
      // 12f: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void toSet1() {
      this.rlEyeSetting1.setClickable(false);

      Exception var10000;
      label40: {
         label33: {
            TPSKV var1;
            try {
               var1 = TPSKV.INSTANCE;
               if (TPSKVExtKt.getIsOpenEyeSetting1(var1)) {
                  this.ivEyeSetting1.setBackgroundResource(drawable.icon_more_close);
                  TPSKVExtKt.setIsOpenEyeSetting1(var1, false);
                  MdmUtils.Companion.getINSTANCE().setDistanceInduction(false);
                  break label33;
               }
            } catch (Exception var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label40;
            }

            try {
               this.ivEyeSetting1.setBackgroundResource(drawable.icon_more_open);
               TPSKVExtKt.setIsOpenEyeSetting1(var1, true);
               Companion var5 = MdmUtils.Companion;
               var5.getINSTANCE().setDistanceInduction(true);
               if (CommonUtils.isHwChannel()) {
                  var5.getINSTANCE().setVideo(this.getEyeCareVideo());
               }
            } catch (Exception var3) {
               var10000 = var3;
               boolean var7 = false;
               break label40;
            }
         }

         try {
            this.rlEyeSetting1.setClickable(true);
            return;
         } catch (Exception var2) {
            var10000 = var2;
            boolean var8 = false;
         }
      }

      Exception var6 = var10000;
      var6.printStackTrace();
      this.rlEyeSetting1.setClickable(true);
   }

   private void toSet2() {
      this.rlEyeSetting2.setClickable(false);

      try {
         TPSKV var1 = TPSKV.INSTANCE;
         if (TPSKVExtKt.getIsEyeProtection(var1)) {
            TPSKVExtKt.setIsEyeProtection(var1, false);
            this.ivEyeSetting2.setBackgroundResource(drawable.icon_more_close);
            MdmUtils.Companion.getINSTANCE().setColorBlindnessDisable();
         } else {
            TPSKVExtKt.setIsEyeProtection(var1, true);
            this.ivEyeSetting2.setBackgroundResource(drawable.icon_more_open);
            MdmUtils.Companion.getINSTANCE().setColorBlindnessEnable();
         }
      } catch (Exception var2) {
         var2.printStackTrace();
      }

      this.rlEyeSetting2.setClickable(true);
   }

   public void initBefore() {
   }

   public void initView() {
      this.assignViews();
   }

   public void initdata() {
      if (AppManagerKt.getDeviceType() != PadType.I4 && AppManagerKt.getDeviceType() != PadType.I5 && AppManagerKt.getDeviceType() != PadType.I5NORMAL) {
         this.rlEyeSetting1.setVisibility(0);
         if (TPSKVExtKt.getIsOpenEyeSetting1(TPSKV.INSTANCE)) {
            this.ivEyeSetting1.setBackgroundResource(drawable.icon_more_open);
         } else {
            this.ivEyeSetting1.setBackgroundResource(drawable.icon_more_close);
         }
      } else {
         this.rlEyeSetting1.setVisibility(8);
      }

      if (TPSKVExtKt.getIsEyeProtection(TPSKV.INSTANCE)) {
         this.ivEyeSetting2.setBackgroundResource(drawable.icon_more_open);
      } else {
         this.ivEyeSetting2.setBackgroundResource(drawable.icon_more_close);
      }
   }

   @SensorsDataInstrumented
   public void onClick(View var1) {
      int var2 = var1.getId();
      if (var2 == id.rl_title) {
         this.finish();
      } else if (var2 == id.rl_eye_setting1) {
         this.toSet1();
      } else if (var2 == id.rl_eye_setting2) {
         this.toSet2();
      }

      SensorsDataAutoTrackHelper.trackViewOnClick(var1);
   }

   protected void onStop() {
      super.onStop();
      SensorUtilsKt.bindTrack("1438391747948933303", new HashMap());
   }

   public <E> void onSuccess(int var1, String var2, E var3) {
   }

   public void onfail(int var1, String var2) {
   }

   public void reflash() {
      SensorUtilsKt.bindTrack("1438214819276649615", new HashMap());
   }

   public boolean setHasWL() {
      return false;
   }

   public String setTag() {
      return this.getResources().getString(string.maincomponent_help_eyeshield);
   }

   public int setXMLView() {
      return layout.acitivity_eye_setting;
   }
}
