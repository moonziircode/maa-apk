package androidx.navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.navigation.a.a;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final HashMap<String, Class<?>> f2842a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private p f2844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2845d;
    private String e;
    private CharSequence f;
    private ArrayList<l> g;
    private androidx.b.h<d> h;
    private HashMap<String, h> i;

    boolean c() {
        return true;
    }

    static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final n f2846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bundle f2847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f2848c;

        a(n nVar, Bundle bundle, boolean z) {
            this.f2846a = nVar;
            this.f2847b = bundle;
            this.f2848c = z;
        }

        n a() {
            return this.f2846a;
        }

        Bundle b() {
            return this.f2847b;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            boolean z = this.f2848c;
            if (z && !aVar.f2848c) {
                return 1;
            }
            if (z || !aVar.f2848c) {
                return this.f2847b.size() - aVar.f2847b.size();
            }
            return -1;
        }
    }

    static String a(Context context, int i) {
        try {
            return context.getResources().getResourceName(i);
        } catch (Resources.NotFoundException unused) {
            return Integer.toString(i);
        }
    }

    public final Map<String, h> d() {
        HashMap<String, h> map = this.i;
        return map == null ? Collections.emptyMap() : Collections.unmodifiableMap(map);
    }

    public n(w<? extends n> wVar) {
        this(x.a((Class<? extends w>) wVar.getClass()));
    }

    public n(String str) {
        this.f2843b = str;
    }

    public void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, a.C0071a.k);
        a(typedArrayObtainAttributes.getResourceId(a.C0071a.m, 0));
        this.e = a(context, this.f2845d);
        a(typedArrayObtainAttributes.getText(a.C0071a.l));
        typedArrayObtainAttributes.recycle();
    }

    final void a(p pVar) {
        this.f2844c = pVar;
    }

    public final p e() {
        return this.f2844c;
    }

    public final int f() {
        return this.f2845d;
    }

    public final void a(int i) {
        this.f2845d = i;
        this.e = null;
    }

    String g() {
        if (this.e == null) {
            this.e = Integer.toString(this.f2845d);
        }
        return this.e;
    }

    public final void a(CharSequence charSequence) {
        this.f = charSequence;
    }

    public final String h() {
        return this.f2843b;
    }

    public final void d(String str) {
        if (this.g == null) {
            this.g = new ArrayList<>();
        }
        this.g.add(new l(str));
    }

    a b(Uri uri) {
        ArrayList<l> arrayList = this.g;
        a aVar = null;
        if (arrayList == null) {
            return null;
        }
        for (l lVar : arrayList) {
            Bundle bundleA = lVar.a(uri, d());
            if (bundleA != null) {
                a aVar2 = new a(this, bundleA, lVar.a());
                if (aVar == null || aVar2.compareTo(aVar) > 0) {
                    aVar = aVar2;
                }
            }
        }
        return aVar;
    }

    int[] i() {
        ArrayDeque arrayDeque = new ArrayDeque();
        n nVar = this;
        while (true) {
            p pVarE = nVar.e();
            if (pVarE == null || pVarE.a() != nVar.f()) {
                arrayDeque.addFirst(nVar);
            }
            if (pVarE == null) {
                break;
            }
            nVar = pVarE;
        }
        int[] iArr = new int[arrayDeque.size()];
        int i = 0;
        Iterator it = arrayDeque.iterator();
        while (it.hasNext()) {
            iArr[i] = ((n) it.next()).f();
            i++;
        }
        return iArr;
    }

    public final d b(int i) {
        androidx.b.h<d> hVar = this.h;
        d dVarA = hVar == null ? null : hVar.a(i);
        if (dVarA != null) {
            return dVarA;
        }
        if (e() != null) {
            return e().b(i);
        }
        return null;
    }

    public final void a(int i, d dVar) {
        if (c()) {
            if (i == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            if (this.h == null) {
                this.h = new androidx.b.h<>();
            }
            this.h.b(i, dVar);
            return;
        }
        throw new UnsupportedOperationException("Cannot add action " + i + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
    }

    public final void a(String str, h hVar) {
        if (this.i == null) {
            this.i = new HashMap<>();
        }
        this.i.put(str, hVar);
    }

    Bundle a(Bundle bundle) {
        HashMap<String, h> map;
        if (bundle == null && ((map = this.i) == null || map.isEmpty())) {
            return null;
        }
        Bundle bundle2 = new Bundle();
        HashMap<String, h> map2 = this.i;
        if (map2 != null) {
            for (Map.Entry<String, h> entry : map2.entrySet()) {
                entry.getValue().a(entry.getKey(), bundle2);
            }
        }
        if (bundle != null) {
            bundle2.putAll(bundle);
            HashMap<String, h> map3 = this.i;
            if (map3 != null) {
                for (Map.Entry<String, h> entry2 : map3.entrySet()) {
                    if (!entry2.getValue().b(entry2.getKey(), bundle)) {
                        throw new IllegalArgumentException("Wrong argument type for '" + entry2.getKey() + "' in argument bundle. " + entry2.getValue().b().b() + " expected.");
                    }
                }
            }
        }
        return bundle2;
    }
}
