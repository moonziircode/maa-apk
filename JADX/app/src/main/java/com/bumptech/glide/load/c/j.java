package com.bumptech.glide.load.c;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<String, List<i>> f4223c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile Map<String, String> f4224d;

    j(Map<String, List<i>> map) {
        this.f4223c = Collections.unmodifiableMap(map);
    }

    @Override // com.bumptech.glide.load.c.h
    public Map<String, String> a() {
        if (this.f4224d == null) {
            synchronized (this) {
                if (this.f4224d == null) {
                    this.f4224d = Collections.unmodifiableMap(b());
                }
            }
        }
        return this.f4224d;
    }

    private Map<String, String> b() {
        HashMap map = new HashMap();
        for (Map.Entry<String, List<i>> entry : this.f4223c.entrySet()) {
            String strA = a(entry.getValue());
            if (!TextUtils.isEmpty(strA)) {
                map.put(entry.getKey(), strA);
            }
        }
        return map;
    }

    private String a(List<i> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            String strA = list.get(i).a();
            if (!TextUtils.isEmpty(strA)) {
                sb.append(strA);
                if (i != list.size() - 1) {
                    sb.append(',');
                }
            }
        }
        return sb.toString();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.f4223c + '}';
    }

    public boolean equals(Object obj) {
        if (obj instanceof j) {
            return this.f4223c.equals(((j) obj).f4223c);
        }
        return false;
    }

    public int hashCode() {
        return this.f4223c.hashCode();
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f4225a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Map<String, List<i>> f4226b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4227c = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Map<String, List<i>> f4228d = f4226b;
        private boolean e = true;

        static {
            String strB = b();
            f4225a = strB;
            HashMap map = new HashMap(2);
            if (!TextUtils.isEmpty(strB)) {
                map.put("User-Agent", Collections.singletonList(new b(strB)));
            }
            f4226b = Collections.unmodifiableMap(map);
        }

        public j a() {
            this.f4227c = true;
            return new j(this.f4228d);
        }

        static String b() {
            String property = System.getProperty("http.agent");
            if (TextUtils.isEmpty(property)) {
                return property;
            }
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char cCharAt = property.charAt(i);
                if ((cCharAt > 31 || cCharAt == '\t') && cCharAt < 127) {
                    sb.append(cCharAt);
                } else {
                    sb.append('?');
                }
            }
            return sb.toString();
        }
    }

    static final class b implements i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f4229a;

        b(String str) {
            this.f4229a = str;
        }

        @Override // com.bumptech.glide.load.c.i
        public String a() {
            return this.f4229a;
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.f4229a + "'}";
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                return this.f4229a.equals(((b) obj).f4229a);
            }
            return false;
        }

        public int hashCode() {
            return this.f4229a.hashCode();
        }
    }
}
