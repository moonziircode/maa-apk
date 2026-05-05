package androidx.lifecycle;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ai {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HashMap<String, ae> f2693a = new HashMap<>();

    final void a(String str, ae aeVar) {
        ae aeVarPut = this.f2693a.put(str, aeVar);
        if (aeVarPut != null) {
            aeVarPut.T_();
        }
    }

    final ae a(String str) {
        return this.f2693a.get(str);
    }

    Set<String> a() {
        return new HashSet(this.f2693a.keySet());
    }

    public final void b() {
        Iterator<ae> it = this.f2693a.values().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
        this.f2693a.clear();
    }
}
