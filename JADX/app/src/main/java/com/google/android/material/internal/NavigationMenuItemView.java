package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import androidx.appcompat.a;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.au;
import androidx.core.g.v;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.a;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends d implements n.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[] f8594d = {R.attr.state_checked};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f8595c;
    private int e;
    private boolean f;
    private final CheckedTextView g;
    private FrameLayout h;
    private androidx.appcompat.view.menu.i i;
    private ColorStateList j;
    private boolean k;
    private Drawable l;
    private final androidx.core.g.a m;

    @Override // androidx.appcompat.view.menu.n.a
    public boolean a() {
        return false;
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        androidx.core.g.a aVar = new androidx.core.g.a() { // from class: com.google.android.material.internal.NavigationMenuItemView.1
            @Override // androidx.core.g.a
            public void a(View view, androidx.core.g.a.c cVar) {
                super.a(view, cVar);
                cVar.a(NavigationMenuItemView.this.f8595c);
            }
        };
        this.m = aVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(a.h.g, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(a.d.m));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(a.f.f);
        this.g = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        v.a(checkedTextView, aVar);
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(androidx.appcompat.view.menu.i iVar, int i) {
        this.i = iVar;
        if (iVar.getItemId() > 0) {
            setId(iVar.getItemId());
        }
        setVisibility(iVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            v.a(this, d());
        }
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setTitle(iVar.getTitle());
        setIcon(iVar.getIcon());
        setActionView(iVar.getActionView());
        setContentDescription(iVar.getContentDescription());
        au.a(this, iVar.getTooltipText());
        c();
    }

    private boolean b() {
        return this.i.getTitle() == null && this.i.getIcon() == null && this.i.getActionView() != null;
    }

    private void c() {
        if (b()) {
            this.g.setVisibility(8);
            FrameLayout frameLayout = this.h;
            if (frameLayout != null) {
                LinearLayoutCompat.a aVar = (LinearLayoutCompat.a) frameLayout.getLayoutParams();
                aVar.width = -1;
                this.h.setLayoutParams(aVar);
                return;
            }
            return;
        }
        this.g.setVisibility(0);
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 != null) {
            LinearLayoutCompat.a aVar2 = (LinearLayoutCompat.a) frameLayout2.getLayoutParams();
            aVar2.width = -2;
            this.h.setLayoutParams(aVar2);
        }
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.h == null) {
                this.h = (FrameLayout) ((ViewStub) findViewById(a.f.e)).inflate();
            }
            this.h.removeAllViews();
            this.h.addView(view);
        }
    }

    private StateListDrawable d() {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(a.C0008a.v, typedValue, true)) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(f8594d, new ColorDrawable(typedValue.data));
        stateListDrawable.addState(EMPTY_STATE_SET, new ColorDrawable(0));
        return stateListDrawable;
    }

    @Override // androidx.appcompat.view.menu.n.a
    public androidx.appcompat.view.menu.i getItemData() {
        return this.i;
    }

    public void setTitle(CharSequence charSequence) {
        this.g.setText(charSequence);
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
        if (this.f8595c != z) {
            this.f8595c = z;
            this.m.a(this.g, RecyclerView.f.FLAG_MOVED);
        }
    }

    public void setChecked(boolean z) {
        refreshDrawableState();
        this.g.setChecked(z);
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.k) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = androidx.core.graphics.drawable.a.g(drawable).mutate();
                androidx.core.graphics.drawable.a.a(drawable, this.j);
            }
            int i = this.e;
            drawable.setBounds(0, 0, i, i);
        } else if (this.f) {
            if (this.l == null) {
                Drawable drawableA = androidx.core.content.b.f.a(getResources(), a.e.h, getContext().getTheme());
                this.l = drawableA;
                if (drawableA != null) {
                    int i2 = this.e;
                    drawableA.setBounds(0, 0, i2, i2);
                }
            }
            drawable = this.l;
        }
        androidx.core.widget.i.a(this.g, drawable, null, null, null);
    }

    public void setIconSize(int i) {
        this.e = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        androidx.appcompat.view.menu.i iVar = this.i;
        if (iVar != null && iVar.isCheckable() && this.i.isChecked()) {
            mergeDrawableStates(iArrOnCreateDrawableState, f8594d);
        }
        return iArrOnCreateDrawableState;
    }

    void setIconTintList(ColorStateList colorStateList) {
        this.j = colorStateList;
        this.k = colorStateList != null;
        androidx.appcompat.view.menu.i iVar = this.i;
        if (iVar != null) {
            setIcon(iVar.getIcon());
        }
    }

    public void setTextAppearance(int i) {
        androidx.core.widget.i.a(this.g, i);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.g.setTextColor(colorStateList);
    }

    public void setNeedsEmptyIcon(boolean z) {
        this.f = z;
    }

    public void setHorizontalPadding(int i) {
        setPadding(i, 0, i, 0);
    }

    public void setIconPadding(int i) {
        this.g.setCompoundDrawablePadding(i);
    }

    public void setMaxLines(int i) {
        this.g.setMaxLines(i);
    }
}
