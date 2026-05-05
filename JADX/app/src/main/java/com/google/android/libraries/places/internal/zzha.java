package com.google.android.libraries.places.internal;

import java.io.Serializable;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzha<K, V> implements Serializable, Map<K, V> {
    private static final Map.Entry<?, ?>[] zza = new Map.Entry[0];
    private transient zzhc<Map.Entry<K, V>> zzb;
    private transient zzhc<K> zzc;
    private transient zzgw<V> zzd;

    zzha() {
    }

    @Override // java.util.Map
    public abstract V get(@NullableDecl Object obj);

    abstract zzhc<Map.Entry<K, V>> zza();

    abstract zzhc<K> zzb();

    abstract zzgw<V> zzc();

    @Override // java.util.Map
    @Deprecated
    public final V put(K k, V v) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final V remove(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void putAll(Map<? extends K, ? extends V> map) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    @Deprecated
    public final void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.Map
    public boolean containsKey(@NullableDecl Object obj) {
        return get(obj) != null;
    }

    @Override // java.util.Map
    public boolean containsValue(@NullableDecl Object obj) {
        return ((zzgw) values()).contains(obj);
    }

    @Override // java.util.Map
    public final V getOrDefault(@NullableDecl Object obj, @NullableDecl V v) {
        V v2 = get(obj);
        return v2 != null ? v2 : v;
    }

    @Override // java.util.Map
    public boolean equals(@NullableDecl Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Map) {
            return entrySet().equals(((Map) obj).entrySet());
        }
        return false;
    }

    @Override // java.util.Map
    public int hashCode() {
        return zzhj.zza((zzhc) entrySet());
    }

    public String toString() {
        int size = size();
        if (size < 0) {
            StringBuilder sb = new StringBuilder("size".length() + 40);
            sb.append("size");
            sb.append(" cannot be negative but was: ");
            sb.append(size);
            throw new IllegalArgumentException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder((int) Math.min(((long) size) << 3, 1073741824L));
        sb2.append('{');
        boolean z = true;
        for (Map.Entry<K, V> entry : entrySet()) {
            if (!z) {
                sb2.append(", ");
            }
            z = false;
            sb2.append(entry.getKey());
            sb2.append('=');
            sb2.append(entry.getValue());
        }
        sb2.append('}');
        return sb2.toString();
    }

    @Override // java.util.Map
    public /* synthetic */ Set entrySet() {
        zzhc<Map.Entry<K, V>> zzhcVar = this.zzb;
        if (zzhcVar != null) {
            return zzhcVar;
        }
        zzhc<Map.Entry<K, V>> zzhcVarZza = zza();
        this.zzb = zzhcVarZza;
        return zzhcVarZza;
    }

    @Override // java.util.Map
    public /* synthetic */ Collection values() {
        zzgw<V> zzgwVar = this.zzd;
        if (zzgwVar != null) {
            return zzgwVar;
        }
        zzgw<V> zzgwVarZzc = zzc();
        this.zzd = zzgwVarZzc;
        return zzgwVarZzc;
    }

    @Override // java.util.Map
    public /* synthetic */ Set keySet() {
        zzhc<K> zzhcVar = this.zzc;
        if (zzhcVar != null) {
            return zzhcVar;
        }
        zzhc<K> zzhcVarZzb = zzb();
        this.zzc = zzhcVarZzb;
        return zzhcVarZzb;
    }
}
