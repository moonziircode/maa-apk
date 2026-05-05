package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class ay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<BasePendingResult<?>, Boolean> f4995a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<com.google.android.gms.j.m<?>, Boolean> f4996b = Collections.synchronizedMap(new WeakHashMap());

    final void a(BasePendingResult<? extends com.google.android.gms.common.api.k> basePendingResult, boolean z) {
        this.f4995a.put(basePendingResult, Boolean.valueOf(z));
        basePendingResult.a(new ax(this, basePendingResult));
    }

    final <TResult> void a(com.google.android.gms.j.m<TResult> mVar, boolean z) {
        this.f4996b.put(mVar, Boolean.valueOf(z));
        mVar.a().a(new ba(this, mVar));
    }

    final boolean a() {
        return (this.f4995a.isEmpty() && this.f4996b.isEmpty()) ? false : true;
    }

    public final void b() {
        a(false, f.f5024a);
    }

    final void a(int i, String str) {
        StringBuilder sb = new StringBuilder("The connection to Google Play services was lost");
        if (i == 1) {
            sb.append(" due to service disconnection.");
        } else if (i == 3) {
            sb.append(" due to dead object exception.");
        }
        if (str != null) {
            sb.append(" Last reason for disconnect: ");
            sb.append(str);
        }
        a(true, new Status(20, sb.toString()));
    }

    private final void a(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (this.f4995a) {
            map = new HashMap(this.f4995a);
        }
        synchronized (this.f4996b) {
            map2 = new HashMap(this.f4996b);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).b(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((com.google.android.gms.j.m) entry2.getKey()).b((Exception) new com.google.android.gms.common.api.b(status));
            }
        }
    }
}
