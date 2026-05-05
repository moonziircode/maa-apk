package id.zelory.compressor.constraint;

import com.karumi.dexter.BuildConfig;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.a.a.a.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, d2 = {"Lid/zelory/compressor/constraint/Constraint;", BuildConfig.FLAVOR, "isSatisfied", BuildConfig.FLAVOR, "imageFile", "Ljava/io/File;", "satisfy", "compressor_release"}, k = 1, mv = {1, 1, 16})
public interface Constraint {
    boolean a(File file);

    File b(File file);
}
