package com.google.android.material.bottomnavigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.i;
import androidx.appcompat.view.menu.n;
import androidx.appcompat.widget.au;
import androidx.core.g.a.c;
import androidx.core.g.t;
import androidx.core.g.v;
import com.google.android.material.a;

/* JADX INFO: loaded from: classes.dex */
public class a extends FrameLayout implements n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f8356a = {R.attr.state_checked};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f8357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f8358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f8359d;
    private float e;
    private int f;
    private boolean g;
    private ImageView h;
    private final TextView i;
    private final TextView j;
    private int k;
    private i l;
    private ColorStateList m;
    private Drawable n;
    private Drawable o;
    private com.google.android.material.b.a p;

    @Override // androidx.appcompat.view.menu.n.a
    public boolean a() {
        return false;
    }

    public a(Context context) {
        this(context, null);
    }

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.k = -1;
        Resources resources = getResources();
        LayoutInflater.from(context).inflate(a.h.f8219a, (ViewGroup) this, true);
        setBackgroundResource(a.e.f8209a);
        this.f8357b = resources.getDimensionPixelSize(a.d.h);
        this.h = (ImageView) findViewById(a.f.g);
        TextView textView = (TextView) findViewById(a.f.A);
        this.i = textView;
        TextView textView2 = (TextView) findViewById(a.f.h);
        this.j = textView2;
        v.b((View) textView, 2);
        v.b((View) textView2, 2);
        setFocusable(true);
        a(textView.getTextSize(), textView2.getTextSize());
        ImageView imageView = this.h;
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.google.android.material.bottomnavigation.a.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                    if (a.this.h.getVisibility() == 0) {
                        a aVar = a.this;
                        aVar.a(aVar.h);
                    }
                }
            });
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public void a(i iVar, int i) {
        CharSequence title;
        this.l = iVar;
        setCheckable(iVar.isCheckable());
        setChecked(iVar.isChecked());
        setEnabled(iVar.isEnabled());
        setIcon(iVar.getIcon());
        setTitle(iVar.getTitle());
        setId(iVar.getItemId());
        if (!TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(iVar.getContentDescription());
        }
        if (!TextUtils.isEmpty(iVar.getTooltipText())) {
            title = iVar.getTooltipText();
        } else {
            title = iVar.getTitle();
        }
        au.a(this, title);
        setVisibility(iVar.isVisible() ? 0 : 8);
    }

    public void setItemPosition(int i) {
        this.k = i;
    }

    public int getItemPosition() {
        return this.k;
    }

    public void setShifting(boolean z) {
        if (this.g != z) {
            this.g = z;
            i iVar = this.l;
            if (iVar != null) {
                setChecked(iVar.isChecked());
            }
        }
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f != i) {
            this.f = i;
            i iVar = this.l;
            if (iVar != null) {
                setChecked(iVar.isChecked());
            }
        }
    }

    @Override // androidx.appcompat.view.menu.n.a
    public i getItemData() {
        return this.l;
    }

    public void setTitle(CharSequence charSequence) {
        this.i.setText(charSequence);
        this.j.setText(charSequence);
        i iVar = this.l;
        if (iVar == null || TextUtils.isEmpty(iVar.getContentDescription())) {
            setContentDescription(charSequence);
        }
        i iVar2 = this.l;
        if (iVar2 != null && !TextUtils.isEmpty(iVar2.getTooltipText())) {
            charSequence = this.l.getTooltipText();
        }
        au.a(this, charSequence);
    }

    public void setCheckable(boolean z) {
        refreshDrawableState();
    }

    public void setChecked(boolean z) {
        this.j.setPivotX(r0.getWidth() / 2);
        this.j.setPivotY(r0.getBaseline());
        this.i.setPivotX(r0.getWidth() / 2);
        this.i.setPivotY(r0.getBaseline());
        int i = this.f;
        if (i != -1) {
            if (i == 0) {
                if (z) {
                    a(this.h, this.f8357b, 49);
                    a(this.j, 1.0f, 1.0f, 0);
                } else {
                    a(this.h, this.f8357b, 17);
                    a(this.j, 0.5f, 0.5f, 4);
                }
                this.i.setVisibility(4);
            } else if (i != 1) {
                if (i == 2) {
                    a(this.h, this.f8357b, 17);
                    this.j.setVisibility(8);
                    this.i.setVisibility(8);
                }
            } else if (z) {
                a(this.h, (int) (this.f8357b + this.f8358c), 49);
                a(this.j, 1.0f, 1.0f, 0);
                TextView textView = this.i;
                float f = this.f8359d;
                a(textView, f, f, 4);
            } else {
                a(this.h, this.f8357b, 49);
                TextView textView2 = this.j;
                float f2 = this.e;
                a(textView2, f2, f2, 4);
                a(this.i, 1.0f, 1.0f, 0);
            }
        } else if (this.g) {
            if (z) {
                a(this.h, this.f8357b, 49);
                a(this.j, 1.0f, 1.0f, 0);
            } else {
                a(this.h, this.f8357b, 17);
                a(this.j, 0.5f, 0.5f, 4);
            }
            this.i.setVisibility(4);
        } else if (z) {
            a(this.h, (int) (this.f8357b + this.f8358c), 49);
            a(this.j, 1.0f, 1.0f, 0);
            TextView textView3 = this.i;
            float f3 = this.f8359d;
            a(textView3, f3, f3, 4);
        } else {
            a(this.h, this.f8357b, 49);
            TextView textView4 = this.j;
            float f4 = this.e;
            a(textView4, f4, f4, 4);
            a(this.i, 1.0f, 1.0f, 0);
        }
        refreshDrawableState();
        setSelected(z);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        com.google.android.material.b.a aVar = this.p;
        if (aVar != null && aVar.isVisible()) {
            CharSequence title = this.l.getTitle();
            if (!TextUtils.isEmpty(this.l.getContentDescription())) {
                title = this.l.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.p.f()));
        }
        androidx.core.g.a.c cVarA = androidx.core.g.a.c.a(accessibilityNodeInfo);
        cVarA.b(c.C0046c.a(0, 1, getItemPosition(), 1, false, isSelected()));
        if (isSelected()) {
            cVarA.g(false);
            cVarA.b(c.a.e);
        }
        cVarA.i(getResources().getString(a.j.g));
    }

    private void a(View view, int i, int i2) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i;
        layoutParams.gravity = i2;
        view.setLayoutParams(layoutParams);
    }

    private void a(View view, float f, float f2, int i) {
        view.setScaleX(f);
        view.setScaleY(f2);
        view.setVisibility(i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.i.setEnabled(z);
        this.j.setEnabled(z);
        this.h.setEnabled(z);
        if (z) {
            v.a(this, t.a(getContext(), 1002));
        } else {
            v.a(this, (t) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        i iVar = this.l;
        if (iVar != null && iVar.isCheckable() && this.l.isChecked()) {
            mergeDrawableStates(iArrOnCreateDrawableState, f8356a);
        }
        return iArrOnCreateDrawableState;
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.n) {
            return;
        }
        this.n = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = androidx.core.graphics.drawable.a.g(drawable).mutate();
            this.o = drawable;
            ColorStateList colorStateList = this.m;
            if (colorStateList != null) {
                androidx.core.graphics.drawable.a.a(drawable, colorStateList);
            }
        }
        this.h.setImageDrawable(drawable);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.m = colorStateList;
        if (this.l == null || (drawable = this.o) == null) {
            return;
        }
        androidx.core.graphics.drawable.a.a(drawable, colorStateList);
        this.o.invalidateSelf();
    }

    public void setIconSize(int i) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.h.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.h.setLayoutParams(layoutParams);
    }

    public void setTextAppearanceInactive(int i) {
        androidx.core.widget.i.a(this.i, i);
        a(this.i.getTextSize(), this.j.getTextSize());
    }

    public void setTextAppearanceActive(int i) {
        androidx.core.widget.i.a(this.j, i);
        a(this.i.getTextSize(), this.j.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.i.setTextColor(colorStateList);
            this.j.setTextColor(colorStateList);
        }
    }

    private void a(float f, float f2) {
        this.f8358c = f - f2;
        this.f8359d = (f2 * 1.0f) / f;
        this.e = (f * 1.0f) / f2;
    }

    public void setItemBackground(int i) {
        setItemBackground(i == 0 ? null : androidx.core.content.a.a(getContext(), i));
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        v.a(this, drawable);
    }

    void setBadge(com.google.android.material.b.a aVar) {
        this.p = aVar;
        ImageView imageView = this.h;
        if (imageView != null) {
            b(imageView);
        }
    }

    com.google.android.material.b.a getBadge() {
        return this.p;
    }

    void b() {
        c(this.h);
    }

    private boolean c() {
        return this.p != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(View view) {
        if (c()) {
            com.google.android.material.b.b.c(this.p, view, d(view));
        }
    }

    private void b(View view) {
        if (c() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            com.google.android.material.b.b.a(this.p, view, d(view));
        }
    }

    private void c(View view) {
        if (c()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.b.b.b(this.p, view, d(view));
            }
            this.p = null;
        }
    }

    private FrameLayout d(View view) {
        if (view == this.h && com.google.android.material.b.b.f8308a) {
            return (FrameLayout) this.h.getParent();
        }
        return null;
    }
}
