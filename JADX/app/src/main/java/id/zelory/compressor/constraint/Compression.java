package id.zelory.compressor.constraint;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.a.a.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lid/zelory/compressor/constraint/Compression;", BuildConfig.FLAVOR, "()V", "constraints", BuildConfig.FLAVOR, "Lid/zelory/compressor/constraint/Constraint;", "getConstraints$compressor_release", "()Ljava/util/List;", "constraint", BuildConfig.FLAVOR, "compressor_release"}, k = 1, mv = {1, 1, 16})
public final class Compression {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Constraint> f11101a = new ArrayList();

    public final List<Constraint> a() {
        return this.f11101a;
    }

    public final void a(Constraint constraint) {
        j.c(constraint, "constraint");
        this.f11101a.add(constraint);
    }
}
