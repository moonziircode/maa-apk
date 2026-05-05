package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p extends c implements KProperty {
    public p() {
    }

    public p(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, (i & 1) == 1);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.jvm.internal.c
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public KProperty h() {
        return (KProperty) super.h();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof p) {
            p pVar = (p) obj;
            return a().equals(pVar.a()) && b().equals(pVar.b()) && c().equals(pVar.c()) && j.a(e(), pVar.e());
        }
        if (obj instanceof KProperty) {
            return obj.equals(g());
        }
        return false;
    }

    public int hashCode() {
        return (((a().hashCode() * 31) + b().hashCode()) * 31) + c().hashCode();
    }

    public String toString() {
        KCallable kCallableG = g();
        if (kCallableG != this) {
            return kCallableG.toString();
        }
        return "property " + b() + " (Kotlin reflection is not available)";
    }
}
