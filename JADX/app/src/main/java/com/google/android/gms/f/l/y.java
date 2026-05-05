package com.google.android.gms.f.l;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class y implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NullableDecl
    Map.Entry f6961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f6962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ z f6963c;

    y(z zVar, Iterator it) {
        this.f6963c = zVar;
        this.f6962b = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f6962b.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry entry = (Map.Entry) this.f6962b.next();
        this.f6961a = entry;
        return entry.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        r.a(this.f6961a != null, "no calls to next() since the last call to remove()");
        Collection collection = (Collection) this.f6961a.getValue();
        this.f6962b.remove();
        ag.b(this.f6963c.f6964a, collection.size());
        collection.clear();
        this.f6961a = null;
    }
}
