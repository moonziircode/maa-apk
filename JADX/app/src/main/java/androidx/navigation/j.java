package androidx.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.activity.OnBackPressedDispatcher;
import androidx.lifecycle.ai;
import androidx.navigation.n;
import androidx.navigation.t;
import androidx.navigation.w;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2827a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f2828b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private s f2829c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private p f2830d;
    private Bundle e;
    private String[] f;
    private int[] g;
    private Parcelable[] h;
    private boolean i;
    private androidx.lifecycle.p k;
    private k l;
    private final Deque<i> j = new ArrayDeque();
    private final x m = new x();
    private final CopyOnWriteArrayList<a> n = new CopyOnWriteArrayList<>();
    private final androidx.activity.c o = new androidx.activity.c(false) { // from class: androidx.navigation.j.1
        @Override // androidx.activity.c
        public void c() {
            j.this.c();
        }
    };
    private boolean p = true;

    public interface a {
        void a(j jVar, n nVar, Bundle bundle);
    }

    public j(Context context) {
        this.f2827a = context;
        while (true) {
            if (!(context instanceof ContextWrapper)) {
                break;
            }
            if (context instanceof Activity) {
                this.f2828b = (Activity) context;
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        x xVar = this.m;
        xVar.a(new q(xVar));
        this.m.a(new b(this.f2827a));
    }

    Context a() {
        return this.f2827a;
    }

    public x b() {
        return this.m;
    }

    public boolean c() {
        if (this.j.isEmpty()) {
            return false;
        }
        return a(g().f(), true);
    }

    public boolean a(int i, boolean z) {
        return b(i, z) && j();
    }

    boolean b(int i, boolean z) {
        boolean z2;
        boolean z3 = false;
        if (this.j.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<i> itDescendingIterator = this.j.descendingIterator();
        while (true) {
            if (!itDescendingIterator.hasNext()) {
                z2 = false;
                break;
            }
            n nVarA = itDescendingIterator.next().a();
            w wVarA = this.m.a(nVarA.h());
            if (z || nVarA.f() != i) {
                arrayList.add(wVarA);
            }
            if (nVarA.f() == i) {
                z2 = true;
                break;
            }
        }
        if (!z2) {
            Log.i("NavController", "Ignoring popBackStack to destination " + n.a(this.f2827a, i) + " as it was not found on the current back stack");
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext() && ((w) it.next()).b()) {
            i iVarRemoveLast = this.j.removeLast();
            k kVar = this.l;
            if (kVar != null) {
                kVar.a(iVarRemoveLast.f2823a);
            }
            z3 = true;
        }
        k();
        return z3;
    }

    public boolean d() {
        if (i() == 1) {
            n nVarG = g();
            int iF = nVarG.f();
            for (p pVarE = nVarG.e(); pVarE != null; pVarE = pVarE.e()) {
                if (pVarE.a() != iF) {
                    new m(this).a(pVarE.f()).a().b();
                    Activity activity = this.f2828b;
                    if (activity != null) {
                        activity.finish();
                    }
                    return true;
                }
                iF = pVarE.f();
            }
            return false;
        }
        return c();
    }

    private int i() {
        Iterator<i> it = this.j.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!(it.next().a() instanceof p)) {
                i++;
            }
        }
        return i;
    }

    private boolean j() {
        while (!this.j.isEmpty() && (this.j.peekLast().a() instanceof p) && b(this.j.peekLast().a().f(), true)) {
        }
        if (this.j.isEmpty()) {
            return false;
        }
        i iVarPeekLast = this.j.peekLast();
        Iterator<a> it = this.n.iterator();
        while (it.hasNext()) {
            it.next().a(this, iVarPeekLast.a(), iVarPeekLast.b());
        }
        return true;
    }

    public s e() {
        if (this.f2829c == null) {
            this.f2829c = new s(this.f2827a, this.m);
        }
        return this.f2829c;
    }

    public void a(int i) {
        a(i, (Bundle) null);
    }

    public void a(int i, Bundle bundle) {
        a(e().a(i), bundle);
    }

    public void a(p pVar) {
        a(pVar, (Bundle) null);
    }

    public void a(p pVar, Bundle bundle) {
        p pVar2 = this.f2830d;
        if (pVar2 != null) {
            b(pVar2.f(), true);
        }
        this.f2830d = pVar;
        b(bundle);
    }

    private void b(Bundle bundle) {
        Activity activity;
        ArrayList<String> stringArrayList;
        Bundle bundle2 = this.e;
        if (bundle2 != null && (stringArrayList = bundle2.getStringArrayList("android-support-nav:controller:navigatorState:names")) != null) {
            for (String str : stringArrayList) {
                w wVarA = this.m.a(str);
                Bundle bundle3 = this.e.getBundle(str);
                if (bundle3 != null) {
                    wVarA.a(bundle3);
                }
            }
        }
        boolean z = false;
        if (this.f != null) {
            int i = 0;
            while (true) {
                String[] strArr = this.f;
                if (i < strArr.length) {
                    UUID uuidFromString = UUID.fromString(strArr[i]);
                    int i2 = this.g[i];
                    Bundle bundle4 = (Bundle) this.h[i];
                    n nVarB = b(i2);
                    if (nVarB == null) {
                        throw new IllegalStateException("unknown destination during restore: " + this.f2827a.getResources().getResourceName(i2));
                    }
                    if (bundle4 != null) {
                        bundle4.setClassLoader(this.f2827a.getClassLoader());
                    }
                    this.j.add(new i(uuidFromString, nVarB, bundle4, this.l));
                    i++;
                } else {
                    k();
                    this.f = null;
                    this.g = null;
                    this.h = null;
                    break;
                }
            }
        }
        if (this.f2830d == null || !this.j.isEmpty()) {
            return;
        }
        if (!this.i && (activity = this.f2828b) != null && a(activity.getIntent())) {
            z = true;
        }
        if (z) {
            return;
        }
        a(this.f2830d, bundle, (t) null, (w.a) null);
    }

    public boolean a(Intent intent) {
        n.a aVarB;
        p pVar;
        if (intent == null) {
            return false;
        }
        Bundle extras = intent.getExtras();
        int[] intArray = extras != null ? extras.getIntArray("android-support-nav:controller:deepLinkIds") : null;
        Bundle bundle = new Bundle();
        Bundle bundle2 = extras != null ? extras.getBundle("android-support-nav:controller:deepLinkExtras") : null;
        if (bundle2 != null) {
            bundle.putAll(bundle2);
        }
        if ((intArray == null || intArray.length == 0) && intent.getData() != null && (aVarB = this.f2830d.b(intent.getData())) != null) {
            intArray = aVarB.a().i();
            bundle.putAll(aVarB.b());
        }
        if (intArray == null || intArray.length == 0) {
            return false;
        }
        String strA = a(intArray);
        if (strA != null) {
            Log.i("NavController", "Could not find destination " + strA + " in the navigation graph, ignoring the deep link from " + intent);
            return false;
        }
        bundle.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
        int flags = intent.getFlags();
        int i = 268435456 & flags;
        if (i != 0 && (flags & 32768) == 0) {
            intent.addFlags(32768);
            androidx.core.app.p.a(this.f2827a).b(intent).b();
            Activity activity = this.f2828b;
            if (activity != null) {
                activity.finish();
                this.f2828b.overridePendingTransition(0, 0);
            }
            return true;
        }
        if (i != 0) {
            if (!this.j.isEmpty()) {
                b(this.f2830d.f(), true);
            }
            int i2 = 0;
            while (i2 < intArray.length) {
                int i3 = i2 + 1;
                int i4 = intArray[i2];
                n nVarB = b(i4);
                if (nVarB == null) {
                    throw new IllegalStateException("unknown destination during deep link: " + n.a(this.f2827a, i4));
                }
                a(nVarB, bundle, new t.a().a(0).b(0).a(), (w.a) null);
                i2 = i3;
            }
            return true;
        }
        p pVar2 = this.f2830d;
        int i5 = 0;
        while (i5 < intArray.length) {
            int i6 = intArray[i5];
            n nVarC = i5 == 0 ? this.f2830d : pVar2.c(i6);
            if (nVarC == null) {
                throw new IllegalStateException("unknown destination during deep link: " + n.a(this.f2827a, i6));
            }
            if (i5 != intArray.length - 1) {
                while (true) {
                    pVar = (p) nVarC;
                    if (!(pVar.c(pVar.a()) instanceof p)) {
                        break;
                    }
                    nVarC = pVar.c(pVar.a());
                }
                pVar2 = pVar;
            } else {
                a(nVarC, nVarC.a(bundle), new t.a().a(this.f2830d.f(), true).a(0).b(0).a(), (w.a) null);
            }
            i5++;
        }
        this.i = true;
        return true;
    }

    private String a(int[] iArr) {
        p pVar;
        p pVar2 = this.f2830d;
        int i = 0;
        while (i < iArr.length) {
            int i2 = iArr[i];
            n nVarC = i == 0 ? this.f2830d : pVar2.c(i2);
            if (nVarC == null) {
                return n.a(this.f2827a, i2);
            }
            if (i != iArr.length - 1) {
                while (true) {
                    pVar = (p) nVarC;
                    if (!(pVar.c(pVar.a()) instanceof p)) {
                        break;
                    }
                    nVarC = pVar.c(pVar.a());
                }
                pVar2 = pVar;
            }
            i++;
        }
        return null;
    }

    public p f() {
        p pVar = this.f2830d;
        if (pVar != null) {
            return pVar;
        }
        throw new IllegalStateException("You must call setGraph() before calling getGraph()");
    }

    public n g() {
        if (this.j.isEmpty()) {
            return null;
        }
        return this.j.getLast().a();
    }

    n b(int i) {
        p pVar = this.f2830d;
        if (pVar == null) {
            return null;
        }
        if (pVar.f() == i) {
            return this.f2830d;
        }
        p pVarA = this.j.isEmpty() ? this.f2830d : this.j.getLast().a();
        return (pVarA instanceof p ? pVarA : pVarA.e()).c(i);
    }

    public void b(int i, Bundle bundle) {
        a(i, bundle, null);
    }

    public void a(int i, Bundle bundle, t tVar) {
        a(i, bundle, tVar, (w.a) null);
    }

    public void a(int i, Bundle bundle, t tVar, w.a aVar) {
        int iA;
        String str;
        n nVarA = this.j.isEmpty() ? this.f2830d : this.j.getLast().a();
        if (nVarA == null) {
            throw new IllegalStateException("no current navigation node");
        }
        d dVarB = nVarA.b(i);
        Bundle bundle2 = null;
        if (dVarB != null) {
            if (tVar == null) {
                tVar = dVarB.b();
            }
            iA = dVarB.a();
            Bundle bundleC = dVarB.c();
            if (bundleC != null) {
                bundle2 = new Bundle();
                bundle2.putAll(bundleC);
            }
        } else {
            iA = i;
        }
        if (bundle != null) {
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            bundle2.putAll(bundle);
        }
        if (iA == 0 && tVar != null && tVar.b() != -1) {
            a(tVar.b(), tVar.c());
            return;
        }
        if (iA == 0) {
            throw new IllegalArgumentException("Destination id == 0 can only be used in conjunction with a valid navOptions.popUpTo");
        }
        n nVarB = b(iA);
        if (nVarB == null) {
            String strA = n.a(this.f2827a, iA);
            StringBuilder sb = new StringBuilder();
            sb.append("navigation destination ");
            sb.append(strA);
            if (dVarB != null) {
                str = " referenced from action " + n.a(this.f2827a, i);
            } else {
                str = BuildConfig.FLAVOR;
            }
            sb.append(str);
            sb.append(" is unknown to this NavController");
            throw new IllegalArgumentException(sb.toString());
        }
        a(nVarB, bundle2, tVar, aVar);
    }

    private void a(n nVar, Bundle bundle, t tVar, w.a aVar) {
        boolean zB = (tVar == null || tVar.b() == -1) ? false : b(tVar.b(), tVar.c());
        w wVarA = this.m.a(nVar.h());
        Bundle bundleA = nVar.a(bundle);
        n nVarA = wVarA.a(nVar, bundleA, tVar, aVar);
        if (nVarA != null) {
            if (!(nVarA instanceof c)) {
                while (!this.j.isEmpty() && (this.j.peekLast().a() instanceof c) && b(this.j.peekLast().a().f(), true)) {
                }
            }
            if (this.j.isEmpty()) {
                this.j.add(new i(this.f2830d, bundleA, this.l));
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            n nVarE = nVarA;
            while (nVarE != null && b(nVarE.f()) == null) {
                nVarE = nVarE.e();
                if (nVarE != null) {
                    arrayDeque.addFirst(new i(nVarE, bundleA, this.l));
                }
            }
            this.j.addAll(arrayDeque);
            this.j.add(new i(nVarA, nVarA.a(bundleA), this.l));
        }
        k();
        if (zB || nVarA != null) {
            j();
        }
    }

    public void a(o oVar) {
        b(oVar.a(), oVar.b());
    }

    public void a(o oVar, t tVar) {
        a(oVar.a(), oVar.b(), tVar);
    }

    public Bundle h() {
        Bundle bundle;
        ArrayList<String> arrayList = new ArrayList<>();
        Bundle bundle2 = new Bundle();
        for (Map.Entry<String, w<? extends n>> entry : this.m.a().entrySet()) {
            String key = entry.getKey();
            Bundle bundleD = entry.getValue().d();
            if (bundleD != null) {
                arrayList.add(key);
                bundle2.putBundle(key, bundleD);
            }
        }
        if (arrayList.isEmpty()) {
            bundle = null;
        } else {
            bundle = new Bundle();
            bundle2.putStringArrayList("android-support-nav:controller:navigatorState:names", arrayList);
            bundle.putBundle("android-support-nav:controller:navigatorState", bundle2);
        }
        if (!this.j.isEmpty()) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            String[] strArr = new String[this.j.size()];
            int[] iArr = new int[this.j.size()];
            Parcelable[] parcelableArr = new Parcelable[this.j.size()];
            int i = 0;
            for (i iVar : this.j) {
                strArr[i] = iVar.f2823a.toString();
                iArr[i] = iVar.a().f();
                parcelableArr[i] = iVar.b();
                i++;
            }
            bundle.putStringArray("android-support-nav:controller:backStackUUIDs", strArr);
            bundle.putIntArray("android-support-nav:controller:backStackIds", iArr);
            bundle.putParcelableArray("android-support-nav:controller:backStackArgs", parcelableArr);
        }
        if (this.i) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android-support-nav:controller:deepLinkHandled", this.i);
        }
        return bundle;
    }

    public void a(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(this.f2827a.getClassLoader());
        this.e = bundle.getBundle("android-support-nav:controller:navigatorState");
        this.f = bundle.getStringArray("android-support-nav:controller:backStackUUIDs");
        this.g = bundle.getIntArray("android-support-nav:controller:backStackIds");
        this.h = bundle.getParcelableArray("android-support-nav:controller:backStackArgs");
        this.i = bundle.getBoolean("android-support-nav:controller:deepLinkHandled");
    }

    void a(androidx.lifecycle.p pVar) {
        this.k = pVar;
    }

    void a(OnBackPressedDispatcher onBackPressedDispatcher) {
        if (this.k == null) {
            throw new IllegalStateException("You must call setLifecycleOwner() before calling setOnBackPressedDispatcher()");
        }
        this.o.b();
        onBackPressedDispatcher.a(this.k, this.o);
    }

    void a(boolean z) {
        this.p = z;
        k();
    }

    private void k() {
        this.o.a(this.p && i() > 1);
    }

    void a(ai aiVar) {
        this.l = k.a(aiVar);
        Iterator<i> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().a(this.l);
        }
    }
}
