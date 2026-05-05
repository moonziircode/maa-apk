package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;

/* JADX INFO: loaded from: classes2.dex */
public class i extends c implements FunctionBase, KFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17393a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f17394d;

    public i(int i) {
        this(i, f17383c, null, null, null, 0);
    }

    public i(int i, Object obj, Class cls, String str, String str2, int i2) {
        super(obj, cls, str, str2, (i2 & 1) == 1);
        this.f17393a = i;
        this.f17394d = i2 >> 1;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    /* JADX INFO: renamed from: f */
    public int getF17395a() {
        return this.f17393a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public KFunction h() {
        return (KFunction) super.h();
    }

    @Override // kotlin.jvm.internal.c
    protected KCallable d() {
        return t.a(this);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof i) {
            i iVar = (i) obj;
            return j.a(a(), iVar.a()) && b().equals(iVar.b()) && c().equals(iVar.c()) && this.f17394d == iVar.f17394d && this.f17393a == iVar.f17393a && j.a(e(), iVar.e());
        }
        if (obj instanceof KFunction) {
            return obj.equals(g());
        }
        return false;
    }

    public int hashCode() {
        return (((a() == null ? 0 : a().hashCode() * 31) + b().hashCode()) * 31) + c().hashCode();
    }

    public String toString() {
        KCallable kCallableG = g();
        if (kCallableG != this) {
            return kCallableG.toString();
        }
        if ("<init>".equals(b())) {
            return "constructor (Kotlin reflection is not available)";
        }
        return "function " + b() + " (Kotlin reflection is not available)";
    }
}
