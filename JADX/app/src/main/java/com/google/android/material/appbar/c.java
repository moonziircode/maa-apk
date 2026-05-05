package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
class c<V extends View> extends CoordinatorLayout.b<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f8292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f8293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8294c;

    public c() {
        this.f8293b = 0;
        this.f8294c = 0;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8293b = 0;
        this.f8294c = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean a(CoordinatorLayout coordinatorLayout, V v, int i) {
        b(coordinatorLayout, v, i);
        if (this.f8292a == null) {
            this.f8292a = new d(v);
        }
        this.f8292a.a();
        this.f8292a.b();
        int i2 = this.f8293b;
        if (i2 != 0) {
            this.f8292a.a(i2);
            this.f8293b = 0;
        }
        int i3 = this.f8294c;
        if (i3 == 0) {
            return true;
        }
        this.f8292a.b(i3);
        this.f8294c = 0;
        return true;
    }

    protected void b(CoordinatorLayout coordinatorLayout, V v, int i) {
        coordinatorLayout.b(v, i);
    }

    public boolean a(int i) {
        d dVar = this.f8292a;
        if (dVar != null) {
            return dVar.a(i);
        }
        this.f8293b = i;
        return false;
    }

    public int c() {
        d dVar = this.f8292a;
        if (dVar != null) {
            return dVar.c();
        }
        return 0;
    }
}
