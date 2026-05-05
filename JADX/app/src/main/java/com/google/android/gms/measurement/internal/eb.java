package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class eb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ ec f7739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f7740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f7741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f7742d;

    public eb(ec ecVar, String str, String str2) {
        this.f7739a = ecVar;
        com.google.android.gms.common.internal.q.a(str);
        this.f7740b = str;
    }

    public final String a() {
        if (!this.f7741c) {
            this.f7741c = true;
            this.f7742d = this.f7739a.b().getString(this.f7740b, null);
        }
        return this.f7742d;
    }

    public final void a(String str) {
        SharedPreferences.Editor editorEdit = this.f7739a.b().edit();
        editorEdit.putString(this.f7740b, str);
        editorEdit.apply();
        this.f7742d = str;
    }
}
