package com.google.android.datatransport.runtime.scheduling;

import android.content.Context;
import android.os.Build;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    static j a(Context context, com.google.android.datatransport.runtime.scheduling.a.c cVar, com.google.android.datatransport.runtime.scheduling.jobscheduling.e eVar, com.google.android.datatransport.runtime.e.a aVar) {
        if (Build.VERSION.SDK_INT >= 21) {
            return new com.google.android.datatransport.runtime.scheduling.jobscheduling.d(context, cVar, eVar);
        }
        return new com.google.android.datatransport.runtime.scheduling.jobscheduling.a(context, cVar, aVar, eVar);
    }
}
