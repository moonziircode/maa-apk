package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class cj implements cr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private cr[] f5482a;

    cj(cr... crVarArr) {
        this.f5482a = crVarArr;
    }

    @Override // com.google.android.gms.f.d.cr
    public final boolean a(Class<?> cls) {
        for (cr crVar : this.f5482a) {
            if (crVar.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.f.d.cr
    public final cq b(Class<?> cls) {
        for (cr crVar : this.f5482a) {
            if (crVar.a(cls)) {
                return crVar.b(cls);
            }
        }
        String strValueOf = String.valueOf(cls.getName());
        throw new UnsupportedOperationException(strValueOf.length() != 0 ? "No factory is available for message type: ".concat(strValueOf) : new String("No factory is available for message type: "));
    }
}
