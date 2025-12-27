package com.tpln.module.story

import android.content.Context
import android.net.Uri
import androidx.fragment.app.FragmentActivity
import com.alibaba.android.arouter.facade.annotation.Route
import com.alibaba.android.arouter.launcher.ARouter
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils
import com.readapp.basecommon.commonutils.download.FileDownLoaderUtils.OnDownLoadListener
import com.tpln.core.router.provider.OnPwdListener
import com.tpln.core.router.provider.SecurityProvider
import com.tpln.core.utils.L
import com.tpln.dailystory.StoryConstantKt
import com.tpln.dailystory.provider.TransferSkipProvider
import java.util.HashMap
import kotlin.jvm.functions.Function1
import kotlin.jvm.internal.Intrinsics
import org.jetbrains.annotations.Nullable

@Route(path = "/transfer/provider_skip/ProviderImpl")
class TransferSkipProviderImpl : TransferSkipProvider {
   public final val downloadCountCache: HashMap<String, Int> = new HashMap()


   public open fun downLoadMP3(videoUrl: String?, listener: (Boolean) -> Unit) {
      Intrinsics.g(var2, "listener");
      if (var1 != null) {
         var var5: FileDownLoaderUtils = new FileDownLoaderUtils();
         var var4: java.lang.String = Uri.parse(var1).getLastPathSegment();
         var var3: StringBuilder = new StringBuilder();
         var3.append(StoryConstantKt.getGLocalReadStoryMp3DataPath());
         var3.append(var4);
         var var6: java.lang.String = var3.toString();
         var var7: HashMap = this.downloadCountCache;
         var var10: Int = this.downloadCountCache.get(var1);
         var var8: Int = var10;
         if (var10 == null) {
            var8 = 0;
         }

         var7.put(var1, var8 + 1);
         var3 = new StringBuilder();
         var3.append("开始第");
         var3.append(this.downloadCountCache.get(var1));
         var3.append("次下载：");
         var3.append(var1);
         L.dl("每日故事", var3.toString());
         var5.setOnDownLoadListener(new OnDownLoadListener(var6, this, var1, var2) {
            final Function1<java.lang.Boolean, Unit> $listener;
            final java.lang.String $savePath;
            final java.lang.String $videoUrl;
            final TransferSkipProviderImpl this$0;

            public void completed() {
            }

            public void error(@Nullable java.lang.Throwable var1) {
            }

            public void onPause() {
            }

            public void progress(int var1) {
            }
         });
         var5.ienglishDownLoad(var1, var6);
      }
   }

   public open fun init(context: Context?) {
   }

   public open fun openThinkDay(fragmentActivity: FragmentActivity?) {
      (ARouter.getInstance().navigation(SecurityProvider.class) as SecurityProvider).openThePasswordBox(var1, 1, 11, new OnPwdListener() {
         public void onPwdCheckSuccess(@Nullable FragmentActivity var1, int var2) {
         }
      });
   }
}
