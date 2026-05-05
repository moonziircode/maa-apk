package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.do, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public final class Cdo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7704b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f7705c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f7706d;

    public Cdo(String str, String str2, Bundle bundle, long j) {
        this.f7703a = str;
        this.f7704b = str2;
        this.f7706d = bundle;
        this.f7705c = j;
    }

    public static Cdo a(u uVar) {
        return new Cdo(uVar.f8183a, uVar.f8185c, uVar.f8184b.b(), uVar.f8186d);
    }

    public final u a() {
        return new u(this.f7703a, new s(new Bundle(this.f7706d)), this.f7704b, this.f7705c);
    }

    public final String toString() {
        String str = this.f7704b;
        String str2 = this.f7703a;
        String strValueOf = String.valueOf(this.f7706d);
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 21 + String.valueOf(str2).length() + String.valueOf(strValueOf).length());
        sb.append("origin=");
        sb.append(str);
        sb.append(",name=");
        sb.append(str2);
        sb.append(",params=");
        sb.append(strValueOf);
        return sb.toString();
    }
}
