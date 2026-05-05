package com.google.android.gms.f.j;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class f implements m, q, Iterable<q> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final SortedMap<Integer, q> f5948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map<String, q> f5949b;

    public f() {
        this.f5948a = new TreeMap();
        this.f5949b = new TreeMap();
    }

    public final int a() {
        return this.f5948a.size();
    }

    public final q a(int i) {
        q qVar;
        if (i < b()) {
            return (!c(i) || (qVar = this.f5948a.get(Integer.valueOf(i))) == null) ? f : qVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    @Override // com.google.android.gms.f.j.m
    public final q a(String str) {
        q qVar;
        return "length".equals(str) ? new i(Double.valueOf(b())) : (!c(str) || (qVar = this.f5949b.get(str)) == null) ? f : qVar;
    }

    @Override // com.google.android.gms.f.j.q
    public final q a(String str, et etVar, List<q> list) {
        return ("concat".equals(str) || "every".equals(str) || "filter".equals(str) || "forEach".equals(str) || "indexOf".equals(str) || "join".equals(str) || "lastIndexOf".equals(str) || "map".equals(str) || "pop".equals(str) || "push".equals(str) || "reduce".equals(str) || "reduceRight".equals(str) || "reverse".equals(str) || "shift".equals(str) || "slice".equals(str) || "some".equals(str) || "sort".equals(str) || "splice".equals(str) || "toString".equals(str) || "unshift".equals(str)) ? ad.a(str, this, etVar, list) : k.a(this, new u(str), etVar, list);
    }

    @Override // com.google.android.gms.f.j.m
    public final void a(String str, q qVar) {
        if (qVar == null) {
            this.f5949b.remove(str);
        } else {
            this.f5949b.put(str, qVar);
        }
    }

    public final int b() {
        if (this.f5948a.isEmpty()) {
            return 0;
        }
        return this.f5948a.lastKey().intValue() + 1;
    }

    public final String b(String str) {
        if (str == null) {
            str = BuildConfig.FLAVOR;
        }
        StringBuilder sb = new StringBuilder();
        if (!this.f5948a.isEmpty()) {
            for (int i = 0; i < b(); i++) {
                q qVarA = a(i);
                sb.append(str);
                if (!(qVarA instanceof v) && !(qVarA instanceof o)) {
                    sb.append(qVarA.f());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final void b(int i) {
        int iIntValue = this.f5948a.lastKey().intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        this.f5948a.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            SortedMap<Integer, q> sortedMap = this.f5948a;
            int i2 = i - 1;
            Integer numValueOf = Integer.valueOf(i2);
            if (sortedMap.containsKey(numValueOf) || i2 < 0) {
                return;
            }
            this.f5948a.put(numValueOf, q.f);
            return;
        }
        while (true) {
            i++;
            if (i > this.f5948a.lastKey().intValue()) {
                return;
            }
            SortedMap<Integer, q> sortedMap2 = this.f5948a;
            Integer numValueOf2 = Integer.valueOf(i);
            q qVar = sortedMap2.get(numValueOf2);
            if (qVar != null) {
                this.f5948a.put(Integer.valueOf(i - 1), qVar);
                this.f5948a.remove(numValueOf2);
            }
        }
    }

    @Override // com.google.android.gms.f.j.q
    public final q c() {
        f fVar = new f();
        for (Map.Entry<Integer, q> entry : this.f5948a.entrySet()) {
            if (entry.getValue() instanceof m) {
                fVar.f5948a.put(entry.getKey(), entry.getValue());
            } else {
                fVar.f5948a.put(entry.getKey(), entry.getValue().c());
            }
        }
        return fVar;
    }

    public final boolean c(int i) {
        if (i >= 0 && i <= this.f5948a.lastKey().intValue()) {
            return this.f5948a.containsKey(Integer.valueOf(i));
        }
        StringBuilder sb = new StringBuilder(32);
        sb.append("Out of bounds index: ");
        sb.append(i);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    @Override // com.google.android.gms.f.j.m
    public final boolean c(String str) {
        return "length".equals(str) || this.f5949b.containsKey(str);
    }

    @Override // com.google.android.gms.f.j.q
    public final Boolean d() {
        return true;
    }

    @Override // com.google.android.gms.f.j.q
    public final Double e() {
        return this.f5948a.size() == 1 ? a(0).e() : this.f5948a.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (b() != fVar.b()) {
            return false;
        }
        if (this.f5948a.isEmpty()) {
            return fVar.f5948a.isEmpty();
        }
        for (int iIntValue = this.f5948a.firstKey().intValue(); iIntValue <= this.f5948a.lastKey().intValue(); iIntValue++) {
            if (!a(iIntValue).equals(fVar.a(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.gms.f.j.q
    public final String f() {
        return b(",");
    }

    public final Iterator<Integer> g() {
        return this.f5948a.keySet().iterator();
    }

    @Override // com.google.android.gms.f.j.q
    public final Iterator<q> h() {
        return new d(this, this.f5948a.keySet().iterator(), this.f5949b.keySet().iterator());
    }

    public final int hashCode() {
        return this.f5948a.hashCode() * 31;
    }

    public final List<q> i() {
        ArrayList arrayList = new ArrayList(b());
        for (int i = 0; i < b(); i++) {
            arrayList.add(a(i));
        }
        return arrayList;
    }

    @Override // java.lang.Iterable
    public final Iterator<q> iterator() {
        return new e(this);
    }

    public final void j() {
        this.f5948a.clear();
    }

    public final String toString() {
        return b(",");
    }

    public final void a(int i, q qVar) {
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Invalid value index: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i >= b()) {
            b(i, qVar);
            return;
        }
        for (int iIntValue = this.f5948a.lastKey().intValue(); iIntValue >= i; iIntValue--) {
            SortedMap<Integer, q> sortedMap = this.f5948a;
            Integer numValueOf = Integer.valueOf(iIntValue);
            q qVar2 = sortedMap.get(numValueOf);
            if (qVar2 != null) {
                b(iIntValue + 1, qVar2);
                this.f5948a.remove(numValueOf);
            }
        }
        b(i, qVar);
    }

    @RequiresNonNull({"elements"})
    public final void b(int i, q qVar) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        }
        if (i < 0) {
            StringBuilder sb = new StringBuilder(32);
            sb.append("Out of bounds index: ");
            sb.append(i);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        if (qVar == null) {
            this.f5948a.remove(Integer.valueOf(i));
        } else {
            this.f5948a.put(Integer.valueOf(i), qVar);
        }
    }

    public f(List<q> list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                b(i, list.get(i));
            }
        }
    }
}
