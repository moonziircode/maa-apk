package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.core.g.v;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.a;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class h<S> extends p<S> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Object f8455a = "MONTHS_VIEW_GROUP_TAG";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Object f8456b = "NAVIGATION_PREV_TAG";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final Object f8457c = "NAVIGATION_NEXT_TAG";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Object f8458d = "SELECTOR_TOGGLE_TAG";
    private int f;
    private d<S> g;
    private com.google.android.material.datepicker.a h;
    private l i;
    private a j;
    private c k;
    private RecyclerView l;
    private RecyclerView m;
    private View n;
    private View o;

    enum a {
        DAY,
        YEAR
    }

    interface b {
        void a(long j);
    }

    static <T> h<T> a(d<T> dVar, int i, com.google.android.material.datepicker.a aVar) {
        h<T> hVar = new h<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("GRID_SELECTOR_KEY", dVar);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", aVar);
        bundle.putParcelable("CURRENT_MONTH_KEY", aVar.d());
        hVar.setArguments(bundle);
        return hVar;
    }

    @Override // androidx.fragment.app.e
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.g);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.h);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.i);
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f = bundle.getInt("THEME_RES_ID_KEY");
        this.g = (d) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.h = (com.google.android.material.datepicker.a) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.i = (l) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        final int i2;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f);
        this.k = new c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        l lVarB = this.h.b();
        if (i.a(contextThemeWrapper)) {
            i = a.h.n;
            i2 = 1;
        } else {
            i = a.h.l;
            i2 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i, viewGroup, false);
        GridView gridView = (GridView) viewInflate.findViewById(a.f.o);
        v.a(gridView, new androidx.core.g.a() { // from class: com.google.android.material.datepicker.h.1
            @Override // androidx.core.g.a
            public void a(View view, androidx.core.g.a.c cVar) {
                super.a(view, cVar);
                cVar.a((Object) null);
            }
        });
        gridView.setAdapter((ListAdapter) new g());
        gridView.setNumColumns(lVarB.f8493c);
        gridView.setEnabled(false);
        this.m = (RecyclerView) viewInflate.findViewById(a.f.r);
        this.m.setLayoutManager(new q(getContext(), i2, false) { // from class: com.google.android.material.datepicker.h.3
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            protected void a(RecyclerView.u uVar, int[] iArr) {
                if (i2 == 0) {
                    iArr[0] = h.this.m.getWidth();
                    iArr[1] = h.this.m.getWidth();
                } else {
                    iArr[0] = h.this.m.getHeight();
                    iArr[1] = h.this.m.getHeight();
                }
            }
        });
        this.m.setTag(f8455a);
        n nVar = new n(contextThemeWrapper, this.g, this.h, new b() { // from class: com.google.android.material.datepicker.h.4
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.google.android.material.datepicker.h.b
            public void a(long j) {
                if (h.this.h.a().a(j)) {
                    h.this.g.a(j);
                    Iterator<o<S>> it = h.this.e.iterator();
                    while (it.hasNext()) {
                        it.next().a(h.this.g.a());
                    }
                    h.this.m.getAdapter().notifyDataSetChanged();
                    if (h.this.l != null) {
                        h.this.l.getAdapter().notifyDataSetChanged();
                    }
                }
            }
        });
        this.m.setAdapter(nVar);
        int integer = contextThemeWrapper.getResources().getInteger(a.g.f8218b);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(a.f.s);
        this.l = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.l.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.l.setAdapter(new t(this));
            this.l.a(h());
        }
        if (viewInflate.findViewById(a.f.j) != null) {
            a(viewInflate, nVar);
        }
        if (!i.a(contextThemeWrapper)) {
            new androidx.recyclerview.widget.i().a(this.m);
        }
        this.m.a(nVar.a(this.i));
        return viewInflate;
    }

    private RecyclerView.h h() {
        return new RecyclerView.h() { // from class: com.google.android.material.datepicker.h.5

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Calendar f8468b = s.c();

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final Calendar f8469c = s.c();

            @Override // androidx.recyclerview.widget.RecyclerView.h
            public void a(Canvas canvas, RecyclerView recyclerView, RecyclerView.u uVar) {
                int width;
                if ((recyclerView.getAdapter() instanceof t) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                    t tVar = (t) recyclerView.getAdapter();
                    GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                    for (androidx.core.f.d<Long, Long> dVar : h.this.g.d()) {
                        if (dVar.f2032a != null && dVar.f2033b != null) {
                            this.f8468b.setTimeInMillis(dVar.f2032a.longValue());
                            this.f8469c.setTimeInMillis(dVar.f2033b.longValue());
                            int iA = tVar.a(this.f8468b.get(1));
                            int iA2 = tVar.a(this.f8469c.get(1));
                            View viewC = gridLayoutManager.c(iA);
                            View viewC2 = gridLayoutManager.c(iA2);
                            int iB = iA / gridLayoutManager.b();
                            int iB2 = iA2 / gridLayoutManager.b();
                            int i = iB;
                            while (i <= iB2) {
                                View viewC3 = gridLayoutManager.c(gridLayoutManager.b() * i);
                                if (viewC3 != null) {
                                    int top = viewC3.getTop() + h.this.k.f8449d.a();
                                    int bottom = viewC3.getBottom() - h.this.k.f8449d.b();
                                    int left = i == iB ? viewC.getLeft() + (viewC.getWidth() / 2) : 0;
                                    if (i == iB2) {
                                        width = viewC2.getLeft() + (viewC2.getWidth() / 2);
                                    } else {
                                        width = recyclerView.getWidth();
                                    }
                                    canvas.drawRect(left, top, width, bottom, h.this.k.h);
                                }
                                i++;
                            }
                        }
                    }
                }
            }
        };
    }

    l a() {
        return this.i;
    }

    com.google.android.material.datepicker.a b() {
        return this.h;
    }

    void a(l lVar) {
        n nVar = (n) this.m.getAdapter();
        int iA = nVar.a(lVar);
        int iA2 = iA - nVar.a(this.i);
        boolean z = Math.abs(iA2) > 3;
        boolean z2 = iA2 > 0;
        this.i = lVar;
        if (z && z2) {
            this.m.a(iA - 3);
            a(iA);
        } else if (z) {
            this.m.a(iA + 3);
            a(iA);
        } else {
            a(iA);
        }
    }

    public d<S> c() {
        return this.g;
    }

    c d() {
        return this.k;
    }

    static int a(Context context) {
        return context.getResources().getDimensionPixelSize(a.d.B);
    }

    void a(a aVar) {
        this.j = aVar;
        if (aVar == a.YEAR) {
            this.l.getLayoutManager().e(((t) this.l.getAdapter()).a(this.i.f8492b));
            this.n.setVisibility(0);
            this.o.setVisibility(8);
        } else if (aVar == a.DAY) {
            this.n.setVisibility(8);
            this.o.setVisibility(0);
            a(this.i);
        }
    }

    void e() {
        if (this.j == a.YEAR) {
            a(a.DAY);
        } else if (this.j == a.DAY) {
            a(a.YEAR);
        }
    }

    private void a(View view, final n nVar) {
        final MaterialButton materialButton = (MaterialButton) view.findViewById(a.f.j);
        materialButton.setTag(f8458d);
        v.a(materialButton, new androidx.core.g.a() { // from class: com.google.android.material.datepicker.h.6
            @Override // androidx.core.g.a
            public void a(View view2, androidx.core.g.a.c cVar) {
                String string;
                super.a(view2, cVar);
                if (h.this.o.getVisibility() == 0) {
                    string = h.this.getString(a.j.r);
                } else {
                    string = h.this.getString(a.j.p);
                }
                cVar.f(string);
            }
        });
        MaterialButton materialButton2 = (MaterialButton) view.findViewById(a.f.l);
        materialButton2.setTag(f8456b);
        MaterialButton materialButton3 = (MaterialButton) view.findViewById(a.f.k);
        materialButton3.setTag(f8457c);
        this.n = view.findViewById(a.f.s);
        this.o = view.findViewById(a.f.n);
        a(a.DAY);
        materialButton.setText(this.i.d());
        this.m.a(new RecyclerView.n() { // from class: com.google.android.material.datepicker.h.7
            @Override // androidx.recyclerview.widget.RecyclerView.n
            public void onScrolled(RecyclerView recyclerView, int i, int i2) {
                int iP;
                if (i < 0) {
                    iP = h.this.f().o();
                } else {
                    iP = h.this.f().p();
                }
                h.this.i = nVar.b(iP);
                materialButton.setText(nVar.a(iP));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.n
            public void onScrollStateChanged(RecyclerView recyclerView, int i) {
                if (i == 0) {
                    CharSequence text = materialButton.getText();
                    if (Build.VERSION.SDK_INT >= 16) {
                        recyclerView.announceForAccessibility(text);
                    } else {
                        recyclerView.sendAccessibilityEvent(RecyclerView.f.FLAG_MOVED);
                    }
                }
            }
        });
        materialButton.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.h.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                h.this.e();
            }
        });
        materialButton3.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.h.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int iO = h.this.f().o() + 1;
                if (iO < h.this.m.getAdapter().getItemCount()) {
                    h.this.a(nVar.b(iO));
                }
            }
        });
        materialButton2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.material.datepicker.h.10
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int iP = h.this.f().p() - 1;
                if (iP >= 0) {
                    h.this.a(nVar.b(iP));
                }
            }
        });
    }

    private void a(final int i) {
        this.m.post(new Runnable() { // from class: com.google.android.material.datepicker.h.2
            @Override // java.lang.Runnable
            public void run() {
                h.this.m.c(i);
            }
        });
    }

    LinearLayoutManager f() {
        return (LinearLayoutManager) this.m.getLayoutManager();
    }
}
