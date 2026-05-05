package com.a.a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f3635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, String> f3636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<g> f3637d;
    public final boolean e;
    public final long f;

    @Deprecated
    public k(int i, byte[] bArr, Map<String, String> map, boolean z, long j) {
        this(i, bArr, map, a(map), z, j);
    }

    public k(int i, byte[] bArr, boolean z, long j, List<g> list) {
        this(i, bArr, a(list), list, z, j);
    }

    @Deprecated
    public k(byte[] bArr, Map<String, String> map) {
        this(200, bArr, map, false, 0L);
    }

    private k(int i, byte[] bArr, Map<String, String> map, List<g> list, boolean z, long j) {
        this.f3634a = i;
        this.f3635b = bArr;
        this.f3636c = map;
        if (list == null) {
            this.f3637d = null;
        } else {
            this.f3637d = Collections.unmodifiableList(list);
        }
        this.e = z;
        this.f = j;
    }

    private static Map<String, String> a(List<g> list) {
        if (list == null) {
            return null;
        }
        if (list.isEmpty()) {
            return Collections.emptyMap();
        }
        TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        for (g gVar : list) {
            treeMap.put(gVar.a(), gVar.b());
        }
        return treeMap;
    }

    private static List<g> a(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new g(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }
}
