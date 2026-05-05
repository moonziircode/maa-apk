package id.zelory.compressor.constraint;

import android.graphics.Bitmap;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0004¨\u0006\t"}, d2 = {"default", BuildConfig.FLAVOR, "Lid/zelory/compressor/constraint/Compression;", "width", BuildConfig.FLAVOR, "height", "format", "Landroid/graphics/Bitmap$CompressFormat;", "quality", "compressor_release"}, k = 2, mv = {1, 1, 16})
public final class d {
    public static /* synthetic */ void a(Compression compression, int i, int i2, Bitmap.CompressFormat compressFormat, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = 612;
        }
        if ((i4 & 2) != 0) {
            i2 = 816;
        }
        if ((i4 & 4) != 0) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        }
        if ((i4 & 8) != 0) {
            i3 = 80;
        }
        a(compression, i, i2, compressFormat, i3);
    }

    public static final void a(Compression compression, int i, int i2, Bitmap.CompressFormat compressFormat, int i3) {
        j.c(compression, "$this$default");
        j.c(compressFormat, "format");
        compression.a(new DefaultConstraint(i, i2, compressFormat, i3));
    }
}
