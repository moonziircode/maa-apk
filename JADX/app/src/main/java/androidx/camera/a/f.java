package androidx.camera.a;

import android.graphics.Rect;
import androidx.camera.a.au;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class f extends au.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f1219a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f1221c;

    f(Rect rect, int i, int i2) {
        Objects.requireNonNull(rect, "Null cropRect");
        this.f1219a = rect;
        this.f1220b = i;
        this.f1221c = i2;
    }

    @Override // androidx.camera.a.au.c
    public Rect a() {
        return this.f1219a;
    }

    @Override // androidx.camera.a.au.c
    public int b() {
        return this.f1220b;
    }

    @Override // androidx.camera.a.au.c
    public int c() {
        return this.f1221c;
    }

    public String toString() {
        return "TransformationInfo{cropRect=" + this.f1219a + ", rotationDegrees=" + this.f1220b + ", targetRotation=" + this.f1221c + "}";
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof au.c)) {
            return false;
        }
        au.c cVar = (au.c) obj;
        return this.f1219a.equals(cVar.a()) && this.f1220b == cVar.b() && this.f1221c == cVar.c();
    }

    public int hashCode() {
        return ((((this.f1219a.hashCode() ^ 1000003) * 1000003) ^ this.f1220b) * 1000003) ^ this.f1221c;
    }
}
