package kotlin;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: kotlin.q, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00060\u0003j\u0002`\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\bH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0088\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lkotlin/SynchronizedLazyImpl;", "T", "Lkotlin/Lazy;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "initializer", "Lkotlin/Function0;", "lock", BuildConfig.FLAVOR, "(Lkotlin/jvm/functions/Function0;Ljava/lang/Object;)V", "_value", "value", "getValue", "()Ljava/lang/Object;", "isInitialized", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "writeReplace", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
final class SynchronizedLazyImpl<T> implements Serializable, Lazy<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Function0<? extends T> f17476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f17477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f17478c;

    public SynchronizedLazyImpl(Function0<? extends T> function0, Object obj) {
        kotlin.jvm.internal.j.d(function0, "initializer");
        this.f17476a = function0;
        this.f17477b = UNINITIALIZED_VALUE.f17479a;
        this.f17478c = obj == null ? this : obj;
    }

    public /* synthetic */ SynchronizedLazyImpl(Function0 function0, Object obj, int i, kotlin.jvm.internal.g gVar) {
        this(function0, (i & 2) != 0 ? null : obj);
    }

    @Override // kotlin.Lazy
    public T b() {
        T tA;
        T t = (T) this.f17477b;
        if (t != UNINITIALIZED_VALUE.f17479a) {
            return t;
        }
        synchronized (this.f17478c) {
            tA = (T) this.f17477b;
            if (tA == UNINITIALIZED_VALUE.f17479a) {
                Function0<? extends T> function0 = this.f17476a;
                kotlin.jvm.internal.j.a(function0);
                tA = function0.a();
                this.f17477b = tA;
                this.f17476a = (Function0) null;
            }
        }
        return tA;
    }

    public boolean a() {
        return this.f17477b != UNINITIALIZED_VALUE.f17479a;
    }

    public String toString() {
        return a() ? String.valueOf(b()) : "Lazy value not initialized yet.";
    }
}
