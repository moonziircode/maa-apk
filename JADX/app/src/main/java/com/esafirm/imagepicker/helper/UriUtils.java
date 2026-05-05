package com.esafirm.imagepicker.helper;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.esafirm.imagepicker.helper.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/esafirm/imagepicker/helper/UriUtils;", BuildConfig.FLAVOR, "()V", "uriForFile", "Landroid/net/Uri;", "context", "Landroid/content/Context;", "file", "Ljava/io/File;", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class UriUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final UriUtils f4555a = new UriUtils();

    private UriUtils() {
    }

    public final Uri a(Context context, File file) {
        j.d(context, "context");
        j.d(file, "file");
        Context applicationContext = context.getApplicationContext();
        StringCompanionObject stringCompanionObject = StringCompanionObject.f17404a;
        Locale locale = Locale.ENGLISH;
        j.b(applicationContext, "appContext");
        String str = String.format(locale, "%s%s", Arrays.copyOf(new Object[]{applicationContext.getPackageName(), ".imagepicker.provider"}, 2));
        j.b(str, "java.lang.String.format(locale, format, *args)");
        Uri uriA = FileProvider.a(applicationContext, str, file);
        j.b(uriA, "FileProvider.getUriForFi…text, providerName, file)");
        return uriA;
    }
}
