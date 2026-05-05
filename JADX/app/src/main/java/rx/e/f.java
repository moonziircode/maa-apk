package rx.e;

import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicReference<b> f18456c = new AtomicReference<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicReference<d> f18457d = new AtomicReference<>();
    private final AtomicReference<h> e = new AtomicReference<>();
    private final AtomicReference<a> f = new AtomicReference<>();
    private final AtomicReference<g> g = new AtomicReference<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f f18455b = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final b f18454a = new b() { // from class: rx.e.f.1
    };

    @Deprecated
    public static f a() {
        return f18455b;
    }

    f() {
    }

    public b b() {
        if (this.f18456c.get() == null) {
            Object objA = a(b.class, System.getProperties());
            if (objA == null) {
                this.f18456c.compareAndSet(null, f18454a);
            } else {
                this.f18456c.compareAndSet(null, (b) objA);
            }
        }
        return this.f18456c.get();
    }

    public d c() {
        if (this.f18457d.get() == null) {
            Object objA = a(d.class, System.getProperties());
            if (objA == null) {
                this.f18457d.compareAndSet(null, e.a());
            } else {
                this.f18457d.compareAndSet(null, (d) objA);
            }
        }
        return this.f18457d.get();
    }

    public h d() {
        if (this.e.get() == null) {
            Object objA = a(h.class, System.getProperties());
            if (objA == null) {
                this.e.compareAndSet(null, i.a());
            } else {
                this.e.compareAndSet(null, (h) objA);
            }
        }
        return this.e.get();
    }

    public a e() {
        if (this.f.get() == null) {
            Object objA = a(a.class, System.getProperties());
            if (objA == null) {
                this.f.compareAndSet(null, new a() { // from class: rx.e.f.2
                });
            } else {
                this.f.compareAndSet(null, (a) objA);
            }
        }
        return this.f.get();
    }

    static Object a(Class<?> cls, Properties properties) {
        Properties properties2 = (Properties) properties.clone();
        String simpleName = cls.getSimpleName();
        String property = properties2.getProperty("rxjava.plugin." + simpleName + ".implementation");
        if (property == null) {
            Iterator it = properties2.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String string = entry.getKey().toString();
                if (string.startsWith("rxjava.plugin.") && string.endsWith(".class") && simpleName.equals(entry.getValue().toString())) {
                    String str = "rxjava.plugin." + string.substring(0, string.length() - 6).substring(14) + ".impl";
                    String property2 = properties2.getProperty(str);
                    if (property2 == null) {
                        throw new IllegalStateException("Implementing class declaration for " + simpleName + " missing: " + str);
                    }
                    property = property2;
                }
            }
        }
        if (property == null) {
            return null;
        }
        try {
            return Class.forName(property).asSubclass(cls).newInstance();
        } catch (ClassCastException e) {
            throw new IllegalStateException(simpleName + " implementation is not an instance of " + simpleName + ": " + property, e);
        } catch (ClassNotFoundException e2) {
            throw new IllegalStateException(simpleName + " implementation class not found: " + property, e2);
        } catch (IllegalAccessException e3) {
            throw new IllegalStateException(simpleName + " implementation not able to be accessed: " + property, e3);
        } catch (InstantiationException e4) {
            throw new IllegalStateException(simpleName + " implementation not able to be instantiated: " + property, e4);
        }
    }

    public g f() {
        if (this.g.get() == null) {
            Object objA = a(g.class, System.getProperties());
            if (objA == null) {
                this.g.compareAndSet(null, g.g());
            } else {
                this.g.compareAndSet(null, (g) objA);
            }
        }
        return this.g.get();
    }
}
