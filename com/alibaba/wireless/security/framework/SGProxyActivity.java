package com.alibaba.wireless.security.framework;

import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.Resources.Theme;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import s.h.e.l.l.C;

public class SGProxyActivity extends Activity {
    private d a;
    private Theme b;
    private String c;
    private Activity d;
    private a e;

    static {
        C.i(167772162);
    }

    private void a() {
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    public AssetManager getAssets() {
        return null;
    }

    public ClassLoader getClassLoader() {
        return null;
    }

    public Resources getResources() {
        return null;
    }

    public Theme getTheme() {
        return null;
    }

    protected void onActivityResult(int i, int i2, Intent intent) {
    }

    public void onAttachFragment(Fragment fragment) {
    }

    public void onAttachedToWindow() {
    }

    public void onBackPressed() {
    }

    public void onConfigurationChanged(Configuration configuration) {
    }

    public void onContentChanged() {
    }

    protected native void onCreate(Bundle bundle);

    public CharSequence onCreateDescription() {
        return null;
    }

    public View onCreatePanelView(int i) {
        return null;
    }

    public boolean onCreateThumbnail(Bitmap bitmap, Canvas canvas) {
        return false;
    }

    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return null;
    }

    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return null;
    }

    protected void onDestroy() {
    }

    public void onDetachedFromWindow() {
    }

    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        return false;
    }

    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return false;
    }

    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        return false;
    }

    protected void onNewIntent(Intent intent) {
    }

    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPanelClosed(int i, Menu menu) {
    }

    protected void onPause() {
    }

    protected void onPostResume() {
    }

    protected void onRestart() {
    }

    protected void onRestoreInstanceState(Bundle bundle) {
    }

    protected void onResume() {
    }

    protected void onSaveInstanceState(Bundle bundle) {
    }

    protected void onStart() {
    }

    protected void onStop() {
    }

    public void startActivity(Intent intent) {
    }

    public ComponentName startService(Intent intent) {
        return null;
    }
}