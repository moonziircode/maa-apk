package androidx.savedstate;

import android.os.Bundle;
import androidx.lifecycle.g;
import androidx.lifecycle.i;
import androidx.lifecycle.p;
import androidx.savedstate.Recreator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Bundle f3261c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3262d;
    private Recreator.a e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.a.a.b.b<String, InterfaceC0079b> f3260b = new androidx.a.a.b.b<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f3259a = true;

    public interface a {
        void a(d dVar);
    }

    /* JADX INFO: renamed from: androidx.savedstate.b$b, reason: collision with other inner class name */
    public interface InterfaceC0079b {
        Bundle a();
    }

    b() {
    }

    public Bundle a(String str) {
        if (!this.f3262d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f3261c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        this.f3261c.remove(str);
        if (this.f3261c.isEmpty()) {
            this.f3261c = null;
        }
        return bundle2;
    }

    public void a(String str, InterfaceC0079b interfaceC0079b) {
        if (this.f3260b.a(str, interfaceC0079b) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public void a(Class<? extends a> cls) {
        if (!this.f3259a) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        if (this.e == null) {
            this.e = new Recreator.a(this);
        }
        try {
            cls.getDeclaredConstructor(new Class[0]);
            this.e.a(cls.getName());
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class" + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    void a(i iVar, Bundle bundle) {
        if (this.f3262d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        if (bundle != null) {
            this.f3261c = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
        }
        iVar.a(new g() { // from class: androidx.savedstate.SavedStateRegistry$1
            @Override // androidx.lifecycle.m
            public void a(p pVar, i.a aVar) {
                if (aVar == i.a.ON_START) {
                    this.f3257a.f3259a = true;
                } else if (aVar == i.a.ON_STOP) {
                    this.f3257a.f3259a = false;
                }
            }
        });
        this.f3262d = true;
    }

    void a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.f3261c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        androidx.a.a.b.b<String, InterfaceC0079b>.d dVarC = this.f3260b.c();
        while (dVarC.hasNext()) {
            Map.Entry next = dVarC.next();
            bundle2.putBundle((String) next.getKey(), ((InterfaceC0079b) next.getValue()).a());
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundle2);
    }
}
