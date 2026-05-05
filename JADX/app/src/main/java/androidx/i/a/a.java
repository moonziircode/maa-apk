package androidx.i.a;

import androidx.lifecycle.aj;
import androidx.lifecycle.p;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.i.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0058a<D> {
        void a(androidx.i.b.a<D> aVar);

        void a(androidx.i.b.a<D> aVar, D d2);
    }

    public abstract void a();

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public static <T extends p & aj> a a(T t) {
        return new b(t, t.getViewModelStore());
    }
}
