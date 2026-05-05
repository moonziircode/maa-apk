package com.google.android.gms.e;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.e.a;

/* JADX INFO: loaded from: classes.dex */
final class f implements a.InterfaceC0134a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ Activity f5326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Bundle f5327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ Bundle f5328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final /* synthetic */ a f5329d;

    f(a aVar, Activity activity, Bundle bundle, Bundle bundle2) {
        this.f5329d = aVar;
        this.f5326a = activity;
        this.f5327b = bundle;
        this.f5328c = bundle2;
    }

    @Override // com.google.android.gms.e.a.InterfaceC0134a
    public final int a() {
        return 0;
    }

    @Override // com.google.android.gms.e.a.InterfaceC0134a
    public final void a(c cVar) {
        this.f5329d.f5321a.a(this.f5326a, this.f5327b, this.f5328c);
    }
}
