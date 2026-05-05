package androidx.navigation;

import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
class k extends ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ah.b f2832a = new ah.b() { // from class: androidx.navigation.k.1
        @Override // androidx.lifecycle.ah.b
        public <T extends ae> T a(Class<T> cls) {
            return new k();
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<UUID, ai> f2833b = new HashMap<>();

    k() {
    }

    static k a(ai aiVar) {
        return (k) new ah(aiVar, f2832a).a(k.class);
    }

    void a(UUID uuid) {
        ai aiVarRemove = this.f2833b.remove(uuid);
        if (aiVarRemove != null) {
            aiVarRemove.b();
        }
    }

    @Override // androidx.lifecycle.ae
    protected void T_() {
        Iterator<UUID> it = this.f2833b.keySet().iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    ai b(UUID uuid) {
        ai aiVar = this.f2833b.get(uuid);
        if (aiVar != null) {
            return aiVar;
        }
        ai aiVar2 = new ai();
        this.f2833b.put(uuid, aiVar2);
        return aiVar2;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} ViewModelStores (");
        Iterator<UUID> it = this.f2833b.keySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
