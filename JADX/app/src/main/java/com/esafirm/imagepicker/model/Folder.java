package com.esafirm.imagepicker.model;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: com.esafirm.imagepicker.c.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/esafirm/imagepicker/model/Folder;", BuildConfig.FLAVOR, "folderName", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getFolderName", "()Ljava/lang/String;", "setFolderName", "images", BuildConfig.FLAVOR, "Lcom/esafirm/imagepicker/model/Image;", "getImages", "()Ljava/util/List;", "setImages", "(Ljava/util/List;)V", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class Folder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Image> f4490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4491b;

    public Folder(String str) {
        j.d(str, "folderName");
        this.f4491b = str;
        this.f4490a = new ArrayList();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF4491b() {
        return this.f4491b;
    }

    public final List<Image> a() {
        return this.f4490a;
    }
}
