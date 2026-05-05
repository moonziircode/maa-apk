package androidx.activity.result;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.activity.result.d;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Random f129a = new Random();
    private final Map<Integer, String> f = new HashMap();
    private final Map<String, Integer> g = new HashMap();
    private final Map<String, b> h = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<String> f130b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final transient Map<String, a<?>> f131c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map<String, Object> f132d = new HashMap();
    final Bundle e = new Bundle();

    public final <I, O> c<I> a(final String str, p pVar, final androidx.activity.result.a.a<I, O> aVar, final androidx.activity.result.b<O> bVar) {
        i lifecycle = pVar.getLifecycle();
        if (lifecycle.a().a(i.b.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + pVar + " is attempting to register while current state is " + lifecycle.a() + ". LifecycleOwners must call register before they are STARTED.");
        }
        final int iB = b(str);
        b bVar2 = this.h.get(str);
        if (bVar2 == null) {
            bVar2 = new b(lifecycle);
        }
        bVar2.a(new m() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.m
            public void a(p pVar2, i.a aVar2) {
                if (i.a.ON_START.equals(aVar2)) {
                    this.f126d.f131c.put(str, new d.a<>(bVar, aVar));
                    if (this.f126d.f132d.containsKey(str)) {
                        Object obj = this.f126d.f132d.get(str);
                        this.f126d.f132d.remove(str);
                        bVar.a(obj);
                    }
                    a aVar3 = (a) this.f126d.e.getParcelable(str);
                    if (aVar3 != null) {
                        this.f126d.e.remove(str);
                        bVar.a(aVar.a(aVar3.a(), aVar3.b()));
                        return;
                    }
                    return;
                }
                if (i.a.ON_STOP.equals(aVar2)) {
                    this.f126d.f131c.remove(str);
                } else if (i.a.ON_DESTROY.equals(aVar2)) {
                    this.f126d.a(str);
                }
            }
        });
        this.h.put(str, bVar2);
        return new c<I>() { // from class: androidx.activity.result.d.1
        };
    }

    final void a(String str) {
        Integer numRemove;
        if (!this.f130b.contains(str) && (numRemove = this.g.remove(str)) != null) {
            this.f.remove(numRemove);
        }
        this.f131c.remove(str);
        if (this.f132d.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f132d.get(str));
            this.f132d.remove(str);
        }
        if (this.e.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.e.getParcelable(str));
            this.e.remove(str);
        }
        b bVar = this.h.get(str);
        if (bVar != null) {
            bVar.a();
            this.h.remove(str);
        }
    }

    public final void a(Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f130b));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.e.clone());
        bundle.putSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT", this.f129a);
    }

    public final void b(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        int size = stringArrayList.size();
        for (int i = 0; i < size; i++) {
            a(integerArrayList.get(i).intValue(), stringArrayList.get(i));
        }
        this.f130b = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f129a = (Random) bundle.getSerializable("KEY_COMPONENT_ACTIVITY_RANDOM_OBJECT");
        this.e.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
    }

    public final boolean a(int i, int i2, Intent intent) {
        String str = this.f.get(Integer.valueOf(i));
        if (str == null) {
            return false;
        }
        this.f130b.remove(str);
        a(str, i2, intent, this.f131c.get(str));
        return true;
    }

    private <O> void a(String str, int i, Intent intent, a<O> aVar) {
        if (aVar != null && aVar.f137a != null) {
            aVar.f137a.a(aVar.f138b.a(i, intent));
        } else {
            this.f132d.remove(str);
            this.e.putParcelable(str, new androidx.activity.result.a(i, intent));
        }
    }

    private int b(String str) {
        Integer num = this.g.get(str);
        if (num != null) {
            return num.intValue();
        }
        int iA = a();
        a(iA, str);
        return iA;
    }

    private int a() {
        int iNextInt = this.f129a.nextInt(2147418112);
        while (true) {
            int i = iNextInt + 65536;
            if (!this.f.containsKey(Integer.valueOf(i))) {
                return i;
            }
            iNextInt = this.f129a.nextInt(2147418112);
        }
    }

    private void a(int i, String str) {
        this.f.put(Integer.valueOf(i), str);
        this.g.put(str, Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class a<O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final androidx.activity.result.b<O> f137a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final androidx.activity.result.a.a<?, O> f138b;

        a(androidx.activity.result.b<O> bVar, androidx.activity.result.a.a<?, O> aVar) {
            this.f137a = bVar;
            this.f138b = aVar;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final i f139a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<m> f140b = new ArrayList<>();

        b(i iVar) {
            this.f139a = iVar;
        }

        void a(m mVar) {
            this.f139a.a(mVar);
            this.f140b.add(mVar);
        }

        void a() {
            Iterator<m> it = this.f140b.iterator();
            while (it.hasNext()) {
                this.f139a.b(it.next());
            }
            this.f140b.clear();
        }
    }
}
