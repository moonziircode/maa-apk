package androidx.camera.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f1226a = new a().a(0).a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f1227b = new a().a(1).a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinkedHashSet<k> f1228c;

    m(LinkedHashSet<k> linkedHashSet) {
        this.f1228c = linkedHashSet;
    }

    public androidx.camera.a.a.p a(LinkedHashSet<androidx.camera.a.a.p> linkedHashSet) {
        return b(linkedHashSet).iterator().next();
    }

    public List<l> a(List<l> list) {
        ArrayList arrayList = new ArrayList(list);
        List<l> arrayList2 = new ArrayList<>(list);
        Iterator<k> it = this.f1228c.iterator();
        while (it.hasNext()) {
            arrayList2 = it.next().a(Collections.unmodifiableList(arrayList2));
            if (arrayList2.isEmpty()) {
                throw new IllegalArgumentException("No available camera can be found.");
            }
            if (!arrayList.containsAll(arrayList2)) {
                throw new IllegalArgumentException("The output isn't contained in the input.");
            }
            arrayList.retainAll(arrayList2);
        }
        return arrayList2;
    }

    public LinkedHashSet<androidx.camera.a.a.p> b(LinkedHashSet<androidx.camera.a.a.p> linkedHashSet) {
        ArrayList arrayList = new ArrayList();
        Iterator<androidx.camera.a.a.p> it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().k());
        }
        List<l> listA = a(arrayList);
        LinkedHashSet<androidx.camera.a.a.p> linkedHashSet2 = new LinkedHashSet<>();
        for (androidx.camera.a.a.p pVar : linkedHashSet) {
            if (listA.contains(pVar.k())) {
                linkedHashSet2.add(pVar);
            }
        }
        return linkedHashSet2;
    }

    public LinkedHashSet<k> a() {
        return this.f1228c;
    }

    public Integer b() {
        Integer num = null;
        for (k kVar : this.f1228c) {
            if (kVar instanceof androidx.camera.a.a.aj) {
                Integer numValueOf = Integer.valueOf(((androidx.camera.a.a.aj) kVar).a());
                if (num == null) {
                    num = numValueOf;
                } else if (!num.equals(numValueOf)) {
                    throw new IllegalStateException("Multiple conflicting lens facing requirements exist.");
                }
            }
        }
        return num;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedHashSet<k> f1229a;

        public a() {
            this.f1229a = new LinkedHashSet<>();
        }

        private a(LinkedHashSet<k> linkedHashSet) {
            this.f1229a = new LinkedHashSet<>(linkedHashSet);
        }

        public a a(int i) {
            this.f1229a.add(new androidx.camera.a.a.aj(i));
            return this;
        }

        public a a(k kVar) {
            this.f1229a.add(kVar);
            return this;
        }

        public static a a(m mVar) {
            return new a(mVar.a());
        }

        public m a() {
            return new m(this.f1229a);
        }
    }
}
