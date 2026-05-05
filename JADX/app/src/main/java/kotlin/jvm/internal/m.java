package kotlin.jvm.internal;

import kotlin.reflect.KCallable;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KProperty1;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m extends l implements KMutableProperty1 {
    public m(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    @Override // kotlin.jvm.internal.c
    protected KCallable d() {
        return t.a(this);
    }

    @Override // kotlin.jvm.functions.Function1
    public Object a(Object obj) {
        return b(obj);
    }

    @Override // kotlin.reflect.KProperty1
    public KProperty1.a f() {
        return ((KMutableProperty1) h()).f();
    }
}
