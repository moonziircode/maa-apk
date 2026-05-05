package androidx.camera.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ak> f1248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ak> f1249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<ak> f1250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f1251d;

    s(a aVar) {
        this.f1248a = Collections.unmodifiableList(aVar.f1252a);
        this.f1249b = Collections.unmodifiableList(aVar.f1253b);
        this.f1250c = Collections.unmodifiableList(aVar.f1254c);
        this.f1251d = aVar.f1255d;
    }

    public long a() {
        return this.f1251d;
    }

    public List<ak> b() {
        return this.f1248a;
    }

    public List<ak> c() {
        return this.f1249b;
    }

    public List<ak> d() {
        return this.f1250c;
    }

    public boolean e() {
        return this.f1251d > 0;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<ak> f1252a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List<ak> f1253b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final List<ak> f1254c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f1255d = 5000;

        public a(ak akVar, int i) {
            a(akVar, i);
        }

        public a a(ak akVar, int i) {
            boolean z = false;
            androidx.core.f.f.a(akVar != null, (Object) "Point cannot be null.");
            if (i >= 1 && i <= 7) {
                z = true;
            }
            androidx.core.f.f.a(z, (Object) ("Invalid metering mode " + i));
            if ((i & 1) != 0) {
                this.f1252a.add(akVar);
            }
            if ((i & 2) != 0) {
                this.f1253b.add(akVar);
            }
            if ((i & 4) != 0) {
                this.f1254c.add(akVar);
            }
            return this;
        }

        public s a() {
            return new s(this);
        }
    }
}
