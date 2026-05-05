package com.google.b;

import com.google.b.a;
import com.google.b.aa;
import com.google.b.ar;
import com.google.b.bv;
import com.google.b.u;
import com.google.b.y;
import com.google.b.y.a;
import com.google.firebase.perf.f.a;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class y<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.b.a<MessageType, BuilderType> {
    private static Map<Object, y<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    protected bq unknownFields = bq.a();
    protected int memoizedSerializedSize = -1;

    public interface d extends as {
    }

    public enum g {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected abstract Object a(g gVar, Object obj, Object obj2);

    @Override // com.google.b.ar
    public final ba<MessageType> A() {
        return (ba) a(g.GET_PARSER);
    }

    @Override // com.google.b.as
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public final MessageType N() {
        return (MessageType) a(g.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.b.ar
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public final BuilderType M() {
        return (BuilderType) a(g.NEW_BUILDER);
    }

    public String toString() {
        return at.a(this, super.toString());
    }

    public int hashCode() {
        if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
        }
        this.memoizedHashCode = bd.a().a(this).a(this);
        return this.memoizedHashCode;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return bd.a().a(this).a(this, (y) obj);
        }
        return false;
    }

    protected void D() {
        bd.a().a(this).c(this);
    }

    protected final <MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType E() {
        return (BuilderType) a(g.NEW_BUILDER);
    }

    @Override // com.google.b.as
    public final boolean F() {
        Boolean bool = Boolean.TRUE;
        return a(this, true);
    }

    @Override // com.google.b.ar
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public final BuilderType L() {
        BuilderType buildertype = (BuilderType) a(g.NEW_BUILDER);
        buildertype.b(this);
        return buildertype;
    }

    protected Object a(g gVar, Object obj) {
        return a(gVar, obj, (Object) null);
    }

    protected Object a(g gVar) {
        return a(gVar, (Object) null, (Object) null);
    }

    @Override // com.google.b.a
    int y() {
        return this.memoizedSerializedSize;
    }

    @Override // com.google.b.a
    void b(int i) {
        this.memoizedSerializedSize = i;
    }

    @Override // com.google.b.ar
    public void a(k kVar) throws IOException {
        bd.a().a(this).a(this, l.a(kVar));
    }

    @Override // com.google.b.ar
    public int H() {
        if (this.memoizedSerializedSize == -1) {
            this.memoizedSerializedSize = bd.a().a(this).b(this);
        }
        return this.memoizedSerializedSize;
    }

    Object I() throws Exception {
        return a(g.BUILD_MESSAGE_INFO);
    }

    static <T extends y<?, ?>> T a(Class<T> cls) {
        y<?, ?> yVar = defaultInstanceMap.get(cls);
        if (yVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                yVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (yVar == null) {
            yVar = (T) ((y) bt.a(cls)).N();
            if (yVar == null) {
                throw new IllegalStateException();
            }
            defaultInstanceMap.put(cls, yVar);
        }
        return (T) yVar;
    }

    protected static <T extends y<?, ?>> void a(Class<T> cls, T t) {
        defaultInstanceMap.put(cls, t);
    }

    protected static Object a(ar arVar, String str, Object[] objArr) {
        return new bg(arVar, str, objArr);
    }

    public static abstract class a<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends a.AbstractC0191a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected MessageType f9121a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected boolean f9122b = false;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final MessageType f9123c;

        protected a(MessageType messagetype) {
            this.f9123c = messagetype;
            this.f9121a = (MessageType) messagetype.a(g.NEW_MUTABLE_INSTANCE);
        }

        protected final void j() {
            if (this.f9122b) {
                k();
                this.f9122b = false;
            }
        }

        protected void k() {
            MessageType messagetype = (MessageType) this.f9121a.a(g.NEW_MUTABLE_INSTANCE);
            a(messagetype, this.f9121a);
            this.f9121a = messagetype;
        }

        @Override // com.google.b.as
        public final boolean F() {
            return y.a(this.f9121a, false);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.b.a.AbstractC0191a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType i() {
            a.C0231a c0231a = (BuilderType) N().M();
            c0231a.b(p());
            return c0231a;
        }

        @Override // com.google.b.ar.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public MessageType p() {
            if (this.f9122b) {
                return this.f9121a;
            }
            this.f9121a.D();
            this.f9122b = true;
            return this.f9121a;
        }

        @Override // com.google.b.ar.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public final MessageType q() {
            MessageType messagetype = (MessageType) p();
            if (messagetype.F()) {
                return messagetype;
            }
            throw b((ar) messagetype);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.b.a.AbstractC0191a
        public BuilderType a(MessageType messagetype) {
            return (BuilderType) b((y) messagetype);
        }

        public BuilderType b(MessageType messagetype) {
            j();
            a(this.f9121a, messagetype);
            return this;
        }

        private void a(MessageType messagetype, MessageType messagetype2) {
            bd.a().a(messagetype).b(messagetype, messagetype2);
        }

        @Override // com.google.b.as
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public MessageType N() {
            return this.f9123c;
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType extends Object<MessageType, BuilderType>> extends y<MessageType, BuilderType> implements d<MessageType, BuilderType> {
        protected u<e> extensions = u.b();

        @Override // com.google.b.y, com.google.b.ar
        public /* synthetic */ ar.a L() {
            return super.L();
        }

        @Override // com.google.b.y, com.google.b.ar
        public /* synthetic */ ar.a M() {
            return super.M();
        }

        @Override // com.google.b.y, com.google.b.as
        public /* synthetic */ ar N() {
            return super.N();
        }

        u<e> a() {
            if (this.extensions.e()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }
    }

    static final class e implements u.a<e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final aa.d<?> f9125a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f9126b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final bv.a f9127c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f9128d;
        final boolean e;

        @Override // com.google.b.u.a
        public int a() {
            return this.f9126b;
        }

        @Override // com.google.b.u.a
        public bv.a b() {
            return this.f9127c;
        }

        @Override // com.google.b.u.a
        public bv.b c() {
            return this.f9127c.a();
        }

        @Override // com.google.b.u.a
        public boolean d() {
            return this.f9128d;
        }

        @Override // com.google.b.u.a
        public boolean e() {
            return this.e;
        }

        public aa.d<?> f() {
            return this.f9125a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.b.u.a
        public ar.a a(ar.a aVar, ar arVar) {
            return ((a) aVar).b((y) arVar);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.f9126b - eVar.f9126b;
        }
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

    public static class f<ContainingType extends ar, Type> extends n<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ar f9129a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final e f9130b;

        public int a() {
            return this.f9130b.a();
        }

        public ar b() {
            return this.f9129a;
        }

        public bv.a c() {
            return this.f9130b.b();
        }

        public boolean d() {
            return this.f9130b.f9128d;
        }
    }

    protected static final <T extends y<T, ?>> boolean a(T t, boolean z) {
        byte bByteValue = ((Byte) t.a(g.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = bd.a().a(t).d(t);
        if (z) {
            t.a(g.SET_MEMOIZED_IS_INITIALIZED, zD ? t : null);
        }
        return zD;
    }

    protected static aa.g J() {
        return z.d();
    }

    protected static aa.g a(aa.g gVar) {
        int size = gVar.size();
        return gVar.e(size == 0 ? 10 : size * 2);
    }

    protected static <E> aa.j<E> K() {
        return be.d();
    }

    protected static <E> aa.j<E> a(aa.j<E> jVar) {
        int size = jVar.size();
        return jVar.e(size == 0 ? 10 : size * 2);
    }

    protected static class b<T extends y<T, ?>> extends com.google.b.b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final T f9124a;

        public b(T t) {
            this.f9124a = t;
        }

        @Override // com.google.b.ba
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public T b(i iVar, p pVar) throws ab {
            return (T) y.a(this.f9124a, iVar, pVar);
        }
    }

    static <T extends y<T, ?>> T a(T t, i iVar, p pVar) throws ab {
        T t2 = (T) t.a(g.NEW_MUTABLE_INSTANCE);
        try {
            bi biVarA = bd.a().a(t2);
            biVarA.a(t2, j.a(iVar), pVar);
            biVarA.c(t2);
            return t2;
        } catch (IOException e2) {
            if (e2.getCause() instanceof ab) {
                throw ((ab) e2.getCause());
            }
            throw new ab(e2.getMessage()).a(t2);
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof ab) {
                throw ((ab) e3.getCause());
            }
            throw e3;
        }
    }
}
