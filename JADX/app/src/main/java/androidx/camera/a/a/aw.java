package androidx.camera.a.a;

import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aw implements ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.a.ac f990b;

    public aw(androidx.camera.a.ac acVar, String str) {
        androidx.camera.a.ab abVarF = acVar.f();
        if (abVarF == null) {
            throw new IllegalArgumentException("ImageProxy has no associated ImageInfo");
        }
        Integer numA = abVarF.a().a(str);
        if (numA == null) {
            throw new IllegalArgumentException("ImageProxy has no associated tag");
        }
        this.f989a = numA.intValue();
        this.f990b = acVar;
    }

    public void b() {
        this.f990b.close();
    }

    @Override // androidx.camera.a.a.ag
    public com.google.a.a.a.a<androidx.camera.a.ac> a(int i) {
        if (i != this.f989a) {
            return androidx.camera.a.a.a.b.e.a((Throwable) new IllegalArgumentException("Capture id does not exist in the bundle"));
        }
        return androidx.camera.a.a.a.b.e.a(this.f990b);
    }

    @Override // androidx.camera.a.a.ag
    public List<Integer> a() {
        return Collections.singletonList(Integer.valueOf(this.f989a));
    }
}
