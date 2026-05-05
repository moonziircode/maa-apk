package androidx.fragment.app;

import android.util.Log;
import android.view.ViewGroup;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ArrayList<e> f2497a = new ArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, w> f2498b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f2499c;

    y() {
    }

    void a(q qVar) {
        this.f2499c = qVar;
    }

    q a() {
        return this.f2499c;
    }

    void b() {
        this.f2498b.clear();
    }

    void a(List<String> list) {
        this.f2497a.clear();
        if (list != null) {
            for (String str : list) {
                e eVarE = e(str);
                if (eVarE == null) {
                    throw new IllegalStateException("No instantiated fragment for (" + str + ")");
                }
                if (n.a(2)) {
                    Log.v("FragmentManager", "restoreSaveState: added (" + str + "): " + eVarE);
                }
                a(eVarE);
            }
        }
    }

    void a(w wVar) {
        e eVarA = wVar.a();
        if (b(eVarA.mWho)) {
            return;
        }
        this.f2498b.put(eVarA.mWho, wVar);
        if (eVarA.mRetainInstanceChangedWhileDetached) {
            if (eVarA.mRetainInstance) {
                this.f2499c.a(eVarA);
            } else {
                this.f2499c.c(eVarA);
            }
            eVarA.mRetainInstanceChangedWhileDetached = false;
        }
        if (n.a(2)) {
            Log.v("FragmentManager", "Added fragment to active set " + eVarA);
        }
    }

    void a(e eVar) {
        if (this.f2497a.contains(eVar)) {
            throw new IllegalStateException("Fragment already added: " + eVar);
        }
        synchronized (this.f2497a) {
            this.f2497a.add(eVar);
        }
        eVar.mAdded = true;
    }

    void a(int i) {
        for (w wVar : this.f2498b.values()) {
            if (wVar != null) {
                wVar.a(i);
            }
        }
    }

    void c() {
        Iterator<e> it = this.f2497a.iterator();
        while (it.hasNext()) {
            w wVar = this.f2498b.get(it.next().mWho);
            if (wVar != null) {
                wVar.c();
            }
        }
        for (w wVar2 : this.f2498b.values()) {
            if (wVar2 != null) {
                wVar2.c();
                e eVarA = wVar2.a();
                if (eVarA.mRemoving && !eVarA.isInBackStack()) {
                    b(wVar2);
                }
            }
        }
    }

    void b(e eVar) {
        synchronized (this.f2497a) {
            this.f2497a.remove(eVar);
        }
        eVar.mAdded = false;
    }

    void b(w wVar) {
        e eVarA = wVar.a();
        if (eVarA.mRetainInstance) {
            this.f2499c.c(eVarA);
        }
        if (this.f2498b.put(eVarA.mWho, null) != null && n.a(2)) {
            Log.v("FragmentManager", "Removed fragment from active set " + eVarA);
        }
    }

    void d() {
        this.f2498b.values().removeAll(Collections.singleton(null));
    }

    ArrayList<v> e() {
        ArrayList<v> arrayList = new ArrayList<>(this.f2498b.size());
        for (w wVar : this.f2498b.values()) {
            if (wVar != null) {
                e eVarA = wVar.a();
                v vVarN = wVar.n();
                arrayList.add(vVarN);
                if (n.a(2)) {
                    Log.v("FragmentManager", "Saved state of " + eVarA + ": " + vVarN.m);
                }
            }
        }
        return arrayList;
    }

    ArrayList<String> f() {
        synchronized (this.f2497a) {
            if (this.f2497a.isEmpty()) {
                return null;
            }
            ArrayList<String> arrayList = new ArrayList<>(this.f2497a.size());
            for (e eVar : this.f2497a) {
                arrayList.add(eVar.mWho);
                if (n.a(2)) {
                    Log.v("FragmentManager", "saveAllState: adding fragment (" + eVar.mWho + "): " + eVar);
                }
            }
            return arrayList;
        }
    }

    List<w> g() {
        ArrayList arrayList = new ArrayList();
        for (w wVar : this.f2498b.values()) {
            if (wVar != null) {
                arrayList.add(wVar);
            }
        }
        return arrayList;
    }

    List<e> h() {
        ArrayList arrayList;
        if (this.f2497a.isEmpty()) {
            return Collections.emptyList();
        }
        synchronized (this.f2497a) {
            arrayList = new ArrayList(this.f2497a);
        }
        return arrayList;
    }

    List<e> i() {
        ArrayList arrayList = new ArrayList();
        for (w wVar : this.f2498b.values()) {
            if (wVar != null) {
                arrayList.add(wVar.a());
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    e b(int i) {
        for (int size = this.f2497a.size() - 1; size >= 0; size--) {
            e eVar = this.f2497a.get(size);
            if (eVar != null && eVar.mFragmentId == i) {
                return eVar;
            }
        }
        for (w wVar : this.f2498b.values()) {
            if (wVar != null) {
                e eVarA = wVar.a();
                if (eVarA.mFragmentId == i) {
                    return eVarA;
                }
            }
        }
        return null;
    }

    e a(String str) {
        if (str != null) {
            for (int size = this.f2497a.size() - 1; size >= 0; size--) {
                e eVar = this.f2497a.get(size);
                if (eVar != null && str.equals(eVar.mTag)) {
                    return eVar;
                }
            }
        }
        if (str == null) {
            return null;
        }
        for (w wVar : this.f2498b.values()) {
            if (wVar != null) {
                e eVarA = wVar.a();
                if (str.equals(eVarA.mTag)) {
                    return eVarA;
                }
            }
        }
        return null;
    }

    boolean b(String str) {
        return this.f2498b.get(str) != null;
    }

    w c(String str) {
        return this.f2498b.get(str);
    }

    e d(String str) {
        e eVarFindFragmentByWho;
        for (w wVar : this.f2498b.values()) {
            if (wVar != null && (eVarFindFragmentByWho = wVar.a().findFragmentByWho(str)) != null) {
                return eVarFindFragmentByWho;
            }
        }
        return null;
    }

    e e(String str) {
        w wVar = this.f2498b.get(str);
        if (wVar != null) {
            return wVar.a();
        }
        return null;
    }

    int c(e eVar) {
        ViewGroup viewGroup = eVar.mContainer;
        if (viewGroup == null) {
            return -1;
        }
        int iIndexOf = this.f2497a.indexOf(eVar);
        for (int i = iIndexOf - 1; i >= 0; i--) {
            e eVar2 = this.f2497a.get(i);
            if (eVar2.mContainer == viewGroup && eVar2.mView != null) {
                return viewGroup.indexOfChild(eVar2.mView) + 1;
            }
        }
        while (true) {
            iIndexOf++;
            if (iIndexOf >= this.f2497a.size()) {
                return -1;
            }
            e eVar3 = this.f2497a.get(iIndexOf);
            if (eVar3.mContainer == viewGroup && eVar3.mView != null) {
                return viewGroup.indexOfChild(eVar3.mView);
            }
        }
    }

    void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        String str2 = str + "    ";
        if (!this.f2498b.isEmpty()) {
            printWriter.print(str);
            printWriter.print("Active Fragments:");
            for (w wVar : this.f2498b.values()) {
                printWriter.print(str);
                if (wVar != null) {
                    e eVarA = wVar.a();
                    printWriter.println(eVarA);
                    eVarA.dump(str2, fileDescriptor, printWriter, strArr);
                } else {
                    printWriter.println("null");
                }
            }
        }
        int size = this.f2497a.size();
        if (size > 0) {
            printWriter.print(str);
            printWriter.println("Added Fragments:");
            for (int i = 0; i < size; i++) {
                e eVar = this.f2497a.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(eVar.toString());
            }
        }
    }
}
