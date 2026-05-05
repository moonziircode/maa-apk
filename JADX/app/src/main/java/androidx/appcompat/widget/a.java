package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.a;

/* JADX INFO: loaded from: classes.dex */
abstract class a extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final C0016a f559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Context f560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ActionMenuView f561c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected c f562d;
    protected int e;
    protected androidx.core.g.z f;
    private boolean g;
    private boolean h;

    protected static int a(int i, int i2, boolean z) {
        return z ? i - i2 : i + i2;
    }

    a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f559a = new C0016a();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(a.C0008a.f141a, typedValue, true) && typedValue.resourceId != 0) {
            this.f560b = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f560b = context;
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, a.j.f174a, a.C0008a.f143c, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(a.j.j, 0));
        typedArrayObtainStyledAttributes.recycle();
        c cVar = this.f562d;
        if (cVar != null) {
            cVar.a(configuration);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.g = false;
        }
        if (!this.g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.g = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.g = false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.h = false;
        }
        if (!this.h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.h = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.h = false;
        }
        return true;
    }

    public void setContentHeight(int i) {
        this.e = i;
        requestLayout();
    }

    public int getContentHeight() {
        return this.e;
    }

    public int getAnimatedVisibility() {
        if (this.f != null) {
            return this.f559a.f563a;
        }
        return getVisibility();
    }

    public androidx.core.g.z a(int i, long j) {
        androidx.core.g.z zVar = this.f;
        if (zVar != null) {
            zVar.b();
        }
        if (i == 0) {
            if (getVisibility() != 0) {
                setAlpha(0.0f);
            }
            androidx.core.g.z zVarA = androidx.core.g.v.m(this).a(1.0f);
            zVarA.a(j);
            zVarA.a(this.f559a.a(zVarA, i));
            return zVarA;
        }
        androidx.core.g.z zVarA2 = androidx.core.g.v.m(this).a(0.0f);
        zVarA2.a(j);
        zVarA2.a(this.f559a.a(zVarA2, i));
        return zVarA2;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            androidx.core.g.z zVar = this.f;
            if (zVar != null) {
                zVar.b();
            }
            super.setVisibility(i);
        }
    }

    public boolean a() {
        c cVar = this.f562d;
        if (cVar != null) {
            return cVar.e();
        }
        return false;
    }

    protected int a(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), i2);
        return Math.max(0, (i - view.getMeasuredWidth()) - i3);
    }

    protected int a(View view, int i, int i2, int i3, boolean z) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i4 = i2 + ((i3 - measuredHeight) / 2);
        if (z) {
            view.layout(i - measuredWidth, i4, i, measuredHeight + i4);
        } else {
            view.layout(i, i4, i + measuredWidth, measuredHeight + i4);
        }
        return z ? -measuredWidth : measuredWidth;
    }

    /* JADX INFO: renamed from: androidx.appcompat.widget.a$a, reason: collision with other inner class name */
    protected class C0016a implements androidx.core.g.aa {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f563a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f565c = false;

        protected C0016a() {
        }

        public C0016a a(androidx.core.g.z zVar, int i) {
            a.this.f = zVar;
            this.f563a = i;
            return this;
        }

        @Override // androidx.core.g.aa
        public void a(View view) {
            a.super.setVisibility(0);
            this.f565c = false;
        }

        @Override // androidx.core.g.aa
        public void b(View view) {
            if (this.f565c) {
                return;
            }
            a.this.f = null;
            a.super.setVisibility(this.f563a);
        }

        @Override // androidx.core.g.aa
        public void c(View view) {
            this.f565c = true;
        }
    }
}
