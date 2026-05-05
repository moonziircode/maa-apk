package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f5872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f5873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<b> f5874c;

    public c() {
        this.f5872a = new b(BuildConfig.FLAVOR, 0L, null);
        this.f5873b = new b(BuildConfig.FLAVOR, 0L, null);
        this.f5874c = new ArrayList();
    }

    public final b a() {
        return this.f5872a;
    }

    public final void a(b bVar) {
        this.f5872a = bVar;
        this.f5873b = bVar.clone();
        this.f5874c.clear();
    }

    public final void a(String str, long j, Map<String, Object> map) {
        this.f5874c.add(new b(str, j, map));
    }

    public final b b() {
        return this.f5873b;
    }

    public final void b(b bVar) {
        this.f5873b = bVar;
    }

    public final List<b> c() {
        return this.f5874c;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        c cVar = new c(this.f5872a.clone());
        Iterator<b> it = this.f5874c.iterator();
        while (it.hasNext()) {
            cVar.f5874c.add(it.next().clone());
        }
        return cVar;
    }

    public c(b bVar) {
        this.f5872a = bVar;
        this.f5873b = bVar.clone();
        this.f5874c = new ArrayList();
    }
}
