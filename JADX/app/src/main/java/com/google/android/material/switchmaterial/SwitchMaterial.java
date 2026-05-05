package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.am;
import com.google.android.material.a;
import com.google.android.material.internal.k;
import com.google.android.material.internal.l;

/* JADX INFO: loaded from: classes.dex */
public class SwitchMaterial extends am {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f8777c = a.k.u;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f8778d = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    private final com.google.android.material.j.a e;
    private ColorStateList f;
    private ColorStateList g;
    private boolean h;

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.G);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i) {
        int i2 = f8777c;
        super(com.google.android.material.theme.a.a.a(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        this.e = new com.google.android.material.j.a(context2);
        TypedArray typedArrayA = k.a(context2, attributeSet, a.l.eg, i, i2, new int[0]);
        this.h = typedArrayA.getBoolean(a.l.eh, false);
        typedArrayA.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.h && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.h && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.h = z;
        if (z) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.f == null) {
            int iA = com.google.android.material.g.a.a(this, a.b.o);
            int iA2 = com.google.android.material.g.a.a(this, a.b.j);
            float dimension = getResources().getDimension(a.d.Q);
            if (this.e.a()) {
                dimension += l.c(this);
            }
            int iA3 = this.e.a(iA, dimension);
            int[][] iArr = f8778d;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = com.google.android.material.g.a.a(iA, iA2, 1.0f);
            iArr2[1] = iA3;
            iArr2[2] = com.google.android.material.g.a.a(iA, iA2, 0.38f);
            iArr2[3] = iA3;
            this.f = new ColorStateList(iArr, iArr2);
        }
        return this.f;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.g == null) {
            int[][] iArr = f8778d;
            int[] iArr2 = new int[iArr.length];
            int iA = com.google.android.material.g.a.a(this, a.b.o);
            int iA2 = com.google.android.material.g.a.a(this, a.b.j);
            int iA3 = com.google.android.material.g.a.a(this, a.b.l);
            iArr2[0] = com.google.android.material.g.a.a(iA, iA2, 0.54f);
            iArr2[1] = com.google.android.material.g.a.a(iA, iA3, 0.32f);
            iArr2[2] = com.google.android.material.g.a.a(iA, iA2, 0.12f);
            iArr2[3] = com.google.android.material.g.a.a(iA, iA3, 0.12f);
            this.g = new ColorStateList(iArr, iArr2);
        }
        return this.g;
    }
}
