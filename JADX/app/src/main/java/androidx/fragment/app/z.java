package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.i;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final j f2500a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassLoader f2501b;
    int e;
    int f;
    int g;
    int h;
    int i;
    boolean j;
    String l;
    int m;
    CharSequence n;
    int o;
    CharSequence p;
    ArrayList<String> q;
    ArrayList<String> r;
    ArrayList<Runnable> t;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    ArrayList<a> f2502d = new ArrayList<>();
    boolean k = true;
    boolean s = false;

    public abstract int b();

    public abstract int c();

    public abstract void d();

    public abstract void e();

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f2503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        e f2504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f2505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f2506d;
        int e;
        int f;
        i.b g;
        i.b h;

        a() {
        }

        a(int i, e eVar) {
            this.f2503a = i;
            this.f2504b = eVar;
            this.g = i.b.RESUMED;
            this.h = i.b.RESUMED;
        }

        a(int i, e eVar, i.b bVar) {
            this.f2503a = i;
            this.f2504b = eVar;
            this.g = eVar.mMaxState;
            this.h = bVar;
        }
    }

    z(j jVar, ClassLoader classLoader) {
        this.f2500a = jVar;
        this.f2501b = classLoader;
    }

    void a(a aVar) {
        this.f2502d.add(aVar);
        aVar.f2505c = this.e;
        aVar.f2506d = this.f;
        aVar.e = this.g;
        aVar.f = this.h;
    }

    public z a(e eVar, String str) {
        a(0, eVar, str, 1);
        return this;
    }

    public z a(int i, e eVar) {
        a(i, eVar, (String) null, 1);
        return this;
    }

    public z a(int i, e eVar, String str) {
        a(i, eVar, str, 1);
        return this;
    }

    z a(ViewGroup viewGroup, e eVar, String str) {
        eVar.mContainer = viewGroup;
        return a(viewGroup.getId(), eVar, str);
    }

    void a(int i, e eVar, String str, int i2) {
        Class<?> cls = eVar.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            if (eVar.mTag != null && !str.equals(eVar.mTag)) {
                throw new IllegalStateException("Can't change tag of fragment " + eVar + ": was " + eVar.mTag + " now " + str);
            }
            eVar.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + eVar + " with tag " + str + " to container view with no id");
            }
            if (eVar.mFragmentId != 0 && eVar.mFragmentId != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + eVar + ": was " + eVar.mFragmentId + " now " + i);
            }
            eVar.mFragmentId = i;
            eVar.mContainerId = i;
        }
        a(new a(i2, eVar));
    }

    public z b(int i, e eVar) {
        return b(i, eVar, null);
    }

    public z b(int i, e eVar, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        a(i, eVar, str, 2);
        return this;
    }

    public z a(e eVar) {
        a(new a(3, eVar));
        return this;
    }

    public z b(e eVar) {
        a(new a(8, eVar));
        return this;
    }

    public z a(e eVar, i.b bVar) {
        a(new a(10, eVar, bVar));
        return this;
    }

    public boolean i() {
        return this.f2502d.isEmpty();
    }

    public z a(int i, int i2, int i3, int i4) {
        this.e = i;
        this.f = i2;
        this.g = i3;
        this.h = i4;
        return this;
    }

    public z a(View view, String str) {
        if (aa.a()) {
            String strO = androidx.core.g.v.o(view);
            if (strO == null) {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
            if (this.q == null) {
                this.q = new ArrayList<>();
                this.r = new ArrayList<>();
            } else {
                if (this.r.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                }
                if (this.q.contains(strO)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + strO + "' has already been added to the transaction.");
                }
            }
            this.q.add(strO);
            this.r.add(str);
        }
        return this;
    }

    public z a(String str) {
        if (!this.k) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.j = true;
        this.l = str;
        return this;
    }

    public z j() {
        if (this.j) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.k = false;
        return this;
    }

    public z c(boolean z) {
        this.s = z;
        return this;
    }
}
