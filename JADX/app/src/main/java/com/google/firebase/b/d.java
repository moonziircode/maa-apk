package com.google.firebase.b;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Object> f9578b;

    private d(String str, Map<Class<?>, Object> map) {
        this.f9577a = str;
        this.f9578b = map;
    }

    public String a() {
        return this.f9577a;
    }

    public <T extends Annotation> T a(Class<T> cls) {
        return (T) this.f9578b.get(cls);
    }

    public static d a(String str) {
        return new d(str, Collections.emptyMap());
    }

    public static a b(String str) {
        return new a(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f9577a.equals(dVar.f9577a) && this.f9578b.equals(dVar.f9578b);
    }

    public int hashCode() {
        return (this.f9577a.hashCode() * 31) + this.f9578b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f9577a + ", properties=" + this.f9578b.values() + "}";
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f9579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Class<?>, Object> f9580b = null;

        a(String str) {
            this.f9579a = str;
        }

        public <T extends Annotation> a a(T t) {
            if (this.f9580b == null) {
                this.f9580b = new HashMap();
            }
            this.f9580b.put(t.annotationType(), t);
            return this;
        }

        public d a() {
            Map mapUnmodifiableMap;
            String str = this.f9579a;
            if (this.f9580b == null) {
                mapUnmodifiableMap = Collections.emptyMap();
            } else {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(this.f9580b));
            }
            return new d(str, mapUnmodifiableMap);
        }
    }
}
