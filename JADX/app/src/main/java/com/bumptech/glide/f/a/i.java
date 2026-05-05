package com.bumptech.glide.f.a;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.g;
import com.bumptech.glide.h.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class i<T extends View, Z> extends com.bumptech.glide.f.a.a<Z> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f3835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f3836c = g.a.f3873a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final T f3837a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3838d;
    private View.OnAttachStateChangeListener e;
    private boolean f;
    private boolean g;

    public i(T t) {
        this.f3837a = (T) j.a(t);
        this.f3838d = new a(t);
    }

    @Override // com.bumptech.glide.f.a.a, com.bumptech.glide.f.a.h
    public void b(Drawable drawable) {
        super.b(drawable);
        c();
    }

    private void c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.e;
        if (onAttachStateChangeListener == null || this.g) {
            return;
        }
        this.f3837a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.g = true;
    }

    private void d() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.e;
        if (onAttachStateChangeListener == null || !this.g) {
            return;
        }
        this.f3837a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.g = false;
    }

    @Override // com.bumptech.glide.f.a.h
    public void a(g gVar) {
        this.f3838d.a(gVar);
    }

    @Override // com.bumptech.glide.f.a.h
    public void b(g gVar) {
        this.f3838d.b(gVar);
    }

    @Override // com.bumptech.glide.f.a.a, com.bumptech.glide.f.a.h
    public void a(Drawable drawable) {
        super.a(drawable);
        this.f3838d.b();
        if (this.f) {
            return;
        }
        d();
    }

    @Override // com.bumptech.glide.f.a.a, com.bumptech.glide.f.a.h
    public void a(com.bumptech.glide.f.c cVar) {
        a((Object) cVar);
    }

    @Override // com.bumptech.glide.f.a.a, com.bumptech.glide.f.a.h
    public com.bumptech.glide.f.c a() {
        Object objH = h();
        if (objH == null) {
            return null;
        }
        if (objH instanceof com.bumptech.glide.f.c) {
            return (com.bumptech.glide.f.c) objH;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    public String toString() {
        return "Target for: " + this.f3837a;
    }

    private void a(Object obj) {
        f3835b = true;
        this.f3837a.setTag(f3836c, obj);
    }

    private Object h() {
        return this.f3837a.getTag(f3836c);
    }

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static Integer f3839a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3840b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final View f3841c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<g> f3842d = new ArrayList();
        private ViewTreeObserverOnPreDrawListenerC0094a e;

        private boolean a(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        a(View view) {
            this.f3841c = view;
        }

        private static int a(Context context) {
            if (f3839a == null) {
                Display defaultDisplay = ((WindowManager) j.a((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f3839a = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f3839a.intValue();
        }

        private void a(int i, int i2) {
            Iterator it = new ArrayList(this.f3842d).iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(i, i2);
            }
        }

        void a() {
            if (this.f3842d.isEmpty()) {
                return;
            }
            int iD = d();
            int iC = c();
            if (b(iD, iC)) {
                a(iD, iC);
                b();
            }
        }

        void a(g gVar) {
            int iD = d();
            int iC = c();
            if (b(iD, iC)) {
                gVar.a(iD, iC);
                return;
            }
            if (!this.f3842d.contains(gVar)) {
                this.f3842d.add(gVar);
            }
            if (this.e == null) {
                ViewTreeObserver viewTreeObserver = this.f3841c.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0094a viewTreeObserverOnPreDrawListenerC0094a = new ViewTreeObserverOnPreDrawListenerC0094a(this);
                this.e = viewTreeObserverOnPreDrawListenerC0094a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0094a);
            }
        }

        void b(g gVar) {
            this.f3842d.remove(gVar);
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.f3841c.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.e);
            }
            this.e = null;
            this.f3842d.clear();
        }

        private boolean b(int i, int i2) {
            return a(i) && a(i2);
        }

        private int c() {
            int paddingTop = this.f3841c.getPaddingTop() + this.f3841c.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.f3841c.getLayoutParams();
            return a(this.f3841c.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int d() {
            int paddingLeft = this.f3841c.getPaddingLeft() + this.f3841c.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.f3841c.getLayoutParams();
            return a(this.f3841c.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private int a(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.f3840b && this.f3841c.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.f3841c.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return a(this.f3841c.getContext());
        }

        /* JADX INFO: renamed from: com.bumptech.glide.f.a.i$a$a, reason: collision with other inner class name */
        private static final class ViewTreeObserverOnPreDrawListenerC0094a implements ViewTreeObserver.OnPreDrawListener {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final WeakReference<a> f3843a;

            ViewTreeObserverOnPreDrawListenerC0094a(a aVar) {
                this.f3843a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.f3843a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }
    }
}
