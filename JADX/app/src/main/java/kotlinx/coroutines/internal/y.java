package kotlinx.coroutines.internal;

import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a,\u0010\u0000\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0000\u001a,\u0010\u0000\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\b2\b\b\u0002\u0010\u0006\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\t"}, d2 = {"systemProp", BuildConfig.FLAVOR, "propertyName", BuildConfig.FLAVOR, "defaultValue", BuildConfig.FLAVOR, "minValue", "maxValue", BuildConfig.FLAVOR, "kotlinx-coroutines-core"}, k = 5, mv = {1, 4, 0}, xs = "kotlinx/coroutines/internal/SystemPropsKt")
public final /* synthetic */ class y {
    public static final boolean a(String str, boolean z) {
        String strA = w.a(str);
        return strA != null ? Boolean.parseBoolean(strA) : z;
    }

    public static /* synthetic */ int a(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Reader.READ_DONE;
        }
        return w.a(str, i, i2, i3);
    }

    public static final int a(String str, int i, int i2, int i3) {
        return (int) w.a(str, i, i2, i3);
    }

    public static /* synthetic */ long a(String str, long j, long j2, long j3, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 1;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return w.a(str, j, j4, j3);
    }

    public static final long a(String str, long j, long j2, long j3) {
        String strA = w.a(str);
        if (strA == null) {
            return j;
        }
        Long lD = kotlin.text.n.d(strA);
        if (lD == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strA + '\'').toString());
        }
        long jLongValue = lD.longValue();
        if (j2 <= jLongValue && j3 >= jLongValue) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }
}
