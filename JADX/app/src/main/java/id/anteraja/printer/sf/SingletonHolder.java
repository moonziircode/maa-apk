package id.anteraja.printer.sf;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.a.a.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u0002*\u0006\b\u0001\u0010\u0003 \u00002\u00020\u0002B\u0019\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\t\u001a\u00028\u00002\u0006\u0010\n\u001a\u00028\u0001¢\u0006\u0002\u0010\u000bR\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0005X\u0088\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00018\u0000X\u0088\u000e¢\u0006\u0004\n\u0002\u0010\b¨\u0006\f"}, d2 = {"Lid/anteraja/printer/sf/SingletonHolder;", "T", BuildConfig.FLAVOR, "A", "creator", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)V", "instance", "Ljava/lang/Object;", "getInstance", "arg", "(Ljava/lang/Object;)Ljava/lang/Object;", "printer_release"}, k = 1, mv = {1, 1, 15})
public class SingletonHolder<T, A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Function1<? super A, ? extends T> f11143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile T f11144b;

    public SingletonHolder(Function1<? super A, ? extends T> function1) {
        j.c(function1, "creator");
        this.f11143a = function1;
    }

    public final T a(A a2) {
        T tA;
        T t = this.f11144b;
        if (t != null) {
            return t;
        }
        synchronized (this) {
            tA = this.f11144b;
            if (tA == null) {
                Function1<? super A, ? extends T> function1 = this.f11143a;
                if (function1 == null) {
                    j.a();
                }
                tA = function1.a(a2);
                this.f11144b = tA;
                this.f11143a = (Function1) null;
            }
        }
        return tA;
    }
}
