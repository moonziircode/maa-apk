package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TabLayout f8813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ViewPager2 f8814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f8815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f8816d;
    private final InterfaceC0189b e;
    private RecyclerView.a<?> f;
    private boolean g;
    private c h;
    private TabLayout.c i;
    private RecyclerView.c j;

    /* JADX INFO: renamed from: com.google.android.material.tabs.b$b, reason: collision with other inner class name */
    public interface InterfaceC0189b {
        void a(TabLayout.f fVar, int i);
    }

    public b(TabLayout tabLayout, ViewPager2 viewPager2, InterfaceC0189b interfaceC0189b) {
        this(tabLayout, viewPager2, true, interfaceC0189b);
    }

    public b(TabLayout tabLayout, ViewPager2 viewPager2, boolean z, InterfaceC0189b interfaceC0189b) {
        this(tabLayout, viewPager2, z, true, interfaceC0189b);
    }

    public b(TabLayout tabLayout, ViewPager2 viewPager2, boolean z, boolean z2, InterfaceC0189b interfaceC0189b) {
        this.f8813a = tabLayout;
        this.f8814b = viewPager2;
        this.f8815c = z;
        this.f8816d = z2;
        this.e = interfaceC0189b;
    }

    public void a() {
        if (this.g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.a<?> adapter = this.f8814b.getAdapter();
        this.f = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.g = true;
        c cVar = new c(this.f8813a);
        this.h = cVar;
        this.f8814b.a(cVar);
        d dVar = new d(this.f8814b, this.f8816d);
        this.i = dVar;
        this.f8813a.a((TabLayout.c) dVar);
        if (this.f8815c) {
            a aVar = new a();
            this.j = aVar;
            this.f.registerAdapterDataObserver(aVar);
        }
        b();
        this.f8813a.a(this.f8814b.getCurrentItem(), 0.0f, true);
    }

    void b() {
        this.f8813a.c();
        RecyclerView.a<?> aVar = this.f;
        if (aVar != null) {
            int itemCount = aVar.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                TabLayout.f fVarA = this.f8813a.a();
                this.e.a(fVarA, i);
                this.f8813a.a(fVarA, false);
            }
            if (itemCount > 0) {
                int iMin = Math.min(this.f8814b.getCurrentItem(), this.f8813a.getTabCount() - 1);
                if (iMin != this.f8813a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.f8813a;
                    tabLayout.c(tabLayout.a(iMin));
                }
            }
        }
    }

    private static class c extends ViewPager2.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<TabLayout> f8818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8820c;

        c(TabLayout tabLayout) {
            this.f8818a = new WeakReference<>(tabLayout);
            a();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void a(int i) {
            this.f8819b = this.f8820c;
            this.f8820c = i;
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void a(int i, float f, int i2) {
            TabLayout tabLayout = this.f8818a.get();
            if (tabLayout != null) {
                int i3 = this.f8820c;
                tabLayout.a(i, f, i3 != 2 || this.f8819b == 1, (i3 == 2 && this.f8819b == 0) ? false : true);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.e
        public void b(int i) {
            TabLayout tabLayout = this.f8818a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i || i >= tabLayout.getTabCount()) {
                return;
            }
            int i2 = this.f8820c;
            tabLayout.b(tabLayout.a(i), i2 == 0 || (i2 == 2 && this.f8819b == 0));
        }

        void a() {
            this.f8820c = 0;
            this.f8819b = 0;
        }
    }

    private static class d implements TabLayout.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ViewPager2 f8821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f8822b;

        @Override // com.google.android.material.tabs.TabLayout.b
        public void b(TabLayout.f fVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void c(TabLayout.f fVar) {
        }

        d(ViewPager2 viewPager2, boolean z) {
            this.f8821a = viewPager2;
            this.f8822b = z;
        }

        @Override // com.google.android.material.tabs.TabLayout.b
        public void a(TabLayout.f fVar) {
            this.f8821a.a(fVar.c(), this.f8822b);
        }
    }

    private class a extends RecyclerView.c {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void a() {
            b.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void a(int i, int i2) {
            b.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void a(int i, int i2, Object obj) {
            b.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void b(int i, int i2) {
            b.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void c(int i, int i2) {
            b.this.b();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public void a(int i, int i2, int i3) {
            b.this.b();
        }
    }
}
