package com.google.android.gms.e;

import android.os.Bundle;
import com.google.android.gms.e.a;
import java.util.Iterator;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes.dex */
final class g<T> implements e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ a f5330a;

    g(a aVar) {
        this.f5330a = aVar;
    }

    /* JADX WARN: Incorrect types in method signature: (TT;)V */
    @Override // com.google.android.gms.e.e
    public final void a(c cVar) {
        this.f5330a.f5321a = cVar;
        Iterator it = this.f5330a.f5323c.iterator();
        while (it.hasNext()) {
            ((a.InterfaceC0134a) it.next()).a(this.f5330a.f5321a);
        }
        this.f5330a.f5323c.clear();
        a.a(this.f5330a, (Bundle) null);
    }
}
