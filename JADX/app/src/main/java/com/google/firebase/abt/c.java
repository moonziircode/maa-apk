package com.google.firebase.abt;

import android.content.Context;
import com.google.firebase.analytics.connector.a;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.firebase.analytics.connector.a> f9525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f9526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f9527c = null;

    public c(Context context, com.google.firebase.e.b<com.google.firebase.analytics.connector.a> bVar, String str) {
        this.f9525a = bVar;
        this.f9526b = str;
    }

    public void a(List<Map<String, String>> list) throws a {
        b();
        if (list == null) {
            throw new IllegalArgumentException("The replacementExperiments list is null.");
        }
        b(d(list));
    }

    public void a() throws a {
        b();
        a(d());
    }

    private void b(List<b> list) throws a {
        if (list.isEmpty()) {
            a();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<b> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().a());
        }
        List<a.c> listD = d();
        HashSet hashSet2 = new HashSet();
        Iterator<a.c> it2 = listD.iterator();
        while (it2.hasNext()) {
            hashSet2.add(it2.next().f9535b);
        }
        a((Collection<a.c>) a(listD, hashSet));
        c(b(list, hashSet2));
    }

    private ArrayList<a.c> a(List<a.c> list, Set<String> set) {
        ArrayList<a.c> arrayList = new ArrayList<>();
        for (a.c cVar : list) {
            if (!set.contains(cVar.f9535b)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private ArrayList<b> b(List<b> list, Set<String> set) {
        ArrayList<b> arrayList = new ArrayList<>();
        for (b bVar : list) {
            if (!set.contains(bVar.a())) {
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    private void c(List<b> list) {
        ArrayDeque arrayDeque = new ArrayDeque(d());
        int iC = c();
        for (b bVar : list) {
            while (arrayDeque.size() >= iC) {
                a(((a.c) arrayDeque.pollFirst()).f9535b);
            }
            a.c cVarA = bVar.a(this.f9526b);
            a(cVarA);
            arrayDeque.offer(cVarA);
        }
    }

    private void a(Collection<a.c> collection) {
        Iterator<a.c> it = collection.iterator();
        while (it.hasNext()) {
            a(it.next().f9535b);
        }
    }

    private static List<b> d(List<Map<String, String>> list) throws a {
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, String>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(b.a(it.next()));
        }
        return arrayList;
    }

    private void a(a.c cVar) {
        this.f9525a.get().a(cVar);
    }

    private void b() throws a {
        if (this.f9525a.get() == null) {
            throw new a("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }

    private void a(String str) {
        this.f9525a.get().b(str, null, null);
    }

    private int c() {
        if (this.f9527c == null) {
            this.f9527c = Integer.valueOf(this.f9525a.get().a(this.f9526b));
        }
        return this.f9527c.intValue();
    }

    private List<a.c> d() {
        return this.f9525a.get().a(this.f9526b, BuildConfig.FLAVOR);
    }
}
