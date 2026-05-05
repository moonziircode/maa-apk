package androidx.coordinatorlayout.widget;

import androidx.b.g;
import androidx.core.f.e;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e.a<ArrayList<T>> f1832a = new e.b(10);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<T, ArrayList<T>> f1833b = new g<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayList<T> f1834c = new ArrayList<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashSet<T> f1835d = new HashSet<>();

    public void a(T t) {
        if (this.f1833b.containsKey(t)) {
            return;
        }
        this.f1833b.put(t, null);
    }

    public boolean b(T t) {
        return this.f1833b.containsKey(t);
    }

    public void a(T t, T t2) {
        if (!this.f1833b.containsKey(t) || !this.f1833b.containsKey(t2)) {
            throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
        }
        ArrayList<T> arrayListC = this.f1833b.get(t);
        if (arrayListC == null) {
            arrayListC = c();
            this.f1833b.put(t, arrayListC);
        }
        arrayListC.add(t2);
    }

    public List c(T t) {
        return this.f1833b.get(t);
    }

    public List<T> d(T t) {
        int size = this.f1833b.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListC = this.f1833b.c(i);
            if (arrayListC != null && arrayListC.contains(t)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(this.f1833b.b(i));
            }
        }
        return arrayList;
    }

    public boolean e(T t) {
        int size = this.f1833b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListC = this.f1833b.c(i);
            if (arrayListC != null && arrayListC.contains(t)) {
                return true;
            }
        }
        return false;
    }

    public void a() {
        int size = this.f1833b.size();
        for (int i = 0; i < size; i++) {
            ArrayList<T> arrayListC = this.f1833b.c(i);
            if (arrayListC != null) {
                a((ArrayList) arrayListC);
            }
        }
        this.f1833b.clear();
    }

    public ArrayList<T> b() {
        this.f1834c.clear();
        this.f1835d.clear();
        int size = this.f1833b.size();
        for (int i = 0; i < size; i++) {
            a(this.f1833b.b(i), this.f1834c, this.f1835d);
        }
        return this.f1834c;
    }

    private void a(T t, ArrayList<T> arrayList, HashSet<T> hashSet) {
        if (arrayList.contains(t)) {
            return;
        }
        if (hashSet.contains(t)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(t);
        ArrayList<T> arrayList2 = this.f1833b.get(t);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                a(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(t);
        arrayList.add(t);
    }

    private ArrayList<T> c() {
        ArrayList<T> arrayListA = this.f1832a.a();
        return arrayListA == null ? new ArrayList<>() : arrayListA;
    }

    private void a(ArrayList<T> arrayList) {
        arrayList.clear();
        this.f1832a.a(arrayList);
    }
}
