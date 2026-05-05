package com.google.android.material.bottomnavigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.view.menu.g;
import androidx.appcompat.widget.as;
import androidx.core.g.ad;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;
import com.google.android.material.q.h;

/* JADX INFO: loaded from: classes.dex */
public class BottomNavigationView extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f8349b = a.k.g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final com.google.android.material.bottomnavigation.c f8350a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f8351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f8352d;
    private ColorStateList e;
    private MenuInflater f;
    private b g;
    private a h;

    public interface a {
        void a(MenuItem menuItem);
    }

    public interface b {
        boolean a(MenuItem menuItem);
    }

    public int getMaxItemCount() {
        return 5;
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.f8200d);
    }

    public BottomNavigationView(Context context, AttributeSet attributeSet, int i) {
        super(com.google.android.material.theme.a.a.a(context, attributeSet, i, f8349b), attributeSet, i);
        d dVar = new d();
        this.f8352d = dVar;
        Context context2 = getContext();
        g bVar = new com.google.android.material.bottomnavigation.b(context2);
        this.f8351c = bVar;
        com.google.android.material.bottomnavigation.c cVar = new com.google.android.material.bottomnavigation.c(context2);
        this.f8350a = cVar;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        cVar.setLayoutParams(layoutParams);
        dVar.a(cVar);
        dVar.a(1);
        cVar.setPresenter(dVar);
        bVar.a(dVar);
        dVar.a(getContext(), bVar);
        as asVarB = k.b(context2, attributeSet, a.l.O, i, a.k.g, a.l.X, a.l.W);
        if (asVarB.g(a.l.U)) {
            cVar.setIconTintList(asVarB.e(a.l.U));
        } else {
            cVar.setIconTintList(cVar.a(R.attr.textColorSecondary));
        }
        setItemIconSize(asVarB.e(a.l.T, getResources().getDimensionPixelSize(a.d.e)));
        if (asVarB.g(a.l.X)) {
            setItemTextAppearanceInactive(asVarB.g(a.l.X, 0));
        }
        if (asVarB.g(a.l.W)) {
            setItemTextAppearanceActive(asVarB.g(a.l.W, 0));
        }
        if (asVarB.g(a.l.Y)) {
            setItemTextColor(asVarB.e(a.l.Y));
        }
        if (getBackground() == null || (getBackground() instanceof ColorDrawable)) {
            v.a(this, a(context2));
        }
        if (asVarB.g(a.l.Q)) {
            v.b(this, asVarB.e(a.l.Q, 0));
        }
        androidx.core.graphics.drawable.a.a(getBackground().mutate(), com.google.android.material.n.c.a(context2, asVarB, a.l.P));
        setLabelVisibilityMode(asVarB.c(a.l.Z, -1));
        setItemHorizontalTranslationEnabled(asVarB.a(a.l.S, true));
        int iG = asVarB.g(a.l.R, 0);
        if (iG != 0) {
            cVar.setItemBackgroundRes(iG);
        } else {
            setItemRippleColor(com.google.android.material.n.c.a(context2, asVarB, a.l.V));
        }
        if (asVarB.g(a.l.aa)) {
            a(asVarB.g(a.l.aa, 0));
        }
        asVarB.b();
        addView(cVar, layoutParams);
        if (Build.VERSION.SDK_INT < 21) {
            b(context2);
        }
        bVar.a(new g.a() { // from class: com.google.android.material.bottomnavigation.BottomNavigationView.1
            @Override // androidx.appcompat.view.menu.g.a
            public void a(g gVar) {
            }

            @Override // androidx.appcompat.view.menu.g.a
            public boolean a(g gVar, MenuItem menuItem) {
                if (BottomNavigationView.this.h == null || menuItem.getItemId() != BottomNavigationView.this.getSelectedItemId()) {
                    return (BottomNavigationView.this.g == null || BottomNavigationView.this.g.a(menuItem)) ? false : true;
                }
                BottomNavigationView.this.h.a(menuItem);
                return true;
            }
        });
        a();
    }

    private void a() {
        l.a(this, new l.a() { // from class: com.google.android.material.bottomnavigation.BottomNavigationView.2
            @Override // com.google.android.material.internal.l.a
            public ad a(View view, ad adVar, l.b bVar) {
                bVar.f8641d += adVar.d();
                bVar.a(view);
                return adVar;
            }
        });
    }

    private com.google.android.material.q.g a(Context context) {
        com.google.android.material.q.g gVar = new com.google.android.material.q.g();
        Drawable background = getBackground();
        if (background instanceof ColorDrawable) {
            gVar.g(ColorStateList.valueOf(((ColorDrawable) background).getColor()));
        }
        gVar.a(context);
        return gVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.a(this);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        h.a(this, f);
    }

    public void setOnNavigationItemSelectedListener(b bVar) {
        this.g = bVar;
    }

    public void setOnNavigationItemReselectedListener(a aVar) {
        this.h = aVar;
    }

    public Menu getMenu() {
        return this.f8351c;
    }

    public void a(int i) {
        this.f8352d.b(true);
        getMenuInflater().inflate(i, this.f8351c);
        this.f8352d.b(false);
        this.f8352d.a(true);
    }

    public ColorStateList getItemIconTintList() {
        return this.f8350a.getIconTintList();
    }

    public void setItemIconTintList(ColorStateList colorStateList) {
        this.f8350a.setIconTintList(colorStateList);
    }

    public void setItemIconSize(int i) {
        this.f8350a.setItemIconSize(i);
    }

    public void setItemIconSizeRes(int i) {
        setItemIconSize(getResources().getDimensionPixelSize(i));
    }

    public int getItemIconSize() {
        return this.f8350a.getItemIconSize();
    }

    public ColorStateList getItemTextColor() {
        return this.f8350a.getItemTextColor();
    }

    public void setItemTextColor(ColorStateList colorStateList) {
        this.f8350a.setItemTextColor(colorStateList);
    }

    @Deprecated
    public int getItemBackgroundResource() {
        return this.f8350a.getItemBackgroundRes();
    }

    public void setItemBackgroundResource(int i) {
        this.f8350a.setItemBackgroundRes(i);
        this.e = null;
    }

    public Drawable getItemBackground() {
        return this.f8350a.getItemBackground();
    }

    public void setItemBackground(Drawable drawable) {
        this.f8350a.setItemBackground(drawable);
        this.e = null;
    }

    public ColorStateList getItemRippleColor() {
        return this.e;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        if (this.e == colorStateList) {
            if (colorStateList != null || this.f8350a.getItemBackground() == null) {
                return;
            }
            this.f8350a.setItemBackground(null);
            return;
        }
        this.e = colorStateList;
        if (colorStateList == null) {
            this.f8350a.setItemBackground(null);
            return;
        }
        ColorStateList colorStateListA = com.google.android.material.o.b.a(colorStateList);
        if (Build.VERSION.SDK_INT >= 21) {
            this.f8350a.setItemBackground(new RippleDrawable(colorStateListA, null, null));
            return;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(1.0E-5f);
        Drawable drawableG = androidx.core.graphics.drawable.a.g(gradientDrawable);
        androidx.core.graphics.drawable.a.a(drawableG, colorStateListA);
        this.f8350a.setItemBackground(drawableG);
    }

    public int getSelectedItemId() {
        return this.f8350a.getSelectedItemId();
    }

    public void setSelectedItemId(int i) {
        MenuItem menuItemFindItem = this.f8351c.findItem(i);
        if (menuItemFindItem == null || this.f8351c.a(menuItemFindItem, this.f8352d, 0)) {
            return;
        }
        menuItemFindItem.setChecked(true);
    }

    public void setLabelVisibilityMode(int i) {
        if (this.f8350a.getLabelVisibilityMode() != i) {
            this.f8350a.setLabelVisibilityMode(i);
            this.f8352d.a(false);
        }
    }

    public int getLabelVisibilityMode() {
        return this.f8350a.getLabelVisibilityMode();
    }

    public void setItemTextAppearanceInactive(int i) {
        this.f8350a.setItemTextAppearanceInactive(i);
    }

    public int getItemTextAppearanceInactive() {
        return this.f8350a.getItemTextAppearanceInactive();
    }

    public void setItemTextAppearanceActive(int i) {
        this.f8350a.setItemTextAppearanceActive(i);
    }

    public int getItemTextAppearanceActive() {
        return this.f8350a.getItemTextAppearanceActive();
    }

    public void setItemHorizontalTranslationEnabled(boolean z) {
        if (this.f8350a.a() != z) {
            this.f8350a.setItemHorizontalTranslationEnabled(z);
            this.f8352d.a(false);
        }
    }

    private void b(Context context) {
        View view = new View(context);
        view.setBackgroundColor(androidx.core.content.a.c(context, a.c.f8201a));
        view.setLayoutParams(new FrameLayout.LayoutParams(-1, getResources().getDimensionPixelSize(a.d.i)));
        addView(view);
    }

    private MenuInflater getMenuInflater() {
        if (this.f == null) {
            this.f = new androidx.appcompat.view.g(getContext());
        }
        return this.f;
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f8355a = new Bundle();
        this.f8351c.a(cVar.f8355a);
        return cVar;
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.a());
        this.f8351c.b(cVar.f8355a);
    }

    static class c extends androidx.e.a.a {
        public static final Parcelable.Creator<c> CREATOR = new Parcelable.ClassLoaderCreator<c>() { // from class: com.google.android.material.bottomnavigation.BottomNavigationView.c.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i) {
                return new c[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Bundle f8355a;

        public c(Parcelable parcelable) {
            super(parcelable);
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            a(parcel, classLoader == null ? getClass().getClassLoader() : classLoader);
        }

        @Override // androidx.e.a.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeBundle(this.f8355a);
        }

        private void a(Parcel parcel, ClassLoader classLoader) {
            this.f8355a = parcel.readBundle(classLoader);
        }
    }
}
