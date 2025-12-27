package com.luck.picture.lib;

import android.content.Context;
import android.content.ContextWrapper;
import android.media.MediaPlayer;
import android.media.MediaPlayer.OnCompletionListener;
import android.media.MediaPlayer.OnErrorListener;
import android.media.MediaPlayer.OnPreparedListener;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.VideoView;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import s.h.e.l.l.C;

public class PictureVideoPlayActivity extends PictureBaseActivity implements OnErrorListener, OnPreparedListener, OnCompletionListener, OnClickListener {
    private ImageButton ibLeftBack;
    private ImageView iv_play;
    private MediaController mMediaController;
    private int mPositionWhenPaused;
    private VideoView mVideoView;
    private String videoPath;

    /* renamed from: com.luck.picture.lib.PictureVideoPlayActivity$1 */
    class AnonymousClass1 extends ContextWrapper {
        final /* synthetic */ PictureVideoPlayActivity this$0;

        AnonymousClass1(PictureVideoPlayActivity pictureVideoPlayActivity, Context context) {
        }

        public Object getSystemService(String str) {
            return null;
        }
    }

    static {
        C.i(167772168);
    }

    private /* synthetic */ boolean b(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    protected void attachBaseContext(Context context) {
    }

    public /* synthetic */ boolean c(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    public int getResourceId() {
        return 0;
    }

    protected void initPictureSelectorStyle() {
    }

    protected void initWidgets() {
    }

    public boolean isImmersive() {
        return false;
    }

    public boolean isRequestedOrientation() {
        return false;
    }

    public void onBackPressed() {
    }

    @SensorsDataInstrumented
    public void onClick(View view) {
    }

    public void onCompletion(MediaPlayer mediaPlayer) {
    }

    protected native void onCreate(Bundle bundle);

    protected void onDestroy() {
    }

    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        return false;
    }

    public void onPause() {
    }

    public void onPrepared(MediaPlayer mediaPlayer) {
    }

    public void onResume() {
    }

    public void onStart() {
    }
}