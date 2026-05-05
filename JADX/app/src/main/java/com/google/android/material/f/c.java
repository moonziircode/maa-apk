package com.google.android.material.f;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import com.google.android.material.f.d;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f8521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f8522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final View f8523c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Path f8524d;
    private final Paint e;
    private final Paint f;
    private d.C0183d g;
    private Drawable h;
    private boolean i;
    private boolean j;

    public interface a {
        void a(Canvas canvas);

        boolean c();
    }

    static {
        if (Build.VERSION.SDK_INT >= 21) {
            f8521a = 2;
        } else if (Build.VERSION.SDK_INT >= 18) {
            f8521a = 1;
        } else {
            f8521a = 0;
        }
    }

    public void a() {
        if (f8521a == 0) {
            this.i = true;
            this.j = false;
            this.f8523c.buildDrawingCache();
            Bitmap drawingCache = this.f8523c.getDrawingCache();
            if (drawingCache == null && this.f8523c.getWidth() != 0 && this.f8523c.getHeight() != 0) {
                drawingCache = Bitmap.createBitmap(this.f8523c.getWidth(), this.f8523c.getHeight(), Bitmap.Config.ARGB_8888);
                this.f8523c.draw(new Canvas(drawingCache));
            }
            if (drawingCache != null) {
                this.e.setShader(new BitmapShader(drawingCache, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP));
            }
            this.i = false;
            this.j = true;
        }
    }

    public void b() {
        if (f8521a == 0) {
            this.j = false;
            this.f8523c.destroyDrawingCache();
            this.e.setShader(null);
            this.f8523c.invalidate();
        }
    }

    public void a(d.C0183d c0183d) {
        if (c0183d == null) {
            this.g = null;
        } else {
            d.C0183d c0183d2 = this.g;
            if (c0183d2 == null) {
                this.g = new d.C0183d(c0183d);
            } else {
                c0183d2.a(c0183d);
            }
            if (com.google.android.material.l.a.b(c0183d.f8531c, b(c0183d), 1.0E-4f)) {
                this.g.f8531c = Float.MAX_VALUE;
            }
        }
        g();
    }

    public d.C0183d c() {
        d.C0183d c0183d = this.g;
        if (c0183d == null) {
            return null;
        }
        d.C0183d c0183d2 = new d.C0183d(c0183d);
        if (c0183d2.a()) {
            c0183d2.f8531c = b(c0183d2);
        }
        return c0183d2;
    }

    public void a(int i) {
        this.f.setColor(i);
        this.f8523c.invalidate();
    }

    public int d() {
        return this.f.getColor();
    }

    public Drawable e() {
        return this.h;
    }

    public void a(Drawable drawable) {
        this.h = drawable;
        this.f8523c.invalidate();
    }

    private void g() {
        if (f8521a == 1) {
            this.f8524d.rewind();
            d.C0183d c0183d = this.g;
            if (c0183d != null) {
                this.f8524d.addCircle(c0183d.f8529a, this.g.f8530b, this.g.f8531c, Path.Direction.CW);
            }
        }
        this.f8523c.invalidate();
    }

    private float b(d.C0183d c0183d) {
        return com.google.android.material.l.a.a(c0183d.f8529a, c0183d.f8530b, 0.0f, 0.0f, this.f8523c.getWidth(), this.f8523c.getHeight());
    }

    public void a(Canvas canvas) {
        if (h()) {
            int i = f8521a;
            if (i == 0) {
                canvas.drawCircle(this.g.f8529a, this.g.f8530b, this.g.f8531c, this.e);
                if (i()) {
                    canvas.drawCircle(this.g.f8529a, this.g.f8530b, this.g.f8531c, this.f);
                }
            } else if (i == 1) {
                int iSave = canvas.save();
                canvas.clipPath(this.f8524d);
                this.f8522b.a(canvas);
                if (i()) {
                    canvas.drawRect(0.0f, 0.0f, this.f8523c.getWidth(), this.f8523c.getHeight(), this.f);
                }
                canvas.restoreToCount(iSave);
            } else if (i == 2) {
                this.f8522b.a(canvas);
                if (i()) {
                    canvas.drawRect(0.0f, 0.0f, this.f8523c.getWidth(), this.f8523c.getHeight(), this.f);
                }
            } else {
                throw new IllegalStateException("Unsupported strategy " + i);
            }
        } else {
            this.f8522b.a(canvas);
            if (i()) {
                canvas.drawRect(0.0f, 0.0f, this.f8523c.getWidth(), this.f8523c.getHeight(), this.f);
            }
        }
        b(canvas);
    }

    private void b(Canvas canvas) {
        if (j()) {
            Rect bounds = this.h.getBounds();
            float fWidth = this.g.f8529a - (bounds.width() / 2.0f);
            float fHeight = this.g.f8530b - (bounds.height() / 2.0f);
            canvas.translate(fWidth, fHeight);
            this.h.draw(canvas);
            canvas.translate(-fWidth, -fHeight);
        }
    }

    public boolean f() {
        return this.f8522b.c() && !h();
    }

    private boolean h() {
        d.C0183d c0183d = this.g;
        boolean z = c0183d == null || c0183d.a();
        return f8521a == 0 ? !z && this.j : !z;
    }

    private boolean i() {
        return (this.i || Color.alpha(this.f.getColor()) == 0) ? false : true;
    }

    private boolean j() {
        return (this.i || this.h == null || this.g == null) ? false : true;
    }
}
