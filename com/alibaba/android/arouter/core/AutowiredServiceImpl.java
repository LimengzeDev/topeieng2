package com.alibaba.android.arouter.core;

import android.content.Context;
import android.util.LruCache;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.template.ISyringe;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.alibaba.android.arouter.utils.Consts;
import java.util.ArrayList;
import java.util.List;

@Route(path = "/arouter/service/autowired")
public class AutowiredServiceImpl implements AutowiredService {
    private List<String> blackList;
    private LruCache<String, ISyringe> classCache;

    public void autowire(Object obj) {
        String name = obj.getClass().getName();
        try {
            if (!this.blackList.contains(name)) {
                ISyringe iSyringe = (ISyringe) this.classCache.get(name);
                if (iSyringe == null) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(obj.getClass().getName());
                    stringBuilder.append(Consts.SUFFIX_AUTOWIRED);
                    iSyringe = (ISyringe) Class.forName(stringBuilder.toString()).getConstructor(new Class[0]).newInstance(new Object[0]);
                }
                iSyringe.inject(obj);
                this.classCache.put(name, iSyringe);
            }
        } catch (Exception unused) {
            this.blackList.add(name);
        }
    }

    public void init(Context context) {
        this.classCache = new CancelableCountDownLatch(66);
        this.blackList = new ArrayList();
    }
}