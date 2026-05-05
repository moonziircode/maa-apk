package com.google.android.material.appbar;

import android.view.View;
import androidx.core.g.v;

/* JADX INFO: loaded from: classes.dex */
class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f8295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f8298d;
    private int e;
    private boolean f = true;
    private boolean g = true;

    public d(View view) {
        this.f8295a = view;
    }

    void a() {
        this.f8296b = this.f8295a.getTop();
        this.f8297c = this.f8295a.getLeft();
    }

    void b() {
        View view = this.f8295a;
        v.e(view, this.f8298d - (view.getTop() - this.f8296b));
        View view2 = this.f8295a;
        v.f(view2, this.e - (view2.getLeft() - this.f8297c));
    }

    public boolean a(int i) {
        if (!this.f || this.f8298d == i) {
            return false;
        }
        this.f8298d = i;
        b();
        return true;
    }

    public boolean b(int i) {
        if (!this.g || this.e == i) {
            return false;
        }
        this.e = i;
        b();
        return true;
    }

    public int c() {
        return this.f8298d;
    }
}
