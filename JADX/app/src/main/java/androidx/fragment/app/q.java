package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.ah;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class q extends androidx.lifecycle.ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ah.b f2479a = new ah.b() { // from class: androidx.fragment.app.q.1
        @Override // androidx.lifecycle.ah.b
        public <T extends androidx.lifecycle.ae> T a(Class<T> cls) {
            return new q(true);
        }
    };
    private final boolean e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, e> f2480b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashMap<String, q> f2481c = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final HashMap<String, androidx.lifecycle.ai> f2482d = new HashMap<>();
    private boolean f = false;
    private boolean g = false;
    private boolean h = false;

    static q a(androidx.lifecycle.ai aiVar) {
        return (q) new androidx.lifecycle.ah(aiVar, f2479a).a(q.class);
    }

    q(boolean z) {
        this.e = z;
    }

    void a(boolean z) {
        this.h = z;
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        if (n.a(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f = true;
    }

    boolean b() {
        return this.f;
    }

    void a(e eVar) {
        if (this.h) {
            if (n.a(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f2480b.containsKey(eVar.mWho)) {
                return;
            }
            this.f2480b.put(eVar.mWho, eVar);
            if (n.a(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + eVar);
            }
        }
    }

    e a(String str) {
        return this.f2480b.get(str);
    }

    Collection<e> c() {
        return new ArrayList(this.f2480b.values());
    }

    boolean b(e eVar) {
        if (!this.f2480b.containsKey(eVar.mWho)) {
            return true;
        }
        if (this.e) {
            return this.f;
        }
        return !this.g;
    }

    void c(e eVar) {
        if (this.h) {
            if (n.a(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.f2480b.remove(eVar.mWho) != null) && n.a(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + eVar);
        }
    }

    q d(e eVar) {
        q qVar = this.f2481c.get(eVar.mWho);
        if (qVar != null) {
            return qVar;
        }
        q qVar2 = new q(this.e);
        this.f2481c.put(eVar.mWho, qVar2);
        return qVar2;
    }

    androidx.lifecycle.ai e(e eVar) {
        androidx.lifecycle.ai aiVar = this.f2482d.get(eVar.mWho);
        if (aiVar != null) {
            return aiVar;
        }
        androidx.lifecycle.ai aiVar2 = new androidx.lifecycle.ai();
        this.f2482d.put(eVar.mWho, aiVar2);
        return aiVar2;
    }

    void f(e eVar) {
        if (n.a(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + eVar);
        }
        q qVar = this.f2481c.get(eVar.mWho);
        if (qVar != null) {
            qVar.T_();
            this.f2481c.remove(eVar.mWho);
        }
        androidx.lifecycle.ai aiVar = this.f2482d.get(eVar.mWho);
        if (aiVar != null) {
            aiVar.b();
            this.f2482d.remove(eVar.mWho);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q qVar = (q) obj;
        return this.f2480b.equals(qVar.f2480b) && this.f2481c.equals(qVar.f2481c) && this.f2482d.equals(qVar.f2482d);
    }

    public int hashCode() {
        return (((this.f2480b.hashCode() * 31) + this.f2481c.hashCode()) * 31) + this.f2482d.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<e> it = this.f2480b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.f2481c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f2482d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
