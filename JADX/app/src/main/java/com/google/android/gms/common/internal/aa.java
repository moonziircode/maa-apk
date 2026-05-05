package com.google.android.gms.common.internal;

import android.content.Context;
import android.util.SparseIntArray;
import com.google.android.gms.common.api.a;

/* JADX INFO: loaded from: classes.dex */
public final class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f5103a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.google.android.gms.common.f f5104b;

    public aa() {
        this(com.google.android.gms.common.e.a());
    }

    public aa(com.google.android.gms.common.f fVar) {
        this.f5103a = new SparseIntArray();
        q.a(fVar);
        this.f5104b = fVar;
    }

    public final int a(Context context, a.f fVar) {
        q.a(context);
        q.a(fVar);
        int iB = 0;
        if (!fVar.e()) {
            return 0;
        }
        int iG = fVar.g();
        int i = this.f5103a.get(iG, -1);
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= this.f5103a.size()) {
                iB = i;
                break;
            }
            int iKeyAt = this.f5103a.keyAt(i2);
            if (iKeyAt > iG && this.f5103a.get(iKeyAt) == 0) {
                break;
            }
            i2++;
        }
        if (iB == -1) {
            iB = this.f5104b.b(context, iG);
        }
        this.f5103a.put(iG, iB);
        return iB;
    }

    public final void a() {
        this.f5103a.clear();
    }
}
