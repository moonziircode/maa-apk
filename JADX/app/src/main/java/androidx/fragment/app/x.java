package androidx.fragment.app;

import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.e;
import androidx.lifecycle.i;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class x extends androidx.viewpager.widget.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f2493a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2494b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private z f2495c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayList<e.d> f2496d;
    private ArrayList<e> e;
    private e f;
    private boolean g;

    public abstract e a(int i);

    @Deprecated
    public x(n nVar) {
        this(nVar, 0);
    }

    public x(n nVar, int i) {
        this.f2495c = null;
        this.f2496d = new ArrayList<>();
        this.e = new ArrayList<>();
        this.f = null;
        this.f2493a = nVar;
        this.f2494b = i;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    @Override // androidx.viewpager.widget.a
    public Object a(ViewGroup viewGroup, int i) {
        e.d dVar;
        e eVar;
        if (this.e.size() > i && (eVar = this.e.get(i)) != null) {
            return eVar;
        }
        if (this.f2495c == null) {
            this.f2495c = this.f2493a.a();
        }
        e eVarA = a(i);
        if (this.f2496d.size() > i && (dVar = this.f2496d.get(i)) != null) {
            eVarA.setInitialSavedState(dVar);
        }
        while (this.e.size() <= i) {
            this.e.add(null);
        }
        eVarA.setMenuVisibility(false);
        if (this.f2494b == 0) {
            eVarA.setUserVisibleHint(false);
        }
        this.e.set(i, eVarA);
        this.f2495c.a(viewGroup.getId(), eVarA);
        if (this.f2494b == 1) {
            this.f2495c.a(eVarA, i.b.STARTED);
        }
        return eVarA;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        e eVar = (e) obj;
        if (this.f2495c == null) {
            this.f2495c = this.f2493a.a();
        }
        while (this.f2496d.size() <= i) {
            this.f2496d.add(null);
        }
        this.f2496d.set(i, eVar.isAdded() ? this.f2493a.f(eVar) : null);
        this.e.set(i, null);
        this.f2495c.a(eVar);
        if (eVar.equals(this.f)) {
            this.f = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void b(ViewGroup viewGroup, int i, Object obj) {
        e eVar = (e) obj;
        e eVar2 = this.f;
        if (eVar != eVar2) {
            if (eVar2 != null) {
                eVar2.setMenuVisibility(false);
                if (this.f2494b == 1) {
                    if (this.f2495c == null) {
                        this.f2495c = this.f2493a.a();
                    }
                    this.f2495c.a(this.f, i.b.STARTED);
                } else {
                    this.f.setUserVisibleHint(false);
                }
            }
            eVar.setMenuVisibility(true);
            if (this.f2494b == 1) {
                if (this.f2495c == null) {
                    this.f2495c = this.f2493a.a();
                }
                this.f2495c.a(eVar, i.b.RESUMED);
            } else {
                eVar.setUserVisibleHint(true);
            }
            this.f = eVar;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void b(ViewGroup viewGroup) {
        z zVar = this.f2495c;
        if (zVar != null) {
            if (!this.g) {
                try {
                    this.g = true;
                    zVar.e();
                } finally {
                    this.g = false;
                }
            }
            this.f2495c = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public boolean a(View view, Object obj) {
        return ((e) obj).getF14172a() == view;
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable a() {
        Bundle bundle;
        if (this.f2496d.size() > 0) {
            bundle = new Bundle();
            e.d[] dVarArr = new e.d[this.f2496d.size()];
            this.f2496d.toArray(dVarArr);
            bundle.putParcelableArray("states", dVarArr);
        } else {
            bundle = null;
        }
        for (int i = 0; i < this.e.size(); i++) {
            e eVar = this.e.get(i);
            if (eVar != null && eVar.isAdded()) {
                if (bundle == null) {
                    bundle = new Bundle();
                }
                this.f2493a.a(bundle, "f" + i, eVar);
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager.widget.a
    public void a(Parcelable parcelable, ClassLoader classLoader) {
        if (parcelable != null) {
            Bundle bundle = (Bundle) parcelable;
            bundle.setClassLoader(classLoader);
            Parcelable[] parcelableArray = bundle.getParcelableArray("states");
            this.f2496d.clear();
            this.e.clear();
            if (parcelableArray != null) {
                for (Parcelable parcelable2 : parcelableArray) {
                    this.f2496d.add((e.d) parcelable2);
                }
            }
            for (String str : bundle.keySet()) {
                if (str.startsWith("f")) {
                    int i = Integer.parseInt(str.substring(1));
                    e eVarA = this.f2493a.a(bundle, str);
                    if (eVarA != null) {
                        while (this.e.size() <= i) {
                            this.e.add(null);
                        }
                        eVarA.setMenuVisibility(false);
                        this.e.set(i, eVarA);
                    } else {
                        Log.w("FragmentStatePagerAdapt", "Bad fragment at key " + str);
                    }
                }
            }
        }
    }
}
