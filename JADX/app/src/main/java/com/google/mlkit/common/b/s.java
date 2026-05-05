package com.google.mlkit.common.b;

import com.google.mlkit.common.b.a;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class s extends PhantomReference<Object> implements a.InterfaceC0235a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<s> f10861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f10862b;

    /* synthetic */ s(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, r rVar) {
        super(obj, referenceQueue);
        this.f10861a = set;
        this.f10862b = runnable;
    }

    @Override // com.google.mlkit.common.b.a.InterfaceC0235a
    public final void a() {
        if (this.f10861a.remove(this)) {
            clear();
            this.f10862b.run();
        }
    }
}
