package androidx.appcompat.widget;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
class av implements View.OnAttachStateChangeListener, View.OnHoverListener, View.OnLongClickListener {
    private static av j;
    private static av k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CharSequence f655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Runnable f657d = new Runnable() { // from class: androidx.appcompat.widget.av.1
        @Override // java.lang.Runnable
        public void run() {
            av.this.a(false);
        }
    };
    private final Runnable e = new Runnable() { // from class: androidx.appcompat.widget.av.2
        @Override // java.lang.Runnable
        public void run() {
            av.this.a();
        }
    };
    private int f;
    private int g;
    private aw h;
    private boolean i;

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    public static void a(View view, CharSequence charSequence) {
        av avVar = j;
        if (avVar != null && avVar.f654a == view) {
            a((av) null);
        }
        if (TextUtils.isEmpty(charSequence)) {
            av avVar2 = k;
            if (avVar2 != null && avVar2.f654a == view) {
                avVar2.a();
            }
            view.setOnLongClickListener(null);
            view.setLongClickable(false);
            view.setOnHoverListener(null);
            return;
        }
        new av(view, charSequence);
    }

    private av(View view, CharSequence charSequence) {
        this.f654a = view;
        this.f655b = charSequence;
        this.f656c = androidx.core.g.w.a(ViewConfiguration.get(view.getContext()));
        d();
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        this.f = view.getWidth() / 2;
        this.g = view.getHeight() / 2;
        a(true);
        return true;
    }

    @Override // android.view.View.OnHoverListener
    public boolean onHover(View view, MotionEvent motionEvent) {
        if (this.h != null && this.i) {
            return false;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) this.f654a.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 7) {
            if (action == 10) {
                d();
                a();
            }
        } else if (this.f654a.isEnabled() && this.h == null && a(motionEvent)) {
            a(this);
        }
        return false;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        a();
    }

    void a(boolean z) {
        long j2;
        int longPressTimeout;
        long j3;
        if (androidx.core.g.v.C(this.f654a)) {
            a((av) null);
            av avVar = k;
            if (avVar != null) {
                avVar.a();
            }
            k = this;
            this.i = z;
            aw awVar = new aw(this.f654a.getContext());
            this.h = awVar;
            awVar.a(this.f654a, this.f, this.g, this.i, this.f655b);
            this.f654a.addOnAttachStateChangeListener(this);
            if (this.i) {
                j3 = 2500;
            } else {
                if ((androidx.core.g.v.p(this.f654a) & 1) == 1) {
                    j2 = 3000;
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                } else {
                    j2 = 15000;
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                }
                j3 = j2 - ((long) longPressTimeout);
            }
            this.f654a.removeCallbacks(this.e);
            this.f654a.postDelayed(this.e, j3);
        }
    }

    void a() {
        if (k == this) {
            k = null;
            aw awVar = this.h;
            if (awVar != null) {
                awVar.a();
                this.h = null;
                d();
                this.f654a.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (j == this) {
            a((av) null);
        }
        this.f654a.removeCallbacks(this.e);
    }

    private static void a(av avVar) {
        av avVar2 = j;
        if (avVar2 != null) {
            avVar2.c();
        }
        j = avVar;
        if (avVar != null) {
            avVar.b();
        }
    }

    private void b() {
        this.f654a.postDelayed(this.f657d, ViewConfiguration.getLongPressTimeout());
    }

    private void c() {
        this.f654a.removeCallbacks(this.f657d);
    }

    private boolean a(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (Math.abs(x - this.f) <= this.f656c && Math.abs(y - this.g) <= this.f656c) {
            return false;
        }
        this.f = x;
        this.g = y;
        return true;
    }

    private void d() {
        this.f = Reader.READ_DONE;
        this.g = Reader.READ_DONE;
    }
}
