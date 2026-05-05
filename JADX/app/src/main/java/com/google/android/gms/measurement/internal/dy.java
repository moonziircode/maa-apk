package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class dy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ec f7730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f7732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7733d;
    private long e;

    public dy(ec ecVar, String str, long j) {
        this.f7730a = ecVar;
        com.google.android.gms.common.internal.q.a(str);
        this.f7731b = str;
        this.f7732c = j;
    }

    public final long a() {
        if (!this.f7733d) {
            this.f7733d = true;
            this.e = this.f7730a.b().getLong(this.f7731b, this.f7732c);
        }
        return this.e;
    }

    public final void a(long j) {
        SharedPreferences.Editor editorEdit = this.f7730a.b().edit();
        editorEdit.putLong(this.f7731b, j);
        editorEdit.apply();
        this.e = j;
    }
}
