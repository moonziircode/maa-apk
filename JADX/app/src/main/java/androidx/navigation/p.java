package androidx.navigation;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.Uri;
import android.util.AttributeSet;
import androidx.navigation.a.a;
import androidx.navigation.n;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class p extends n implements Iterable<n> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final androidx.b.h<n> f2849a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f2850b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2851c;

    public p(w<? extends p> wVar) {
        super(wVar);
        this.f2849a = new androidx.b.h<>();
    }

    @Override // androidx.navigation.n
    public void a(Context context, AttributeSet attributeSet) {
        super.a(context, attributeSet);
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, a.C0071a.i);
        d(typedArrayObtainAttributes.getResourceId(a.C0071a.j, 0));
        this.f2851c = a(context, this.f2850b);
        typedArrayObtainAttributes.recycle();
    }

    @Override // androidx.navigation.n
    n.a b(Uri uri) {
        n.a aVarB = super.b(uri);
        Iterator<n> it = iterator();
        while (it.hasNext()) {
            n.a aVarB2 = it.next().b(uri);
            if (aVarB2 != null && (aVarB == null || aVarB2.compareTo(aVarB) > 0)) {
                aVarB = aVarB2;
            }
        }
        return aVarB;
    }

    public final void a(n nVar) {
        if (nVar.f() == 0) {
            throw new IllegalArgumentException("Destinations must have an id. Call setId() or include an android:id in your navigation XML.");
        }
        n nVarA = this.f2849a.a(nVar.f());
        if (nVarA == nVar) {
            return;
        }
        if (nVar.e() != null) {
            throw new IllegalStateException("Destination already has a parent set. Call NavGraph.remove() to remove the previous parent.");
        }
        if (nVarA != null) {
            nVarA.a((p) null);
        }
        nVar.a(this);
        this.f2849a.b(nVar.f(), nVar);
    }

    public final n c(int i) {
        return a(i, true);
    }

    final n a(int i, boolean z) {
        n nVarA = this.f2849a.a(i);
        if (nVarA != null) {
            return nVarA;
        }
        if (!z || e() == null) {
            return null;
        }
        return e().c(i);
    }

    @Override // java.lang.Iterable
    public final Iterator<n> iterator() {
        return new Iterator<n>() { // from class: androidx.navigation.p.1

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f2853b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f2854c = false;

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f2853b + 1 < p.this.f2849a.b();
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public n next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f2854c = true;
                androidx.b.h<n> hVar = p.this.f2849a;
                int i = this.f2853b + 1;
                this.f2853b = i;
                return hVar.e(i);
            }

            @Override // java.util.Iterator
            public void remove() {
                if (!this.f2854c) {
                    throw new IllegalStateException("You must call next() before you can remove an element");
                }
                p.this.f2849a.e(this.f2853b).a((p) null);
                p.this.f2849a.c(this.f2853b);
                this.f2853b--;
                this.f2854c = false;
            }
        };
    }

    @Override // androidx.navigation.n
    String g() {
        return f() != 0 ? super.g() : "the root navigation";
    }

    public final int a() {
        return this.f2850b;
    }

    public final void d(int i) {
        this.f2850b = i;
        this.f2851c = null;
    }

    String b() {
        if (this.f2851c == null) {
            this.f2851c = Integer.toString(this.f2850b);
        }
        return this.f2851c;
    }
}
