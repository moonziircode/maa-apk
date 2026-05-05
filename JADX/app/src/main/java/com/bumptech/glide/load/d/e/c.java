package com.bumptech.glide.load.d.e;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import androidx.p.a.a.b;
import com.bumptech.glide.load.d.e.g;
import com.bumptech.glide.load.m;
import com.karumi.dexter.R;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c extends Drawable implements Animatable, androidx.p.a.a.b, g.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f4371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f4373d;
    private boolean e;
    private int f;
    private int g;
    private boolean h;
    private Paint i;
    private Rect j;
    private List<b.a> k;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public c(Context context, com.bumptech.glide.b.a aVar, m<Bitmap> mVar, int i, int i2, Bitmap bitmap) {
        this(new a(new g(com.bumptech.glide.b.a(context), aVar, i, i2, mVar, bitmap)));
    }

    c(a aVar) {
        this.e = true;
        this.g = -1;
        this.f4370a = (a) com.bumptech.glide.h.j.a(aVar);
    }

    public int a() {
        return this.f4370a.f4374a.d();
    }

    public Bitmap b() {
        return this.f4370a.f4374a.a();
    }

    public void a(m<Bitmap> mVar, Bitmap bitmap) {
        this.f4370a.f4374a.a(mVar, bitmap);
    }

    public ByteBuffer c() {
        return this.f4370a.f4374a.f();
    }

    public int d() {
        return this.f4370a.f4374a.g();
    }

    public int e() {
        return this.f4370a.f4374a.e();
    }

    private void h() {
        this.f = 0;
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f4372c = true;
        h();
        if (this.e) {
            i();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f4372c = false;
        j();
    }

    private void i() {
        com.bumptech.glide.h.j.a(!this.f4373d, "You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.");
        if (this.f4370a.f4374a.g() == 1) {
            invalidateSelf();
        } else {
            if (this.f4371b) {
                return;
            }
            this.f4371b = true;
            this.f4370a.f4374a.a(this);
            invalidateSelf();
        }
    }

    private void j() {
        this.f4371b = false;
        this.f4370a.f4374a.b(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        com.bumptech.glide.h.j.a(!this.f4373d, "Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.");
        this.e = z;
        if (!z) {
            j();
        } else if (this.f4372c) {
            i();
        }
        return super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.f4370a.f4374a.b();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.f4370a.f4374a.c();
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f4371b;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (this.f4373d) {
            return;
        }
        if (this.h) {
            Gravity.apply(R.styleable.AppCompatTheme_windowFixedHeightMinor, getIntrinsicWidth(), getIntrinsicHeight(), getBounds(), k());
            this.h = false;
        }
        canvas.drawBitmap(this.f4370a.f4374a.i(), (Rect) null, k(), l());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        l().setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        l().setColorFilter(colorFilter);
    }

    private Rect k() {
        if (this.j == null) {
            this.j = new Rect();
        }
        return this.j;
    }

    private Paint l() {
        if (this.i == null) {
            this.i = new Paint(2);
        }
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Drawable.Callback m() {
        Drawable.Callback callback = getCallback();
        while (callback instanceof Drawable) {
            callback = ((Drawable) callback).getCallback();
        }
        return callback;
    }

    @Override // com.bumptech.glide.load.d.e.g.b
    public void f() {
        if (m() == null) {
            stop();
            invalidateSelf();
            return;
        }
        invalidateSelf();
        if (e() == d() - 1) {
            this.f++;
        }
        int i = this.g;
        if (i == -1 || this.f < i) {
            return;
        }
        n();
        stop();
    }

    private void n() {
        List<b.a> list = this.k;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                this.k.get(i).a(this);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable.ConstantState getConstantState() {
        return this.f4370a;
    }

    public void g() {
        this.f4373d = true;
        this.f4370a.f4374a.h();
    }

    static final class a extends Drawable.ConstantState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final g f4374a;

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return 0;
        }

        a(g gVar) {
            this.f4374a = gVar;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return newDrawable();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new c(this);
        }
    }
}
