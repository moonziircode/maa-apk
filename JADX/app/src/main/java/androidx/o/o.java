package androidx.o;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static m f2962b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ThreadLocal<WeakReference<androidx.b.a<ViewGroup, ArrayList<m>>>> f2963c = new ThreadLocal<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static ArrayList<ViewGroup> f2961a = new ArrayList<>();

    static androidx.b.a<ViewGroup, ArrayList<m>> a() {
        androidx.b.a<ViewGroup, ArrayList<m>> aVar;
        WeakReference<androidx.b.a<ViewGroup, ArrayList<m>>> weakReference = f2963c.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        androidx.b.a<ViewGroup, ArrayList<m>> aVar2 = new androidx.b.a<>();
        f2963c.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private static void b(ViewGroup viewGroup, m mVar) {
        if (mVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(mVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static class a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        m f2964a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f2965b;

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        a(m mVar, ViewGroup viewGroup) {
            this.f2964a = mVar;
            this.f2965b = viewGroup;
        }

        private void a() {
            this.f2965b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f2965b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            o.f2961a.remove(this.f2965b);
            ArrayList<m> arrayList = o.a().get(this.f2965b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<m> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().e(this.f2965b);
                }
            }
            this.f2964a.a(true);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!o.f2961a.remove(this.f2965b)) {
                return true;
            }
            final androidx.b.a<ViewGroup, ArrayList<m>> aVarA = o.a();
            ArrayList<m> arrayList = aVarA.get(this.f2965b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                aVarA.put(this.f2965b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.f2964a);
            this.f2964a.a(new n() { // from class: androidx.o.o.a.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.o.n, androidx.o.m.c
                public void b(m mVar) {
                    ((ArrayList) aVarA.get(a.this.f2965b)).remove(mVar);
                    mVar.b(this);
                }
            });
            this.f2964a.a(this.f2965b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((m) it.next()).e(this.f2965b);
                }
            }
            this.f2964a.a(this.f2965b);
            return true;
        }
    }

    private static void c(ViewGroup viewGroup, m mVar) {
        ArrayList<m> arrayList = a().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<m> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().d(viewGroup);
            }
        }
        if (mVar != null) {
            mVar.a(viewGroup, true);
        }
        l lVarA = l.a(viewGroup);
        if (lVarA != null) {
            lVarA.a();
        }
    }

    public static void a(ViewGroup viewGroup, m mVar) {
        if (f2961a.contains(viewGroup) || !androidx.core.g.v.z(viewGroup)) {
            return;
        }
        f2961a.add(viewGroup);
        if (mVar == null) {
            mVar = f2962b;
        }
        m mVarClone = mVar.clone();
        c(viewGroup, mVarClone);
        l.a(viewGroup, null);
        b(viewGroup, mVarClone);
    }
}
