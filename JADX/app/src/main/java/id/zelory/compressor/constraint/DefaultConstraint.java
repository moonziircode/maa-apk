package id.zelory.compressor.constraint;

import android.graphics.Bitmap;
import com.karumi.dexter.BuildConfig;
import id.zelory.compressor.b;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.a.a.a.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B-\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lid/zelory/compressor/constraint/DefaultConstraint;", "Lid/zelory/compressor/constraint/Constraint;", "width", BuildConfig.FLAVOR, "height", "format", "Landroid/graphics/Bitmap$CompressFormat;", "quality", "(IILandroid/graphics/Bitmap$CompressFormat;I)V", "isResolved", BuildConfig.FLAVOR, "isSatisfied", "imageFile", "Ljava/io/File;", "satisfy", "compressor_release"}, k = 1, mv = {1, 1, 16})
public final class DefaultConstraint implements Constraint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f11102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11103b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f11104c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bitmap.CompressFormat f11105d;
    private final int e;

    public DefaultConstraint() {
        this(0, 0, null, 0, 15, null);
    }

    public DefaultConstraint(int i, int i2, Bitmap.CompressFormat compressFormat, int i3) {
        j.c(compressFormat, "format");
        this.f11103b = i;
        this.f11104c = i2;
        this.f11105d = compressFormat;
        this.e = i3;
    }

    public /* synthetic */ DefaultConstraint(int i, int i2, Bitmap.CompressFormat compressFormat, int i3, int i4, g gVar) {
        this((i4 & 1) != 0 ? 612 : i, (i4 & 2) != 0 ? 816 : i2, (i4 & 4) != 0 ? Bitmap.CompressFormat.JPEG : compressFormat, (i4 & 8) != 0 ? 80 : i3);
    }

    @Override // id.zelory.compressor.constraint.Constraint
    public boolean a(File file) {
        j.c(file, "imageFile");
        return this.f11102a;
    }

    @Override // id.zelory.compressor.constraint.Constraint
    public File b(File file) throws Throwable {
        j.c(file, "imageFile");
        File fileA = b.a(file, b.a(file, b.a(file, this.f11103b, this.f11104c)), this.f11105d, this.e);
        this.f11102a = true;
        return fileA;
    }
}
