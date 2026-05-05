package com.google.android.material.m;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.o;
import androidx.core.widget.c;
import com.google.android.material.a;
import com.google.android.material.internal.k;

/* JADX INFO: loaded from: classes.dex */
public class a extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f8650a = a.k.t;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f8651b = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ColorStateList f8652c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8653d;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, a.b.x);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet, int i) {
        int i2 = f8650a;
        super(com.google.android.material.theme.a.a.a(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayA = k.a(context2, attributeSet, a.l.df, i, i2, new int[0]);
        if (typedArrayA.hasValue(a.l.dg)) {
            c.a(this, com.google.android.material.n.c.a(context2, typedArrayA, a.l.dg));
        }
        this.f8653d = typedArrayA.getBoolean(a.l.dh, false);
        typedArrayA.recycle();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f8653d && c.a(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f8653d = z;
        if (z) {
            c.a(this, getMaterialThemeColorsTintList());
        } else {
            c.a(this, (ColorStateList) null);
        }
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f8652c == null) {
            int iA = com.google.android.material.g.a.a(this, a.b.j);
            int iA2 = com.google.android.material.g.a.a(this, a.b.l);
            int iA3 = com.google.android.material.g.a.a(this, a.b.o);
            int[][] iArr = f8651b;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = com.google.android.material.g.a.a(iA3, iA, 1.0f);
            iArr2[1] = com.google.android.material.g.a.a(iA3, iA2, 0.54f);
            iArr2[2] = com.google.android.material.g.a.a(iA3, iA2, 0.38f);
            iArr2[3] = com.google.android.material.g.a.a(iA3, iA2, 0.38f);
            this.f8652c = new ColorStateList(iArr, iArr2);
        }
        return this.f8652c;
    }
}
