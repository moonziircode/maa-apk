package com.esafirm.imagepicker.model;

import android.content.ContentUris;
import android.net.Uri;
import com.esafirm.imagepicker.helper.c;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.esafirm.imagepicker.c.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\n"}, d2 = {"Lcom/esafirm/imagepicker/model/ImageFactory;", BuildConfig.FLAVOR, "()V", "singleImage", BuildConfig.FLAVOR, "Lcom/esafirm/imagepicker/model/Image;", "uri", "Landroid/net/Uri;", "path", BuildConfig.FLAVOR, "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class ImageFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImageFactory f4496a = new ImageFactory();

    private ImageFactory() {
    }

    public static final List<Image> a(Uri uri, String str) {
        j.d(uri, "uri");
        j.d(str, "path");
        long id2 = ContentUris.parseId(uri);
        String strB = c.b(str);
        j.b(strB, "ImagePickerUtils.getNameFromFilePath(path)");
        return kotlin.collections.j.a(new Image(id2, strB, str));
    }
}
