package androidx.core.g;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class s implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f2089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ViewTreeObserver f2090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f2091c;

    private s(View view, Runnable runnable) {
        this.f2089a = view;
        this.f2090b = view.getViewTreeObserver();
        this.f2091c = runnable;
    }

    public static s a(View view, Runnable runnable) {
        Objects.requireNonNull(view, "view == null");
        Objects.requireNonNull(runnable, "runnable == null");
        s sVar = new s(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(sVar);
        view.addOnAttachStateChangeListener(sVar);
        return sVar;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        a();
        this.f2091c.run();
        return true;
    }

    public void a() {
        if (this.f2090b.isAlive()) {
            this.f2090b.removeOnPreDrawListener(this);
        } else {
            this.f2089a.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.f2089a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f2090b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        a();
    }
}
