package kotlin.sequences;

import com.karumi.dexter.BuildConfig;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.b.internal.h;
import kotlin.coroutines.intrinsics.b;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.p;
import kotlin.v;

/* JADX INFO: renamed from: kotlin.k.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u00020\u00050\u0004B\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\t\u0010\u0018\u001a\u00020\u0019H\u0096\u0002J\u000e\u0010\u001a\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0002\u0010\u001bJ\r\u0010\u001c\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010\u001bJ\u001e\u0010\u001d\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u001fH\u0016ø\u0001\u0000¢\u0006\u0002\u0010 J\u0019\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010#J\u001f\u0010$\u001a\u00020\u00052\f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010&R\u0014\u0010\u0007\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0012\u0010\u0011\u001a\u0004\u0018\u00018\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0012\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"}, d2 = {"Lkotlin/sequences/SequenceBuilderIterator;", "T", "Lkotlin/sequences/SequenceScope;", BuildConfig.FLAVOR, "Lkotlin/coroutines/Continuation;", BuildConfig.FLAVOR, "()V", "context", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "nextIterator", "nextStep", "getNextStep", "()Lkotlin/coroutines/Continuation;", "setNextStep", "(Lkotlin/coroutines/Continuation;)V", "nextValue", "Ljava/lang/Object;", "state", BuildConfig.FLAVOR, "Lkotlin/sequences/State;", "exceptionalState", BuildConfig.FLAVOR, "hasNext", BuildConfig.FLAVOR, "next", "()Ljava/lang/Object;", "nextNotReady", "resumeWith", "result", "Lkotlin/Result;", "(Ljava/lang/Object;)V", "yield", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "yieldAll", "iterator", "(Ljava/util/Iterator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
final class SequenceBuilderIterator<T> extends SequenceScope<T> implements Iterator<T>, Continuation<v>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f17427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f17428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Iterator<? extends T> f17429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Continuation<? super v> f17430d;

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void a(Continuation<? super v> continuation) {
        this.f17430d = continuation;
    }

    @Override // java.util.Iterator
    public boolean hasNext() throws Throwable {
        while (true) {
            int i = this.f17427a;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw c();
                }
                Iterator<? extends T> it = this.f17429c;
                j.a(it);
                if (it.hasNext()) {
                    this.f17427a = 2;
                    return true;
                }
                this.f17429c = (Iterator) null;
            }
            this.f17427a = 5;
            Continuation<? super v> continuation = this.f17430d;
            j.a(continuation);
            this.f17430d = (Continuation) null;
            v vVar = v.f17480a;
            Result.a aVar = Result.f17473a;
            continuation.b(Result.e(vVar));
        }
    }

    @Override // java.util.Iterator
    public T next() throws Throwable {
        int i = this.f17427a;
        if (i == 0 || i == 1) {
            return a();
        }
        if (i == 2) {
            this.f17427a = 1;
            Iterator<? extends T> it = this.f17429c;
            j.a(it);
            return it.next();
        }
        if (i == 3) {
            this.f17427a = 0;
            T t = this.f17428b;
            this.f17428b = null;
            return t;
        }
        throw c();
    }

    private final T a() {
        if (hasNext()) {
            return next();
        }
        throw new NoSuchElementException();
    }

    private final Throwable c() {
        int i = this.f17427a;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f17427a);
    }

    @Override // kotlin.sequences.SequenceScope
    public Object a(T t, Continuation<? super v> continuation) {
        this.f17428b = t;
        this.f17427a = 3;
        this.f17430d = continuation;
        Object objA = b.a();
        if (objA == b.a()) {
            h.c(continuation);
        }
        return objA == b.a() ? objA : v.f17480a;
    }

    @Override // kotlin.coroutines.Continuation
    public void b(Object obj) {
        p.a(obj);
        this.f17427a = 4;
    }

    @Override // kotlin.coroutines.Continuation
    /* JADX INFO: renamed from: b */
    public CoroutineContext getF17658b() {
        return EmptyCoroutineContext.f17369a;
    }
}
