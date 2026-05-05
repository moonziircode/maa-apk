package com.google.android.gms.f.j;

import com.google.android.gms.f.j.is;
import com.google.android.gms.f.j.iw;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class iw<MessageType extends iw<MessageType, BuilderType>, BuilderType extends is<MessageType, BuilderType>> extends hd<MessageType, BuilderType> {
    private static final Map<Object, iw<?, ?>> zza = new ConcurrentHashMap();
    protected lj zzc = lj.c();
    protected int zzd = -1;

    static <T extends iw> T a(Class<T> cls) {
        Map<Object, iw<?, ?>> map = zza;
        iw<?, ?> iwVar = map.get(cls);
        if (iwVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                iwVar = map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (iwVar == null) {
            iwVar = (iw) ((iw) ls.a(cls)).a(6, (Object) null, (Object) null);
            if (iwVar == null) {
                throw new IllegalStateException();
            }
            map.put(cls, iwVar);
        }
        return iwVar;
    }

    protected static jd a(jd jdVar) {
        int size = jdVar.size();
        return jdVar.a(size == 0 ? 10 : size + size);
    }

    protected static <E> je<E> a(je<E> jeVar) {
        int size = jeVar.size();
        return jeVar.a(size == 0 ? 10 : size + size);
    }

    protected static Object a(kf kfVar, String str, Object[] objArr) {
        return new kp(kfVar, str, objArr);
    }

    static Object a(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static <T extends iw> void a(Class<T> cls, T t) {
        zza.put(cls, t);
    }

    protected static jc ao() {
        return iy.d();
    }

    protected static jd ap() {
        return jt.d();
    }

    protected static <E> je<E> aq() {
        return ko.d();
    }

    protected abstract Object a(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.f.j.kf
    public final void a(id idVar) throws IOException {
        kn.a().a(getClass()).a(this, ie.a(idVar));
    }

    @Override // com.google.android.gms.f.j.hd
    final int ai() {
        return this.zzd;
    }

    @Override // com.google.android.gms.f.j.kf
    public final int al() {
        int i = this.zzd;
        if (i != -1) {
            return i;
        }
        int iA = kn.a().a(getClass()).a(this);
        this.zzd = iA;
        return iA;
    }

    protected final <MessageType extends iw<MessageType, BuilderType>, BuilderType extends is<MessageType, BuilderType>> BuilderType am() {
        return (BuilderType) a(5, (Object) null, (Object) null);
    }

    public final BuilderType an() {
        BuilderType buildertype = (BuilderType) a(5, (Object) null, (Object) null);
        buildertype.a(this);
        return buildertype;
    }

    @Override // com.google.android.gms.f.j.kf
    public final /* synthetic */ ke ar() {
        return (is) a(5, (Object) null, (Object) null);
    }

    @Override // com.google.android.gms.f.j.kf
    public final /* synthetic */ ke as() {
        is isVar = (is) a(5, (Object) null, (Object) null);
        isVar.a(this);
        return isVar;
    }

    @Override // com.google.android.gms.f.j.hd
    final void c(int i) {
        this.zzd = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return kn.a().a(getClass()).b(this, (iw) obj);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iB = kn.a().a(getClass()).b(this);
        this.zzb = iB;
        return iB;
    }

    @Override // com.google.android.gms.f.j.kg
    public final /* synthetic */ kf n_() {
        return (iw) a(6, (Object) null, (Object) null);
    }

    public final String toString() {
        return kh.a(this, super.toString());
    }
}
