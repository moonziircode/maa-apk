package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f2682a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile boolean f2683b = false;

    protected void T_() {
    }

    final void d() {
        this.f2683b = true;
        Map<String, Object> map = this.f2682a;
        if (map != null) {
            synchronized (map) {
                Iterator<Object> it = this.f2682a.values().iterator();
                while (it.hasNext()) {
                    a(it.next());
                }
            }
        }
        T_();
    }

    <T> T a(String str, T t) {
        Object obj;
        synchronized (this.f2682a) {
            obj = this.f2682a.get(str);
            if (obj == null) {
                this.f2682a.put(str, t);
            }
        }
        if (obj != null) {
            t = (T) obj;
        }
        if (this.f2683b) {
            a(t);
        }
        return t;
    }

    <T> T b(String str) {
        T t;
        Map<String, Object> map = this.f2682a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t = (T) this.f2682a.get(str);
        }
        return t;
    }

    private static void a(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
