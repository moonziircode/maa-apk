package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;
import com.google.android.gms.f.d.bj.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class bj<MessageType extends bj<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends t<MessageType, BuilderType> {
    private static Map<Object, bj<?, ?>> zzjr = new ConcurrentHashMap();
    protected ed zzjp = ed.a();
    private int zzjq = -1;

    public static abstract class a<MessageType extends bj<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends u<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected MessageType f5433a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f5434b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final MessageType f5435c;

        protected a(MessageType messagetype) {
            this.f5435c = messagetype;
            this.f5433a = (MessageType) messagetype.a(g.f5448d, null, null);
        }

        private static void a(MessageType messagetype, MessageType messagetype2) {
            df.a().a(messagetype).b(messagetype, messagetype2);
        }

        @Override // com.google.android.gms.f.d.u
        public final BuilderType a(MessageType messagetype) {
            b();
            a(this.f5433a, messagetype);
            return this;
        }

        @Override // com.google.android.gms.f.d.u
        /* JADX INFO: renamed from: a */
        public final /* synthetic */ u clone() {
            return (a) clone();
        }

        protected void b() {
            if (this.f5434b) {
                MessageType messagetype = (MessageType) this.f5433a.a(g.f5448d, null, null);
                a(messagetype, this.f5433a);
                this.f5433a = messagetype;
                this.f5434b = false;
            }
        }

        @Override // com.google.android.gms.f.d.ct
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public MessageType f() {
            if (this.f5434b) {
                return this.f5433a;
            }
            MessageType messagetype = this.f5433a;
            df.a().a(messagetype).c(messagetype);
            this.f5434b = true;
            return this.f5433a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.f.d.u
        public /* synthetic */ Object clone() throws CloneNotSupportedException {
            a aVar = (a) this.f5435c.a(g.e, null, null);
            aVar.a((bj) f());
            return aVar;
        }

        @Override // com.google.android.gms.f.d.cu
        public final boolean d() {
            return bj.a(this.f5433a, false);
        }

        public final MessageType e() {
            MessageType messagetype = (MessageType) f();
            Boolean bool = Boolean.TRUE;
            byte bByteValue = ((Byte) messagetype.a(g.f5445a, null, null)).byteValue();
            boolean zD = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zD = false;
                } else {
                    zD = df.a().a(messagetype).d(messagetype);
                    messagetype.a(g.f5446b, zD ? messagetype : null, null);
                }
            }
            if (zD) {
                return messagetype;
            }
            throw new eb(messagetype);
        }

        @Override // com.google.android.gms.f.d.ct
        public final /* synthetic */ cs g() {
            bj bjVar = (bj) f();
            Boolean bool = Boolean.TRUE;
            byte bByteValue = ((Byte) bjVar.a(g.f5445a, (Object) null, (Object) null)).byteValue();
            boolean zD = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zD = false;
                } else {
                    zD = df.a().a(bjVar).d(bjVar);
                    bjVar.a(g.f5446b, zD ? bjVar : null, (Object) null);
                }
            }
            if (zD) {
                return bjVar;
            }
            throw new eb(bjVar);
        }

        @Override // com.google.android.gms.f.d.cu
        public final /* synthetic */ cs k() {
            return this.f5435c;
        }
    }

    public static class b<T extends bj<T, ?>> extends v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private T f5436a;

        public b(T t) {
            this.f5436a = t;
        }
    }

    public static abstract class c<MessageType extends d<MessageType, BuilderType>, BuilderType extends c<MessageType, BuilderType>> extends a<MessageType, BuilderType> implements cu {
        protected c(MessageType messagetype) {
            super(messagetype);
        }

        @Override // com.google.android.gms.f.d.bj.a
        protected final void b() {
            if (this.f5434b) {
                super.b();
                ((d) this.f5433a).zzjv = (ba) ((d) this.f5433a).zzjv.clone();
            }
        }

        @Override // com.google.android.gms.f.d.bj.a
        /* JADX INFO: renamed from: c */
        public final /* synthetic */ bj f() {
            return (d) f();
        }

        @Override // com.google.android.gms.f.d.bj.a, com.google.android.gms.f.d.ct
        public final /* synthetic */ cs f() {
            MessageType messagetype;
            if (this.f5434b) {
                messagetype = this.f5433a;
            } else {
                ((d) this.f5433a).zzjv.c();
                messagetype = (MessageType) super.f();
            }
            return messagetype;
        }
    }

    public static abstract class d<MessageType extends d<MessageType, BuilderType>, BuilderType extends c<MessageType, BuilderType>> extends bj<MessageType, BuilderType> implements cu {
        protected ba<e> zzjv = ba.a();
    }

    static final class e implements bd<e> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final er f5438b;
        private final bn<?> e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f5437a = 66321687;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f5439c = false;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f5440d = false;

        e(bn<?> bnVar, int i, er erVar, boolean z, boolean z2) {
            this.f5438b = erVar;
        }

        @Override // com.google.android.gms.f.d.bd
        public final int a() {
            return this.f5437a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.gms.f.d.bd
        public final ct a(ct ctVar, cs csVar) {
            return ((a) ctVar).a((bj) csVar);
        }

        @Override // com.google.android.gms.f.d.bd
        public final cz a(cz czVar, cz czVar2) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.android.gms.f.d.bd
        public final er b() {
            return this.f5438b;
        }

        @Override // com.google.android.gms.f.d.bd
        public final ew c() {
            return this.f5438b.a();
        }

        @Override // java.lang.Comparable
        public final /* synthetic */ int compareTo(Object obj) {
            return this.f5437a - ((e) obj).f5437a;
        }

        @Override // com.google.android.gms.f.d.bd
        public final boolean d() {
            return false;
        }

        @Override // com.google.android.gms.f.d.bd
        public final boolean e() {
            return false;
        }
    }

    public static class f<ContainingType extends cs, Type> extends at<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ContainingType f5441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Type f5442b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final cs f5443c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final e f5444d;

        f(ContainingType containingtype, Type type, cs csVar, e eVar, Class cls) {
            if (containingtype == null) {
                throw new IllegalArgumentException("Null containingTypeDefaultInstance");
            }
            if (eVar.f5438b == er.k && csVar == null) {
                throw new IllegalArgumentException("Null messageDefaultInstance");
            }
            this.f5441a = containingtype;
            this.f5442b = type;
            this.f5443c = csVar;
            this.f5444d = eVar;
        }
    }

    public enum g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int f5445a = 1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f5446b = 2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f5447c = 3;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f5448d = 4;
        public static final int e = 5;
        public static final int f = 6;
        public static final int g = 7;
        public static final int h = 1;
        public static final int i = 2;
        public static final int j = 1;
        public static final int k = 2;
        private static final /* synthetic */ int[] l = {1, 2, 3, 4, 5, 6, 7};
        private static final /* synthetic */ int[] m = {1, 2};
        private static final /* synthetic */ int[] n = {1, 2};

        public static int[] a() {
            return (int[]) l.clone();
        }
    }

    public static <ContainingType extends cs, Type> f<ContainingType, Type> a(ContainingType containingtype, Type type, cs csVar, bn<?> bnVar, int i, er erVar, Class cls) {
        return new f<>(containingtype, type, csVar, new e(null, 66321687, erVar, false, false), cls);
    }

    protected static <T extends bj<T, ?>> T a(T t, byte[] bArr) throws br {
        fj fjVar = (T) b(t, bArr);
        if (fjVar != null) {
            Boolean bool = Boolean.TRUE;
            byte bByteValue = ((Byte) fjVar.a(g.f5445a, (Object) null, (Object) null)).byteValue();
            boolean zD = true;
            if (bByteValue != 1) {
                if (bByteValue == 0) {
                    zD = false;
                } else {
                    zD = df.a().a(fjVar).d(fjVar);
                    fjVar.a(g.f5446b, zD ? fjVar : null, (Object) null);
                }
            }
            if (!zD) {
                throw new br(new eb(fjVar).getMessage()).a(fjVar);
            }
        }
        return fjVar;
    }

    static <T extends bj<?, ?>> T a(Class<T> cls) {
        T t = (T) zzjr.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) zzjr.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (t != null) {
            return t;
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new IllegalStateException(strValueOf.length() != 0 ? "Unable to get default instance for: ".concat(strValueOf) : new String("Unable to get default instance for: "));
    }

    protected static Object a(cs csVar, String str, Object[] objArr) {
        return new dh(csVar, str, objArr);
    }

    static Object a(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static <T extends bj<?, ?>> void a(Class<T> cls, T t) {
        zzjr.put(cls, t);
    }

    protected static final <T extends bj<T, ?>> boolean a(T t, boolean z) {
        byte bByteValue = ((Byte) t.a(g.f5445a, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        return df.a().a(t).d(t);
    }

    private static <T extends bj<T, ?>> T b(T t, byte[] bArr) throws br {
        T t2 = (T) t.a(g.f5448d, null, null);
        try {
            df.a().a(t2).a(t2, bArr, 0, bArr.length, new z());
            df.a().a(t2).c(t2);
            if (t2.zzex == 0) {
                return t2;
            }
            throw new RuntimeException();
        } catch (IOException e2) {
            if (e2.getCause() instanceof br) {
                throw ((br) e2.getCause());
            }
            throw new br(e2.getMessage()).a(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw br.a().a(t2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.f.d.bk, com.google.android.gms.f.d.bo] */
    protected static bo f() {
        return bk.d();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.google.android.gms.f.d.bp, com.google.android.gms.f.d.cg] */
    protected static bp g() {
        return cg.d();
    }

    protected static <E> bq<E> h() {
        return dg.d();
    }

    protected abstract Object a(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.f.d.t
    final void a(int i) {
        this.zzjq = i;
    }

    @Override // com.google.android.gms.f.d.cs
    public final void a(ap apVar) throws IOException {
        df.a().a((Class) getClass()).a(this, ar.a(apVar));
    }

    @Override // com.google.android.gms.f.d.t
    final int c() {
        return this.zzjq;
    }

    @Override // com.google.android.gms.f.d.cu
    public final boolean d() {
        Boolean bool = Boolean.TRUE;
        byte bByteValue = ((Byte) a(g.f5445a, (Object) null, (Object) null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = df.a().a(this).d(this);
        a(g.f5446b, zD ? this : null, (Object) null);
        return zD;
    }

    @Override // com.google.android.gms.f.d.cs
    public final int e() {
        if (this.zzjq == -1) {
            this.zzjq = df.a().a(this).b(this);
        }
        return this.zzjq;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (((bj) a(g.f, (Object) null, (Object) null)).getClass().isInstance(obj)) {
            return df.a().a(this).a(this, (bj) obj);
        }
        return false;
    }

    public int hashCode() {
        if (this.zzex != 0) {
            return this.zzex;
        }
        this.zzex = df.a().a(this).a(this);
        return this.zzex;
    }

    @Override // com.google.android.gms.f.d.cs
    public final /* synthetic */ ct i() {
        a aVar = (a) a(g.e, (Object) null, (Object) null);
        aVar.a(this);
        return aVar;
    }

    @Override // com.google.android.gms.f.d.cs
    public final /* synthetic */ ct j() {
        return (a) a(g.e, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.f.d.cu
    public final /* synthetic */ cs k() {
        return (bj) a(g.f, (Object) null, (Object) null);
    }

    public String toString() {
        return cv.a(this, super.toString());
    }
}
