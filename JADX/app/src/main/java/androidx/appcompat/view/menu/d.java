package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.a;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.ae;
import androidx.appcompat.widget.af;
import androidx.core.g.v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class d extends k implements View.OnKeyListener, PopupWindow.OnDismissListener, m {
    private static final int g = a.g.f;
    private PopupWindow.OnDismissListener A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Handler f392a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    View f395d;
    ViewTreeObserver e;
    boolean f;
    private final Context h;
    private final int i;
    private final int j;
    private final int k;
    private final boolean l;
    private View r;
    private boolean t;
    private boolean u;
    private int v;
    private int w;
    private boolean y;
    private m.a z;
    private final List<g> m = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final List<a> f393b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final ViewTreeObserver.OnGlobalLayoutListener f394c = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: androidx.appcompat.view.menu.d.1
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!d.this.e() || d.this.f393b.size() <= 0 || d.this.f393b.get(0).f403a.j()) {
                return;
            }
            View view = d.this.f395d;
            if (view == null || !view.isShown()) {
                d.this.d();
                return;
            }
            Iterator<a> it = d.this.f393b.iterator();
            while (it.hasNext()) {
                it.next().f403a.a_();
            }
        }
    };
    private final View.OnAttachStateChangeListener n = new View.OnAttachStateChangeListener() { // from class: androidx.appcompat.view.menu.d.2
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (d.this.e != null) {
                if (!d.this.e.isAlive()) {
                    d.this.e = view.getViewTreeObserver();
                }
                d.this.e.removeGlobalOnLayoutListener(d.this.f394c);
            }
            view.removeOnAttachStateChangeListener(this);
        }
    };
    private final ae o = new ae() { // from class: androidx.appcompat.view.menu.d.3
        @Override // androidx.appcompat.widget.ae
        public void a(g gVar, MenuItem menuItem) {
            d.this.f392a.removeCallbacksAndMessages(gVar);
        }

        @Override // androidx.appcompat.widget.ae
        public void b(final g gVar, final MenuItem menuItem) {
            d.this.f392a.removeCallbacksAndMessages(null);
            int size = d.this.f393b.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                } else if (gVar == d.this.f393b.get(i).f404b) {
                    break;
                } else {
                    i++;
                }
            }
            if (i == -1) {
                return;
            }
            int i2 = i + 1;
            final a aVar = i2 < d.this.f393b.size() ? d.this.f393b.get(i2) : null;
            d.this.f392a.postAtTime(new Runnable() { // from class: androidx.appcompat.view.menu.d.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (aVar != null) {
                        d.this.f = true;
                        aVar.f404b.a(false);
                        d.this.f = false;
                    }
                    if (menuItem.isEnabled() && menuItem.hasSubMenu()) {
                        gVar.a(menuItem, 4);
                    }
                }
            }, gVar, SystemClock.uptimeMillis() + 200);
        }
    };
    private int p = 0;
    private int q = 0;
    private boolean x = false;
    private int s = k();

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean b() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable f() {
        return null;
    }

    @Override // androidx.appcompat.view.menu.k
    protected boolean h() {
        return false;
    }

    public d(Context context, View view, int i, int i2, boolean z) {
        this.h = context;
        this.r = view;
        this.j = i;
        this.k = i2;
        this.l = z;
        Resources resources = context.getResources();
        this.i = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(a.d.f153d));
        this.f392a = new Handler();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(boolean z) {
        this.x = z;
    }

    private af j() {
        af afVar = new af(this.h, null, this.j, this.k);
        afVar.a(this.o);
        afVar.a((AdapterView.OnItemClickListener) this);
        afVar.a((PopupWindow.OnDismissListener) this);
        afVar.b(this.r);
        afVar.f(this.q);
        afVar.a(true);
        afVar.i(2);
        return afVar;
    }

    @Override // androidx.appcompat.view.menu.p
    public void a_() {
        if (e()) {
            return;
        }
        Iterator<g> it = this.m.iterator();
        while (it.hasNext()) {
            c(it.next());
        }
        this.m.clear();
        View view = this.r;
        this.f395d = view;
        if (view != null) {
            boolean z = this.e == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.e = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f394c);
            }
            this.f395d.addOnAttachStateChangeListener(this.n);
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public void d() {
        int size = this.f393b.size();
        if (size > 0) {
            a[] aVarArr = (a[]) this.f393b.toArray(new a[size]);
            for (int i = size - 1; i >= 0; i--) {
                a aVar = aVarArr[i];
                if (aVar.f403a.e()) {
                    aVar.f403a.d();
                }
            }
        }
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        d();
        return true;
    }

    private int k() {
        return v.g(this.r) == 1 ? 0 : 1;
    }

    private int d(int i) {
        List<a> list = this.f393b;
        ListView listViewA = list.get(list.size() - 1).a();
        int[] iArr = new int[2];
        listViewA.getLocationOnScreen(iArr);
        Rect rect = new Rect();
        this.f395d.getWindowVisibleDisplayFrame(rect);
        return this.s == 1 ? (iArr[0] + listViewA.getWidth()) + i > rect.right ? 0 : 1 : iArr[0] - i < 0 ? 1 : 0;
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(g gVar) {
        gVar.a(this, this.h);
        if (e()) {
            c(gVar);
        } else {
            this.m.add(gVar);
        }
    }

    private void c(g gVar) {
        a aVar;
        View viewA;
        int i;
        int i2;
        int i3;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.h);
        f fVar = new f(gVar, layoutInflaterFrom, this.l, g);
        if (!e() && this.x) {
            fVar.a(true);
        } else if (e()) {
            fVar.a(k.b(gVar));
        }
        int iA = a(fVar, null, this.h, this.i);
        af afVarJ = j();
        afVarJ.a((ListAdapter) fVar);
        afVarJ.h(iA);
        afVarJ.f(this.q);
        if (this.f393b.size() > 0) {
            List<a> list = this.f393b;
            aVar = list.get(list.size() - 1);
            viewA = a(aVar, gVar);
        } else {
            aVar = null;
            viewA = null;
        }
        if (viewA != null) {
            afVarJ.c(false);
            afVarJ.a((Object) null);
            int iD = d(iA);
            boolean z = iD == 1;
            this.s = iD;
            if (Build.VERSION.SDK_INT >= 26) {
                afVarJ.b(viewA);
                i2 = 0;
                i = 0;
            } else {
                int[] iArr = new int[2];
                this.r.getLocationOnScreen(iArr);
                int[] iArr2 = new int[2];
                viewA.getLocationOnScreen(iArr2);
                if ((this.q & 7) == 5) {
                    iArr[0] = iArr[0] + this.r.getWidth();
                    iArr2[0] = iArr2[0] + viewA.getWidth();
                }
                i = iArr2[0] - iArr[0];
                i2 = iArr2[1] - iArr[1];
            }
            if ((this.q & 5) == 5) {
                if (!z) {
                    iA = viewA.getWidth();
                    i3 = i - iA;
                }
                i3 = i + iA;
            } else {
                if (z) {
                    iA = viewA.getWidth();
                    i3 = i + iA;
                }
                i3 = i - iA;
            }
            afVarJ.b(i3);
            afVarJ.b(true);
            afVarJ.a(i2);
        } else {
            if (this.t) {
                afVarJ.b(this.v);
            }
            if (this.u) {
                afVarJ.a(this.w);
            }
            afVarJ.a(i());
        }
        this.f393b.add(new a(afVarJ, gVar, this.s));
        afVarJ.a_();
        ListView listViewG = afVarJ.g();
        listViewG.setOnKeyListener(this);
        if (aVar == null && this.y && gVar.n() != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(a.g.m, (ViewGroup) listViewG, false);
            TextView textView = (TextView) frameLayout.findViewById(R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(gVar.n());
            listViewG.addHeaderView(frameLayout, null, false);
            afVarJ.a_();
        }
    }

    private MenuItem a(g gVar, g gVar2) {
        int size = gVar.size();
        for (int i = 0; i < size; i++) {
            MenuItem item = gVar.getItem(i);
            if (item.hasSubMenu() && gVar2 == item.getSubMenu()) {
                return item;
            }
        }
        return null;
    }

    private View a(a aVar, g gVar) {
        f fVar;
        int headersCount;
        int firstVisiblePosition;
        MenuItem menuItemA = a(aVar.f404b, gVar);
        if (menuItemA == null) {
            return null;
        }
        ListView listViewA = aVar.a();
        ListAdapter adapter = listViewA.getAdapter();
        int i = 0;
        if (adapter instanceof HeaderViewListAdapter) {
            HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
            headersCount = headerViewListAdapter.getHeadersCount();
            fVar = (f) headerViewListAdapter.getWrappedAdapter();
        } else {
            fVar = (f) adapter;
            headersCount = 0;
        }
        int count = fVar.getCount();
        while (true) {
            if (i >= count) {
                i = -1;
                break;
            }
            if (menuItemA == fVar.getItem(i)) {
                break;
            }
            i++;
        }
        if (i != -1 && (firstVisiblePosition = (i + headersCount) - listViewA.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < listViewA.getChildCount()) {
            return listViewA.getChildAt(firstVisiblePosition);
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean e() {
        return this.f393b.size() > 0 && this.f393b.get(0).f403a.e();
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        a aVar;
        int size = this.f393b.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                aVar = null;
                break;
            }
            aVar = this.f393b.get(i);
            if (!aVar.f403a.e()) {
                break;
            } else {
                i++;
            }
        }
        if (aVar != null) {
            aVar.f404b.a(false);
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(boolean z) {
        Iterator<a> it = this.f393b.iterator();
        while (it.hasNext()) {
            a(it.next().a().getAdapter()).notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(m.a aVar) {
        this.z = aVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public boolean a(r rVar) {
        for (a aVar : this.f393b) {
            if (rVar == aVar.f404b) {
                aVar.a().requestFocus();
                return true;
            }
        }
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        a((g) rVar);
        m.a aVar2 = this.z;
        if (aVar2 != null) {
            aVar2.a(rVar);
        }
        return true;
    }

    private int d(g gVar) {
        int size = this.f393b.size();
        for (int i = 0; i < size; i++) {
            if (gVar == this.f393b.get(i).f404b) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(g gVar, boolean z) {
        int iD = d(gVar);
        if (iD < 0) {
            return;
        }
        int i = iD + 1;
        if (i < this.f393b.size()) {
            this.f393b.get(i).f404b.a(false);
        }
        a aVarRemove = this.f393b.remove(iD);
        aVarRemove.f404b.b(this);
        if (this.f) {
            aVarRemove.f403a.b((Object) null);
            aVarRemove.f403a.e(0);
        }
        aVarRemove.f403a.d();
        int size = this.f393b.size();
        if (size > 0) {
            this.s = this.f393b.get(size - 1).f405c;
        } else {
            this.s = k();
        }
        if (size != 0) {
            if (z) {
                this.f393b.get(0).f404b.a(false);
                return;
            }
            return;
        }
        d();
        m.a aVar = this.z;
        if (aVar != null) {
            aVar.a(gVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.e;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.e.removeGlobalOnLayoutListener(this.f394c);
            }
            this.e = null;
        }
        this.f395d.removeOnAttachStateChangeListener(this.n);
        this.A.onDismiss();
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(int i) {
        if (this.p != i) {
            this.p = i;
            this.q = androidx.core.g.d.a(i, v.g(this.r));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(View view) {
        if (this.r != view) {
            this.r = view;
            this.q = androidx.core.g.d.a(this.p, v.g(view));
        }
    }

    @Override // androidx.appcompat.view.menu.k
    public void a(PopupWindow.OnDismissListener onDismissListener) {
        this.A = onDismissListener;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView g() {
        if (this.f393b.isEmpty()) {
            return null;
        }
        return this.f393b.get(r0.size() - 1).a();
    }

    @Override // androidx.appcompat.view.menu.k
    public void b(int i) {
        this.t = true;
        this.v = i;
    }

    @Override // androidx.appcompat.view.menu.k
    public void c(int i) {
        this.u = true;
        this.w = i;
    }

    @Override // androidx.appcompat.view.menu.k
    public void c(boolean z) {
        this.y = z;
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final af f403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final g f404b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f405c;

        public a(af afVar, g gVar, int i) {
            this.f403a = afVar;
            this.f404b = gVar;
            this.f405c = i;
        }

        public ListView a() {
            return this.f403a.g();
        }
    }
}
