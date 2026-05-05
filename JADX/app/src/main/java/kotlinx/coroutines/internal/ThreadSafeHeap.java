package kotlinx.coroutines.internal;

import com.karumi.dexter.BuildConfig;
import java.lang.Comparable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlinx.coroutines.an;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

/* JADX INFO: renamed from: kotlinx.coroutines.internal.aa, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\u0018\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u000602j\u0002`3B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\n\u0010\tJ.\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u00002\u0014\u0010\r\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0086\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0010\u0010\u0005J\u0011\u0010\u0011\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ&\u0010\u001e\u001a\u0004\u0018\u00018\u00002\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0086\b¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b \u0010\u0012J\u0018\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0019H\u0082\u0010¢\u0006\u0004\b\"\u0010#J\u0018\u0010$\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0019H\u0082\u0010¢\u0006\u0004\b$\u0010#J\u001f\u0010&\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'R \u0010(\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0013\u0010*\u001a\u00020\f8F@\u0006¢\u0006\u0006\u001a\u0004\b*\u0010+R$\u00100\u001a\u00020\u00192\u0006\u0010,\u001a\u00020\u00198F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u0010#¨\u00061"}, d2 = {"Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", BuildConfig.FLAVOR, "T", "<init>", "()V", "node", BuildConfig.FLAVOR, "addImpl", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)V", "addLast", "Lkotlin/Function1;", BuildConfig.FLAVOR, "cond", "addLastIf", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;Lkotlin/jvm/functions/Function1;)Z", "clear", "firstImpl", "()Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "peek", BuildConfig.FLAVOR, "realloc", "()[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "remove", "(Lkotlinx/coroutines/internal/ThreadSafeHeapNode;)Z", BuildConfig.FLAVOR, "index", "removeAtImpl", "(I)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "predicate", "removeFirstIf", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "removeFirstOrNull", "i", "siftDownFrom", "(I)V", "siftUpFrom", "j", "swap", "(II)V", "a", "[Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "isEmpty", "()Z", "value", "getSize", "()I", "setSize", "size", "kotlinx-coroutines-core", BuildConfig.FLAVOR, "Lkotlinx/coroutines/internal/SynchronizedObject;"}, k = 1, mv = {1, 4, 0})
public class ThreadSafeHeap<T extends ThreadSafeHeapNode & Comparable<? super T>> {
    private volatile int _size = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private T[] f17600a;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int get_size() {
        return this._size;
    }

    private final void b(int i) {
        this._size = i;
    }

    public final boolean b() {
        return get_size() == 0;
    }

    public final T e() {
        T[] tArr = this.f17600a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T a(int r8) {
        /*
            r7 = this;
            boolean r0 = kotlinx.coroutines.an.a()
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L1c
            int r0 = r7.get_size()
            if (r0 <= 0) goto L10
            r0 = 1
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 == 0) goto L14
            goto L1c
        L14:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            throw r8
        L1c:
            T extends kotlinx.coroutines.internal.ab & java.lang.Comparable<? super T>[] r0 = r7.f17600a
            kotlin.jvm.internal.j.a(r0)
            int r3 = r7.get_size()
            r4 = -1
            int r3 = r3 + r4
            r7.b(r3)
            int r3 = r7.get_size()
            if (r8 >= r3) goto L59
            int r3 = r7.get_size()
            r7.a(r8, r3)
            int r3 = r8 + (-1)
            int r3 = r3 / 2
            if (r8 <= 0) goto L56
            r5 = r0[r8]
            kotlin.jvm.internal.j.a(r5)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            r6 = r0[r3]
            kotlin.jvm.internal.j.a(r6)
            int r5 = r5.compareTo(r6)
            if (r5 >= 0) goto L56
            r7.a(r8, r3)
            r7.c(r3)
            goto L59
        L56:
            r7.d(r8)
        L59:
            int r8 = r7.get_size()
            r8 = r0[r8]
            kotlin.jvm.internal.j.a(r8)
            boolean r3 = kotlinx.coroutines.an.a()
            if (r3 == 0) goto L7d
            kotlinx.coroutines.internal.aa r3 = r8.b()
            r5 = r7
            kotlinx.coroutines.internal.aa r5 = (kotlinx.coroutines.internal.ThreadSafeHeap) r5
            if (r3 != r5) goto L72
            r1 = 1
        L72:
            if (r1 == 0) goto L75
            goto L7d
        L75:
            java.lang.AssertionError r8 = new java.lang.AssertionError
            r8.<init>()
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            throw r8
        L7d:
            r1 = 0
            r2 = r1
            kotlinx.coroutines.internal.aa r2 = (kotlinx.coroutines.internal.ThreadSafeHeap) r2
            r8.a(r2)
            r8.a(r4)
            int r2 = r7.get_size()
            kotlinx.coroutines.internal.ab r1 = (kotlinx.coroutines.internal.ThreadSafeHeapNode) r1
            r0[r2] = r1
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.ThreadSafeHeap.a(int):kotlinx.coroutines.internal.ab");
    }

    public final void b(T t) {
        if (an.a()) {
            if (!(t.b() == null)) {
                throw new AssertionError();
            }
        }
        t.a(this);
        ThreadSafeHeapNode[] threadSafeHeapNodeArrF = f();
        int i = get_size();
        b(i + 1);
        threadSafeHeapNodeArrF[i] = t;
        t.a(i);
        c(i);
    }

    private final void c(int i) {
        while (i > 0) {
            T[] tArr = this.f17600a;
            kotlin.jvm.internal.j.a(tArr);
            int i2 = (i - 1) / 2;
            T t = tArr[i2];
            kotlin.jvm.internal.j.a(t);
            T t2 = tArr[i];
            kotlin.jvm.internal.j.a(t2);
            if (((Comparable) t).compareTo(t2) <= 0) {
                return;
            }
            a(i, i2);
            i = i2;
        }
    }

    private final void d(int i) {
        while (true) {
            int i2 = (i * 2) + 1;
            if (i2 >= get_size()) {
                return;
            }
            T[] tArr = this.f17600a;
            kotlin.jvm.internal.j.a(tArr);
            int i3 = i2 + 1;
            if (i3 < get_size()) {
                T t = tArr[i3];
                kotlin.jvm.internal.j.a(t);
                T t2 = tArr[i2];
                kotlin.jvm.internal.j.a(t2);
                if (((Comparable) t).compareTo(t2) < 0) {
                    i2 = i3;
                }
            }
            T t3 = tArr[i];
            kotlin.jvm.internal.j.a(t3);
            T t4 = tArr[i2];
            kotlin.jvm.internal.j.a(t4);
            if (((Comparable) t3).compareTo(t4) <= 0) {
                return;
            }
            a(i, i2);
            i = i2;
        }
    }

    private final T[] f() {
        T[] tArr = this.f17600a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new ThreadSafeHeapNode[4];
            this.f17600a = tArr2;
            return tArr2;
        }
        if (get_size() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, get_size() * 2);
        kotlin.jvm.internal.j.b(objArrCopyOf, "java.util.Arrays.copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((ThreadSafeHeapNode[]) objArrCopyOf);
        this.f17600a = tArr3;
        return tArr3;
    }

    private final void a(int i, int i2) {
        T[] tArr = this.f17600a;
        kotlin.jvm.internal.j.a(tArr);
        T t = tArr[i2];
        kotlin.jvm.internal.j.a(t);
        T t2 = tArr[i];
        kotlin.jvm.internal.j.a(t2);
        tArr[i] = t;
        tArr[i2] = t2;
        t.a(i);
        t2.a(i2);
    }

    public final T c() {
        T t;
        synchronized (this) {
            t = (T) e();
        }
        return t;
    }

    public final T d() {
        T t;
        synchronized (this) {
            t = get_size() > 0 ? (T) a(0) : null;
        }
        return t;
    }

    public final boolean a(T t) {
        boolean z;
        synchronized (this) {
            z = true;
            if (t.b() == null) {
                z = false;
            } else {
                int iC = t.c();
                if (an.a()) {
                    if (!(iC >= 0)) {
                        throw new AssertionError();
                    }
                }
                a(iC);
            }
        }
        return z;
    }
}
