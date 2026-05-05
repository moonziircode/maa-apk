package com.google.android.gms.f.j;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f5833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, Object> f5835c;

    public b(String str, long j, Map<String, Object> map) {
        this.f5833a = str;
        this.f5834b = j;
        HashMap map2 = new HashMap();
        this.f5835c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public final long a() {
        return this.f5834b;
    }

    public final Object a(String str) {
        if (this.f5835c.containsKey(str)) {
            return this.f5835c.get(str);
        }
        return null;
    }

    public final void a(String str, Object obj) {
        if (obj == null) {
            this.f5835c.remove(str);
        } else {
            this.f5835c.put(str, obj);
        }
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final b clone() {
        return new b(this.f5833a, this.f5834b, new HashMap(this.f5835c));
    }

    public final void b(String str) {
        this.f5833a = str;
    }

    public final String c() {
        return this.f5833a;
    }

    public final Map<String, Object> d() {
        return this.f5835c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f5834b == bVar.f5834b && this.f5833a.equals(bVar.f5833a)) {
            return this.f5835c.equals(bVar.f5835c);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f5833a.hashCode();
        long j = this.f5834b;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.f5835c.hashCode();
    }

    public final String toString() {
        String str = this.f5833a;
        long j = this.f5834b;
        String strValueOf = String.valueOf(this.f5835c);
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 55 + String.valueOf(strValueOf).length());
        sb.append("Event{name='");
        sb.append(str);
        sb.append("', timestamp=");
        sb.append(j);
        sb.append(", params=");
        sb.append(strValueOf);
        sb.append('}');
        return sb.toString();
    }
}
