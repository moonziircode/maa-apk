package kotlin.jvm.internal;

import java.io.Serializable;
import kotlin.jvm.KotlinReflectionNotSupportedError;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c implements Serializable, KCallable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f17383c = a.f17387a;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient KCallable f17384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Object f17385b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f17386d;
    private final String e;
    private final String f;
    private final boolean g;

    protected abstract KCallable d();

    private static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a f17387a = new a();

        private a() {
        }
    }

    public c() {
        this(f17383c);
    }

    protected c(Object obj) {
        this(obj, null, null, null, false);
    }

    protected c(Object obj, Class cls, String str, String str2, boolean z) {
        this.f17385b = obj;
        this.f17386d = cls;
        this.e = str;
        this.f = str2;
        this.g = z;
    }

    public Object e() {
        return this.f17385b;
    }

    public KCallable g() {
        KCallable kCallable = this.f17384a;
        if (kCallable != null) {
            return kCallable;
        }
        KCallable kCallableD = d();
        this.f17384a = kCallableD;
        return kCallableD;
    }

    protected KCallable h() {
        KCallable kCallableG = g();
        if (kCallableG != this) {
            return kCallableG;
        }
        throw new KotlinReflectionNotSupportedError();
    }

    public KDeclarationContainer a() {
        Class cls = this.f17386d;
        if (cls == null) {
            return null;
        }
        return this.g ? t.a(cls) : t.b(cls);
    }

    public String b() {
        return this.e;
    }

    public String c() {
        return this.f;
    }

    @Override // kotlin.reflect.KCallable
    public Object a(Object... objArr) {
        return h().a(objArr);
    }
}
