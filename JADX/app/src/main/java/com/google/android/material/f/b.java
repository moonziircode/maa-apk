package com.google.android.material.f;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import com.google.android.material.f.d;

/* JADX INFO: loaded from: classes.dex */
public class b extends FrameLayout implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f8520a;

    @Override // com.google.android.material.f.d
    public void a() {
        this.f8520a.a();
    }

    @Override // com.google.android.material.f.d
    public void b() {
        this.f8520a.b();
    }

    @Override // com.google.android.material.f.d
    public d.C0183d getRevealInfo() {
        return this.f8520a.c();
    }

    @Override // com.google.android.material.f.d
    public void setRevealInfo(d.C0183d c0183d) {
        this.f8520a.a(c0183d);
    }

    @Override // com.google.android.material.f.d
    public int getCircularRevealScrimColor() {
        return this.f8520a.d();
    }

    @Override // com.google.android.material.f.d
    public void setCircularRevealScrimColor(int i) {
        this.f8520a.a(i);
    }

    public Drawable getCircularRevealOverlayDrawable() {
        return this.f8520a.e();
    }

    @Override // com.google.android.material.f.d
    public void setCircularRevealOverlayDrawable(Drawable drawable) {
        this.f8520a.a(drawable);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        c cVar = this.f8520a;
        if (cVar != null) {
            cVar.a(canvas);
        } else {
            super.draw(canvas);
        }
    }

    @Override // com.google.android.material.f.c.a
    public void a(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.view.View
    public boolean isOpaque() {
        c cVar = this.f8520a;
        if (cVar != null) {
            return cVar.f();
        }
        return super.isOpaque();
    }

    @Override // com.google.android.material.f.c.a
    public boolean c() {
        return super.isOpaque();
    }
}
