package androidx.core.g;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2088b;

    public q(ViewGroup viewGroup) {
    }

    public void a(View view, View view2, int i) {
        a(view, view2, i, 0);
    }

    public void a(View view, View view2, int i, int i2) {
        if (i2 == 1) {
            this.f2088b = i;
        } else {
            this.f2087a = i;
        }
    }

    public int a() {
        return this.f2087a | this.f2088b;
    }

    public void a(View view) {
        a(view, 0);
    }

    public void a(View view, int i) {
        if (i == 1) {
            this.f2088b = 0;
        } else {
            this.f2087a = 0;
        }
    }
}
