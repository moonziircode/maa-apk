package com.google.android.material.k;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f8647a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f8648b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f8649c = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public c(b bVar) {
        this.f8647a = (View) bVar;
    }

    public boolean a() {
        return this.f8648b;
    }

    public Bundle b() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.f8648b);
        bundle.putInt("expandedComponentIdHint", this.f8649c);
        return bundle;
    }

    public void a(Bundle bundle) {
        this.f8648b = bundle.getBoolean("expanded", false);
        this.f8649c = bundle.getInt("expandedComponentIdHint", 0);
        if (this.f8648b) {
            d();
        }
    }

    public void a(int i) {
        this.f8649c = i;
    }

    public int c() {
        return this.f8649c;
    }

    private void d() {
        ViewParent parent = this.f8647a.getParent();
        if (parent instanceof CoordinatorLayout) {
            ((CoordinatorLayout) parent).b(this.f8647a);
        }
    }
}
