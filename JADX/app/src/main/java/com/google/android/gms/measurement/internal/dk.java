package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class dk implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ int f7690a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f7691b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Object f7692c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Object f7693d;
    final /* synthetic */ Object e;
    final /* synthetic */ dn f;

    dk(dn dnVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f = dnVar;
        this.f7690a = i;
        this.f7691b = str;
        this.f7692c = obj;
        this.f7693d = obj2;
        this.e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ec ecVarM = this.f.s.m();
        if (!ecVarM.q()) {
            Log.println(6, this.f.l(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (this.f.f7699a == 0) {
            if (this.f.s.f().s_()) {
                dn dnVar = this.f;
                dnVar.s.D_();
                dnVar.f7699a = 'C';
            } else {
                dn dnVar2 = this.f;
                dnVar2.s.D_();
                dnVar2.f7699a = 'c';
            }
        }
        if (this.f.f7700b < 0) {
            dn dnVar3 = this.f;
            dnVar3.s.f().p_();
            dnVar3.f7700b = 42097L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.f7690a);
        char c2 = this.f.f7699a;
        long j = this.f.f7700b;
        String strA = dn.a(true, this.f7691b, this.f7692c, this.f7693d, this.e);
        StringBuilder sb = new StringBuilder(String.valueOf(strA).length() + 24);
        sb.append("2");
        sb.append(cCharAt);
        sb.append(c2);
        sb.append(j);
        sb.append(":");
        sb.append(strA);
        String string = sb.toString();
        if (string.length() > 1024) {
            string = this.f7691b.substring(0, 1024);
        }
        ea eaVar = ecVarM.f7744b;
        if (eaVar != null) {
            eaVar.a(string, 1L);
        }
    }
}
