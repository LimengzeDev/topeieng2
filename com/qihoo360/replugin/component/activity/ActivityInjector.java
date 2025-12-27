package com.qihoo360.replugin.component.activity;

import android.app.Activity;
import android.app.ActivityManager.TaskDescription;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.MP;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.component.ComponentList;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.model.PluginInfo;

public class ActivityInjector {
    public static final String TAG = "activity-injector";

    private static Bitmap getIcon(Activity activity, ActivityInfo activityInfo) {
        Resources resources = activity.getResources();
        Drawable iconById = getIconById(resources, activityInfo.icon);
        if (iconById == null) {
            iconById = getIconById(resources, activityInfo.applicationInfo.icon);
        }
        if (iconById == null) {
            Context b = RePluginInternal.b();
            iconById = getIconById(b.getResources(), b.getApplicationInfo().icon);
        }
        Object obj = null;
        if (iconById instanceof BitmapDrawable) {
            obj = ((BitmapDrawable) iconById).getBitmap();
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("bitmap = ");
            stringBuilder.append(obj);
            PluginServiceManager.a(TAG, stringBuilder.toString());
        }
        return obj;
    }

    private static String getLabel(Activity activity, ActivityInfo activityInfo) {
        Resources resources = activity.getResources();
        String labelById = getLabelById(resources, activityInfo.labelRes);
        if (TextUtils.isEmpty(labelById)) {
            labelById = getLabelById(resources, activityInfo.applicationInfo.labelRes);
        }
        if (TextUtils.isEmpty(labelById)) {
            Context b = RePluginInternal.b();
            labelById = getLabelById(b.getResources(), b.getApplicationInfo().labelRes);
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("label = ");
            stringBuilder.append(labelById);
            PluginServiceManager.a(TAG, stringBuilder.toString());
        }
        return labelById;
    }

    private static void injectTaskDescription(Activity activity, ActivityInfo activityInfo) {
        if (VERSION.SDK_INT >= 21 && activity != null) {
            if (activityInfo != null) {
                boolean z = LogDebug.a;
                String str = TAG;
                if (z) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("activity = ");
                    stringBuilder.append(activity);
                    PluginServiceManager.a(str, stringBuilder.toString());
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("ai = ");
                    stringBuilder.append(activityInfo);
                    PluginServiceManager.a(str, stringBuilder.toString());
                }
                String label = getLabel(activity, activityInfo);
                if (!TextUtils.isEmpty(label)) {
                    Bitmap icon = getIcon(activity, activityInfo);
                    Object taskDescription = icon != null ? new TaskDescription(label, icon) : new UniqueKeyTreeMap(label);
                    if (z) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("td = ");
                        stringBuilder2.append(taskDescription);
                        PluginServiceManager.a(str, stringBuilder2.toString());
                    }
                    activity.setTaskDescription(taskDescription);
                }
            }
        }
    }

    public static boolean inject(Activity activity, String str, String str2) {
        boolean z = false;
        PluginInfo b = MP.b(str, false);
        if (b == null) {
            return false;
        }
        ComponentList fetchComponentList = RePlugin.fetchComponentList(str);
        if (fetchComponentList == null) {
            return false;
        }
        ActivityInfo activity2 = fetchComponentList.getActivity(str2);
        if (activity2 != null && inject(activity, activity2, b.getFrameworkVersion())) {
            z = true;
        }
        return z;
    }

    private static Drawable getIconById(Resources resources, int i) {
        if (i == 0) {
            return null;
        }
        try {
            return resources.getDrawable(i);
        } catch (NotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static String getLabelById(Resources resources, int i) {
        if (i == 0) {
            return null;
        }
        try {
            return resources.getString(i);
        } catch (NotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static boolean inject(Activity activity, ActivityInfo activityInfo, int i) {
        if (i >= 4) {
            injectTaskDescription(activity, activityInfo);
        }
        return true;
    }
}