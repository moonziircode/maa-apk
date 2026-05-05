package com.google.android.gms.e;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.e.a;

/* JADX INFO: loaded from: classes.dex */
final class h implements a.InterfaceC0134a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ FrameLayout f5331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ LayoutInflater f5332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final /* synthetic */ ViewGroup f5333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final /* synthetic */ Bundle f5334d;
    private final /* synthetic */ a e;

    h(a aVar, FrameLayout frameLayout, LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.e = aVar;
        this.f5331a = frameLayout;
        this.f5332b = layoutInflater;
        this.f5333c = viewGroup;
        this.f5334d = bundle;
    }

    @Override // com.google.android.gms.e.a.InterfaceC0134a
    public final int a() {
        return 2;
    }

    @Override // com.google.android.gms.e.a.InterfaceC0134a
    public final void a(c cVar) {
        this.f5331a.removeAllViews();
        this.f5331a.addView(this.e.f5321a.a(this.f5332b, this.f5333c, this.f5334d));
    }
}
