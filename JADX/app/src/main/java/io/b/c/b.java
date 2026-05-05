package io.b.c;

/* JADX INFO: loaded from: classes2.dex */
public final class b {
    public static RuntimeException a(Throwable th) {
        throw io.b.e.h.d.a(th);
    }

    public static void b(Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
