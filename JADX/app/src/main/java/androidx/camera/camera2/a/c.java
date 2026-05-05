package androidx.camera.camera2.a;

import androidx.camera.a.a.al;
import androidx.camera.a.a.v;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends al<b> {
    public c(b... bVarArr) {
        a(Arrays.asList(bVarArr));
    }

    public a a() {
        return new a(d());
    }

    public static c b() {
        return new c(new b[0]);
    }

    @Override // androidx.camera.a.a.al
    /* JADX INFO: renamed from: c */
    public al<b> clone() {
        c cVarB = b();
        cVarB.a(d());
        return cVarB;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<b> f1338a = new ArrayList();

        a(List<b> list) {
            Iterator<b> it = list.iterator();
            while (it.hasNext()) {
                this.f1338a.add(it.next());
            }
        }

        public List<v> a() {
            ArrayList arrayList = new ArrayList();
            Iterator<b> it = this.f1338a.iterator();
            while (it.hasNext()) {
                v vVarA = it.next().a();
                if (vVarA != null) {
                    arrayList.add(vVarA);
                }
            }
            return arrayList;
        }

        public List<v> b() {
            ArrayList arrayList = new ArrayList();
            Iterator<b> it = this.f1338a.iterator();
            while (it.hasNext()) {
                v vVarB = it.next().b();
                if (vVarB != null) {
                    arrayList.add(vVarB);
                }
            }
            return arrayList;
        }

        public List<v> c() {
            ArrayList arrayList = new ArrayList();
            Iterator<b> it = this.f1338a.iterator();
            while (it.hasNext()) {
                v vVarC = it.next().c();
                if (vVarC != null) {
                    arrayList.add(vVarC);
                }
            }
            return arrayList;
        }

        public List<v> d() {
            ArrayList arrayList = new ArrayList();
            Iterator<b> it = this.f1338a.iterator();
            while (it.hasNext()) {
                v vVarD = it.next().d();
                if (vVarD != null) {
                    arrayList.add(vVarD);
                }
            }
            return arrayList;
        }
    }
}
