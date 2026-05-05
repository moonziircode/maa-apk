package androidx.navigation.fragment;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.e;
import androidx.fragment.app.n;
import androidx.fragment.app.z;
import androidx.navigation.fragment.d;
import androidx.navigation.t;
import androidx.navigation.w;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@w.b(a = "fragment")
public class c extends w<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f2804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ArrayDeque<Integer> f2806d = new ArrayDeque<>();

    public c(Context context, n nVar, int i) {
        this.f2803a = context;
        this.f2804b = nVar;
        this.f2805c = i;
    }

    @Override // androidx.navigation.w
    public boolean b() {
        if (this.f2806d.isEmpty()) {
            return false;
        }
        if (this.f2804b.h()) {
            Log.i("FragmentNavigator", "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return false;
        }
        this.f2804b.a(a(this.f2806d.size(), this.f2806d.peekLast().intValue()), 1);
        this.f2806d.removeLast();
        return true;
    }

    @Override // androidx.navigation.w
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a c() {
        return new a(this);
    }

    @Deprecated
    public e a(Context context, n nVar, String str, Bundle bundle) {
        return nVar.C().c(context.getClassLoader(), str);
    }

    @Override // androidx.navigation.w
    public androidx.navigation.n a(a aVar, Bundle bundle, t tVar, w.a aVar2) {
        if (this.f2804b.h()) {
            Log.i("FragmentNavigator", "Ignoring navigate() call: FragmentManager has already saved its state");
            return null;
        }
        String strA = aVar.a();
        boolean z = false;
        if (strA.charAt(0) == '.') {
            strA = this.f2803a.getPackageName() + strA;
        }
        e eVarA = a(this.f2803a, this.f2804b, strA, bundle);
        eVarA.setArguments(bundle);
        z zVarA = this.f2804b.a();
        int iD = tVar != null ? tVar.d() : -1;
        int iE = tVar != null ? tVar.e() : -1;
        int iF = tVar != null ? tVar.f() : -1;
        int iG = tVar != null ? tVar.g() : -1;
        if (iD != -1 || iE != -1 || iF != -1 || iG != -1) {
            if (iD == -1) {
                iD = 0;
            }
            if (iE == -1) {
                iE = 0;
            }
            if (iF == -1) {
                iF = 0;
            }
            if (iG == -1) {
                iG = 0;
            }
            zVarA.a(iD, iE, iF, iG);
        }
        zVarA.b(this.f2805c, eVarA);
        zVarA.b(eVarA);
        int iF2 = aVar.f();
        boolean zIsEmpty = this.f2806d.isEmpty();
        boolean z2 = tVar != null && !zIsEmpty && tVar.a() && this.f2806d.peekLast().intValue() == iF2;
        if (zIsEmpty) {
            z = true;
        } else if (z2) {
            if (this.f2806d.size() > 1) {
                this.f2804b.a(a(this.f2806d.size(), this.f2806d.peekLast().intValue()), 1);
                zVarA.a(a(this.f2806d.size(), iF2));
            }
        } else {
            zVarA.a(a(this.f2806d.size() + 1, iF2));
            z = true;
        }
        if (aVar2 instanceof b) {
            for (Map.Entry<View, String> entry : ((b) aVar2).a().entrySet()) {
                zVarA.a(entry.getKey(), entry.getValue());
            }
        }
        zVarA.c(true);
        zVarA.b();
        if (!z) {
            return null;
        }
        this.f2806d.add(Integer.valueOf(iF2));
        return aVar;
    }

    @Override // androidx.navigation.w
    public Bundle d() {
        Bundle bundle = new Bundle();
        int[] iArr = new int[this.f2806d.size()];
        Iterator<Integer> it = this.f2806d.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        bundle.putIntArray("androidx-nav-fragment:navigator:backStackIds", iArr);
        return bundle;
    }

    @Override // androidx.navigation.w
    public void a(Bundle bundle) {
        int[] intArray;
        if (bundle == null || (intArray = bundle.getIntArray("androidx-nav-fragment:navigator:backStackIds")) == null) {
            return;
        }
        this.f2806d.clear();
        for (int i : intArray) {
            this.f2806d.add(Integer.valueOf(i));
        }
    }

    private String a(int i, int i2) {
        return i + "-" + i2;
    }

    public static class a extends androidx.navigation.n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2807a;

        public a(w<? extends a> wVar) {
            super(wVar);
        }

        @Override // androidx.navigation.n
        public void a(Context context, AttributeSet attributeSet) {
            super.a(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, d.a.g);
            String string = typedArrayObtainAttributes.getString(d.a.h);
            if (string != null) {
                a(string);
            }
            typedArrayObtainAttributes.recycle();
        }

        public final a a(String str) {
            this.f2807a = str;
            return this;
        }

        public final String a() {
            String str = this.f2807a;
            if (str != null) {
                return str;
            }
            throw new IllegalStateException("Fragment class was not set");
        }
    }

    public static final class b implements w.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedHashMap<View, String> f2808a;

        public Map<View, String> a() {
            return Collections.unmodifiableMap(this.f2808a);
        }
    }
}
