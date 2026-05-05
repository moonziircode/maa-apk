package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.google.android.material.a;
import com.google.android.material.n.b;
import com.google.android.material.n.c;
import com.google.android.material.theme.a.a;

/* JADX INFO: loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        int iA;
        super(a.a(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        if (a(context2)) {
            Resources.Theme theme = context2.getTheme();
            if (a(context2, theme, attributeSet, i, i2) || (iA = a(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            a(theme, iA);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (a(context)) {
            a(context.getTheme(), i);
        }
    }

    private void a(Resources.Theme theme, int i) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i, a.l.dl);
        int iA = a(getContext(), typedArrayObtainStyledAttributes, a.l.dm, a.l.dn);
        typedArrayObtainStyledAttributes.recycle();
        if (iA >= 0) {
            setLineHeight(iA);
        }
    }

    private static boolean a(Context context) {
        return b.a(context, a.b.I, true);
    }

    private static int a(Context context, TypedArray typedArray, int... iArr) {
        int iA = -1;
        for (int i = 0; i < iArr.length && iA < 0; i++) {
            iA = c.a(context, typedArray, iArr[i], -1);
        }
        return iA;
    }

    private static boolean a(Context context, Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, a.l.f3do, i, i2);
        int iA = a(context, typedArrayObtainStyledAttributes, a.l.dq, a.l.dr);
        typedArrayObtainStyledAttributes.recycle();
        return iA != -1;
    }

    private static int a(Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, a.l.f3do, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(a.l.dp, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }
}
