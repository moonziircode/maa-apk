package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f8172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f8173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f8174c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f8175d;
    final long e;
    final s f;

    p(ey eyVar, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        s sVar;
        com.google.android.gms.common.internal.q.a(str2);
        com.google.android.gms.common.internal.q.a(str3);
        this.f8172a = str2;
        this.f8173b = str3;
        this.f8174c = true == TextUtils.isEmpty(str) ? null : str;
        this.f8175d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            eyVar.y_().i().a("Event created with reverse previous/current timestamps. appId", dn.a(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            sVar = new s(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    eyVar.y_().K_().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objB = eyVar.u().b(next, bundle2.get(next));
                    if (objB == null) {
                        eyVar.y_().i().a("Param value can't be null", eyVar.j().b(next));
                        it.remove();
                    } else {
                        eyVar.u().a(bundle2, next, objB);
                    }
                }
            }
            sVar = new s(bundle2);
        }
        this.f = sVar;
    }

    final p a(ey eyVar, long j) {
        return new p(eyVar, this.f8174c, this.f8172a, this.f8173b, this.f8175d, j, this.f);
    }

    public final String toString() {
        String str = this.f8172a;
        String str2 = this.f8173b;
        String strValueOf = String.valueOf(this.f);
        int length = String.valueOf(str).length();
        StringBuilder sb = new StringBuilder(length + 33 + String.valueOf(str2).length() + String.valueOf(strValueOf).length());
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(strValueOf);
        sb.append('}');
        return sb.toString();
    }

    private p(ey eyVar, String str, String str2, String str3, long j, long j2, s sVar) {
        com.google.android.gms.common.internal.q.a(str2);
        com.google.android.gms.common.internal.q.a(str3);
        com.google.android.gms.common.internal.q.a(sVar);
        this.f8172a = str2;
        this.f8173b = str3;
        this.f8174c = true == TextUtils.isEmpty(str) ? null : str;
        this.f8175d = j;
        this.e = j2;
        if (j2 != 0 && j2 > j) {
            eyVar.y_().i().a("Event created with reverse previous/current timestamps. appId, name", dn.a(str2), dn.a(str3));
        }
        this.f = sVar;
    }
}
