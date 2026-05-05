package androidx.camera.a.a;

import androidx.camera.a.a.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y.a<Integer> f1069a = y.a.a("camerax.core.captureConfig.rotation", Integer.TYPE);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final y.a<Integer> f1070b = y.a.a("camerax.core.captureConfig.jpegQuality", Integer.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final List<z> f1071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final y f1072d;
    final int e;
    final List<e> f;
    private final boolean g;
    private final ba h;

    public interface b {
        void a(bc<?> bcVar, a aVar);
    }

    v(List<z> list, y yVar, int i, List<e> list2, boolean z, ba baVar) {
        this.f1071c = list;
        this.f1072d = yVar;
        this.e = i;
        this.f = Collections.unmodifiableList(list2);
        this.g = z;
        this.h = baVar;
    }

    public static v a() {
        return new a().c();
    }

    public List<z> b() {
        return Collections.unmodifiableList(this.f1071c);
    }

    public y c() {
        return this.f1072d;
    }

    public int d() {
        return this.e;
    }

    public boolean e() {
        return this.g;
    }

    public List<e> f() {
        return this.f;
    }

    public ba g() {
        return this.h;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set<z> f1073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private am f1074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f1075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private List<e> f1076d;
        private boolean e;
        private ao f;

        public a() {
            this.f1073a = new HashSet();
            this.f1074b = an.a();
            this.f1075c = -1;
            this.f1076d = new ArrayList();
            this.e = false;
            this.f = ao.a();
        }

        private a(v vVar) {
            HashSet hashSet = new HashSet();
            this.f1073a = hashSet;
            this.f1074b = an.a();
            this.f1075c = -1;
            this.f1076d = new ArrayList();
            this.e = false;
            this.f = ao.a();
            hashSet.addAll(vVar.f1071c);
            this.f1074b = an.a(vVar.f1072d);
            this.f1075c = vVar.e;
            this.f1076d.addAll(vVar.f());
            this.e = vVar.e();
            this.f = ao.a(vVar.g());
        }

        public static a a(bc<?> bcVar) {
            b bVarA = bcVar.a((b) null);
            if (bVarA == null) {
                throw new IllegalStateException("Implementation is missing option unpacker for " + bcVar.a(bcVar.toString()));
            }
            a aVar = new a();
            bVarA.a(bcVar, aVar);
            return aVar;
        }

        public static a a(v vVar) {
            return new a(vVar);
        }

        public int a() {
            return this.f1075c;
        }

        public void a(int i) {
            this.f1075c = i;
        }

        public void a(e eVar) {
            if (this.f1076d.contains(eVar)) {
                throw new IllegalArgumentException("duplicate camera capture callback");
            }
            this.f1076d.add(eVar);
        }

        public void a(Collection<e> collection) {
            Iterator<e> it = collection.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
        }

        public void a(z zVar) {
            this.f1073a.add(zVar);
        }

        public Set<z> b() {
            return this.f1073a;
        }

        public void a(y yVar) {
            this.f1074b = an.a(yVar);
        }

        public void b(y yVar) {
            for (y.a<?> aVar : yVar.c()) {
                Object objA = this.f1074b.a(aVar, (Object) null);
                Object objB = yVar.b(aVar);
                if (objA instanceof al) {
                    ((al) objA).a(((al) objB).d());
                } else {
                    if (objB instanceof al) {
                        objB = ((al) objB).clone();
                    }
                    this.f1074b.a(aVar, yVar.c(aVar), objB);
                }
            }
        }

        public <T> void a(y.a<T> aVar, T t) {
            this.f1074b.b(aVar, t);
        }

        public void a(boolean z) {
            this.e = z;
        }

        public void a(String str, Integer num) {
            this.f.a(str, num);
        }

        public void a(ba baVar) {
            this.f.b(baVar);
        }

        public v c() {
            return new v(new ArrayList(this.f1073a), aq.b(this.f1074b), this.f1075c, this.f1076d, this.e, ba.c(this.f));
        }
    }
}
