package com.google.android.material.bottomnavigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.a;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.core.f.e;
import androidx.core.g.a.c;
import androidx.core.g.v;
import androidx.o.o;
import androidx.o.q;
import com.google.android.material.a;
import com.google.android.material.internal.j;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class c extends ViewGroup implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f8361a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f8362b = {-16842910};
    private g A;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q f8363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8364d;
    private final int e;
    private final int f;
    private final int g;
    private final int h;
    private final View.OnClickListener i;
    private final e.a<a> j;
    private boolean k;
    private int l;
    private a[] m;
    private int n;
    private int o;
    private ColorStateList p;
    private int q;
    private ColorStateList r;
    private final ColorStateList s;
    private int t;
    private int u;
    private Drawable v;
    private int w;
    private int[] x;
    private SparseArray<com.google.android.material.b.a> y;
    private d z;

    private boolean a(int i, int i2) {
        if (i == -1) {
            if (i2 > 3) {
                return true;
            }
        } else if (i == 0) {
            return true;
        }
        return false;
    }

    private boolean c(int i) {
        return i != -1;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public c(Context context) {
        this(context, null);
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.j = new e.c(5);
        this.n = 0;
        this.o = 0;
        this.y = new SparseArray<>(5);
        Resources resources = getResources();
        this.f8364d = resources.getDimensionPixelSize(a.d.f);
        this.e = resources.getDimensionPixelSize(a.d.g);
        this.f = resources.getDimensionPixelSize(a.d.f8206b);
        this.g = resources.getDimensionPixelSize(a.d.f8207c);
        this.h = resources.getDimensionPixelSize(a.d.f8208d);
        this.s = a(R.attr.textColorSecondary);
        androidx.o.b bVar = new androidx.o.b();
        this.f8363c = bVar;
        bVar.a(0);
        bVar.a(115L);
        bVar.a(new androidx.g.a.a.b());
        bVar.a(new j());
        this.i = new View.OnClickListener() { // from class: com.google.android.material.bottomnavigation.c.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                i itemData = ((a) view).getItemData();
                if (c.this.A.a(itemData, c.this.z, 0)) {
                    return;
                }
                itemData.setChecked(true);
            }
        };
        this.x = new int[5];
        v.b((View) this, 1);
    }

    @Override // androidx.appcompat.view.menu.n
    public void a(g gVar) {
        this.A = gVar;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = this.A.j().size();
        int childCount = getChildCount();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.h, 1073741824);
        if (a(this.l, size2) && this.k) {
            View childAt = getChildAt(this.o);
            int iMax = this.g;
            if (childAt.getVisibility() != 8) {
                childAt.measure(View.MeasureSpec.makeMeasureSpec(this.f, Integer.MIN_VALUE), iMakeMeasureSpec);
                iMax = Math.max(iMax, childAt.getMeasuredWidth());
            }
            int i3 = size2 - (childAt.getVisibility() != 8 ? 1 : 0);
            int iMin = Math.min(size - (this.e * i3), Math.min(iMax, this.f));
            int i4 = size - iMin;
            int iMin2 = Math.min(i4 / (i3 == 0 ? 1 : i3), this.f8364d);
            int i5 = i4 - (i3 * iMin2);
            int i6 = 0;
            while (i6 < childCount) {
                if (getChildAt(i6).getVisibility() != 8) {
                    int[] iArr = this.x;
                    iArr[i6] = i6 == this.o ? iMin : iMin2;
                    if (i5 > 0) {
                        iArr[i6] = iArr[i6] + 1;
                        i5--;
                    }
                } else {
                    this.x[i6] = 0;
                }
                i6++;
            }
        } else {
            int iMin3 = Math.min(size / (size2 == 0 ? 1 : size2), this.f);
            int i7 = size - (size2 * iMin3);
            for (int i8 = 0; i8 < childCount; i8++) {
                if (getChildAt(i8).getVisibility() != 8) {
                    int[] iArr2 = this.x;
                    iArr2[i8] = iMin3;
                    if (i7 > 0) {
                        iArr2[i8] = iArr2[i8] + 1;
                        i7--;
                    }
                } else {
                    this.x[i8] = 0;
                }
            }
        }
        int measuredWidth = 0;
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2.getVisibility() != 8) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec(this.x[i9], 1073741824), iMakeMeasureSpec);
                childAt2.getLayoutParams().width = childAt2.getMeasuredWidth();
                measuredWidth += childAt2.getMeasuredWidth();
            }
        }
        setMeasuredDimension(View.resolveSizeAndState(measuredWidth, View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), 0), View.resolveSizeAndState(this.h, iMakeMeasureSpec, 0));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int measuredWidth = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                if (v.g(this) == 1) {
                    int i8 = i5 - measuredWidth;
                    childAt.layout(i8 - childAt.getMeasuredWidth(), 0, i8, i6);
                } else {
                    childAt.layout(measuredWidth, 0, childAt.getMeasuredWidth() + measuredWidth, i6);
                }
                measuredWidth += childAt.getMeasuredWidth();
            }
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        androidx.core.g.a.c.a(accessibilityNodeInfo).a(c.b.a(1, this.A.j().size(), false, 1));
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.p = colorStateList;
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.setIconTintList(colorStateList);
            }
        }
    }

    public ColorStateList getIconTintList() {
        return this.p;
    }

    public void setItemIconSize(int i) {
        this.q = i;
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.setIconSize(i);
            }
        }
    }

    public int getItemIconSize() {
        return this.q;
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.r = colorStateList;
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.setTextColor(colorStateList);
            }
        }
    }

    public ColorStateList getItemTextColor() {
        return this.r;
    }

    public void setItemTextAppearanceInactive(int i) {
        this.t = i;
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.setTextAppearanceInactive(i);
                ColorStateList colorStateList = this.r;
                if (colorStateList != null) {
                    aVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public int getItemTextAppearanceInactive() {
        return this.t;
    }

    public void setItemTextAppearanceActive(int i) {
        this.u = i;
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.setTextAppearanceActive(i);
                ColorStateList colorStateList = this.r;
                if (colorStateList != null) {
                    aVar.setTextColor(colorStateList);
                }
            }
        }
    }

    public int getItemTextAppearanceActive() {
        return this.u;
    }

    public void setItemBackgroundRes(int i) {
        this.w = i;
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.setItemBackground(i);
            }
        }
    }

    @Deprecated
    public int getItemBackgroundRes() {
        return this.w;
    }

    public void setItemBackground(Drawable drawable) {
        this.v = drawable;
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.setItemBackground(drawable);
            }
        }
    }

    public Drawable getItemBackground() {
        a[] aVarArr = this.m;
        if (aVarArr != null && aVarArr.length > 0) {
            return aVarArr[0].getBackground();
        }
        return this.v;
    }

    public void setLabelVisibilityMode(int i) {
        this.l = i;
    }

    public int getLabelVisibilityMode() {
        return this.l;
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        this.k = z;
    }

    public boolean a() {
        return this.k;
    }

    public ColorStateList a(int i) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(i, typedValue, true)) {
            return null;
        }
        ColorStateList colorStateListA = androidx.appcompat.a.a.a.a(getContext(), typedValue.resourceId);
        if (!getContext().getTheme().resolveAttribute(a.C0008a.x, typedValue, true)) {
            return null;
        }
        int i2 = typedValue.data;
        int defaultColor = colorStateListA.getDefaultColor();
        int[] iArr = f8362b;
        return new ColorStateList(new int[][]{iArr, f8361a, EMPTY_STATE_SET}, new int[]{colorStateListA.getColorForState(iArr, defaultColor), i2, defaultColor});
    }

    public void setPresenter(d dVar) {
        this.z = dVar;
    }

    public void b() {
        removeAllViews();
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                if (aVar != null) {
                    this.j.a(aVar);
                    aVar.b();
                }
            }
        }
        if (this.A.size() == 0) {
            this.n = 0;
            this.o = 0;
            this.m = null;
            return;
        }
        d();
        this.m = new a[this.A.size()];
        boolean zA = a(this.l, this.A.j().size());
        for (int i = 0; i < this.A.size(); i++) {
            this.z.b(true);
            this.A.getItem(i).setCheckable(true);
            this.z.b(false);
            a newItem = getNewItem();
            this.m[i] = newItem;
            newItem.setIconTintList(this.p);
            newItem.setIconSize(this.q);
            newItem.setTextColor(this.s);
            newItem.setTextAppearanceInactive(this.t);
            newItem.setTextAppearanceActive(this.u);
            newItem.setTextColor(this.r);
            Drawable drawable = this.v;
            if (drawable != null) {
                newItem.setItemBackground(drawable);
            } else {
                newItem.setItemBackground(this.w);
            }
            newItem.setShifting(zA);
            newItem.setLabelVisibilityMode(this.l);
            newItem.a((i) this.A.getItem(i), 0);
            newItem.setItemPosition(i);
            newItem.setOnClickListener(this.i);
            if (this.n != 0 && this.A.getItem(i).getItemId() == this.n) {
                this.o = i;
            }
            setBadgeIfNeeded(newItem);
            addView(newItem);
        }
        int iMin = Math.min(this.A.size() - 1, this.o);
        this.o = iMin;
        this.A.getItem(iMin).setChecked(true);
    }

    public void c() {
        g gVar = this.A;
        if (gVar == null || this.m == null) {
            return;
        }
        int size = gVar.size();
        if (size != this.m.length) {
            b();
            return;
        }
        int i = this.n;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.A.getItem(i2);
            if (item.isChecked()) {
                this.n = item.getItemId();
                this.o = i2;
            }
        }
        if (i != this.n) {
            o.a(this, this.f8363c);
        }
        boolean zA = a(this.l, this.A.j().size());
        for (int i3 = 0; i3 < size; i3++) {
            this.z.b(true);
            this.m[i3].setLabelVisibilityMode(this.l);
            this.m[i3].setShifting(zA);
            this.m[i3].a((i) this.A.getItem(i3), 0);
            this.z.b(false);
        }
    }

    private a getNewItem() {
        a aVarA = this.j.a();
        return aVarA == null ? new a(getContext()) : aVarA;
    }

    public int getSelectedItemId() {
        return this.n;
    }

    void b(int i) {
        int size = this.A.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = this.A.getItem(i2);
            if (i == item.getItemId()) {
                this.n = i;
                this.o = i2;
                item.setChecked(true);
                return;
            }
        }
    }

    SparseArray<com.google.android.material.b.a> getBadgeDrawables() {
        return this.y;
    }

    void setBadgeDrawables(SparseArray<com.google.android.material.b.a> sparseArray) {
        this.y = sparseArray;
        a[] aVarArr = this.m;
        if (aVarArr != null) {
            for (a aVar : aVarArr) {
                aVar.setBadge(sparseArray.get(aVar.getId()));
            }
        }
    }

    private void setBadgeIfNeeded(a aVar) {
        com.google.android.material.b.a aVar2;
        int id2 = aVar.getId();
        if (c(id2) && (aVar2 = this.y.get(id2)) != null) {
            aVar.setBadge(aVar2);
        }
    }

    private void d() {
        HashSet hashSet = new HashSet();
        for (int i = 0; i < this.A.size(); i++) {
            hashSet.add(Integer.valueOf(this.A.getItem(i).getItemId()));
        }
        for (int i2 = 0; i2 < this.y.size(); i2++) {
            int iKeyAt = this.y.keyAt(i2);
            if (!hashSet.contains(Integer.valueOf(iKeyAt))) {
                this.y.delete(iKeyAt);
            }
        }
    }
}
