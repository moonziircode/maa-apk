package kotlinx.coroutines.internal;

import com.karumi.dexter.BuildConfig;
import java.util.Objects;
import kotlin.Metadata;

/* JADX INFO: renamed from: kotlinx.coroutines.internal.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0013\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0002\u0010\u0010J\u0006\u0010\u0011\u001a\u00020\u000eJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\r\u0010\u0013\u001a\u0004\u0018\u00018\u0000¢\u0006\u0002\u0010\u0014R\u0018\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\t\u0010\u000bR\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lkotlinx/coroutines/internal/ArrayQueue;", "T", BuildConfig.FLAVOR, "()V", "elements", BuildConfig.FLAVOR, "[Ljava/lang/Object;", "head", BuildConfig.FLAVOR, "isEmpty", BuildConfig.FLAVOR, "()Z", "tail", "addLast", BuildConfig.FLAVOR, "element", "(Ljava/lang/Object;)V", "clear", "ensureCapacity", "removeFirstOrNull", "()Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 4, 0})
public class ArrayQueue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object[] f17597a = new Object[16];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f17599c;

    public final boolean a() {
        return this.f17598b == this.f17599c;
    }

    public final void a(T t) {
        Object[] objArr = this.f17597a;
        int i = this.f17599c;
        objArr[i] = t;
        int length = (objArr.length - 1) & (i + 1);
        this.f17599c = length;
        if (length == this.f17598b) {
            c();
        }
    }

    public final T b() {
        int i = this.f17598b;
        if (i == this.f17599c) {
            return null;
        }
        Object[] objArr = this.f17597a;
        T t = (T) objArr[i];
        objArr[i] = null;
        this.f17598b = (i + 1) & (objArr.length - 1);
        Objects.requireNonNull(t, "null cannot be cast to non-null type T");
        return t;
    }

    private final void c() {
        Object[] objArr = this.f17597a;
        int length = objArr.length;
        Object[] objArr2 = new Object[length << 1];
        kotlin.collections.d.a(objArr, objArr2, 0, this.f17598b, 0, 10, (Object) null);
        Object[] objArr3 = this.f17597a;
        int length2 = objArr3.length;
        int i = this.f17598b;
        kotlin.collections.d.a(objArr3, objArr2, length2 - i, 0, i, 4, (Object) null);
        this.f17597a = objArr2;
        this.f17598b = 0;
        this.f17599c = length;
    }
}
