package androidx.viewpager2.adapter;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.b.d;
import androidx.core.g.v;
import androidx.fragment.app.e;
import androidx.fragment.app.f;
import androidx.fragment.app.n;
import androidx.fragment.app.z;
import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends RecyclerView.a<androidx.viewpager2.adapter.b> implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final i f3333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final n f3334b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final d<e> f3335c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f3336d;
    private final d<e.d> e;
    private final d<Integer> f;
    private b g;
    private boolean h;

    public abstract e a(int i);

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final boolean onFailedToRecycleView(androidx.viewpager2.adapter.b bVar) {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public long getItemId(int i) {
        return i;
    }

    public a(f fVar) {
        this(fVar.getSupportFragmentManager(), fVar.getLifecycle());
    }

    public a(n nVar, i iVar) {
        this.f3335c = new d<>();
        this.e = new d<>();
        this.f = new d<>();
        this.f3336d = false;
        this.h = false;
        this.f3334b = nVar;
        this.f3333a = iVar;
        super.setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        androidx.core.f.f.a(this.g == null);
        b bVar = new b();
        this.g = bVar;
        bVar.a(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.g.b(recyclerView);
        this.g = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final androidx.viewpager2.adapter.b onCreateViewHolder(ViewGroup viewGroup, int i) {
        return androidx.viewpager2.adapter.b.a(viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final androidx.viewpager2.adapter.b bVar, int i) {
        long itemId = bVar.getItemId();
        int id2 = bVar.a().getId();
        Long lB = b(id2);
        if (lB != null && lB.longValue() != itemId) {
            c(lB.longValue());
            this.f.b(lB.longValue());
        }
        this.f.b(itemId, Integer.valueOf(id2));
        c(i);
        final FrameLayout frameLayoutA = bVar.a();
        if (v.C(frameLayoutA)) {
            if (frameLayoutA.getParent() != null) {
                throw new IllegalStateException("Design assumption violated.");
            }
            frameLayoutA.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: androidx.viewpager2.adapter.a.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    if (frameLayoutA.getParent() != null) {
                        frameLayoutA.removeOnLayoutChangeListener(this);
                        a.this.b(bVar);
                    }
                }
            });
        }
        a();
    }

    void a() {
        if (!this.h || b()) {
            return;
        }
        androidx.b.b bVar = new androidx.b.b();
        for (int i = 0; i < this.f3335c.b(); i++) {
            long jB = this.f3335c.b(i);
            if (!a(jB)) {
                bVar.add(Long.valueOf(jB));
                this.f.b(jB);
            }
        }
        if (!this.f3336d) {
            this.h = false;
            for (int i2 = 0; i2 < this.f3335c.b(); i2++) {
                long jB2 = this.f3335c.b(i2);
                if (!b(jB2)) {
                    bVar.add(Long.valueOf(jB2));
                }
            }
        }
        Iterator<E> it = bVar.iterator();
        while (it.hasNext()) {
            c(((Long) it.next()).longValue());
        }
    }

    private boolean b(long j) {
        View f14172a;
        if (this.f.d(j)) {
            return true;
        }
        e eVarA = this.f3335c.a(j);
        return (eVarA == null || (f14172a = eVarA.getF14172a()) == null || f14172a.getParent() == null) ? false : true;
    }

    private Long b(int i) {
        Long lValueOf = null;
        for (int i2 = 0; i2 < this.f.b(); i2++) {
            if (this.f.c(i2).intValue() == i) {
                if (lValueOf != null) {
                    throw new IllegalStateException("Design assumption violated: a ViewHolder can only be bound to one item at a time.");
                }
                lValueOf = Long.valueOf(this.f.b(i2));
            }
        }
        return lValueOf;
    }

    private void c(int i) {
        long itemId = getItemId(i);
        if (this.f3335c.d(itemId)) {
            return;
        }
        e eVarA = a(i);
        eVarA.setInitialSavedState(this.e.a(itemId));
        this.f3335c.b(itemId, eVarA);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onViewAttachedToWindow(androidx.viewpager2.adapter.b bVar) {
        b(bVar);
        a();
    }

    void b(final androidx.viewpager2.adapter.b bVar) {
        e eVarA = this.f3335c.a(bVar.getItemId());
        if (eVarA == null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        FrameLayout frameLayoutA = bVar.a();
        View f14172a = eVarA.getF14172a();
        if (!eVarA.isAdded() && f14172a != null) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (eVarA.isAdded() && f14172a == null) {
            a(eVarA, frameLayoutA);
            return;
        }
        if (eVarA.isAdded() && f14172a.getParent() != null) {
            if (f14172a.getParent() != frameLayoutA) {
                a(f14172a, frameLayoutA);
                return;
            }
            return;
        }
        if (eVarA.isAdded()) {
            a(f14172a, frameLayoutA);
            return;
        }
        if (!b()) {
            a(eVarA, frameLayoutA);
            this.f3334b.a().a(eVarA, "f" + bVar.getItemId()).a(eVarA, i.b.STARTED).d();
            this.g.a(false);
            return;
        }
        if (this.f3334b.g()) {
            return;
        }
        this.f3333a.a(new m() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter$2
            @Override // androidx.lifecycle.m
            public void a(p pVar, i.a aVar) {
                if (this.f3328b.b()) {
                    return;
                }
                pVar.getLifecycle().b(this);
                if (v.C(bVar.a())) {
                    this.f3328b.b(bVar);
                }
            }
        });
    }

    private void a(final e eVar, final FrameLayout frameLayout) {
        this.f3334b.a(new n.a() { // from class: androidx.viewpager2.adapter.a.2
            @Override // androidx.fragment.app.n.a
            public void a(n nVar, e eVar2, View view, Bundle bundle) {
                if (eVar2 == eVar) {
                    nVar.a(this);
                    a.this.a(view, frameLayout);
                }
            }
        }, false);
    }

    void a(View view, FrameLayout frameLayout) {
        if (frameLayout.getChildCount() > 1) {
            throw new IllegalStateException("Design assumption violated.");
        }
        if (view.getParent() == frameLayout) {
            return;
        }
        if (frameLayout.getChildCount() > 0) {
            frameLayout.removeAllViews();
        }
        if (view.getParent() != null) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        frameLayout.addView(view);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final void onViewRecycled(androidx.viewpager2.adapter.b bVar) {
        Long lB = b(bVar.a().getId());
        if (lB != null) {
            c(lB.longValue());
            this.f.b(lB.longValue());
        }
    }

    private void c(long j) {
        ViewParent parent;
        e eVarA = this.f3335c.a(j);
        if (eVarA == null) {
            return;
        }
        if (eVarA.getF14172a() != null && (parent = eVarA.getF14172a().getParent()) != null) {
            ((FrameLayout) parent).removeAllViews();
        }
        if (!a(j)) {
            this.e.b(j);
        }
        if (!eVarA.isAdded()) {
            this.f3335c.b(j);
            return;
        }
        if (b()) {
            this.h = true;
            return;
        }
        if (eVarA.isAdded() && a(j)) {
            this.e.b(j, this.f3334b.f(eVarA));
        }
        this.f3334b.a().a(eVarA).d();
        this.f3335c.b(j);
    }

    boolean b() {
        return this.f3334b.h();
    }

    public boolean a(long j) {
        return j >= 0 && j < ((long) getE());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.a
    public final void setHasStableIds(boolean z) {
        throw new UnsupportedOperationException("Stable Ids are required for the adapter to function properly, and the adapter takes care of setting the flag.");
    }

    @Override // androidx.viewpager2.adapter.c
    public final Parcelable c() {
        Bundle bundle = new Bundle(this.f3335c.b() + this.e.b());
        for (int i = 0; i < this.f3335c.b(); i++) {
            long jB = this.f3335c.b(i);
            e eVarA = this.f3335c.a(jB);
            if (eVarA != null && eVarA.isAdded()) {
                this.f3334b.a(bundle, a("f#", jB), eVarA);
            }
        }
        for (int i2 = 0; i2 < this.e.b(); i2++) {
            long jB2 = this.e.b(i2);
            if (a(jB2)) {
                bundle.putParcelable(a("s#", jB2), this.e.a(jB2));
            }
        }
        return bundle;
    }

    @Override // androidx.viewpager2.adapter.c
    public final void a(Parcelable parcelable) {
        if (!this.e.c() || !this.f3335c.c()) {
            throw new IllegalStateException("Expected the adapter to be 'fresh' while restoring state.");
        }
        Bundle bundle = (Bundle) parcelable;
        if (bundle.getClassLoader() == null) {
            bundle.setClassLoader(getClass().getClassLoader());
        }
        for (String str : bundle.keySet()) {
            if (a(str, "f#")) {
                this.f3335c.b(b(str, "f#"), this.f3334b.a(bundle, str));
            } else if (a(str, "s#")) {
                long jB = b(str, "s#");
                e.d dVar = (e.d) bundle.getParcelable(str);
                if (a(jB)) {
                    this.e.b(jB, dVar);
                }
            } else {
                throw new IllegalArgumentException("Unexpected key in savedState: " + str);
            }
        }
        if (this.f3335c.c()) {
            return;
        }
        this.h = true;
        this.f3336d = true;
        a();
        d();
    }

    private void d() {
        final Handler handler = new Handler(Looper.getMainLooper());
        final Runnable runnable = new Runnable() { // from class: androidx.viewpager2.adapter.a.3
            @Override // java.lang.Runnable
            public void run() {
                a.this.f3336d = false;
                a.this.a();
            }
        };
        this.f3333a.a(new m() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter$5
            @Override // androidx.lifecycle.m
            public void a(p pVar, i.a aVar) {
                if (aVar == i.a.ON_DESTROY) {
                    handler.removeCallbacks(runnable);
                    pVar.getLifecycle().b(this);
                }
            }
        });
        handler.postDelayed(runnable, 10000L);
    }

    private static String a(String str, long j) {
        return str + j;
    }

    private static boolean a(String str, String str2) {
        return str.startsWith(str2) && str.length() > str2.length();
    }

    private static long b(String str, String str2) {
        return Long.parseLong(str.substring(str2.length()));
    }

    class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ViewPager2.e f3345b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private RecyclerView.c f3346c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private m f3347d;
        private ViewPager2 e;
        private long f = -1;

        b() {
        }

        void a(RecyclerView recyclerView) {
            this.e = c(recyclerView);
            ViewPager2.e eVar = new ViewPager2.e() { // from class: androidx.viewpager2.adapter.a.b.1
                @Override // androidx.viewpager2.widget.ViewPager2.e
                public void a(int i) {
                    b.this.a(false);
                }

                @Override // androidx.viewpager2.widget.ViewPager2.e
                public void b(int i) {
                    b.this.a(false);
                }
            };
            this.f3345b = eVar;
            this.e.a(eVar);
            AbstractC0082a abstractC0082a = new AbstractC0082a() { // from class: androidx.viewpager2.adapter.a.b.2
                @Override // androidx.viewpager2.adapter.a.AbstractC0082a, androidx.recyclerview.widget.RecyclerView.c
                public void a() {
                    b.this.a(true);
                }
            };
            this.f3346c = abstractC0082a;
            a.this.registerAdapterDataObserver(abstractC0082a);
            this.f3347d = new m() { // from class: androidx.viewpager2.adapter.FragmentStateAdapter$FragmentMaxLifecycleEnforcer$3
                @Override // androidx.lifecycle.m
                public void a(p pVar, i.a aVar) {
                    this.f3332a.a(false);
                }
            };
            a.this.f3333a.a(this.f3347d);
        }

        void b(RecyclerView recyclerView) {
            c(recyclerView).b(this.f3345b);
            a.this.unregisterAdapterDataObserver(this.f3346c);
            a.this.f3333a.b(this.f3347d);
            this.e = null;
        }

        void a(boolean z) {
            int currentItem;
            e eVarA;
            if (a.this.b() || this.e.getScrollState() != 0 || a.this.f3335c.c() || a.this.getE() == 0 || (currentItem = this.e.getCurrentItem()) >= a.this.getE()) {
                return;
            }
            long itemId = a.this.getItemId(currentItem);
            if ((itemId != this.f || z) && (eVarA = a.this.f3335c.a(itemId)) != null && eVarA.isAdded()) {
                this.f = itemId;
                z zVarA = a.this.f3334b.a();
                e eVar = null;
                for (int i = 0; i < a.this.f3335c.b(); i++) {
                    long jB = a.this.f3335c.b(i);
                    e eVarC = a.this.f3335c.c(i);
                    if (eVarC.isAdded()) {
                        if (jB != this.f) {
                            zVarA.a(eVarC, i.b.STARTED);
                        } else {
                            eVar = eVarC;
                        }
                        eVarC.setMenuVisibility(jB == this.f);
                    }
                }
                if (eVar != null) {
                    zVarA.a(eVar, i.b.RESUMED);
                }
                if (zVarA.i()) {
                    return;
                }
                zVarA.d();
            }
        }

        private ViewPager2 c(RecyclerView recyclerView) {
            ViewParent parent = recyclerView.getParent();
            if (parent instanceof ViewPager2) {
                return (ViewPager2) parent;
            }
            throw new IllegalStateException("Expected ViewPager2 instance. Got: " + parent);
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager2.adapter.a$a, reason: collision with other inner class name */
    private static abstract class AbstractC0082a extends RecyclerView.c {
        @Override // androidx.recyclerview.widget.RecyclerView.c
        public abstract void a();

        private AbstractC0082a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void a(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void a(int i, int i2, Object obj) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void b(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void c(int i, int i2) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void a(int i, int i2, int i3) {
            a();
        }
    }
}
