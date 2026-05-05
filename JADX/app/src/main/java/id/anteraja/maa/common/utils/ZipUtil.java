package id.anteraja.maa.common.utils;

import com.karumi.dexter.BuildConfig;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Enumeration;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.common.utils.aa, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \t2\u00020\u0001:\u0001\tB\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\n"}, d2 = {"Lid/anteraja/maa/common/utils/ZipUtil;", BuildConfig.FLAVOR, "()V", "unzip", BuildConfig.FLAVOR, "zipFile", "Ljava/io/File;", "targetPath", BuildConfig.FLAVOR, "Companion", "common_release"}, k = 1, mv = {1, 1, 15})
public final class ZipUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16512a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ZipUtil f16513b = new ZipUtil();

    /* JADX INFO: renamed from: id.anteraja.maa.common.utils.aa$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/common/utils/ZipUtil$Companion;", BuildConfig.FLAVOR, "()V", "identity", "Lid/anteraja/maa/common/utils/ZipUtil;", "getInstance", "common_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final ZipUtil a() {
            return ZipUtil.f16513b;
        }
    }

    public final boolean a(File file, String str) {
        kotlin.jvm.internal.j.c(file, "zipFile");
        kotlin.jvm.internal.j.c(str, "targetPath");
        org.apache.b.a.w wVar = new org.apache.b.a.w(file);
        Enumeration<org.apache.b.a.u> enumerationA = wVar.a();
        while (enumerationA.hasMoreElements()) {
            org.apache.b.a.u uVarNextElement = enumerationA.nextElement();
            kotlin.jvm.internal.j.a((Object) uVarNextElement, "entry");
            File file2 = new File(str, uVarNextElement.getName());
            file2.getParentFile().mkdirs();
            if (!uVarNextElement.isDirectory()) {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(wVar.a(uVarNextElement));
                BufferedOutputStream bufferedOutputStream = bufferedInputStream;
                Throwable th = (Throwable) null;
                try {
                    BufferedInputStream bufferedInputStream2 = bufferedOutputStream;
                    OutputStream fileOutputStream = new FileOutputStream(file2);
                    bufferedOutputStream = fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 1024);
                    Throwable th2 = (Throwable) null;
                    try {
                        kotlin.io.a.a(bufferedInputStream, bufferedOutputStream, 0, 2, null);
                        kotlin.io.b.a(bufferedOutputStream, th2);
                        kotlin.io.b.a(bufferedOutputStream, th);
                    } finally {
                    }
                } finally {
                }
            }
        }
        return true;
    }
}
