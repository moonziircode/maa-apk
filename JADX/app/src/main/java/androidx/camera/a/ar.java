package androidx.camera.a;

import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: loaded from: classes.dex */
final class ar extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ab f1133b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Rect f1134c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1135d;
    private final int e;

    ar(ac acVar, ab abVar) {
        this(acVar, null, abVar);
    }

    ar(ac acVar, Size size, ab abVar) {
        super(acVar);
        if (size == null) {
            this.f1135d = super.d();
            this.e = super.c();
        } else {
            this.f1135d = size.getWidth();
            this.e = size.getHeight();
        }
        this.f1133b = abVar;
    }

    @Override // androidx.camera.a.u, androidx.camera.a.ac
    public synchronized Rect a() {
        if (this.f1134c == null) {
            return new Rect(0, 0, d(), c());
        }
        return new Rect(this.f1134c);
    }

    @Override // androidx.camera.a.u, androidx.camera.a.ac
    public synchronized void a(Rect rect) {
        if (rect != null) {
            Rect rect2 = new Rect(rect);
            if (!rect2.intersect(0, 0, d(), c())) {
                rect2.setEmpty();
            }
            rect = rect2;
            this.f1134c = rect;
        } else {
            this.f1134c = rect;
        }
    }

    @Override // androidx.camera.a.u, androidx.camera.a.ac
    public synchronized int d() {
        return this.f1135d;
    }

    @Override // androidx.camera.a.u, androidx.camera.a.ac
    public synchronized int c() {
        return this.e;
    }

    @Override // androidx.camera.a.u, androidx.camera.a.ac
    public ab f() {
        return this.f1133b;
    }
}
