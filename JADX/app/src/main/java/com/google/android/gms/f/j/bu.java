package com.google.android.gms.f.j;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes.dex */
final class bu extends cl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f5860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Context f5862c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ Bundle f5863d;
    final /* synthetic */ cw e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bu(cw cwVar, String str, String str2, Context context, Bundle bundle) {
        super(cwVar, true);
        this.e = cwVar;
        this.f5860a = str;
        this.f5861b = str2;
        this.f5862c = context;
        this.f5863d = bundle;
    }

    @Override // com.google.android.gms.f.j.cl
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            cw cwVar = this.e;
            if (cw.b(this.f5860a, this.f5861b)) {
                String str4 = this.f5861b;
                str2 = this.f5860a;
                str3 = str4;
                str = this.e.f5926d;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            com.google.android.gms.common.internal.q.a(this.f5862c);
            cw cwVar2 = this.e;
            cwVar2.j = cwVar2.a(this.f5862c, true);
            if (this.e.j == null) {
                Log.w(this.e.f5926d, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.f5862c, ModuleDescriptor.MODULE_ID);
            ((bf) com.google.android.gms.common.internal.q.a(this.e.j)).initialize(com.google.android.gms.e.d.a(this.f5862c), new bo(42097L, Math.max(iA, r0), DynamiteModule.b(this.f5862c, ModuleDescriptor.MODULE_ID) < iA, str, str2, str3, this.f5863d, com.google.android.gms.measurement.internal.eq.a(this.f5862c)), this.h);
        } catch (Exception e) {
            this.e.a(e, true, false);
        }
    }
}
