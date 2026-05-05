package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.OnBackPressedDispatcher;
import androidx.fragment.a;
import androidx.fragment.app.aa;
import androidx.fragment.app.e;
import androidx.fragment.app.g;
import androidx.fragment.app.z;
import androidx.lifecycle.i;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class n implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static boolean f2453a = false;
    private static boolean e = false;
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private ArrayList<androidx.fragment.app.a> F;
    private ArrayList<Boolean> G;
    private ArrayList<androidx.fragment.app.e> H;
    private ArrayList<f> I;
    private q J;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    ArrayList<androidx.fragment.app.a> f2454b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.fragment.app.e f2456d;
    private boolean g;
    private ArrayList<androidx.fragment.app.e> i;
    private OnBackPressedDispatcher k;
    private ArrayList<c> p;
    private k<?> t;
    private h u;
    private androidx.fragment.app.e v;
    private final ArrayList<d> f = new ArrayList<>();
    private final y h = new y();
    private final l j = new l(this);
    private final androidx.activity.c l = new androidx.activity.c(false) { // from class: androidx.fragment.app.n.1
        @Override // androidx.activity.c
        public void c() {
            n.this.b();
        }
    };
    private final AtomicInteger m = new AtomicInteger();
    private final ConcurrentHashMap<String, Bundle> n = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, b> o = new ConcurrentHashMap<>();
    private ConcurrentHashMap<androidx.fragment.app.e, HashSet<androidx.core.c.b>> q = new ConcurrentHashMap<>();
    private final aa.a r = new aa.a() { // from class: androidx.fragment.app.n.2
        @Override // androidx.fragment.app.aa.a
        public void a(androidx.fragment.app.e eVar, androidx.core.c.b bVar) {
            n.this.a(eVar, bVar);
        }

        @Override // androidx.fragment.app.aa.a
        public void b(androidx.fragment.app.e eVar, androidx.core.c.b bVar) {
            if (bVar.a()) {
                return;
            }
            n.this.b(eVar, bVar);
        }
    };
    private final m s = new m(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2455c = -1;
    private j w = null;
    private j x = new j() { // from class: androidx.fragment.app.n.3
        @Override // androidx.fragment.app.j
        public androidx.fragment.app.e c(ClassLoader classLoader, String str) {
            return n.this.l().a(n.this.l().g(), str, (Bundle) null);
        }
    };
    private ai y = null;
    private ai z = new ai() { // from class: androidx.fragment.app.n.4
        @Override // androidx.fragment.app.ai
        public ah a(ViewGroup viewGroup) {
            return new androidx.fragment.app.c(viewGroup);
        }
    };
    private Runnable K = new Runnable() { // from class: androidx.fragment.app.n.5
        @Override // java.lang.Runnable
        public void run() {
            n.this.a(true);
        }
    };

    public static abstract class a {
        public void a(n nVar, androidx.fragment.app.e eVar) {
        }

        public void a(n nVar, androidx.fragment.app.e eVar, Context context) {
        }

        public void a(n nVar, androidx.fragment.app.e eVar, Bundle bundle) {
        }

        public void a(n nVar, androidx.fragment.app.e eVar, View view, Bundle bundle) {
        }

        public void b(n nVar, androidx.fragment.app.e eVar) {
        }

        public void b(n nVar, androidx.fragment.app.e eVar, Context context) {
        }

        public void b(n nVar, androidx.fragment.app.e eVar, Bundle bundle) {
        }

        public void c(n nVar, androidx.fragment.app.e eVar) {
        }

        @Deprecated
        public void c(n nVar, androidx.fragment.app.e eVar, Bundle bundle) {
        }

        public void d(n nVar, androidx.fragment.app.e eVar) {
        }

        public void d(n nVar, androidx.fragment.app.e eVar, Bundle bundle) {
        }

        public void e(n nVar, androidx.fragment.app.e eVar) {
        }

        public void f(n nVar, androidx.fragment.app.e eVar) {
        }

        public void g(n nVar, androidx.fragment.app.e eVar) {
        }
    }

    public interface c {
        void a();
    }

    interface d {
        boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2);
    }

    static int d(int i) {
        if (i == 4097) {
            return 8194;
        }
        if (i != 4099) {
            return i != 8194 ? 0 : 4097;
        }
        return 4099;
    }

    static boolean a(int i) {
        return e || Log.isLoggable("FragmentManager", i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class b implements r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.lifecycle.i f2466a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final r f2467b;

        b(androidx.lifecycle.i iVar, r rVar) {
            this.f2466a = iVar;
            this.f2467b = rVar;
        }

        public boolean a(i.b bVar) {
            return this.f2466a.a().a(bVar);
        }

        @Override // androidx.fragment.app.r
        public void a(String str, Bundle bundle) {
            this.f2467b.a(str, bundle);
        }
    }

    private void a(RuntimeException runtimeException) {
        Log.e("FragmentManager", runtimeException.getMessage());
        Log.e("FragmentManager", "Activity state:");
        PrintWriter printWriter = new PrintWriter(new ag("FragmentManager"));
        k<?> kVar = this.t;
        if (kVar != null) {
            try {
                kVar.a("  ", (FileDescriptor) null, printWriter, new String[0]);
                throw runtimeException;
            } catch (Exception e2) {
                Log.e("FragmentManager", "Failed dumping state", e2);
                throw runtimeException;
            }
        }
        try {
            a("  ", (FileDescriptor) null, printWriter, new String[0]);
            throw runtimeException;
        } catch (Exception e3) {
            Log.e("FragmentManager", "Failed dumping state", e3);
            throw runtimeException;
        }
    }

    public z a() {
        return new androidx.fragment.app.a(this);
    }

    private void H() {
        synchronized (this.f) {
            if (!this.f.isEmpty()) {
                this.l.a(true);
            } else {
                this.l.a(e() > 0 && a(this.v));
            }
        }
    }

    boolean a(androidx.fragment.app.e eVar) {
        if (eVar == null) {
            return true;
        }
        n nVar = eVar.mFragmentManager;
        return eVar.equals(nVar.B()) && a(nVar.v);
    }

    boolean b(androidx.fragment.app.e eVar) {
        if (eVar == null) {
            return true;
        }
        return eVar.isMenuVisible();
    }

    void b() {
        a(true);
        if (this.l.a()) {
            d();
        } else {
            this.k.a();
        }
    }

    public void c() {
        a((d) new e(null, -1, 0), false);
    }

    public boolean d() {
        return a((String) null, -1, 0);
    }

    public void a(String str, int i) {
        a((d) new e(str, -1, i), false);
    }

    public void a(int i, int i2) {
        if (i < 0) {
            throw new IllegalArgumentException("Bad id: " + i);
        }
        a((d) new e(null, i, i2), false);
    }

    private boolean a(String str, int i, int i2) {
        a(false);
        d(true);
        androidx.fragment.app.e eVar = this.f2456d;
        if (eVar != null && i < 0 && str == null && eVar.getChildFragmentManager().d()) {
            return true;
        }
        boolean zA = a(this.F, this.G, str, i, i2);
        if (zA) {
            this.g = true;
            try {
                b(this.F, this.G);
            } finally {
                K();
            }
        }
        H();
        O();
        this.h.d();
        return zA;
    }

    public int e() {
        ArrayList<androidx.fragment.app.a> arrayList = this.f2454b;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    void a(androidx.fragment.app.e eVar, androidx.core.c.b bVar) {
        if (this.q.get(eVar) == null) {
            this.q.put(eVar, new HashSet<>());
        }
        this.q.get(eVar).add(bVar);
    }

    void b(androidx.fragment.app.e eVar, androidx.core.c.b bVar) {
        HashSet<androidx.core.c.b> hashSet = this.q.get(eVar);
        if (hashSet != null && hashSet.remove(bVar) && hashSet.isEmpty()) {
            this.q.remove(eVar);
            if (eVar.mState < 4) {
                s(eVar);
                g(eVar);
            }
        }
    }

    public final void a(String str, Bundle bundle) {
        if (bundle == null) {
            this.n.remove(str);
            return;
        }
        b bVar = this.o.get(str);
        if (bVar != null && bVar.a(i.b.STARTED)) {
            bVar.a(str, bundle);
        } else {
            this.n.put(str, bundle);
        }
    }

    @Override // androidx.fragment.app.s
    public final void a(final String str, androidx.lifecycle.p pVar, final r rVar) {
        if (rVar == null) {
            this.o.remove(str);
            return;
        }
        final androidx.lifecycle.i lifecycle = pVar.getLifecycle();
        if (lifecycle.a() == i.b.DESTROYED) {
            return;
        }
        lifecycle.a(new androidx.lifecycle.m() { // from class: androidx.fragment.app.FragmentManager$6
            @Override // androidx.lifecycle.m
            public void a(androidx.lifecycle.p pVar2, i.a aVar) {
                Bundle bundle;
                if (aVar == i.a.ON_START && (bundle = (Bundle) this.f2294d.n.get(str)) != null) {
                    rVar.a(str, bundle);
                    this.f2294d.a(str, (Bundle) null);
                }
                if (aVar == i.a.ON_DESTROY) {
                    lifecycle.b(this);
                    this.f2294d.o.remove(str);
                }
            }
        });
        this.o.put(str, new b(lifecycle, rVar));
    }

    public void a(Bundle bundle, String str, androidx.fragment.app.e eVar) {
        if (eVar.mFragmentManager != this) {
            a(new IllegalStateException("Fragment " + eVar + " is not currently in the FragmentManager"));
        }
        bundle.putString(str, eVar.mWho);
    }

    public androidx.fragment.app.e a(Bundle bundle, String str) {
        String string = bundle.getString(str);
        if (string == null) {
            return null;
        }
        androidx.fragment.app.e eVarC = c(string);
        if (eVarC == null) {
            a(new IllegalStateException("Fragment no longer exists for key " + str + ": unique id " + string));
        }
        return eVarC;
    }

    static androidx.fragment.app.e a(View view) {
        Object tag = view.getTag(a.b.f2276a);
        if (tag instanceof androidx.fragment.app.e) {
            return (androidx.fragment.app.e) tag;
        }
        return null;
    }

    public List<androidx.fragment.app.e> f() {
        return this.h.h();
    }

    androidx.lifecycle.ai c(androidx.fragment.app.e eVar) {
        return this.J.e(eVar);
    }

    private q q(androidx.fragment.app.e eVar) {
        return this.J.d(eVar);
    }

    void d(androidx.fragment.app.e eVar) {
        this.J.a(eVar);
    }

    void e(androidx.fragment.app.e eVar) {
        this.J.c(eVar);
    }

    public e.d f(androidx.fragment.app.e eVar) {
        w wVarC = this.h.c(eVar.mWho);
        if (wVarC == null || !wVarC.a().equals(eVar)) {
            a(new IllegalStateException("Fragment " + eVar + " is not currently in the FragmentManager"));
        }
        return wVarC.o();
    }

    public boolean g() {
        return this.D;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("FragmentManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        androidx.fragment.app.e eVar = this.v;
        if (eVar != null) {
            sb.append(eVar.getClass().getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(this.v)));
            sb.append("}");
        } else {
            k<?> kVar = this.t;
            if (kVar != null) {
                sb.append(kVar.getClass().getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(this.t)));
                sb.append("}");
            } else {
                sb.append("null");
            }
        }
        sb.append("}}");
        return sb.toString();
    }

    public void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        int size;
        int size2;
        String str2 = str + "    ";
        this.h.a(str, fileDescriptor, printWriter, strArr);
        ArrayList<androidx.fragment.app.e> arrayList = this.i;
        if (arrayList != null && (size2 = arrayList.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Fragments Created Menus:");
            for (int i = 0; i < size2; i++) {
                androidx.fragment.app.e eVar = this.i.get(i);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i);
                printWriter.print(": ");
                printWriter.println(eVar.toString());
            }
        }
        ArrayList<androidx.fragment.app.a> arrayList2 = this.f2454b;
        if (arrayList2 != null && (size = arrayList2.size()) > 0) {
            printWriter.print(str);
            printWriter.println("Back Stack:");
            for (int i2 = 0; i2 < size; i2++) {
                androidx.fragment.app.a aVar = this.f2454b.get(i2);
                printWriter.print(str);
                printWriter.print("  #");
                printWriter.print(i2);
                printWriter.print(": ");
                printWriter.println(aVar.toString());
                aVar.a(str2, printWriter);
            }
        }
        printWriter.print(str);
        printWriter.println("Back Stack Index: " + this.m.get());
        synchronized (this.f) {
            int size3 = this.f.size();
            if (size3 > 0) {
                printWriter.print(str);
                printWriter.println("Pending Actions:");
                for (int i3 = 0; i3 < size3; i3++) {
                    d dVar = this.f.get(i3);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(i3);
                    printWriter.print(": ");
                    printWriter.println(dVar);
                }
            }
        }
        printWriter.print(str);
        printWriter.println("FragmentManager misc state:");
        printWriter.print(str);
        printWriter.print("  mHost=");
        printWriter.println(this.t);
        printWriter.print(str);
        printWriter.print("  mContainer=");
        printWriter.println(this.u);
        if (this.v != null) {
            printWriter.print(str);
            printWriter.print("  mParent=");
            printWriter.println(this.v);
        }
        printWriter.print(str);
        printWriter.print("  mCurState=");
        printWriter.print(this.f2455c);
        printWriter.print(" mStateSaved=");
        printWriter.print(this.B);
        printWriter.print(" mStopped=");
        printWriter.print(this.C);
        printWriter.print(" mDestroyed=");
        printWriter.println(this.D);
        if (this.A) {
            printWriter.print(str);
            printWriter.print("  mNeedMenuInvalidate=");
            printWriter.println(this.A);
        }
    }

    void a(w wVar) {
        androidx.fragment.app.e eVarA = wVar.a();
        if (eVarA.mDeferStart) {
            if (this.g) {
                this.E = true;
                return;
            }
            eVarA.mDeferStart = false;
            if (f2453a) {
                wVar.c();
            } else {
                g(eVarA);
            }
        }
    }

    boolean b(int i) {
        return this.f2455c >= i;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    void a(androidx.fragment.app.e r9, int r10) {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.n.a(androidx.fragment.app.e, int):void");
    }

    private void r(androidx.fragment.app.e eVar) {
        HashSet<androidx.core.c.b> hashSet = this.q.get(eVar);
        if (hashSet != null) {
            Iterator<androidx.core.c.b> it = hashSet.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
            hashSet.clear();
            s(eVar);
            this.q.remove(eVar);
        }
    }

    void a(androidx.fragment.app.e eVar, boolean z) {
        ViewGroup viewGroupV = v(eVar);
        if (viewGroupV == null || !(viewGroupV instanceof FragmentContainerView)) {
            return;
        }
        ((FragmentContainerView) viewGroupV).setDrawDisappearingViewsLast(!z);
    }

    private void s(androidx.fragment.app.e eVar) {
        eVar.performDestroyView();
        this.s.g(eVar, false);
        eVar.mContainer = null;
        eVar.mView = null;
        eVar.mViewLifecycleOwner = null;
        eVar.mViewLifecycleOwnerLiveData.b((androidx.lifecycle.p) null);
        eVar.mInLayout = false;
    }

    void g(androidx.fragment.app.e eVar) {
        a(eVar, this.f2455c);
    }

    private void t(final androidx.fragment.app.e eVar) {
        if (eVar.mView != null) {
            g.a aVarA = g.a(this.t.g(), eVar, !eVar.mHidden);
            if (aVarA != null && aVarA.f2437b != null) {
                aVarA.f2437b.setTarget(eVar.mView);
                if (eVar.mHidden) {
                    if (eVar.isHideReplaced()) {
                        eVar.setHideReplaced(false);
                    } else {
                        final ViewGroup viewGroup = eVar.mContainer;
                        final View view = eVar.mView;
                        viewGroup.startViewTransition(view);
                        aVarA.f2437b.addListener(new AnimatorListenerAdapter() { // from class: androidx.fragment.app.n.6
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public void onAnimationEnd(Animator animator) {
                                viewGroup.endViewTransition(view);
                                animator.removeListener(this);
                                if (eVar.mView == null || !eVar.mHidden) {
                                    return;
                                }
                                eVar.mView.setVisibility(8);
                            }
                        });
                    }
                } else {
                    eVar.mView.setVisibility(0);
                }
                aVarA.f2437b.start();
            } else {
                if (aVarA != null) {
                    eVar.mView.startAnimation(aVarA.f2436a);
                    aVarA.f2436a.start();
                }
                eVar.mView.setVisibility((!eVar.mHidden || eVar.isHideReplaced()) ? 0 : 8);
                if (eVar.isHideReplaced()) {
                    eVar.setHideReplaced(false);
                }
            }
        }
        if (eVar.mAdded && x(eVar)) {
            this.A = true;
        }
        eVar.mHiddenChanged = false;
        eVar.onHiddenChanged(eVar.mHidden);
    }

    void h(androidx.fragment.app.e eVar) {
        if (!this.h.b(eVar.mWho)) {
            if (a(3)) {
                Log.d("FragmentManager", "Ignoring moving " + eVar + " to state " + this.f2455c + "since it is not added to " + this);
                return;
            }
            return;
        }
        g(eVar);
        if (eVar.mView != null && eVar.mIsNewlyAdded && eVar.mContainer != null) {
            if (eVar.mPostponedAlpha > 0.0f) {
                eVar.mView.setAlpha(eVar.mPostponedAlpha);
            }
            eVar.mPostponedAlpha = 0.0f;
            eVar.mIsNewlyAdded = false;
            g.a aVarA = g.a(this.t.g(), eVar, true);
            if (aVarA != null) {
                if (aVarA.f2436a != null) {
                    eVar.mView.startAnimation(aVarA.f2436a);
                } else {
                    aVarA.f2437b.setTarget(eVar.mView);
                    aVarA.f2437b.start();
                }
            }
        }
        if (eVar.mHiddenChanged) {
            t(eVar);
        }
    }

    void a(int i, boolean z) {
        k<?> kVar;
        if (this.t == null && i != -1) {
            throw new IllegalStateException("No activity");
        }
        if (z || i != this.f2455c) {
            this.f2455c = i;
            if (f2453a) {
                this.h.c();
            } else {
                Iterator<androidx.fragment.app.e> it = this.h.h().iterator();
                while (it.hasNext()) {
                    h(it.next());
                }
                for (w wVar : this.h.g()) {
                    androidx.fragment.app.e eVarA = wVar.a();
                    if (!eVarA.mIsNewlyAdded) {
                        h(eVarA);
                    }
                    if (eVarA.mRemoving && !eVarA.isInBackStack()) {
                        this.h.b(wVar);
                    }
                }
            }
            I();
            if (this.A && (kVar = this.t) != null && this.f2455c == 6) {
                kVar.d();
                this.A = false;
            }
        }
    }

    private void I() {
        Iterator<w> it = this.h.g().iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    w i(androidx.fragment.app.e eVar) {
        w wVarC = this.h.c(eVar.mWho);
        if (wVarC != null) {
            return wVarC;
        }
        w wVar = new w(this.s, this.h, eVar);
        wVar.a(this.t.g().getClassLoader());
        wVar.a(this.f2455c);
        return wVar;
    }

    void j(androidx.fragment.app.e eVar) {
        if (a(2)) {
            Log.v("FragmentManager", "add: " + eVar);
        }
        this.h.a(i(eVar));
        if (eVar.mDetached) {
            return;
        }
        this.h.a(eVar);
        eVar.mRemoving = false;
        if (eVar.mView == null) {
            eVar.mHiddenChanged = false;
        }
        if (x(eVar)) {
            this.A = true;
        }
    }

    void k(androidx.fragment.app.e eVar) {
        if (a(2)) {
            Log.v("FragmentManager", "remove: " + eVar + " nesting=" + eVar.mBackStackNesting);
        }
        boolean z = !eVar.isInBackStack();
        if (!eVar.mDetached || z) {
            this.h.b(eVar);
            if (x(eVar)) {
                this.A = true;
            }
            eVar.mRemoving = true;
            u(eVar);
        }
    }

    void l(androidx.fragment.app.e eVar) {
        if (a(2)) {
            Log.v("FragmentManager", "hide: " + eVar);
        }
        if (eVar.mHidden) {
            return;
        }
        eVar.mHidden = true;
        eVar.mHiddenChanged = true ^ eVar.mHiddenChanged;
        u(eVar);
    }

    void m(androidx.fragment.app.e eVar) {
        if (a(2)) {
            Log.v("FragmentManager", "show: " + eVar);
        }
        if (eVar.mHidden) {
            eVar.mHidden = false;
            eVar.mHiddenChanged = !eVar.mHiddenChanged;
        }
    }

    void n(androidx.fragment.app.e eVar) {
        if (a(2)) {
            Log.v("FragmentManager", "detach: " + eVar);
        }
        if (eVar.mDetached) {
            return;
        }
        eVar.mDetached = true;
        if (eVar.mAdded) {
            if (a(2)) {
                Log.v("FragmentManager", "remove from detach: " + eVar);
            }
            this.h.b(eVar);
            if (x(eVar)) {
                this.A = true;
            }
            u(eVar);
        }
    }

    void o(androidx.fragment.app.e eVar) {
        if (a(2)) {
            Log.v("FragmentManager", "attach: " + eVar);
        }
        if (eVar.mDetached) {
            eVar.mDetached = false;
            if (eVar.mAdded) {
                return;
            }
            this.h.a(eVar);
            if (a(2)) {
                Log.v("FragmentManager", "add from attach: " + eVar);
            }
            if (x(eVar)) {
                this.A = true;
            }
        }
    }

    public androidx.fragment.app.e c(int i) {
        return this.h.b(i);
    }

    public androidx.fragment.app.e a(String str) {
        return this.h.a(str);
    }

    androidx.fragment.app.e b(String str) {
        return this.h.d(str);
    }

    androidx.fragment.app.e c(String str) {
        return this.h.e(str);
    }

    private void J() {
        if (h()) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
    }

    public boolean h() {
        return this.B || this.C;
    }

    void a(d dVar, boolean z) {
        if (!z) {
            if (this.t == null) {
                if (this.D) {
                    throw new IllegalStateException("FragmentManager has been destroyed");
                }
                throw new IllegalStateException("FragmentManager has not been attached to a host.");
            }
            J();
        }
        synchronized (this.f) {
            if (this.t == null) {
                if (!z) {
                    throw new IllegalStateException("Activity has been destroyed");
                }
            } else {
                this.f.add(dVar);
                i();
            }
        }
    }

    void i() {
        synchronized (this.f) {
            ArrayList<f> arrayList = this.I;
            boolean z = (arrayList == null || arrayList.isEmpty()) ? false : true;
            boolean z2 = this.f.size() == 1;
            if (z || z2) {
                this.t.h().removeCallbacks(this.K);
                this.t.h().post(this.K);
                H();
            }
        }
    }

    int j() {
        return this.m.getAndIncrement();
    }

    private void d(boolean z) {
        if (this.g) {
            throw new IllegalStateException("FragmentManager is already executing transactions");
        }
        if (this.t == null) {
            if (this.D) {
                throw new IllegalStateException("FragmentManager has been destroyed");
            }
            throw new IllegalStateException("FragmentManager has not been attached to a host.");
        }
        if (Looper.myLooper() != this.t.h().getLooper()) {
            throw new IllegalStateException("Must be called from main thread of fragment host");
        }
        if (!z) {
            J();
        }
        if (this.F == null) {
            this.F = new ArrayList<>();
            this.G = new ArrayList<>();
        }
        this.g = true;
        try {
            a((ArrayList<androidx.fragment.app.a>) null, (ArrayList<Boolean>) null);
        } finally {
            this.g = false;
        }
    }

    void b(d dVar, boolean z) {
        if (z && (this.t == null || this.D)) {
            return;
        }
        d(z);
        if (dVar.a(this.F, this.G)) {
            this.g = true;
            try {
                b(this.F, this.G);
            } finally {
                K();
            }
        }
        H();
        O();
        this.h.d();
    }

    private void K() {
        this.g = false;
        this.G.clear();
        this.F.clear();
    }

    boolean a(boolean z) {
        d(z);
        boolean z2 = false;
        while (c(this.F, this.G)) {
            this.g = true;
            try {
                b(this.F, this.G);
                K();
                z2 = true;
            } catch (Throwable th) {
                K();
                throw th;
            }
        }
        H();
        O();
        this.h.d();
        return z2;
    }

    private void a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        int iIndexOf;
        int iIndexOf2;
        ArrayList<f> arrayList3 = this.I;
        int size = arrayList3 == null ? 0 : arrayList3.size();
        int i = 0;
        while (i < size) {
            f fVar = this.I.get(i);
            if (arrayList != null && !fVar.f2472a && (iIndexOf2 = arrayList.indexOf(fVar.f2473b)) != -1 && arrayList2 != null && arrayList2.get(iIndexOf2).booleanValue()) {
                this.I.remove(i);
                i--;
                size--;
                fVar.e();
            } else if (fVar.c() || (arrayList != null && fVar.f2473b.a(arrayList, 0, arrayList.size()))) {
                this.I.remove(i);
                i--;
                size--;
                if (arrayList != null && !fVar.f2472a && (iIndexOf = arrayList.indexOf(fVar.f2473b)) != -1 && arrayList2 != null && arrayList2.get(iIndexOf).booleanValue()) {
                    fVar.e();
                } else {
                    fVar.d();
                }
            }
            i++;
        }
    }

    private void b(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        if (arrayList.isEmpty()) {
            return;
        }
        if (arrayList.size() != arrayList2.size()) {
            throw new IllegalStateException("Internal error with the back stack records");
        }
        a(arrayList, arrayList2);
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size) {
            if (!arrayList.get(i).s) {
                if (i2 != i) {
                    a(arrayList, arrayList2, i2, i);
                }
                i2 = i + 1;
                if (arrayList2.get(i).booleanValue()) {
                    while (i2 < size && arrayList2.get(i2).booleanValue() && !arrayList.get(i2).s) {
                        i2++;
                    }
                }
                a(arrayList, arrayList2, i, i2);
                i = i2 - 1;
            }
            i++;
        }
        if (i2 != size) {
            a(arrayList, arrayList2, i2, size);
        }
    }

    private void a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        boolean z;
        boolean z2;
        int i3;
        int i4;
        ArrayList<Boolean> arrayList3;
        int i5;
        int iA;
        ArrayList<Boolean> arrayList4;
        int i6;
        boolean z3;
        boolean z4 = arrayList.get(i).s;
        ArrayList<androidx.fragment.app.e> arrayList5 = this.H;
        if (arrayList5 == null) {
            this.H = new ArrayList<>();
        } else {
            arrayList5.clear();
        }
        this.H.addAll(this.h.h());
        androidx.fragment.app.e eVarB = B();
        boolean z5 = false;
        for (int i7 = i; i7 < i2; i7++) {
            androidx.fragment.app.a aVar = arrayList.get(i7);
            if (!arrayList2.get(i7).booleanValue()) {
                eVarB = aVar.a(this.H, eVarB);
            } else {
                eVarB = aVar.b(this.H, eVarB);
            }
            z5 = z5 || aVar.j;
        }
        this.H.clear();
        if (z4 || this.f2455c < 1) {
            z = true;
        } else if (f2453a) {
            for (int i8 = i; i8 < i2; i8++) {
                Iterator<z.a> it = arrayList.get(i8).f2502d.iterator();
                while (it.hasNext()) {
                    androidx.fragment.app.e eVar = it.next().f2504b;
                    if (eVar != null) {
                        this.h.a(i(eVar));
                    }
                }
            }
            z = true;
        } else {
            z = true;
            aa.a(this.t.g(), this.u, arrayList, arrayList2, i, i2, false, this.r);
        }
        b(arrayList, arrayList2, i, i2);
        if (f2453a) {
            if (z4) {
                a(this.f2455c, z);
            }
            Iterator<ah> it2 = a(arrayList, i, i2).iterator();
            while (it2.hasNext()) {
                it2.next().b();
            }
            i6 = i2;
            arrayList4 = arrayList2;
        } else {
            if (z4) {
                androidx.b.b<androidx.fragment.app.e> bVar = new androidx.b.b<>();
                b(bVar);
                i5 = 1;
                z2 = z4;
                i3 = i2;
                i4 = i;
                arrayList3 = arrayList2;
                iA = a(arrayList, arrayList2, i, i2, bVar);
                a(bVar);
            } else {
                z2 = z4;
                i3 = i2;
                i4 = i;
                arrayList3 = arrayList2;
                i5 = 1;
                iA = i3;
            }
            if (iA == i4 || !z2) {
                arrayList4 = arrayList3;
                i6 = i3;
            } else {
                if (this.f2455c >= i5) {
                    arrayList4 = arrayList3;
                    int i9 = iA;
                    i6 = i3;
                    z3 = true;
                    aa.a(this.t.g(), this.u, arrayList, arrayList2, i, i9, true, this.r);
                } else {
                    arrayList4 = arrayList3;
                    i6 = i3;
                    z3 = true;
                }
                a(this.f2455c, z3);
            }
        }
        for (int i10 = i; i10 < i6; i10++) {
            androidx.fragment.app.a aVar2 = arrayList.get(i10);
            if (arrayList4.get(i10).booleanValue() && aVar2.f2297c >= 0) {
                aVar2.f2297c = -1;
            }
            aVar2.a();
        }
        if (z5) {
            P();
        }
    }

    private Set<ah> a(ArrayList<androidx.fragment.app.a> arrayList, int i, int i2) {
        ViewGroup viewGroup;
        HashSet hashSet = new HashSet();
        while (i < i2) {
            Iterator<z.a> it = arrayList.get(i).f2502d.iterator();
            while (it.hasNext()) {
                androidx.fragment.app.e eVar = it.next().f2504b;
                if (eVar != null && (viewGroup = eVar.mContainer) != null) {
                    hashSet.add(ah.a(viewGroup, this));
                }
            }
            i++;
        }
        return hashSet;
    }

    private void a(androidx.b.b<androidx.fragment.app.e> bVar) {
        int size = bVar.size();
        for (int i = 0; i < size; i++) {
            androidx.fragment.app.e eVarB = bVar.b(i);
            if (!eVarB.mAdded) {
                View viewRequireView = eVarB.requireView();
                eVarB.mPostponedAlpha = viewRequireView.getAlpha();
                viewRequireView.setAlpha(0.0f);
            }
        }
    }

    private int a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2, androidx.b.b<androidx.fragment.app.e> bVar) {
        int i3 = i2;
        for (int i4 = i2 - 1; i4 >= i; i4--) {
            androidx.fragment.app.a aVar = arrayList.get(i4);
            boolean zBooleanValue = arrayList2.get(i4).booleanValue();
            if (aVar.g() && !aVar.a(arrayList, i4 + 1, i2)) {
                if (this.I == null) {
                    this.I = new ArrayList<>();
                }
                f fVar = new f(aVar, zBooleanValue);
                this.I.add(fVar);
                aVar.a(fVar);
                if (zBooleanValue) {
                    aVar.f();
                } else {
                    aVar.b(false);
                }
                i3--;
                if (i4 != i3) {
                    arrayList.remove(i4);
                    arrayList.add(i3, aVar);
                }
                b(bVar);
            }
        }
        return i3;
    }

    void a(androidx.fragment.app.a aVar, boolean z, boolean z2, boolean z3) {
        if (z) {
            aVar.b(z3);
        } else {
            aVar.f();
        }
        ArrayList arrayList = new ArrayList(1);
        ArrayList arrayList2 = new ArrayList(1);
        arrayList.add(aVar);
        arrayList2.add(Boolean.valueOf(z));
        if (z2 && this.f2455c >= 1) {
            aa.a(this.t.g(), this.u, arrayList, arrayList2, 0, 1, true, this.r);
        }
        if (z3) {
            a(this.f2455c, true);
        }
        for (androidx.fragment.app.e eVar : this.h.i()) {
            if (eVar != null && eVar.mView != null && eVar.mIsNewlyAdded && aVar.b(eVar.mContainerId)) {
                if (eVar.mPostponedAlpha > 0.0f) {
                    eVar.mView.setAlpha(eVar.mPostponedAlpha);
                }
                if (z3) {
                    eVar.mPostponedAlpha = 0.0f;
                } else {
                    eVar.mPostponedAlpha = -1.0f;
                    eVar.mIsNewlyAdded = false;
                }
            }
        }
    }

    private static void b(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, int i, int i2) {
        while (i < i2) {
            androidx.fragment.app.a aVar = arrayList.get(i);
            if (arrayList2.get(i).booleanValue()) {
                aVar.a(-1);
                aVar.b(i == i2 + (-1));
            } else {
                aVar.a(1);
                aVar.f();
            }
            i++;
        }
    }

    private void u(androidx.fragment.app.e eVar) {
        ViewGroup viewGroupV = v(eVar);
        if (viewGroupV != null) {
            if (viewGroupV.getTag(a.b.f2278c) == null) {
                viewGroupV.setTag(a.b.f2278c, eVar);
            }
            ((androidx.fragment.app.e) viewGroupV.getTag(a.b.f2278c)).setNextAnim(eVar.getNextAnim());
        }
    }

    private ViewGroup v(androidx.fragment.app.e eVar) {
        if (eVar.mContainer != null) {
            return eVar.mContainer;
        }
        if (eVar.mContainerId > 0 && this.u.a()) {
            View viewA = this.u.a(eVar.mContainerId);
            if (viewA instanceof ViewGroup) {
                return (ViewGroup) viewA;
            }
        }
        return null;
    }

    private void b(androidx.b.b<androidx.fragment.app.e> bVar) {
        int i = this.f2455c;
        if (i < 1) {
            return;
        }
        int iMin = Math.min(i, 4);
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar.mState < iMin) {
                a(eVar, iMin);
                if (eVar.mView != null && !eVar.mHidden && eVar.mIsNewlyAdded) {
                    bVar.add(eVar);
                }
            }
        }
    }

    private void L() {
        if (this.I != null) {
            while (!this.I.isEmpty()) {
                this.I.remove(0).d();
            }
        }
    }

    private void M() {
        if (f2453a) {
            Iterator<ah> it = N().iterator();
            while (it.hasNext()) {
                it.next().c();
            }
        } else {
            if (this.q.isEmpty()) {
                return;
            }
            for (androidx.fragment.app.e eVar : this.q.keySet()) {
                r(eVar);
                g(eVar);
            }
        }
    }

    private Set<ah> N() {
        HashSet hashSet = new HashSet();
        Iterator<w> it = this.h.g().iterator();
        while (it.hasNext()) {
            ViewGroup viewGroup = it.next().a().mContainer;
            if (viewGroup != null) {
                hashSet.add(ah.a(viewGroup, D()));
            }
        }
        return hashSet;
    }

    private boolean c(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
        synchronized (this.f) {
            if (this.f.isEmpty()) {
                return false;
            }
            int size = this.f.size();
            boolean zA = false;
            for (int i = 0; i < size; i++) {
                zA |= this.f.get(i).a(arrayList, arrayList2);
            }
            this.f.clear();
            this.t.h().removeCallbacks(this.K);
            return zA;
        }
    }

    private void O() {
        if (this.E) {
            this.E = false;
            I();
        }
    }

    private void P() {
        if (this.p != null) {
            for (int i = 0; i < this.p.size(); i++) {
                this.p.get(i).a();
            }
        }
    }

    void a(androidx.fragment.app.a aVar) {
        if (this.f2454b == null) {
            this.f2454b = new ArrayList<>();
        }
        this.f2454b.add(aVar);
    }

    boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2, String str, int i, int i2) {
        int i3;
        ArrayList<androidx.fragment.app.a> arrayList3 = this.f2454b;
        if (arrayList3 == null) {
            return false;
        }
        if (str == null && i < 0 && (i2 & 1) == 0) {
            int size = arrayList3.size() - 1;
            if (size < 0) {
                return false;
            }
            arrayList.add(this.f2454b.remove(size));
            arrayList2.add(true);
        } else {
            if (str != null || i >= 0) {
                int size2 = arrayList3.size() - 1;
                while (size2 >= 0) {
                    androidx.fragment.app.a aVar = this.f2454b.get(size2);
                    if ((str != null && str.equals(aVar.h())) || (i >= 0 && i == aVar.f2297c)) {
                        break;
                    }
                    size2--;
                }
                if (size2 < 0) {
                    return false;
                }
                if ((i2 & 1) != 0) {
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        }
                        androidx.fragment.app.a aVar2 = this.f2454b.get(size2);
                        if (str == null || !str.equals(aVar2.h())) {
                            if (i < 0 || i != aVar2.f2297c) {
                                break;
                            }
                        }
                    }
                }
                i3 = size2;
            } else {
                i3 = -1;
            }
            if (i3 == this.f2454b.size() - 1) {
                return false;
            }
            for (int size3 = this.f2454b.size() - 1; size3 > i3; size3--) {
                arrayList.add(this.f2454b.remove(size3));
                arrayList2.add(true);
            }
        }
        return true;
    }

    Parcelable k() {
        int size;
        L();
        M();
        a(true);
        this.B = true;
        this.J.a(true);
        ArrayList<v> arrayListE = this.h.e();
        androidx.fragment.app.b[] bVarArr = null;
        if (arrayListE.isEmpty()) {
            if (a(2)) {
                Log.v("FragmentManager", "saveAllState: no fragments!");
            }
            return null;
        }
        ArrayList<String> arrayListF = this.h.f();
        ArrayList<androidx.fragment.app.a> arrayList = this.f2454b;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            bVarArr = new androidx.fragment.app.b[size];
            for (int i = 0; i < size; i++) {
                bVarArr[i] = new androidx.fragment.app.b(this.f2454b.get(i));
                if (a(2)) {
                    Log.v("FragmentManager", "saveAllState: adding back stack #" + i + ": " + this.f2454b.get(i));
                }
            }
        }
        p pVar = new p();
        pVar.f2475a = arrayListE;
        pVar.f2476b = arrayListF;
        pVar.f2477c = bVarArr;
        pVar.f2478d = this.m.get();
        androidx.fragment.app.e eVar = this.f2456d;
        if (eVar != null) {
            pVar.e = eVar.mWho;
        }
        pVar.f.addAll(this.n.keySet());
        pVar.g.addAll(this.n.values());
        return pVar;
    }

    void a(Parcelable parcelable) {
        w wVar;
        if (parcelable == null) {
            return;
        }
        p pVar = (p) parcelable;
        if (pVar.f2475a == null) {
            return;
        }
        this.h.b();
        for (v vVar : pVar.f2475a) {
            if (vVar != null) {
                androidx.fragment.app.e eVarA = this.J.a(vVar.f2485b);
                if (eVarA != null) {
                    if (a(2)) {
                        Log.v("FragmentManager", "restoreSaveState: re-attaching retained " + eVarA);
                    }
                    wVar = new w(this.s, this.h, eVarA, vVar);
                } else {
                    wVar = new w(this.s, this.h, this.t.g().getClassLoader(), C(), vVar);
                }
                androidx.fragment.app.e eVarA2 = wVar.a();
                eVarA2.mFragmentManager = this;
                if (a(2)) {
                    Log.v("FragmentManager", "restoreSaveState: active (" + eVarA2.mWho + "): " + eVarA2);
                }
                wVar.a(this.t.g().getClassLoader());
                this.h.a(wVar);
                wVar.a(this.f2455c);
            }
        }
        for (androidx.fragment.app.e eVar : this.J.c()) {
            if (!this.h.b(eVar.mWho)) {
                if (a(2)) {
                    Log.v("FragmentManager", "Discarding retained Fragment " + eVar + " that was not found in the set of active Fragments " + pVar.f2475a);
                }
                this.J.c(eVar);
                eVar.mFragmentManager = this;
                w wVar2 = new w(this.s, this.h, eVar);
                wVar2.a(1);
                wVar2.c();
                eVar.mRemoving = true;
                wVar2.c();
            }
        }
        this.h.a(pVar.f2476b);
        if (pVar.f2477c != null) {
            this.f2454b = new ArrayList<>(pVar.f2477c.length);
            for (int i = 0; i < pVar.f2477c.length; i++) {
                androidx.fragment.app.a aVarA = pVar.f2477c[i].a(this);
                if (a(2)) {
                    Log.v("FragmentManager", "restoreAllState: back stack #" + i + " (index " + aVarA.f2297c + "): " + aVarA);
                    PrintWriter printWriter = new PrintWriter(new ag("FragmentManager"));
                    aVarA.a("  ", printWriter, false);
                    printWriter.close();
                }
                this.f2454b.add(aVarA);
            }
        } else {
            this.f2454b = null;
        }
        this.m.set(pVar.f2478d);
        if (pVar.e != null) {
            androidx.fragment.app.e eVarC = c(pVar.e);
            this.f2456d = eVarC;
            w(eVarC);
        }
        ArrayList<String> arrayList = pVar.f;
        if (arrayList != null) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                this.n.put(arrayList.get(i2), pVar.g.get(i2));
            }
        }
    }

    k<?> l() {
        return this.t;
    }

    androidx.fragment.app.e m() {
        return this.v;
    }

    h n() {
        return this.u;
    }

    y o() {
        return this.h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    void a(k<?> kVar, h hVar, androidx.fragment.app.e eVar) {
        if (this.t != null) {
            throw new IllegalStateException("Already attached");
        }
        this.t = kVar;
        this.u = hVar;
        this.v = eVar;
        if (eVar != null) {
            H();
        }
        if (kVar instanceof androidx.activity.d) {
            androidx.activity.d dVar = (androidx.activity.d) kVar;
            OnBackPressedDispatcher onBackPressedDispatcher = dVar.getOnBackPressedDispatcher();
            this.k = onBackPressedDispatcher;
            androidx.lifecycle.p pVar = dVar;
            if (eVar != null) {
                pVar = eVar;
            }
            onBackPressedDispatcher.a(pVar, this.l);
        }
        if (eVar != null) {
            this.J = eVar.mFragmentManager.q(eVar);
        } else if (kVar instanceof androidx.lifecycle.aj) {
            this.J = q.a(((androidx.lifecycle.aj) kVar).getViewModelStore());
        } else {
            this.J = new q(false);
        }
        this.J.a(h());
        this.h.a(this.J);
    }

    void p() {
        if (this.t == null) {
            return;
        }
        this.B = false;
        this.C = false;
        this.J.a(false);
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null) {
                eVar.noteStateNotSaved();
            }
        }
    }

    void q() {
        this.B = false;
        this.C = false;
        this.J.a(false);
        e(0);
    }

    void r() {
        this.B = false;
        this.C = false;
        this.J.a(false);
        e(1);
    }

    void s() {
        this.B = false;
        this.C = false;
        this.J.a(false);
        e(3);
    }

    void t() {
        this.B = false;
        this.C = false;
        this.J.a(false);
        e(4);
    }

    void u() {
        this.B = false;
        this.C = false;
        this.J.a(false);
        e(6);
    }

    void v() {
        e(4);
    }

    void w() {
        this.C = true;
        this.J.a(true);
        e(3);
    }

    void x() {
        e(1);
    }

    void y() {
        this.D = true;
        a(true);
        M();
        e(-1);
        this.t = null;
        this.u = null;
        this.v = null;
        if (this.k != null) {
            this.l.b();
            this.k = null;
        }
    }

    private void e(int i) {
        try {
            this.g = true;
            this.h.a(i);
            a(i, false);
            if (f2453a) {
                Iterator<ah> it = N().iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
            }
            this.g = false;
            a(true);
        } catch (Throwable th) {
            this.g = false;
            throw th;
        }
    }

    void b(boolean z) {
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null) {
                eVar.performMultiWindowModeChanged(z);
            }
        }
    }

    void c(boolean z) {
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null) {
                eVar.performPictureInPictureModeChanged(z);
            }
        }
    }

    void a(Configuration configuration) {
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null) {
                eVar.performConfigurationChanged(configuration);
            }
        }
    }

    void z() {
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null) {
                eVar.performLowMemory();
            }
        }
    }

    boolean a(Menu menu, MenuInflater menuInflater) {
        if (this.f2455c < 1) {
            return false;
        }
        ArrayList<androidx.fragment.app.e> arrayList = null;
        boolean z = false;
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null && b(eVar) && eVar.performCreateOptionsMenu(menu, menuInflater)) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                arrayList.add(eVar);
                z = true;
            }
        }
        if (this.i != null) {
            for (int i = 0; i < this.i.size(); i++) {
                androidx.fragment.app.e eVar2 = this.i.get(i);
                if (arrayList == null || !arrayList.contains(eVar2)) {
                    eVar2.onDestroyOptionsMenu();
                }
            }
        }
        this.i = arrayList;
        return z;
    }

    boolean a(Menu menu) {
        boolean z = false;
        if (this.f2455c < 1) {
            return false;
        }
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null && eVar.performPrepareOptionsMenu(menu)) {
                z = true;
            }
        }
        return z;
    }

    boolean a(MenuItem menuItem) {
        if (this.f2455c < 1) {
            return false;
        }
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null && eVar.performOptionsItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    boolean b(MenuItem menuItem) {
        if (this.f2455c < 1) {
            return false;
        }
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null && eVar.performContextItemSelected(menuItem)) {
                return true;
            }
        }
        return false;
    }

    void b(Menu menu) {
        if (this.f2455c < 1) {
            return;
        }
        for (androidx.fragment.app.e eVar : this.h.h()) {
            if (eVar != null) {
                eVar.performOptionsMenuClosed(menu);
            }
        }
    }

    void p(androidx.fragment.app.e eVar) {
        if (eVar != null && (!eVar.equals(c(eVar.mWho)) || (eVar.mHost != null && eVar.mFragmentManager != this))) {
            throw new IllegalArgumentException("Fragment " + eVar + " is not an active fragment of FragmentManager " + this);
        }
        androidx.fragment.app.e eVar2 = this.f2456d;
        this.f2456d = eVar;
        w(eVar2);
        w(this.f2456d);
    }

    private void w(androidx.fragment.app.e eVar) {
        if (eVar == null || !eVar.equals(c(eVar.mWho))) {
            return;
        }
        eVar.performPrimaryNavigationFragmentChanged();
    }

    void A() {
        H();
        w(this.f2456d);
    }

    public androidx.fragment.app.e B() {
        return this.f2456d;
    }

    void a(androidx.fragment.app.e eVar, i.b bVar) {
        if (!eVar.equals(c(eVar.mWho)) || (eVar.mHost != null && eVar.mFragmentManager != this)) {
            throw new IllegalArgumentException("Fragment " + eVar + " is not an active fragment of FragmentManager " + this);
        }
        eVar.mMaxState = bVar;
    }

    public j C() {
        j jVar = this.w;
        if (jVar != null) {
            return jVar;
        }
        androidx.fragment.app.e eVar = this.v;
        if (eVar != null) {
            return eVar.mFragmentManager.C();
        }
        return this.x;
    }

    ai D() {
        ai aiVar = this.y;
        if (aiVar != null) {
            return aiVar;
        }
        androidx.fragment.app.e eVar = this.v;
        if (eVar != null) {
            return eVar.mFragmentManager.D();
        }
        return this.z;
    }

    m E() {
        return this.s;
    }

    public void a(a aVar, boolean z) {
        this.s.a(aVar, z);
    }

    public void a(a aVar) {
        this.s.a(aVar);
    }

    boolean F() {
        boolean zX = false;
        for (androidx.fragment.app.e eVar : this.h.i()) {
            if (eVar != null) {
                zX = x(eVar);
            }
            if (zX) {
                return true;
            }
        }
        return false;
    }

    private boolean x(androidx.fragment.app.e eVar) {
        return (eVar.mHasMenu && eVar.mMenuVisible) || eVar.mChildFragmentManager.F();
    }

    LayoutInflater.Factory2 G() {
        return this.j;
    }

    private class e implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f2468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f2469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f2470c;

        e(String str, int i, int i2) {
            this.f2468a = str;
            this.f2469b = i;
            this.f2470c = i2;
        }

        @Override // androidx.fragment.app.n.d
        public boolean a(ArrayList<androidx.fragment.app.a> arrayList, ArrayList<Boolean> arrayList2) {
            if (n.this.f2456d == null || this.f2469b >= 0 || this.f2468a != null || !n.this.f2456d.getChildFragmentManager().d()) {
                return n.this.a(arrayList, arrayList2, this.f2468a, this.f2469b, this.f2470c);
            }
            return false;
        }
    }

    static class f implements e.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f2472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final androidx.fragment.app.a f2473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f2474c;

        f(androidx.fragment.app.a aVar, boolean z) {
            this.f2472a = z;
            this.f2473b = aVar;
        }

        @Override // androidx.fragment.app.e.c
        public void a() {
            int i = this.f2474c - 1;
            this.f2474c = i;
            if (i != 0) {
                return;
            }
            this.f2473b.f2295a.i();
        }

        @Override // androidx.fragment.app.e.c
        public void b() {
            this.f2474c++;
        }

        public boolean c() {
            return this.f2474c == 0;
        }

        void d() {
            boolean z = this.f2474c > 0;
            for (androidx.fragment.app.e eVar : this.f2473b.f2295a.f()) {
                eVar.setOnStartEnterTransitionListener(null);
                if (z && eVar.isPostponed()) {
                    eVar.startPostponedEnterTransition();
                }
            }
            this.f2473b.f2295a.a(this.f2473b, this.f2472a, !z, true);
        }

        void e() {
            this.f2473b.f2295a.a(this.f2473b, this.f2472a, false, false);
        }
    }
}
