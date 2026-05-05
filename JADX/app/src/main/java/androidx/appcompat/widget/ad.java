package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import androidx.appcompat.a;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ad implements androidx.appcompat.view.menu.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Method f578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Method f579b;
    private static Method h;
    private AdapterView.OnItemClickListener A;
    private AdapterView.OnItemSelectedListener B;
    private final d C;
    private final c D;
    private final a E;
    private Runnable F;
    private final Rect G;
    private Rect H;
    private boolean I;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    aa f580c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f581d;
    final e e;
    final Handler f;
    PopupWindow g;
    private Context i;
    private ListAdapter j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private boolean q;
    private boolean r;
    private int s;
    private boolean t;
    private boolean u;
    private View v;
    private int w;
    private DataSetObserver x;
    private View y;
    private Drawable z;

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                f578a = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                h = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if (Build.VERSION.SDK_INT <= 23) {
            try {
                f579b = PopupWindow.class.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, Boolean.TYPE);
            } catch (NoSuchMethodException unused3) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public ad(Context context) {
        this(context, null, a.C0008a.E);
    }

    public ad(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ad(Context context, AttributeSet attributeSet, int i, int i2) {
        this.k = -2;
        this.l = -2;
        this.o = 1002;
        this.s = 0;
        this.t = false;
        this.u = false;
        this.f581d = Reader.READ_DONE;
        this.w = 0;
        this.e = new e();
        this.C = new d();
        this.D = new c();
        this.E = new a();
        this.G = new Rect();
        this.i = context;
        this.f = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.bo, i, i2);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.j.bp, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(a.j.bq, 0);
        this.n = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.p = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        m mVar = new m(context, attributeSet, i, i2);
        this.g = mVar;
        mVar.setInputMethodMode(1);
    }

    public void a(ListAdapter listAdapter) {
        DataSetObserver dataSetObserver = this.x;
        if (dataSetObserver == null) {
            this.x = new b();
        } else {
            ListAdapter listAdapter2 = this.j;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(dataSetObserver);
            }
        }
        this.j = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.x);
        }
        aa aaVar = this.f580c;
        if (aaVar != null) {
            aaVar.setAdapter(this.j);
        }
    }

    public void d(int i) {
        this.w = i;
    }

    public void a(boolean z) {
        this.I = z;
        this.g.setFocusable(z);
    }

    public boolean j() {
        return this.I;
    }

    public Drawable b() {
        return this.g.getBackground();
    }

    public void a(Drawable drawable) {
        this.g.setBackgroundDrawable(drawable);
    }

    public void e(int i) {
        this.g.setAnimationStyle(i);
    }

    public View k() {
        return this.y;
    }

    public void b(View view) {
        this.y = view;
    }

    public int f() {
        return this.m;
    }

    public void b(int i) {
        this.m = i;
    }

    public int c() {
        if (this.p) {
            return this.n;
        }
        return 0;
    }

    public void a(int i) {
        this.n = i;
        this.p = true;
    }

    public void a(Rect rect) {
        this.H = rect != null ? new Rect(rect) : null;
    }

    public void f(int i) {
        this.s = i;
    }

    public int l() {
        return this.l;
    }

    public void g(int i) {
        this.l = i;
    }

    public void h(int i) {
        Drawable background = this.g.getBackground();
        if (background != null) {
            background.getPadding(this.G);
            this.l = this.G.left + this.G.right + i;
        } else {
            g(i);
        }
    }

    public void a(AdapterView.OnItemClickListener onItemClickListener) {
        this.A = onItemClickListener;
    }

    @Override // androidx.appcompat.view.menu.p
    public void a_() {
        int i = i();
        boolean zN = n();
        androidx.core.widget.h.a(this.g, this.o);
        if (this.g.isShowing()) {
            if (androidx.core.g.v.C(k())) {
                int width = this.l;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = k().getWidth();
                }
                int i2 = this.k;
                if (i2 == -1) {
                    if (!zN) {
                        i = -1;
                    }
                    if (zN) {
                        this.g.setWidth(this.l == -1 ? -1 : 0);
                        this.g.setHeight(0);
                    } else {
                        this.g.setWidth(this.l == -1 ? -1 : 0);
                        this.g.setHeight(-1);
                    }
                } else if (i2 != -2) {
                    i = i2;
                }
                this.g.setOutsideTouchable((this.u || this.t) ? false : true);
                this.g.update(k(), this.m, this.n, width < 0 ? -1 : width, i < 0 ? -1 : i);
                return;
            }
            return;
        }
        int width2 = this.l;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = k().getWidth();
        }
        int i3 = this.k;
        if (i3 == -1) {
            i = -1;
        } else if (i3 != -2) {
            i = i3;
        }
        this.g.setWidth(width2);
        this.g.setHeight(i);
        c(true);
        this.g.setOutsideTouchable((this.u || this.t) ? false : true);
        this.g.setTouchInterceptor(this.C);
        if (this.r) {
            androidx.core.widget.h.a(this.g, this.q);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = h;
            if (method != null) {
                try {
                    method.invoke(this.g, this.H);
                } catch (Exception e2) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e2);
                }
            }
        } else {
            this.g.setEpicenterBounds(this.H);
        }
        androidx.core.widget.h.a(this.g, k(), this.m, this.n, this.s);
        this.f580c.setSelection(-1);
        if (!this.I || this.f580c.isInTouchMode()) {
            m();
        }
        if (this.I) {
            return;
        }
        this.f.post(this.E);
    }

    @Override // androidx.appcompat.view.menu.p
    public void d() {
        this.g.dismiss();
        h();
        this.g.setContentView(null);
        this.f580c = null;
        this.f.removeCallbacks(this.e);
    }

    public void a(PopupWindow.OnDismissListener onDismissListener) {
        this.g.setOnDismissListener(onDismissListener);
    }

    private void h() {
        View view = this.v;
        if (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.v);
            }
        }
    }

    public void i(int i) {
        this.g.setInputMethodMode(i);
    }

    public void j(int i) {
        aa aaVar = this.f580c;
        if (!e() || aaVar == null) {
            return;
        }
        aaVar.setListSelectionHidden(false);
        aaVar.setSelection(i);
        if (aaVar.getChoiceMode() != 0) {
            aaVar.setItemChecked(i, true);
        }
    }

    public void m() {
        aa aaVar = this.f580c;
        if (aaVar != null) {
            aaVar.setListSelectionHidden(true);
            aaVar.requestLayout();
        }
    }

    @Override // androidx.appcompat.view.menu.p
    public boolean e() {
        return this.g.isShowing();
    }

    public boolean n() {
        return this.g.getInputMethodMode() == 2;
    }

    public Object o() {
        if (e()) {
            return this.f580c.getSelectedItem();
        }
        return null;
    }

    public int p() {
        if (e()) {
            return this.f580c.getSelectedItemPosition();
        }
        return -1;
    }

    public long q() {
        if (e()) {
            return this.f580c.getSelectedItemId();
        }
        return Long.MIN_VALUE;
    }

    public View r() {
        if (e()) {
            return this.f580c.getSelectedView();
        }
        return null;
    }

    @Override // androidx.appcompat.view.menu.p
    public ListView g() {
        return this.f580c;
    }

    aa a(Context context, boolean z) {
        return new aa(context, z);
    }

    private int i() {
        int measuredHeight;
        int i;
        int iMakeMeasureSpec;
        View view;
        int i2;
        if (this.f580c == null) {
            Context context = this.i;
            this.F = new Runnable() { // from class: androidx.appcompat.widget.ad.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewK = ad.this.k();
                    if (viewK == null || viewK.getWindowToken() == null) {
                        return;
                    }
                    ad.this.a_();
                }
            };
            aa aaVarA = a(context, !this.I);
            this.f580c = aaVarA;
            Drawable drawable = this.z;
            if (drawable != null) {
                aaVarA.setSelector(drawable);
            }
            this.f580c.setAdapter(this.j);
            this.f580c.setOnItemClickListener(this.A);
            this.f580c.setFocusable(true);
            this.f580c.setFocusableInTouchMode(true);
            this.f580c.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: androidx.appcompat.widget.ad.2
                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onNothingSelected(AdapterView<?> adapterView) {
                }

                @Override // android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView<?> adapterView, View view2, int i3, long j) {
                    aa aaVar;
                    if (i3 == -1 || (aaVar = ad.this.f580c) == null) {
                        return;
                    }
                    aaVar.setListSelectionHidden(false);
                }
            });
            this.f580c.setOnScrollListener(this.D);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.B;
            if (onItemSelectedListener != null) {
                this.f580c.setOnItemSelectedListener(onItemSelectedListener);
            }
            aa aaVar = this.f580c;
            View view2 = this.v;
            if (view2 != null) {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                int i3 = this.w;
                if (i3 == 0) {
                    linearLayout.addView(view2);
                    linearLayout.addView(aaVar, layoutParams);
                } else if (i3 == 1) {
                    linearLayout.addView(aaVar, layoutParams);
                    linearLayout.addView(view2);
                } else {
                    Log.e("ListPopupWindow", "Invalid hint position " + this.w);
                }
                int i4 = this.l;
                if (i4 >= 0) {
                    i2 = Integer.MIN_VALUE;
                } else {
                    i4 = 0;
                    i2 = 0;
                }
                view2.measure(View.MeasureSpec.makeMeasureSpec(i4, i2), 0);
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) view2.getLayoutParams();
                measuredHeight = view2.getMeasuredHeight() + layoutParams2.topMargin + layoutParams2.bottomMargin;
                view = linearLayout;
            } else {
                measuredHeight = 0;
                view = aaVar;
            }
            this.g.setContentView(view);
        } else {
            View view3 = this.v;
            if (view3 != null) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) view3.getLayoutParams();
                measuredHeight = view3.getMeasuredHeight() + layoutParams3.topMargin + layoutParams3.bottomMargin;
            } else {
                measuredHeight = 0;
            }
        }
        Drawable background = this.g.getBackground();
        if (background != null) {
            background.getPadding(this.G);
            i = this.G.top + this.G.bottom;
            if (!this.p) {
                this.n = -this.G.top;
            }
        } else {
            this.G.setEmpty();
            i = 0;
        }
        int iA = a(k(), this.n, this.g.getInputMethodMode() == 2);
        if (this.t || this.k == -1) {
            return iA + i;
        }
        int i5 = this.l;
        if (i5 == -2) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.i.getResources().getDisplayMetrics().widthPixels - (this.G.left + this.G.right), Integer.MIN_VALUE);
        } else if (i5 == -1) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.i.getResources().getDisplayMetrics().widthPixels - (this.G.left + this.G.right), 1073741824);
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i5, 1073741824);
        }
        int iA2 = this.f580c.a(iMakeMeasureSpec, 0, -1, iA - measuredHeight, -1);
        if (iA2 > 0) {
            measuredHeight += i + this.f580c.getPaddingTop() + this.f580c.getPaddingBottom();
        }
        return iA2 + measuredHeight;
    }

    public void b(boolean z) {
        this.r = true;
        this.q = z;
    }

    private class b extends DataSetObserver {
        b() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            if (ad.this.e()) {
                ad.this.a_();
            }
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ad.this.d();
        }
    }

    private class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ad.this.m();
        }
    }

    private class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ad.this.f580c == null || !androidx.core.g.v.C(ad.this.f580c) || ad.this.f580c.getCount() <= ad.this.f580c.getChildCount() || ad.this.f580c.getChildCount() > ad.this.f581d) {
                return;
            }
            ad.this.g.setInputMethodMode(2);
            ad.this.a_();
        }
    }

    private class d implements View.OnTouchListener {
        d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            if (action == 0 && ad.this.g != null && ad.this.g.isShowing() && x >= 0 && x < ad.this.g.getWidth() && y >= 0 && y < ad.this.g.getHeight()) {
                ad.this.f.postDelayed(ad.this.e, 250L);
                return false;
            }
            if (action != 1) {
                return false;
            }
            ad.this.f.removeCallbacks(ad.this.e);
            return false;
        }
    }

    private class c implements AbsListView.OnScrollListener {
        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i, int i2, int i3) {
        }

        c() {
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i) {
            if (i != 1 || ad.this.n() || ad.this.g.getContentView() == null) {
                return;
            }
            ad.this.f.removeCallbacks(ad.this.e);
            ad.this.e.run();
        }
    }

    private void c(boolean z) {
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = f578a;
            if (method != null) {
                try {
                    method.invoke(this.g, Boolean.valueOf(z));
                    return;
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                    return;
                }
            }
            return;
        }
        this.g.setIsClippedToScreen(z);
    }

    private int a(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT <= 23) {
            Method method = f579b;
            if (method != null) {
                try {
                    return ((Integer) method.invoke(this.g, view, Integer.valueOf(i), Boolean.valueOf(z))).intValue();
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                }
            }
            return this.g.getMaxAvailableHeight(view, i);
        }
        return this.g.getMaxAvailableHeight(view, i, z);
    }
}
