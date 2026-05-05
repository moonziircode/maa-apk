package com.google.android.material.b;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.g.v;
import com.google.android.material.a;
import com.google.android.material.internal.i;
import com.google.android.material.internal.k;
import com.google.android.material.n.c;
import com.google.android.material.n.d;
import com.google.android.material.q.g;
import com.karumi.dexter.BuildConfig;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class a extends Drawable implements i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f8300a = a.k.m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f8301b = a.b.f8198b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final WeakReference<Context> f8302c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g f8303d;
    private final i e;
    private final Rect f;
    private final float g;
    private final float h;
    private final float i;
    private final C0179a j;
    private float k;
    private float l;
    private int m;
    private float n;
    private float o;
    private float p;
    private WeakReference<View> q;
    private WeakReference<ViewGroup> r;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    /* JADX INFO: renamed from: com.google.android.material.b.a$a, reason: collision with other inner class name */
    public static final class C0179a implements Parcelable {
        public static final Parcelable.Creator<C0179a> CREATOR = new Parcelable.Creator<C0179a>() { // from class: com.google.android.material.b.a.a.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0179a createFromParcel(Parcel parcel) {
                return new C0179a(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C0179a[] newArray(int i) {
                return new C0179a[i];
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f8304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f8305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f8306c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f8307d;
        private int e;
        private CharSequence f;
        private int g;
        private int h;
        private int i;
        private int j;
        private int k;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C0179a(Context context) {
            this.f8306c = 255;
            this.f8307d = -1;
            this.f8305b = new d(context, a.k.f8230c).f8658b.getDefaultColor();
            this.f = context.getString(a.j.h);
            this.g = a.i.f8223a;
            this.h = a.j.j;
        }

        protected C0179a(Parcel parcel) {
            this.f8306c = 255;
            this.f8307d = -1;
            this.f8304a = parcel.readInt();
            this.f8305b = parcel.readInt();
            this.f8306c = parcel.readInt();
            this.f8307d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readString();
            this.g = parcel.readInt();
            this.i = parcel.readInt();
            this.j = parcel.readInt();
            this.k = parcel.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f8304a);
            parcel.writeInt(this.f8305b);
            parcel.writeInt(this.f8306c);
            parcel.writeInt(this.f8307d);
            parcel.writeInt(this.e);
            parcel.writeString(this.f.toString());
            parcel.writeInt(this.g);
            parcel.writeInt(this.i);
            parcel.writeInt(this.j);
            parcel.writeInt(this.k);
        }
    }

    public C0179a a() {
        return this.j;
    }

    static a a(Context context, C0179a c0179a) {
        a aVar = new a(context);
        aVar.a(c0179a);
        return aVar;
    }

    public static a a(Context context) {
        return a(context, null, f8301b, f8300a);
    }

    private static a a(Context context, AttributeSet attributeSet, int i, int i2) {
        a aVar = new a(context);
        aVar.b(context, attributeSet, i, i2);
        return aVar;
    }

    private void a(C0179a c0179a) {
        d(c0179a.e);
        if (c0179a.f8307d != -1) {
            c(c0179a.f8307d);
        }
        a(c0179a.f8304a);
        b(c0179a.f8305b);
        e(c0179a.i);
        f(c0179a.j);
        g(c0179a.k);
    }

    private void b(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayA = k.a(context, attributeSet, a.l.u, i, i2, new int[0]);
        d(typedArrayA.getInt(a.l.z, 4));
        if (typedArrayA.hasValue(a.l.A)) {
            c(typedArrayA.getInt(a.l.A, 0));
        }
        a(a(context, typedArrayA, a.l.v));
        if (typedArrayA.hasValue(a.l.x)) {
            b(a(context, typedArrayA, a.l.x));
        }
        e(typedArrayA.getInt(a.l.w, 8388661));
        f(typedArrayA.getDimensionPixelOffset(a.l.y, 0));
        g(typedArrayA.getDimensionPixelOffset(a.l.B, 0));
        typedArrayA.recycle();
    }

    private static int a(Context context, TypedArray typedArray, int i) {
        return c.a(context, typedArray, i).getDefaultColor();
    }

    private a(Context context) {
        this.f8302c = new WeakReference<>(context);
        k.b(context);
        Resources resources = context.getResources();
        this.f = new Rect();
        this.f8303d = new g();
        this.g = resources.getDimensionPixelSize(a.d.u);
        this.i = resources.getDimensionPixelSize(a.d.t);
        this.h = resources.getDimensionPixelSize(a.d.w);
        i iVar = new i(this);
        this.e = iVar;
        iVar.a().setTextAlign(Paint.Align.CENTER);
        this.j = new C0179a(context);
        h(a.k.f8230c);
    }

    public void a(View view, ViewGroup viewGroup) {
        this.q = new WeakReference<>(view);
        this.r = new WeakReference<>(viewGroup);
        g();
        invalidateSelf();
    }

    public void a(int i) {
        this.j.f8304a = i;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        if (this.f8303d.N() != colorStateListValueOf) {
            this.f8303d.g(colorStateListValueOf);
            invalidateSelf();
        }
    }

    public void b(int i) {
        this.j.f8305b = i;
        if (this.e.a().getColor() != i) {
            this.e.a().setColor(i);
            invalidateSelf();
        }
    }

    public boolean b() {
        return this.j.f8307d != -1;
    }

    public int c() {
        if (b()) {
            return this.j.f8307d;
        }
        return 0;
    }

    public void c(int i) {
        int iMax = Math.max(0, i);
        if (this.j.f8307d != iMax) {
            this.j.f8307d = iMax;
            this.e.a(true);
            g();
            invalidateSelf();
        }
    }

    public int d() {
        return this.j.e;
    }

    public void d(int i) {
        if (this.j.e != i) {
            this.j.e = i;
            i();
            this.e.a(true);
            g();
            invalidateSelf();
        }
    }

    public void e(int i) {
        if (this.j.i != i) {
            this.j.i = i;
            WeakReference<View> weakReference = this.q;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            View view = this.q.get();
            WeakReference<ViewGroup> weakReference2 = this.r;
            a(view, weakReference2 != null ? weakReference2.get() : null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.j.f8306c;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.j.f8306c = i;
        this.e.a().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f.width();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f8303d.draw(canvas);
        if (b()) {
            a(canvas);
        }
    }

    @Override // com.google.android.material.internal.i.a
    public void e() {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.i.a
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public CharSequence f() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (b()) {
            if (this.j.g <= 0 || (context = this.f8302c.get()) == null) {
                return null;
            }
            if (c() <= this.m) {
                return context.getResources().getQuantityString(this.j.g, c(), Integer.valueOf(c()));
            }
            return context.getString(this.j.h, Integer.valueOf(this.m));
        }
        return this.j.f;
    }

    public void f(int i) {
        this.j.j = i;
        g();
    }

    public void g(int i) {
        this.j.k = i;
        g();
    }

    private void h(int i) {
        Context context = this.f8302c.get();
        if (context == null) {
            return;
        }
        a(new d(context, i));
    }

    private void a(d dVar) {
        Context context;
        if (this.e.b() == dVar || (context = this.f8302c.get()) == null) {
            return;
        }
        this.e.a(dVar, context);
        g();
    }

    private void g() {
        Context context = this.f8302c.get();
        WeakReference<View> weakReference = this.q;
        View view = weakReference != null ? weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        rect.set(this.f);
        Rect rect2 = new Rect();
        view.getDrawingRect(rect2);
        WeakReference<ViewGroup> weakReference2 = this.r;
        ViewGroup viewGroup = weakReference2 != null ? weakReference2.get() : null;
        if (viewGroup != null || b.f8308a) {
            if (viewGroup == null) {
                viewGroup = (ViewGroup) view.getParent();
            }
            viewGroup.offsetDescendantRectToMyCoords(view, rect2);
        }
        a(context, rect2, view);
        b.a(this.f, this.k, this.l, this.o, this.p);
        this.f8303d.o(this.n);
        if (rect.equals(this.f)) {
            return;
        }
        this.f8303d.setBounds(this.f);
    }

    private void a(Context context, Rect rect, View view) {
        int i = this.j.i;
        if (i == 8388691 || i == 8388693) {
            this.l = rect.bottom - this.j.k;
        } else {
            this.l = rect.top + this.j.k;
        }
        if (c() <= 9) {
            float f = !b() ? this.g : this.h;
            this.n = f;
            this.p = f;
            this.o = f;
        } else {
            float f2 = this.h;
            this.n = f2;
            this.p = f2;
            this.o = (this.e.a(h()) / 2.0f) + this.i;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(b() ? a.d.v : a.d.s);
        int i2 = this.j.i;
        if (i2 == 8388659 || i2 == 8388691) {
            this.k = v.g(view) == 0 ? (rect.left - this.o) + dimensionPixelSize + this.j.j : ((rect.right + this.o) - dimensionPixelSize) - this.j.j;
        } else {
            this.k = v.g(view) == 0 ? ((rect.right + this.o) - dimensionPixelSize) - this.j.j : (rect.left - this.o) + dimensionPixelSize + this.j.j;
        }
    }

    private void a(Canvas canvas) {
        Rect rect = new Rect();
        String strH = h();
        this.e.a().getTextBounds(strH, 0, strH.length(), rect);
        canvas.drawText(strH, this.k, this.l + (rect.height() / 2), this.e.a());
    }

    private String h() {
        if (c() <= this.m) {
            return Integer.toString(c());
        }
        Context context = this.f8302c.get();
        return context == null ? BuildConfig.FLAVOR : context.getString(a.j.k, Integer.valueOf(this.m), "+");
    }

    private void i() {
        this.m = ((int) Math.pow(10.0d, ((double) d()) - 1.0d)) - 1;
    }
}
