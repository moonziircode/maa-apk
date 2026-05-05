package com.google.android.datatransport.runtime.f;

import android.util.SparseArray;
import com.google.android.datatransport.d;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray<d> f4753a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap<d, Integer> f4754b;

    static {
        HashMap<d, Integer> map = new HashMap<>();
        f4754b = map;
        map.put(d.DEFAULT, 0);
        f4754b.put(d.VERY_LOW, 1);
        f4754b.put(d.HIGHEST, 2);
        for (d dVar : f4754b.keySet()) {
            f4753a.append(f4754b.get(dVar).intValue(), dVar);
        }
    }

    public static d a(int i) {
        d dVar = f4753a.get(i);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i);
    }

    public static int a(d dVar) {
        Integer num = f4754b.get(dVar);
        if (num == null) {
            throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
        }
        return num.intValue();
    }
}
