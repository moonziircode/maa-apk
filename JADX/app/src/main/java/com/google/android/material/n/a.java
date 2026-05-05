package com.google.android.material.n;

import android.graphics.Typeface;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Typeface f8654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0186a f8655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f8656c;

    /* JADX INFO: renamed from: com.google.android.material.n.a$a, reason: collision with other inner class name */
    public interface InterfaceC0186a {
        void a(Typeface typeface);
    }

    public a(InterfaceC0186a interfaceC0186a, Typeface typeface) {
        this.f8654a = typeface;
        this.f8655b = interfaceC0186a;
    }

    @Override // com.google.android.material.n.f
    public void a(Typeface typeface, boolean z) {
        a(typeface);
    }

    @Override // com.google.android.material.n.f
    public void a(int i) {
        a(this.f8654a);
    }

    public void a() {
        this.f8656c = true;
    }

    private void a(Typeface typeface) {
        if (this.f8656c) {
            return;
        }
        this.f8655b.a(typeface);
    }
}
