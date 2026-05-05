package io.b.e.a;

import io.b.i;

/* JADX INFO: loaded from: classes2.dex */
public enum c implements io.b.e.c.a<Object> {
    INSTANCE,
    NEVER;

    @Override // io.b.e.c.b
    public int a(int i) {
        return i & 2;
    }

    @Override // io.b.b.b
    public void a() {
    }

    @Override // io.b.e.c.e
    public Object b() throws Exception {
        return null;
    }

    @Override // io.b.e.c.e
    public boolean c() {
        return true;
    }

    @Override // io.b.e.c.e
    public void d() {
    }

    public static void a(i<?> iVar) {
        iVar.a(INSTANCE);
        iVar.U_();
    }

    public static void a(Throwable th, i<?> iVar) {
        iVar.a(INSTANCE);
        iVar.a(th);
    }

    @Override // io.b.e.c.e
    public boolean a(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
