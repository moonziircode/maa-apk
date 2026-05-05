package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class dw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ec f7722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f7724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f7725d;
    private boolean e;

    public dw(ec ecVar, String str, boolean z) {
        this.f7722a = ecVar;
        com.google.android.gms.common.internal.q.a(str);
        this.f7723b = str;
        this.f7724c = z;
    }

    public final void a(boolean z) {
        SharedPreferences.Editor editorEdit = this.f7722a.b().edit();
        editorEdit.putBoolean(this.f7723b, z);
        editorEdit.apply();
        this.e = z;
    }

    public final boolean a() {
        if (!this.f7725d) {
            this.f7725d = true;
            this.e = this.f7722a.b().getBoolean(this.f7723b, this.f7724c);
        }
        return this.e;
    }
}
