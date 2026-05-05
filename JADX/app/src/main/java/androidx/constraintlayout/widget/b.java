package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.a.a.j;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.f;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int[] f1795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f1796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f1797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected j f1798d;
    protected boolean e;
    private String f;

    public void b(ConstraintLayout constraintLayout) {
    }

    public void c(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    public b(Context context) {
        super(context);
        this.f1795a = new int[32];
        this.e = false;
        this.f1797c = context;
        a((AttributeSet) null);
    }

    protected void a(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, f.b.f1810a);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == f.b.j) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f = string;
                    setIds(string);
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f1795a, this.f1796b);
    }

    public void setReferencedIds(int[] iArr) {
        this.f1796b = 0;
        for (int i : iArr) {
            setTag(i, null);
        }
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        int i2 = this.f1796b + 1;
        int[] iArr = this.f1795a;
        if (i2 > iArr.length) {
            this.f1795a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f1795a;
        int i3 = this.f1796b;
        iArr2[i3] = i;
        this.f1796b = i3 + 1;
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        if (this.e) {
            super.onMeasure(i, i2);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    public void a() {
        if (this.f1798d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.a) {
            ((ConstraintLayout.a) layoutParams).al = this.f1798d;
        }
    }

    private void a(String str) {
        int iIntValue;
        Object objA;
        if (str == null || this.f1797c == null) {
            return;
        }
        String strTrim = str.trim();
        try {
            iIntValue = f.a.class.getField(strTrim).getInt(null);
        } catch (Exception unused) {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            iIntValue = this.f1797c.getResources().getIdentifier(strTrim, "id", this.f1797c.getPackageName());
        }
        if (iIntValue == 0 && isInEditMode() && (getParent() instanceof ConstraintLayout) && (objA = ((ConstraintLayout) getParent()).a(0, strTrim)) != null && (objA instanceof Integer)) {
            iIntValue = ((Integer) objA).intValue();
        }
        if (iIntValue != 0) {
            setTag(iIntValue, null);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    private void setIds(String str) {
        if (str == null) {
            return;
        }
        int i = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i);
            if (iIndexOf == -1) {
                a(str.substring(i));
                return;
            } else {
                a(str.substring(i, iIndexOf));
                i = iIndexOf + 1;
            }
        }
    }

    public void a(ConstraintLayout constraintLayout) {
        if (isInEditMode()) {
            setIds(this.f);
        }
        j jVar = this.f1798d;
        if (jVar == null) {
            return;
        }
        jVar.J();
        for (int i = 0; i < this.f1796b; i++) {
            View viewA = constraintLayout.a(this.f1795a[i]);
            if (viewA != null) {
                this.f1798d.b(constraintLayout.a(viewA));
            }
        }
    }
}
