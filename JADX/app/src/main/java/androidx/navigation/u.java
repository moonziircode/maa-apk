package androidx.navigation;

import android.os.Bundle;
import android.os.Parcelable;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public abstract class u<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u<Integer> f2867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u<Integer> f2868b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u<int[]> f2869c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u<Long> f2870d;
    public static final u<long[]> e;
    public static final u<Float> f;
    public static final u<float[]> g;
    public static final u<Boolean> h;
    public static final u<boolean[]> i;
    public static final u<String> j;
    public static final u<String[]> k;
    private final boolean l;

    public abstract T a(Bundle bundle, String str);

    /* JADX INFO: renamed from: a */
    public abstract T d(String str);

    public abstract void a(Bundle bundle, String str, T t);

    public abstract String b();

    u(boolean z) {
        this.l = z;
    }

    public boolean a() {
        return this.l;
    }

    T a(Bundle bundle, String str, String str2) {
        T tD = d(str2);
        a(bundle, str, tD);
        return tD;
    }

    public String toString() {
        return b();
    }

    public static u<?> a(String str, String str2) {
        String strSubstring;
        u<Integer> uVar = f2867a;
        if (uVar.b().equals(str)) {
            return uVar;
        }
        u uVar2 = f2869c;
        if (uVar2.b().equals(str)) {
            return uVar2;
        }
        u<Long> uVar3 = f2870d;
        if (uVar3.b().equals(str)) {
            return uVar3;
        }
        u uVar4 = e;
        if (uVar4.b().equals(str)) {
            return uVar4;
        }
        u<Boolean> uVar5 = h;
        if (uVar5.b().equals(str)) {
            return uVar5;
        }
        u uVar6 = i;
        if (uVar6.b().equals(str)) {
            return uVar6;
        }
        u<String> uVar7 = j;
        if (uVar7.b().equals(str)) {
            return uVar7;
        }
        u uVar8 = k;
        if (uVar8.b().equals(str)) {
            return uVar8;
        }
        u<Float> uVar9 = f;
        if (uVar9.b().equals(str)) {
            return uVar9;
        }
        u uVar10 = g;
        if (uVar10.b().equals(str)) {
            return uVar10;
        }
        u<Integer> uVar11 = f2868b;
        if (uVar11.b().equals(str)) {
            return uVar11;
        }
        if (str == null || str.isEmpty()) {
            return uVar7;
        }
        try {
            if (!str.startsWith(".") || str2 == null) {
                strSubstring = str;
            } else {
                strSubstring = str2 + str;
            }
            if (str.endsWith("[]")) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 2);
                Class<?> cls = Class.forName(strSubstring);
                if (Parcelable.class.isAssignableFrom(cls)) {
                    return new b(cls);
                }
                if (Serializable.class.isAssignableFrom(cls)) {
                    return new d(cls);
                }
            } else {
                Class<?> cls2 = Class.forName(strSubstring);
                if (Parcelable.class.isAssignableFrom(cls2)) {
                    return new c(cls2);
                }
                if (Enum.class.isAssignableFrom(cls2)) {
                    return new a(cls2);
                }
                if (Serializable.class.isAssignableFrom(cls2)) {
                    return new e(cls2);
                }
            }
            throw new IllegalArgumentException(strSubstring + " is not Serializable or Parcelable.");
        } catch (ClassNotFoundException e2) {
            throw new RuntimeException(e2);
        }
    }

    static u b(String str) {
        try {
            try {
                try {
                    try {
                        u<Integer> uVar = f2867a;
                        uVar.d(str);
                        return uVar;
                    } catch (IllegalArgumentException unused) {
                        return j;
                    }
                } catch (IllegalArgumentException unused2) {
                    u<Long> uVar2 = f2870d;
                    uVar2.d(str);
                    return uVar2;
                }
            } catch (IllegalArgumentException unused3) {
                u<Float> uVar3 = f;
                uVar3.d(str);
                return uVar3;
            }
        } catch (IllegalArgumentException unused4) {
            u<Boolean> uVar4 = h;
            uVar4.d(str);
            return uVar4;
        }
    }

    static u a(Object obj) {
        if (obj instanceof Integer) {
            return f2867a;
        }
        if (obj instanceof int[]) {
            return f2869c;
        }
        if (obj instanceof Long) {
            return f2870d;
        }
        if (obj instanceof long[]) {
            return e;
        }
        if (obj instanceof Float) {
            return f;
        }
        if (obj instanceof float[]) {
            return g;
        }
        if (obj instanceof Boolean) {
            return h;
        }
        if (obj instanceof boolean[]) {
            return i;
        }
        if ((obj instanceof String) || obj == null) {
            return j;
        }
        if (obj instanceof String[]) {
            return k;
        }
        if (obj.getClass().isArray() && Parcelable.class.isAssignableFrom(obj.getClass().getComponentType())) {
            return new b(obj.getClass().getComponentType());
        }
        if (obj.getClass().isArray() && Serializable.class.isAssignableFrom(obj.getClass().getComponentType())) {
            return new d(obj.getClass().getComponentType());
        }
        if (obj instanceof Parcelable) {
            return new c(obj.getClass());
        }
        if (obj instanceof Enum) {
            return new a(obj.getClass());
        }
        if (obj instanceof Serializable) {
            return new e(obj.getClass());
        }
        throw new IllegalArgumentException("Object of type " + obj.getClass().getName() + " is not supported for navigation arguments.");
    }

    static {
        boolean z = false;
        f2867a = new u<Integer>(z) { // from class: androidx.navigation.u.1
            @Override // androidx.navigation.u
            public String b() {
                return "integer";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, Integer num) {
                bundle.putInt(str, num.intValue());
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer a(Bundle bundle, String str) {
                return (Integer) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Integer d(String str) {
                if (str.startsWith("0x")) {
                    return Integer.valueOf(Integer.parseInt(str.substring(2), 16));
                }
                return Integer.valueOf(Integer.parseInt(str));
            }
        };
        f2868b = new u<Integer>(z) { // from class: androidx.navigation.u.4
            @Override // androidx.navigation.u
            public String b() {
                return "reference";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, Integer num) {
                bundle.putInt(str, num.intValue());
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Integer a(Bundle bundle, String str) {
                return (Integer) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Integer d(String str) {
                throw new UnsupportedOperationException("References don't support parsing string values.");
            }
        };
        boolean z2 = true;
        f2869c = new u<int[]>(z2) { // from class: androidx.navigation.u.5
            @Override // androidx.navigation.u
            public String b() {
                return "integer[]";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, int[] iArr) {
                bundle.putIntArray(str, iArr);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public int[] a(Bundle bundle, String str) {
                return (int[]) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public int[] d(String str) {
                throw new UnsupportedOperationException("Arrays don't support default values.");
            }
        };
        f2870d = new u<Long>(z) { // from class: androidx.navigation.u.6
            @Override // androidx.navigation.u
            public String b() {
                return "long";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, Long l) {
                bundle.putLong(str, l.longValue());
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Long a(Bundle bundle, String str) {
                return (Long) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Long d(String str) {
                if (str.endsWith("L")) {
                    str = str.substring(0, str.length() - 1);
                }
                if (str.startsWith("0x")) {
                    return Long.valueOf(Long.parseLong(str.substring(2), 16));
                }
                return Long.valueOf(Long.parseLong(str));
            }
        };
        e = new u<long[]>(z2) { // from class: androidx.navigation.u.7
            @Override // androidx.navigation.u
            public String b() {
                return "long[]";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, long[] jArr) {
                bundle.putLongArray(str, jArr);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public long[] a(Bundle bundle, String str) {
                return (long[]) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public long[] d(String str) {
                throw new UnsupportedOperationException("Arrays don't support default values.");
            }
        };
        f = new u<Float>(z) { // from class: androidx.navigation.u.8
            @Override // androidx.navigation.u
            public String b() {
                return "float";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, Float f2) {
                bundle.putFloat(str, f2.floatValue());
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Float a(Bundle bundle, String str) {
                return (Float) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Float d(String str) {
                return Float.valueOf(Float.parseFloat(str));
            }
        };
        g = new u<float[]>(z2) { // from class: androidx.navigation.u.9
            @Override // androidx.navigation.u
            public String b() {
                return "float[]";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, float[] fArr) {
                bundle.putFloatArray(str, fArr);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public float[] a(Bundle bundle, String str) {
                return (float[]) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public float[] d(String str) {
                throw new UnsupportedOperationException("Arrays don't support default values.");
            }
        };
        h = new u<Boolean>(z) { // from class: androidx.navigation.u.10
            @Override // androidx.navigation.u
            public String b() {
                return "boolean";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, Boolean bool) {
                bundle.putBoolean(str, bool.booleanValue());
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Boolean a(Bundle bundle, String str) {
                return (Boolean) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public Boolean d(String str) {
                if ("true".equals(str)) {
                    return true;
                }
                if ("false".equals(str)) {
                    return false;
                }
                throw new IllegalArgumentException("A boolean NavType only accepts \"true\" or \"false\" values.");
            }
        };
        i = new u<boolean[]>(z2) { // from class: androidx.navigation.u.11
            @Override // androidx.navigation.u
            public String b() {
                return "boolean[]";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, boolean[] zArr) {
                bundle.putBooleanArray(str, zArr);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public boolean[] a(Bundle bundle, String str) {
                return (boolean[]) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public boolean[] d(String str) {
                throw new UnsupportedOperationException("Arrays don't support default values.");
            }
        };
        j = new u<String>(z2) { // from class: androidx.navigation.u.2
            @Override // androidx.navigation.u
            public String b() {
                return "string";
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public String d(String str) {
                return str;
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void a(Bundle bundle, String str, String str2) {
                bundle.putString(str, str2);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public String a(Bundle bundle, String str) {
                return (String) bundle.get(str);
            }
        };
        k = new u<String[]>(z2) { // from class: androidx.navigation.u.3
            @Override // androidx.navigation.u
            public String b() {
                return "string[]";
            }

            @Override // androidx.navigation.u
            public void a(Bundle bundle, String str, String[] strArr) {
                bundle.putStringArray(str, strArr);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public String[] a(Bundle bundle, String str) {
                return (String[]) bundle.get(str);
            }

            @Override // androidx.navigation.u
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public String[] d(String str) {
                throw new UnsupportedOperationException("Arrays don't support default values.");
            }
        };
    }

    public static final class c<D> extends u<D> {
        private final Class<D> l;

        public c(Class<D> cls) {
            super(true);
            if (!Parcelable.class.isAssignableFrom(cls) && !Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Parcelable or Serializable.");
            }
            this.l = cls;
        }

        @Override // androidx.navigation.u
        public void a(Bundle bundle, String str, D d2) {
            this.l.cast(d2);
            if (d2 == null || (d2 instanceof Parcelable)) {
                bundle.putParcelable(str, (Parcelable) d2);
            } else if (d2 instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) d2);
            }
        }

        @Override // androidx.navigation.u
        public D a(Bundle bundle, String str) {
            return (D) bundle.get(str);
        }

        @Override // androidx.navigation.u
        /* JADX INFO: renamed from: a */
        public D d(String str) {
            throw new UnsupportedOperationException("Parcelables don't support default values.");
        }

        @Override // androidx.navigation.u
        public String b() {
            return this.l.getName();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.l.equals(((c) obj).l);
        }

        public int hashCode() {
            return this.l.hashCode();
        }
    }

    public static final class b<D extends Parcelable> extends u<D[]> {
        private final Class<D[]> l;

        public b(Class<D> cls) {
            super(true);
            if (!Parcelable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Parcelable.");
            }
            try {
                this.l = (Class<D[]>) Class.forName("[L" + cls.getName() + ";");
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // androidx.navigation.u
        public void a(Bundle bundle, String str, D[] dArr) {
            this.l.cast(dArr);
            bundle.putParcelableArray(str, dArr);
        }

        @Override // androidx.navigation.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public D[] a(Bundle bundle, String str) {
            return (D[]) ((Parcelable[]) bundle.get(str));
        }

        @Override // androidx.navigation.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public D[] d(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.u
        public String b() {
            return this.l.getName();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.l.equals(((b) obj).l);
        }

        public int hashCode() {
            return this.l.hashCode();
        }
    }

    public static class e<D extends Serializable> extends u<D> {
        private final Class<D> l;

        public e(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            }
            if (cls.isEnum()) {
                throw new IllegalArgumentException(cls + " is an Enum. You should use EnumType instead.");
            }
            this.l = cls;
        }

        e(boolean z, Class<D> cls) {
            super(z);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            }
            this.l = cls;
        }

        @Override // androidx.navigation.u
        public void a(Bundle bundle, String str, D d2) {
            this.l.cast(d2);
            bundle.putSerializable(str, d2);
        }

        @Override // androidx.navigation.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public D a(Bundle bundle, String str) {
            return (D) bundle.get(str);
        }

        @Override // androidx.navigation.u
        public D d(String str) {
            throw new UnsupportedOperationException("Serializables don't support default values.");
        }

        @Override // androidx.navigation.u
        public String b() {
            return this.l.getName();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.l.equals(((e) obj).l);
        }

        public int hashCode() {
            return this.l.hashCode();
        }
    }

    public static final class a<D extends Enum> extends e<D> {
        private final Class<D> l;

        public a(Class<D> cls) {
            super(false, cls);
            if (!cls.isEnum()) {
                throw new IllegalArgumentException(cls + " is not an Enum type.");
            }
            this.l = cls;
        }

        @Override // androidx.navigation.u.e
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public D d(String str) {
            for (D d2 : this.l.getEnumConstants()) {
                if (d2.name().equals(str)) {
                    return d2;
                }
            }
            throw new IllegalArgumentException("Enum value " + str + " not found for type " + this.l.getName() + ".");
        }

        @Override // androidx.navigation.u.e, androidx.navigation.u
        public String b() {
            return this.l.getName();
        }
    }

    public static final class d<D extends Serializable> extends u<D[]> {
        private final Class<D[]> l;

        public d(Class<D> cls) {
            super(true);
            if (!Serializable.class.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(cls + " does not implement Serializable.");
            }
            try {
                this.l = (Class<D[]>) Class.forName("[L" + cls.getName() + ";");
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.navigation.u
        public void a(Bundle bundle, String str, D[] dArr) {
            this.l.cast(dArr);
            bundle.putSerializable(str, dArr);
        }

        @Override // androidx.navigation.u
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public D[] a(Bundle bundle, String str) {
            return (D[]) ((Serializable[]) bundle.get(str));
        }

        @Override // androidx.navigation.u
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public D[] d(String str) {
            throw new UnsupportedOperationException("Arrays don't support default values.");
        }

        @Override // androidx.navigation.u
        public String b() {
            return this.l.getName();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            return this.l.equals(((d) obj).l);
        }

        public int hashCode() {
            return this.l.hashCode();
        }
    }
}
