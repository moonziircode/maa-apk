package androidx.versionedparcelable;

import android.os.Parcelable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final androidx.b.a<String, Method> f3297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final androidx.b.a<String, Method> f3298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final androidx.b.a<String, Class> f3299c;

    protected abstract void a(int i);

    protected abstract void a(Parcelable parcelable);

    protected abstract void a(CharSequence charSequence);

    protected abstract void a(String str);

    protected abstract void a(boolean z);

    public void a(boolean z, boolean z2) {
    }

    protected abstract void a(byte[] bArr);

    public boolean a() {
        return false;
    }

    protected abstract void b();

    protected abstract boolean b(int i);

    protected abstract b c();

    protected abstract void c(int i);

    protected abstract int d();

    protected abstract String e();

    protected abstract byte[] f();

    protected abstract CharSequence g();

    protected abstract <T extends Parcelable> T h();

    protected abstract boolean i();

    public b(androidx.b.a<String, Method> aVar, androidx.b.a<String, Method> aVar2, androidx.b.a<String, Class> aVar3) {
        this.f3297a = aVar;
        this.f3298b = aVar2;
        this.f3299c = aVar3;
    }

    public void a(boolean z, int i) {
        c(i);
        a(z);
    }

    public void a(byte[] bArr, int i) {
        c(i);
        a(bArr);
    }

    public void a(CharSequence charSequence, int i) {
        c(i);
        a(charSequence);
    }

    public void a(int i, int i2) {
        c(i2);
        a(i);
    }

    public void a(String str, int i) {
        c(i);
        a(str);
    }

    public void a(Parcelable parcelable, int i) {
        c(i);
        a(parcelable);
    }

    public boolean b(boolean z, int i) {
        return !b(i) ? z : i();
    }

    public int b(int i, int i2) {
        return !b(i2) ? i : d();
    }

    public String b(String str, int i) {
        return !b(i) ? str : e();
    }

    public byte[] b(byte[] bArr, int i) {
        return !b(i) ? bArr : f();
    }

    public <T extends Parcelable> T b(T t, int i) {
        return !b(i) ? t : (T) h();
    }

    public CharSequence b(CharSequence charSequence, int i) {
        return !b(i) ? charSequence : g();
    }

    public void a(d dVar, int i) {
        c(i);
        a(dVar);
    }

    protected void a(d dVar) {
        if (dVar == null) {
            a((String) null);
            return;
        }
        b(dVar);
        b bVarC = c();
        a(dVar, bVarC);
        bVarC.b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(d dVar) {
        try {
            a(b((Class<? extends d>) dVar.getClass()).getName());
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(dVar.getClass().getSimpleName() + " does not have a Parcelizer", e);
        }
    }

    public <T extends d> T b(T t, int i) {
        return !b(i) ? t : (T) j();
    }

    protected <T extends d> T j() {
        String strE = e();
        if (strE == null) {
            return null;
        }
        return (T) a(strE, c());
    }

    protected <T extends d> T a(String str, b bVar) {
        try {
            return (T) b(str).invoke(null, bVar);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    protected <T extends d> void a(T t, b bVar) {
        try {
            a(t.getClass()).invoke(null, t, bVar);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e2);
        } catch (NoSuchMethodException e3) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e3);
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e4);
        }
    }

    private Method b(String str) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f3297a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, b.class.getClassLoader()).getDeclaredMethod("read", b.class);
        this.f3297a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Method a(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException {
        Method method = this.f3298b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsB = b((Class<? extends d>) cls);
        System.currentTimeMillis();
        Method declaredMethod = clsB.getDeclaredMethod("write", cls, b.class);
        this.f3298b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    private Class b(Class<? extends d> cls) throws ClassNotFoundException {
        Class cls2 = this.f3299c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f3299c.put(cls.getName(), cls3);
        return cls3;
    }
}
