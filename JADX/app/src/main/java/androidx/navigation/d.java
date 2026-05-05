package androidx.navigation;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private t f2788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f2789c;

    public d(int i) {
        this(i, null);
    }

    public d(int i, t tVar) {
        this(i, tVar, null);
    }

    public d(int i, t tVar, Bundle bundle) {
        this.f2787a = i;
        this.f2788b = tVar;
        this.f2789c = bundle;
    }

    public int a() {
        return this.f2787a;
    }

    public void a(t tVar) {
        this.f2788b = tVar;
    }

    public t b() {
        return this.f2788b;
    }

    public Bundle c() {
        return this.f2789c;
    }

    public void a(Bundle bundle) {
        this.f2789c = bundle;
    }
}
