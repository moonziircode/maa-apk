package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class jv implements kd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kd[] f6086a;

    jv(kd... kdVarArr) {
        this.f6086a = kdVarArr;
    }

    @Override // com.google.android.gms.f.j.kd
    public final kc a(Class<?> cls) {
        kd[] kdVarArr = this.f6086a;
        for (int i = 0; i < 2; i++) {
            kd kdVar = kdVarArr[i];
            if (kdVar.b(cls)) {
                return kdVar.a(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }

    @Override // com.google.android.gms.f.j.kd
    public final boolean b(Class<?> cls) {
        kd[] kdVarArr = this.f6086a;
        for (int i = 0; i < 2; i++) {
            if (kdVarArr[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
