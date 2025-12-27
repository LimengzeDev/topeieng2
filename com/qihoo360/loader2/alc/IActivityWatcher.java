package com.qihoo360.loader2.alc;

import android.os.IInterface;
import android.os.RemoteException;

public interface IActivityWatcher extends IInterface {
    void activityResuming(int i) throws RemoteException;

    void closingSystemDialogs(String str) throws RemoteException;
}