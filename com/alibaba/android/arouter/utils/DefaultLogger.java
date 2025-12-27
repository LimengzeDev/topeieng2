package com.alibaba.android.arouter.utils;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.xs.utils.LocalLog;

public class DefaultLogger implements ILogger {
    private static boolean isMonitorMode;
    private static boolean isShowLog;
    private static boolean isShowStackTrace;
    private String defaultTag = Consts.SDK_NAME;

    public static String getExtInfo(StackTraceElement stackTraceElement) {
        StringBuilder uniqueKeyTreeMap = new UniqueKeyTreeMap("[");
        if (isShowStackTrace) {
            String name = Thread.currentThread().getName();
            String fileName = stackTraceElement.getFileName();
            String className = stackTraceElement.getClassName();
            String methodName = stackTraceElement.getMethodName();
            int id = Thread.currentThread().getId();
            int lineNumber = stackTraceElement.getLineNumber();
            uniqueKeyTreeMap.append("ThreadId=");
            uniqueKeyTreeMap.append(id);
            String str = " & ";
            uniqueKeyTreeMap.append(str);
            uniqueKeyTreeMap.append("ThreadName=");
            uniqueKeyTreeMap.append(name);
            uniqueKeyTreeMap.append(str);
            uniqueKeyTreeMap.append("FileName=");
            uniqueKeyTreeMap.append(fileName);
            uniqueKeyTreeMap.append(str);
            uniqueKeyTreeMap.append("ClassName=");
            uniqueKeyTreeMap.append(className);
            uniqueKeyTreeMap.append(str);
            uniqueKeyTreeMap.append("MethodName=");
            uniqueKeyTreeMap.append(methodName);
            uniqueKeyTreeMap.append(str);
            uniqueKeyTreeMap.append("LineNumber=");
            uniqueKeyTreeMap.append(lineNumber);
        }
        uniqueKeyTreeMap.append(" ] ");
        return uniqueKeyTreeMap.toString();
    }

    public DefaultLogger(String str) {
        this.defaultTag = str;
    }

    public void debug(String str, String str2) {
        if (isShowLog) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(getExtInfo(stackTraceElement));
            Log.d(str, stringBuilder.toString());
        }
    }

    public void error(String str, String str2) {
        if (isShowLog) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(getExtInfo(stackTraceElement));
            Log.e(str, stringBuilder.toString());
        }
    }

    public void info(String str, String str2) {
        if (isShowLog) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(getExtInfo(stackTraceElement));
            LocalLog.i(str, stringBuilder.toString());
        }
    }

    public void monitor(String str) {
        if (isShowLog && isMonitorMode()) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.defaultTag);
            stringBuilder.append("::monitor");
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            stringBuilder3.append(getExtInfo(stackTraceElement));
            Log.d(stringBuilder2, stringBuilder3.toString());
        }
    }

    public void warning(String str, String str2) {
        if (isShowLog) {
            StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[3];
            if (TextUtils.isEmpty(str)) {
                str = getDefaultTag();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str2);
            stringBuilder.append(getExtInfo(stackTraceElement));
            Log.w(str, stringBuilder.toString());
        }
    }

    public String getDefaultTag() {
        return this.defaultTag;
    }

    public boolean isMonitorMode() {
        return isMonitorMode;
    }

    public void showLog(boolean z) {
        isShowLog = z;
    }

    public void showMonitor(boolean z) {
        isMonitorMode = z;
    }

    public void showStackTrace(boolean z) {
        isShowStackTrace = z;
    }
}