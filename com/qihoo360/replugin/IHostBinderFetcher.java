package com.qihoo360.replugin;

import android.os.IBinder;

public interface IHostBinderFetcher {
    IBinder query(String str);
}