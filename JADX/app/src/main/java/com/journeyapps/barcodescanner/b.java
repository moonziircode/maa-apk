package com.journeyapps.barcodescanner;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.google.c.o f11015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected p f11016b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11017c = 2;

    public b(com.google.c.o oVar, p pVar) {
        this.f11015a = oVar;
        this.f11016b = pVar;
    }

    public Bitmap a() {
        return this.f11016b.a(null, 2);
    }

    public byte[] b() {
        return this.f11015a.b();
    }

    public com.google.c.a c() {
        return this.f11015a.d();
    }

    public Map<com.google.c.p, Object> d() {
        return this.f11015a.e();
    }

    public String toString() {
        return this.f11015a.a();
    }

    public static List<com.google.c.q> a(List<com.google.c.q> list, p pVar) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<com.google.c.q> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(pVar.a(it.next()));
        }
        return arrayList;
    }
}
