package com.google.android.gms.f.l;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
final class ao extends AbstractSet<Map.Entry> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ at f6376a;

    ao(at atVar) {
        this.f6376a = atVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f6376a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@NullableDecl Object obj) {
        Map mapB = this.f6376a.b();
        if (mapB != null) {
            return mapB.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iA = this.f6376a.a(entry.getKey());
            if (iA != -1 && n.a(this.f6376a.f6388c[iA], entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator<Map.Entry> iterator() {
        at atVar = this.f6376a;
        Map mapB = atVar.b();
        return mapB != null ? mapB.entrySet().iterator() : new am(atVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(@NullableDecl Object obj) {
        Map mapB = this.f6376a.b();
        if (mapB != null) {
            return mapB.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (this.f6376a.a()) {
            return false;
        }
        int iF = this.f6376a.f();
        Object key = entry.getKey();
        Object value = entry.getValue();
        Object obj2 = this.f6376a.e;
        at atVar = this.f6376a;
        int iA = au.a(key, value, iF, obj2, atVar.f6386a, atVar.f6387b, atVar.f6388c);
        if (iA == -1) {
            return false;
        }
        this.f6376a.a(iA, iF);
        at.d(this.f6376a);
        this.f6376a.c();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f6376a.size();
    }
}
