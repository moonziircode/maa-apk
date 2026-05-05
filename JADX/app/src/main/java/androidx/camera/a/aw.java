package androidx.camera.a;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class aw {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ay f1166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<av> f1167b;

    aw(ay ayVar, List<av> list) {
        this.f1166a = ayVar;
        this.f1167b = list;
    }

    public ay a() {
        return this.f1166a;
    }

    public List<av> b() {
        return this.f1167b;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private ay f1168a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<av> f1169b = new ArrayList();

        public a a(av avVar) {
            this.f1169b.add(avVar);
            return this;
        }

        public aw a() {
            androidx.core.f.f.a(!this.f1169b.isEmpty(), (Object) "UseCase must not be empty.");
            return new aw(this.f1168a, this.f1169b);
        }
    }
}
