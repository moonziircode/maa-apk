package androidx.c.a;

import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<V> implements com.google.a.a.a.a<V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final AbstractC0019a f809b;
    private static final Object g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    volatile Object f810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    volatile d f811d;
    volatile h e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final boolean f808a = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    private static final Logger f = Logger.getLogger(a.class.getName());

    protected void a() {
    }

    protected void b() {
    }

    static {
        AbstractC0019a gVar;
        try {
            gVar = new e(AtomicReferenceFieldUpdater.newUpdater(h.class, Thread.class, "b"), AtomicReferenceFieldUpdater.newUpdater(h.class, h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(a.class, h.class, "e"), AtomicReferenceFieldUpdater.newUpdater(a.class, d.class, "d"), AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "c"));
            th = null;
        } catch (Throwable th) {
            th = th;
            gVar = new g();
        }
        f809b = gVar;
        if (th != null) {
            f.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    private static final class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f828a = new h(false);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        volatile Thread f829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        volatile h f830c;

        h(boolean z) {
        }

        h() {
            a.f809b.a(this, Thread.currentThread());
        }

        void a(h hVar) {
            a.f809b.a(this, hVar);
        }

        void a() {
            Thread thread = this.f829b;
            if (thread != null) {
                this.f829b = null;
                LockSupport.unpark(thread);
            }
        }
    }

    private void a(h hVar) {
        hVar.f829b = null;
        while (true) {
            h hVar2 = this.e;
            if (hVar2 == h.f828a) {
                return;
            }
            h hVar3 = null;
            while (hVar2 != null) {
                h hVar4 = hVar2.f830c;
                if (hVar2.f829b != null) {
                    hVar3 = hVar2;
                } else if (hVar3 != null) {
                    hVar3.f830c = hVar4;
                    if (hVar3.f829b == null) {
                        break;
                    }
                } else if (!f809b.a((a<?>) this, hVar2, hVar4)) {
                    break;
                }
                hVar2 = hVar4;
            }
            return;
        }
    }

    private static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f818a = new d(null, null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Runnable f819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Executor f820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        d f821d;

        d(Runnable runnable, Executor executor) {
            this.f819b = runnable;
            this.f820c = executor;
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f816a = new c(new Throwable("Failure occurred while trying to finish a future.") { // from class: androidx.c.a.a.c.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Throwable f817b;

        c(Throwable th) {
            this.f817b = (Throwable) a.b(th);
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final b f813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final Throwable f815d;

        static {
            if (a.f808a) {
                f813b = null;
                f812a = null;
            } else {
                f813b = new b(false, null);
                f812a = new b(true, null);
            }
        }

        b(boolean z, Throwable th) {
            this.f814c = z;
            this.f815d = th;
        }
    }

    private static final class f<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<V> f826a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.google.a.a.a.a<? extends V> f827b;

        @Override // java.lang.Runnable
        public void run() {
            if (this.f826a.f810c != this) {
                return;
            }
            if (a.f809b.a((a<?>) this.f826a, (Object) this, a.a((com.google.a.a.a.a<?>) this.f827b))) {
                a.a((a<?>) this.f826a);
            }
        }
    }

    protected a() {
    }

    @Override // java.util.concurrent.Future
    public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f810c;
        if ((obj != null) & (!(obj instanceof f))) {
            return c(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            h hVar = this.e;
            if (hVar != h.f828a) {
                h hVar2 = new h();
                do {
                    hVar2.a(hVar);
                    if (f809b.a((a<?>) this, hVar, hVar2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                a(hVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f810c;
                            if ((obj2 != null) & (!(obj2 instanceof f))) {
                                return c(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        a(hVar2);
                    } else {
                        hVar = this.e;
                    }
                } while (hVar != h.f828a);
            }
            return c(this.f810c);
        }
        while (nanos > 0) {
            Object obj3 = this.f810c;
            if ((obj3 != null) & (!(obj3 instanceof f))) {
                return c(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String lowerCase = timeUnit.toString().toLowerCase(Locale.ROOT);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(Locale.ROOT);
        if (nanos + 1000 < 0) {
            String str2 = str + " (plus ";
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String str3 = str2 + jConvert + " " + lowerCase;
                if (z) {
                    str3 = str3 + ",";
                }
                str2 = str3 + " ";
            }
            if (z) {
                str2 = str2 + nanos2 + " nanoseconds ";
            }
            str = str2 + "delay)";
        }
        if (isDone()) {
            throw new TimeoutException(str + " but future completed as timeout expired");
        }
        throw new TimeoutException(str + " for " + string);
    }

    @Override // java.util.concurrent.Future
    public final V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj2 = this.f810c;
        if ((obj2 != null) & (!(obj2 instanceof f))) {
            return c(obj2);
        }
        h hVar = this.e;
        if (hVar != h.f828a) {
            h hVar2 = new h();
            do {
                hVar2.a(hVar);
                if (f809b.a((a<?>) this, hVar, hVar2)) {
                    do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                            a(hVar2);
                            throw new InterruptedException();
                        }
                        obj = this.f810c;
                    } while (!((obj != null) & (!(obj instanceof f))));
                    return c(obj);
                }
                hVar = this.e;
            } while (hVar != h.f828a);
        }
        return c(this.f810c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V c(Object obj) throws ExecutionException {
        if (obj instanceof b) {
            throw a("Task was cancelled.", ((b) obj).f815d);
        }
        if (obj instanceof c) {
            throw new ExecutionException(((c) obj).f817b);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r0 instanceof f)) & (this.f810c != null);
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f810c instanceof b;
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.f810c;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        b bVar = f808a ? new b(z, new CancellationException("Future.cancel() was called.")) : z ? b.f812a : b.f813b;
        boolean z2 = false;
        a<V> aVar = this;
        while (true) {
            if (f809b.a((a<?>) aVar, obj, (Object) bVar)) {
                if (z) {
                    aVar.a();
                }
                a((a<?>) aVar);
                if (!(obj instanceof f)) {
                    return true;
                }
                com.google.a.a.a.a<? extends V> aVar2 = ((f) obj).f827b;
                if (aVar2 instanceof a) {
                    aVar = (a) aVar2;
                    obj = aVar.f810c;
                    if (!(obj == null) && !(obj instanceof f)) {
                        return true;
                    }
                    z2 = true;
                } else {
                    aVar2.cancel(z);
                    return true;
                }
            } else {
                obj = aVar.f810c;
                if (!(obj instanceof f)) {
                    return z2;
                }
            }
        }
    }

    @Override // com.google.a.a.a.a
    public final void a(Runnable runnable, Executor executor) {
        b(runnable);
        b(executor);
        d dVar = this.f811d;
        if (dVar != d.f818a) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f821d = dVar;
                if (f809b.a((a<?>) this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f811d;
                }
            } while (dVar != d.f818a);
        }
        b(runnable, executor);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    protected boolean a(V v) {
        if (v == null) {
            v = (V) g;
        }
        if (!f809b.a((a<?>) this, (Object) null, (Object) v)) {
            return false;
        }
        a((a<?>) this);
        return true;
    }

    protected boolean a(Throwable th) {
        if (!f809b.a((a<?>) this, (Object) null, (Object) new c((Throwable) b(th)))) {
            return false;
        }
        a((a<?>) this);
        return true;
    }

    static Object a(com.google.a.a.a.a<?> aVar) {
        if (aVar instanceof a) {
            Object obj = ((a) aVar).f810c;
            if (!(obj instanceof b)) {
                return obj;
            }
            b bVar = (b) obj;
            return bVar.f814c ? bVar.f815d != null ? new b(false, bVar.f815d) : b.f813b : obj;
        }
        boolean zIsCancelled = aVar.isCancelled();
        if ((!f808a) & zIsCancelled) {
            return b.f813b;
        }
        try {
            Object objA = a((Future<Object>) aVar);
            return objA == null ? g : objA;
        } catch (CancellationException e2) {
            if (!zIsCancelled) {
                return new c(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + aVar, e2));
            }
            return new b(false, e2);
        } catch (ExecutionException e3) {
            return new c(e3.getCause());
        } catch (Throwable th) {
            return new c(th);
        }
    }

    private static <V> V a(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    static void a(a<?> aVar) {
        d dVar = null;
        while (true) {
            aVar.d();
            aVar.b();
            d dVarA = aVar.a(dVar);
            while (dVarA != null) {
                dVar = dVarA.f821d;
                Runnable runnable = dVarA.f819b;
                if (runnable instanceof f) {
                    f fVar = (f) runnable;
                    aVar = fVar.f826a;
                    if (aVar.f810c == fVar) {
                        if (f809b.a((a<?>) aVar, (Object) fVar, a((com.google.a.a.a.a<?>) fVar.f827b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    b(runnable, dVarA.f820c);
                }
                dVarA = dVar;
            }
            return;
        }
    }

    private void d() {
        h hVar;
        do {
            hVar = this.e;
        } while (!f809b.a((a<?>) this, hVar, h.f828a));
        while (hVar != null) {
            hVar.a();
            hVar = hVar.f830c;
        }
    }

    private d a(d dVar) {
        d dVar2;
        do {
            dVar2 = this.f811d;
        } while (!f809b.a((a<?>) this, dVar2, d.f818a));
        d dVar3 = dVar;
        d dVar4 = dVar2;
        while (dVar4 != null) {
            d dVar5 = dVar4.f821d;
            dVar4.f821d = dVar3;
            dVar3 = dVar4;
            dVar4 = dVar5;
        }
        return dVar3;
    }

    public String toString() {
        String strC;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                strC = c();
            } catch (RuntimeException e2) {
                strC = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strC != null && !strC.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strC);
                sb.append("]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected String c() {
        Object obj = this.f810c;
        if (obj instanceof f) {
            return "setFuture=[" + d(((f) obj).f827b) + "]";
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    private void a(StringBuilder sb) {
        try {
            Object objA = a((Future<Object>) this);
            sb.append("SUCCESS, result=[");
            sb.append(d(objA));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    private String d(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    private static void b(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            f.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: androidx.c.a.a$a, reason: collision with other inner class name */
    private static abstract class AbstractC0019a {
        abstract void a(h hVar, h hVar2);

        abstract void a(h hVar, Thread thread);

        abstract boolean a(a<?> aVar, d dVar, d dVar2);

        abstract boolean a(a<?> aVar, h hVar, h hVar2);

        abstract boolean a(a<?> aVar, Object obj, Object obj2);

        private AbstractC0019a() {
        }
    }

    private static final class e extends AbstractC0019a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<h, Thread> f822a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<h, h> f823b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, h> f824c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<a, d> f825d;
        final AtomicReferenceFieldUpdater<a, Object> e;

        e(AtomicReferenceFieldUpdater<h, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<h, h> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<a, h> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<a, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<a, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f822a = atomicReferenceFieldUpdater;
            this.f823b = atomicReferenceFieldUpdater2;
            this.f824c = atomicReferenceFieldUpdater3;
            this.f825d = atomicReferenceFieldUpdater4;
            this.e = atomicReferenceFieldUpdater5;
        }

        @Override // androidx.c.a.a.AbstractC0019a
        void a(h hVar, Thread thread) {
            this.f822a.lazySet(hVar, thread);
        }

        @Override // androidx.c.a.a.AbstractC0019a
        void a(h hVar, h hVar2) {
            this.f823b.lazySet(hVar, hVar2);
        }

        @Override // androidx.c.a.a.AbstractC0019a
        boolean a(a<?> aVar, h hVar, h hVar2) {
            return this.f824c.compareAndSet(aVar, hVar, hVar2);
        }

        @Override // androidx.c.a.a.AbstractC0019a
        boolean a(a<?> aVar, d dVar, d dVar2) {
            return this.f825d.compareAndSet(aVar, dVar, dVar2);
        }

        @Override // androidx.c.a.a.AbstractC0019a
        boolean a(a<?> aVar, Object obj, Object obj2) {
            return this.e.compareAndSet(aVar, obj, obj2);
        }
    }

    private static final class g extends AbstractC0019a {
        g() {
            super();
        }

        @Override // androidx.c.a.a.AbstractC0019a
        void a(h hVar, Thread thread) {
            hVar.f829b = thread;
        }

        @Override // androidx.c.a.a.AbstractC0019a
        void a(h hVar, h hVar2) {
            hVar.f830c = hVar2;
        }

        @Override // androidx.c.a.a.AbstractC0019a
        boolean a(a<?> aVar, h hVar, h hVar2) {
            synchronized (aVar) {
                if (aVar.e != hVar) {
                    return false;
                }
                aVar.e = hVar2;
                return true;
            }
        }

        @Override // androidx.c.a.a.AbstractC0019a
        boolean a(a<?> aVar, d dVar, d dVar2) {
            synchronized (aVar) {
                if (aVar.f811d != dVar) {
                    return false;
                }
                aVar.f811d = dVar2;
                return true;
            }
        }

        @Override // androidx.c.a.a.AbstractC0019a
        boolean a(a<?> aVar, Object obj, Object obj2) {
            synchronized (aVar) {
                if (aVar.f810c != obj) {
                    return false;
                }
                aVar.f810c = obj2;
                return true;
            }
        }
    }

    private static CancellationException a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    static <T> T b(T t) {
        Objects.requireNonNull(t);
        return t;
    }
}
