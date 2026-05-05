package androidx.activity;

import androidx.lifecycle.i;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ArrayDeque<c> f107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f108b;

    public OnBackPressedDispatcher() {
        this(null);
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f107a = new ArrayDeque<>();
        this.f108b = runnable;
    }

    androidx.activity.a a(c cVar) {
        this.f107a.add(cVar);
        a aVar = new a(cVar);
        cVar.a(aVar);
        return aVar;
    }

    public void a(p pVar, c cVar) {
        i lifecycle = pVar.getLifecycle();
        if (lifecycle.a() == i.b.DESTROYED) {
            return;
        }
        cVar.a(new LifecycleOnBackPressedCancellable(lifecycle, cVar));
    }

    public void a() {
        Iterator<c> itDescendingIterator = this.f107a.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            c next = itDescendingIterator.next();
            if (next.a()) {
                next.c();
                return;
            }
        }
        Runnable runnable = this.f108b;
        if (runnable != null) {
            runnable.run();
        }
    }

    private class a implements androidx.activity.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final c f114b;

        a(c cVar) {
            this.f114b = cVar;
        }

        @Override // androidx.activity.a
        public void a() {
            OnBackPressedDispatcher.this.f107a.remove(this.f114b);
            this.f114b.b(this);
        }
    }

    private class LifecycleOnBackPressedCancellable implements androidx.activity.a, m {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f110b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final c f111c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private androidx.activity.a f112d;

        LifecycleOnBackPressedCancellable(i iVar, c cVar) {
            this.f110b = iVar;
            this.f111c = cVar;
            iVar.a(this);
        }

        @Override // androidx.lifecycle.m
        public void a(p pVar, i.a aVar) {
            if (aVar == i.a.ON_START) {
                this.f112d = OnBackPressedDispatcher.this.a(this.f111c);
                return;
            }
            if (aVar == i.a.ON_STOP) {
                androidx.activity.a aVar2 = this.f112d;
                if (aVar2 != null) {
                    aVar2.a();
                    return;
                }
                return;
            }
            if (aVar == i.a.ON_DESTROY) {
                a();
            }
        }

        @Override // androidx.activity.a
        public void a() {
            this.f110b.b(this);
            this.f111c.b(this);
            androidx.activity.a aVar = this.f112d;
            if (aVar != null) {
                aVar.a();
                this.f112d = null;
            }
        }
    }
}
