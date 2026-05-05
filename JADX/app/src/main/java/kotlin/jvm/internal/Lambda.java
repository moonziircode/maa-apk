package kotlin.jvm.internal;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.f.b.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b&\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lkotlin/jvm/internal/Lambda;", "R", "Lkotlin/jvm/internal/FunctionBase;", "Ljava/io/Serializable;", "arity", BuildConfig.FLAVOR, "(I)V", "getArity", "()I", "toString", BuildConfig.FLAVOR, "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
public abstract class Lambda<R> implements Serializable, FunctionBase<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f17395a;

    public Lambda(int i) {
        this.f17395a = i;
    }

    @Override // kotlin.jvm.internal.FunctionBase
    /* JADX INFO: renamed from: f, reason: from getter */
    public int getF17395a() {
        return this.f17395a;
    }

    public String toString() {
        String strA = t.a((Lambda) this);
        j.b(strA, "Reflection.renderLambdaToString(this)");
        return strA;
    }
}
