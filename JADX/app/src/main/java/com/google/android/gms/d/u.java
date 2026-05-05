package com.google.android.gms.d;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
abstract class u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final int f5300a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final com.google.android.gms.j.m<T> f5301b = new com.google.android.gms.j.m<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f5302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Bundle f5303d;

    u(int i, int i2, Bundle bundle) {
        this.f5300a = i;
        this.f5302c = i2;
        this.f5303d = bundle;
    }

    abstract void a(Bundle bundle);

    abstract boolean a();

    final void a(T t) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(t);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 16 + String.valueOf(strValueOf2).length());
            sb.append("Finishing ");
            sb.append(strValueOf);
            sb.append(" with ");
            sb.append(strValueOf2);
            Log.d("MessengerIpcClient", sb.toString());
        }
        this.f5301b.a(t);
    }

    final void a(t tVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            String strValueOf = String.valueOf(this);
            String strValueOf2 = String.valueOf(tVar);
            StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 14 + String.valueOf(strValueOf2).length());
            sb.append("Failing ");
            sb.append(strValueOf);
            sb.append(" with ");
            sb.append(strValueOf2);
            Log.d("MessengerIpcClient", sb.toString());
        }
        this.f5301b.a(tVar);
    }

    public String toString() {
        int i = this.f5302c;
        int i2 = this.f5300a;
        boolean zA = a();
        StringBuilder sb = new StringBuilder(55);
        sb.append("Request { what=");
        sb.append(i);
        sb.append(" id=");
        sb.append(i2);
        sb.append(" oneWay=");
        sb.append(zA);
        sb.append("}");
        return sb.toString();
    }
}
