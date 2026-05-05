package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.f;

/* JADX INFO: loaded from: classes.dex */
public class d extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    c f1806a;

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    public static class a extends ConstraintLayout.a {
        public float an;
        public boolean ao;
        public float ap;
        public float aq;
        public float ar;
        public float as;
        public float at;
        public float au;
        public float av;
        public float aw;
        public float ax;
        public float ay;
        public float az;

        public a(int i, int i2) {
            super(i, i2);
            this.an = 1.0f;
            this.ao = false;
            this.ap = 0.0f;
            this.aq = 0.0f;
            this.ar = 0.0f;
            this.as = 0.0f;
            this.at = 1.0f;
            this.au = 1.0f;
            this.av = 0.0f;
            this.aw = 0.0f;
            this.ax = 0.0f;
            this.ay = 0.0f;
            this.az = 0.0f;
        }

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.an = 1.0f;
            this.ao = false;
            this.ap = 0.0f;
            this.aq = 0.0f;
            this.ar = 0.0f;
            this.as = 0.0f;
            this.at = 1.0f;
            this.au = 1.0f;
            this.av = 0.0f;
            this.aw = 0.0f;
            this.ax = 0.0f;
            this.ay = 0.0f;
            this.az = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f.b.aj);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == f.b.at) {
                    this.an = typedArrayObtainStyledAttributes.getFloat(index, this.an);
                } else if (index == f.b.aG) {
                    this.ap = typedArrayObtainStyledAttributes.getFloat(index, this.ap);
                    this.ao = true;
                } else if (index == f.b.aB) {
                    this.ar = typedArrayObtainStyledAttributes.getFloat(index, this.ar);
                } else if (index == f.b.aC) {
                    this.as = typedArrayObtainStyledAttributes.getFloat(index, this.as);
                } else if (index == f.b.aA) {
                    this.aq = typedArrayObtainStyledAttributes.getFloat(index, this.aq);
                } else if (index == f.b.ay) {
                    this.at = typedArrayObtainStyledAttributes.getFloat(index, this.at);
                } else if (index == f.b.az) {
                    this.au = typedArrayObtainStyledAttributes.getFloat(index, this.au);
                } else if (index == f.b.au) {
                    this.av = typedArrayObtainStyledAttributes.getFloat(index, this.av);
                } else if (index == f.b.av) {
                    this.aw = typedArrayObtainStyledAttributes.getFloat(index, this.aw);
                } else if (index == f.b.aw) {
                    this.ax = typedArrayObtainStyledAttributes.getFloat(index, this.ax);
                } else if (index == f.b.ax) {
                    this.ay = typedArrayObtainStyledAttributes.getFloat(index, this.ay);
                } else if (index == f.b.aF) {
                    this.ax = typedArrayObtainStyledAttributes.getFloat(index, this.az);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a generateDefaultLayoutParams() {
        return new a(-2, -2);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.a(layoutParams);
    }

    public c getConstraintSet() {
        if (this.f1806a == null) {
            this.f1806a = new c();
        }
        this.f1806a.a(this);
        return this.f1806a;
    }
}
