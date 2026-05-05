package io.b.a.b;

import android.os.Handler;
import android.os.Looper;
import io.b.j;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final j f17091a = io.b.a.a.a.a(new Callable<j>() { // from class: io.b.a.b.a.1
        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public j call() throws Exception {
            return C0256a.f17092a;
        }
    });

    /* JADX INFO: renamed from: io.b.a.b.a$a, reason: collision with other inner class name */
    private static final class C0256a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f17092a = new b(new Handler(Looper.getMainLooper()), false);
    }

    public static j a() {
        return io.b.a.a.a.a(f17091a);
    }
}
