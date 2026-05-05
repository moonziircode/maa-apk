package androidx.lifecycle;

import androidx.lifecycle.b;
import androidx.lifecycle.i;

/* JADX INFO: loaded from: classes.dex */
class ReflectiveGenericLifecycleObserver implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2655a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b.a f2656b;

    ReflectiveGenericLifecycleObserver(Object obj) {
        this.f2655a = obj;
        this.f2656b = b.f2694a.b(obj.getClass());
    }

    @Override // androidx.lifecycle.m
    public void a(p pVar, i.a aVar) {
        this.f2656b.a(pVar, aVar, this.f2655a);
    }
}
