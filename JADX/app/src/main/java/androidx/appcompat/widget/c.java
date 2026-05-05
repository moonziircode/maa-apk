package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.a;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.ActionMenuView;
import androidx.core.g.b;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class c extends androidx.appcompat.view.menu.b implements b.a {
    d g;
    e h;
    a i;
    RunnableC0017c j;
    final f k;
    int l;
    private Drawable m;
    private boolean n;
    private boolean o;
    private boolean p;
    private int q;
    private int r;
    private int s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private int x;
    private final SparseBooleanArray y;
    private b z;

    public c(Context context) {
        super(context, a.g.f164c, a.g.f163b);
        this.y = new SparseBooleanArray();
        this.k = new f();
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void a(Context context, androidx.appcompat.view.menu.g gVar) {
        super.a(context, gVar);
        Resources resources = context.getResources();
        androidx.appcompat.view.a aVarA = androidx.appcompat.view.a.a(context);
        if (!this.p) {
            this.o = aVarA.b();
        }
        if (!this.v) {
            this.q = aVarA.c();
        }
        if (!this.t) {
            this.s = aVarA.a();
        }
        int measuredWidth = this.q;
        if (this.o) {
            if (this.g == null) {
                d dVar = new d(this.f385a);
                this.g = dVar;
                if (this.n) {
                    dVar.setImageDrawable(this.m);
                    this.m = null;
                    this.n = false;
                }
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.g.measure(iMakeMeasureSpec, iMakeMeasureSpec);
            }
            measuredWidth -= this.g.getMeasuredWidth();
        } else {
            this.g = null;
        }
        this.r = measuredWidth;
        this.x = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public void a(Configuration configuration) {
        if (!this.t) {
            this.s = androidx.appcompat.view.a.a(this.f386b).a();
        }
        if (this.f387c != null) {
            this.f387c.b(true);
        }
    }

    public void b(boolean z) {
        this.o = z;
        this.p = true;
    }

    public void c(boolean z) {
        this.w = z;
    }

    public void a(Drawable drawable) {
        d dVar = this.g;
        if (dVar != null) {
            dVar.setImageDrawable(drawable);
        } else {
            this.n = true;
            this.m = drawable;
        }
    }

    public Drawable d() {
        d dVar = this.g;
        if (dVar != null) {
            return dVar.getDrawable();
        }
        if (this.n) {
            return this.m;
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.b
    public androidx.appcompat.view.menu.n a(ViewGroup viewGroup) {
        androidx.appcompat.view.menu.n nVar = this.f;
        androidx.appcompat.view.menu.n nVarA = super.a(viewGroup);
        if (nVar != nVarA) {
            ((ActionMenuView) nVarA).setPresenter(this);
        }
        return nVarA;
    }

    @Override // androidx.appcompat.view.menu.b
    public View a(androidx.appcompat.view.menu.i iVar, View view, ViewGroup viewGroup) {
        View actionView = iVar.getActionView();
        if (actionView == null || iVar.n()) {
            actionView = super.a(iVar, view, viewGroup);
        }
        actionView.setVisibility(iVar.isActionViewExpanded() ? 8 : 0);
        ActionMenuView actionMenuView = (ActionMenuView) viewGroup;
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        if (!actionMenuView.checkLayoutParams(layoutParams)) {
            actionView.setLayoutParams(actionMenuView.generateLayoutParams(layoutParams));
        }
        return actionView;
    }

    @Override // androidx.appcompat.view.menu.b
    public void a(androidx.appcompat.view.menu.i iVar, n.a aVar) {
        aVar.a(iVar, 0);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) aVar;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.f);
        if (this.z == null) {
            this.z = new b();
        }
        actionMenuItemView.setPopupCallback(this.z);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean a(int i, androidx.appcompat.view.menu.i iVar) {
        return iVar.j();
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void a(boolean z) {
        super.a(z);
        ((View) this.f).requestLayout();
        boolean z2 = false;
        if (this.f387c != null) {
            ArrayList<androidx.appcompat.view.menu.i> arrayListL = this.f387c.l();
            int size = arrayListL.size();
            for (int i = 0; i < size; i++) {
                androidx.core.g.b bVarA = arrayListL.get(i).a();
                if (bVarA != null) {
                    bVarA.a(this);
                }
            }
        }
        ArrayList<androidx.appcompat.view.menu.i> arrayListM = this.f387c != null ? this.f387c.m() : null;
        if (this.o && arrayListM != null) {
            int size2 = arrayListM.size();
            if (size2 == 1) {
                z2 = !arrayListM.get(0).isActionViewExpanded();
            } else if (size2 > 0) {
                z2 = true;
            }
        }
        if (z2) {
            if (this.g == null) {
                this.g = new d(this.f385a);
            }
            ViewGroup viewGroup = (ViewGroup) this.g.getParent();
            if (viewGroup != this.f) {
                if (viewGroup != null) {
                    viewGroup.removeView(this.g);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.f;
                actionMenuView.addView(this.g, actionMenuView.c());
            }
        } else {
            d dVar = this.g;
            if (dVar != null && dVar.getParent() == this.f) {
                ((ViewGroup) this.f).removeView(this.g);
            }
        }
        ((ActionMenuView) this.f).setOverflowReserved(this.o);
    }

    @Override // androidx.appcompat.view.menu.b
    public boolean a(ViewGroup viewGroup, int i) {
        if (viewGroup.getChildAt(i) == this.g) {
            return false;
        }
        return super.a(viewGroup, i);
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean a(androidx.appcompat.view.menu.r rVar) {
        boolean z = false;
        if (!rVar.hasVisibleItems()) {
            return false;
        }
        androidx.appcompat.view.menu.r rVar2 = rVar;
        while (rVar2.t() != this.f387c) {
            rVar2 = (androidx.appcompat.view.menu.r) rVar2.t();
        }
        View viewA = a(rVar2.getItem());
        if (viewA == null) {
            return false;
        }
        this.l = rVar.getItem().getItemId();
        int size = rVar.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            MenuItem item = rVar.getItem(i);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i++;
        }
        a aVar = new a(this.f386b, rVar, viewA);
        this.i = aVar;
        aVar.a(z);
        this.i.a();
        super.a(rVar);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View a(MenuItem menuItem) {
        ViewGroup viewGroup = (ViewGroup) this.f;
        if (viewGroup == null) {
            return null;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if ((childAt instanceof n.a) && ((n.a) childAt).getItemData() == menuItem) {
                return childAt;
            }
        }
        return null;
    }

    public boolean e() {
        if (!this.o || j() || this.f387c == null || this.f == null || this.j != null || this.f387c.m().isEmpty()) {
            return false;
        }
        this.j = new RunnableC0017c(new e(this.f386b, this.f387c, this.g, true));
        ((View) this.f).post(this.j);
        return true;
    }

    public boolean g() {
        if (this.j != null && this.f != null) {
            ((View) this.f).removeCallbacks(this.j);
            this.j = null;
            return true;
        }
        e eVar = this.h;
        if (eVar == null) {
            return false;
        }
        eVar.d();
        return true;
    }

    public boolean h() {
        return g() | i();
    }

    public boolean i() {
        a aVar = this.i;
        if (aVar == null) {
            return false;
        }
        aVar.d();
        return true;
    }

    public boolean j() {
        e eVar = this.h;
        return eVar != null && eVar.f();
    }

    public boolean k() {
        return this.j != null || j();
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public boolean b() {
        ArrayList<androidx.appcompat.view.menu.i> arrayListJ;
        int size;
        int i;
        int iA;
        int i2;
        c cVar = this;
        View view = null;
        int i3 = 0;
        if (cVar.f387c != null) {
            arrayListJ = cVar.f387c.j();
            size = arrayListJ.size();
        } else {
            arrayListJ = null;
            size = 0;
        }
        int i4 = cVar.s;
        int i5 = cVar.r;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) cVar.f;
        boolean z = false;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            androidx.appcompat.view.menu.i iVar = arrayListJ.get(i8);
            if (iVar.l()) {
                i6++;
            } else if (iVar.k()) {
                i7++;
            } else {
                z = true;
            }
            if (cVar.w && iVar.isActionViewExpanded()) {
                i4 = 0;
            }
        }
        if (cVar.o && (z || i7 + i6 > i4)) {
            i4--;
        }
        int i9 = i4 - i6;
        SparseBooleanArray sparseBooleanArray = cVar.y;
        sparseBooleanArray.clear();
        if (cVar.u) {
            int i10 = cVar.x;
            iA = i5 / i10;
            i = i10 + ((i5 % i10) / iA);
        } else {
            i = 0;
            iA = 0;
        }
        int i11 = 0;
        int i12 = 0;
        while (i11 < size) {
            androidx.appcompat.view.menu.i iVar2 = arrayListJ.get(i11);
            if (iVar2.l()) {
                View viewA = cVar.a(iVar2, view, viewGroup);
                if (cVar.u) {
                    iA -= ActionMenuView.a(viewA, i, iA, iMakeMeasureSpec, i3);
                } else {
                    viewA.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                }
                int measuredWidth = viewA.getMeasuredWidth();
                i5 -= measuredWidth;
                if (i12 == 0) {
                    i12 = measuredWidth;
                }
                int groupId = iVar2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                iVar2.d(true);
                i2 = size;
            } else if (iVar2.k()) {
                int groupId2 = iVar2.getGroupId();
                boolean z2 = sparseBooleanArray.get(groupId2);
                boolean z3 = (i9 > 0 || z2) && i5 > 0 && (!cVar.u || iA > 0);
                boolean z4 = z3;
                i2 = size;
                if (z3) {
                    View viewA2 = cVar.a(iVar2, null, viewGroup);
                    if (cVar.u) {
                        int iA2 = ActionMenuView.a(viewA2, i, iA, iMakeMeasureSpec, 0);
                        iA -= iA2;
                        if (iA2 == 0) {
                            z4 = false;
                        }
                    } else {
                        viewA2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                    }
                    boolean z5 = z4;
                    int measuredWidth2 = viewA2.getMeasuredWidth();
                    i5 -= measuredWidth2;
                    if (i12 == 0) {
                        i12 = measuredWidth2;
                    }
                    z3 = z5 & (!cVar.u ? i5 + i12 <= 0 : i5 < 0);
                }
                if (z3 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z2) {
                    sparseBooleanArray.put(groupId2, false);
                    for (int i13 = 0; i13 < i11; i13++) {
                        androidx.appcompat.view.menu.i iVar3 = arrayListJ.get(i13);
                        if (iVar3.getGroupId() == groupId2) {
                            if (iVar3.j()) {
                                i9++;
                            }
                            iVar3.d(false);
                        }
                    }
                }
                if (z3) {
                    i9--;
                }
                iVar2.d(z3);
            } else {
                i2 = size;
                iVar2.d(false);
                i11++;
                view = null;
                cVar = this;
                size = i2;
                i3 = 0;
            }
            i11++;
            view = null;
            cVar = this;
            size = i2;
            i3 = 0;
        }
        return true;
    }

    @Override // androidx.appcompat.view.menu.b, androidx.appcompat.view.menu.m
    public void a(androidx.appcompat.view.menu.g gVar, boolean z) {
        h();
        super.a(gVar, z);
    }

    @Override // androidx.appcompat.view.menu.m
    public Parcelable f() {
        g gVar = new g();
        gVar.f677a = this.l;
        return gVar;
    }

    @Override // androidx.appcompat.view.menu.m
    public void a(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (parcelable instanceof g) {
            g gVar = (g) parcelable;
            if (gVar.f677a <= 0 || (menuItemFindItem = this.f387c.findItem(gVar.f677a)) == null) {
                return;
            }
            a((androidx.appcompat.view.menu.r) menuItemFindItem.getSubMenu());
        }
    }

    @Override // androidx.core.g.b.a
    public void d(boolean z) {
        if (z) {
            super.a((androidx.appcompat.view.menu.r) null);
        } else if (this.f387c != null) {
            this.f387c.a(false);
        }
    }

    public void a(ActionMenuView actionMenuView) {
        this.f = actionMenuView;
        actionMenuView.a(this.f387c);
    }

    private static class g implements Parcelable {
        public static final Parcelable.Creator<g> CREATOR = new Parcelable.Creator<g>() { // from class: androidx.appcompat.widget.c.g.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public g[] newArray(int i) {
                return new g[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f677a;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        g() {
        }

        g(Parcel parcel) {
            this.f677a = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f677a);
        }
    }

    private class d extends AppCompatImageView implements ActionMenuView.a {
        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean c() {
            return false;
        }

        @Override // androidx.appcompat.widget.ActionMenuView.a
        public boolean d() {
            return false;
        }

        public d(Context context) {
            super(context, null, a.C0008a.k);
            setClickable(true);
            setFocusable(true);
            setVisibility(0);
            setEnabled(true);
            au.a(this, getContentDescription());
            setOnTouchListener(new ac(this) { // from class: androidx.appcompat.widget.c.d.1
                @Override // androidx.appcompat.widget.ac
                public androidx.appcompat.view.menu.p a() {
                    if (c.this.h == null) {
                        return null;
                    }
                    return c.this.h.b();
                }

                @Override // androidx.appcompat.widget.ac
                public boolean b() {
                    c.this.e();
                    return true;
                }

                @Override // androidx.appcompat.widget.ac
                public boolean c() {
                    if (c.this.j != null) {
                        return false;
                    }
                    c.this.g();
                    return true;
                }
            });
        }

        @Override // android.view.View
        public boolean performClick() {
            if (super.performClick()) {
                return true;
            }
            playSoundEffect(0);
            c.this.e();
            return true;
        }

        @Override // android.widget.ImageView
        protected boolean setFrame(int i, int i2, int i3, int i4) {
            boolean frame = super.setFrame(i, i2, i3, i4);
            Drawable drawable = getDrawable();
            Drawable background = getBackground();
            if (drawable != null && background != null) {
                int width = getWidth();
                int height = getHeight();
                int iMax = Math.max(width, height) / 2;
                int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
                int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
                androidx.core.graphics.drawable.a.a(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
            }
            return frame;
        }
    }

    private class e extends androidx.appcompat.view.menu.l {
        public e(Context context, androidx.appcompat.view.menu.g gVar, View view, boolean z) {
            super(context, gVar, view, z, a.C0008a.l);
            a(8388613);
            a(c.this.k);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            if (c.this.f387c != null) {
                c.this.f387c.close();
            }
            c.this.h = null;
            super.e();
        }
    }

    private class a extends androidx.appcompat.view.menu.l {
        public a(Context context, androidx.appcompat.view.menu.r rVar, View view) {
            super(context, rVar, view, false, a.C0008a.l);
            if (!((androidx.appcompat.view.menu.i) rVar.getItem()).j()) {
                a(c.this.g == null ? (View) c.this.f : c.this.g);
            }
            a(c.this.k);
        }

        @Override // androidx.appcompat.view.menu.l
        protected void e() {
            c.this.i = null;
            c.this.l = 0;
            super.e();
        }
    }

    private class f implements m.a {
        f() {
        }

        @Override // androidx.appcompat.view.menu.m.a
        public boolean a(androidx.appcompat.view.menu.g gVar) {
            if (gVar == c.this.f387c) {
                return false;
            }
            c.this.l = ((androidx.appcompat.view.menu.r) gVar).getItem().getItemId();
            m.a aVarA = c.this.a();
            if (aVarA != null) {
                return aVarA.a(gVar);
            }
            return false;
        }

        @Override // androidx.appcompat.view.menu.m.a
        public void a(androidx.appcompat.view.menu.g gVar, boolean z) {
            if (gVar instanceof androidx.appcompat.view.menu.r) {
                gVar.q().a(false);
            }
            m.a aVarA = c.this.a();
            if (aVarA != null) {
                aVarA.a(gVar, z);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.c$c, reason: collision with other inner class name */
    private class RunnableC0017c implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f671b;

        public RunnableC0017c(e eVar) {
            this.f671b = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f387c != null) {
                c.this.f387c.g();
            }
            View view = (View) c.this.f;
            if (view != null && view.getWindowToken() != null && this.f671b.c()) {
                c.this.h = this.f671b;
            }
            c.this.j = null;
        }
    }

    private class b extends ActionMenuItemView.b {
        b() {
        }

        @Override // androidx.appcompat.view.menu.ActionMenuItemView.b
        public androidx.appcompat.view.menu.p a() {
            if (c.this.i != null) {
                return c.this.i.b();
            }
            return null;
        }
    }
}
