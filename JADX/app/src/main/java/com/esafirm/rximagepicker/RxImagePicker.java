package com.esafirm.rximagepicker;

import com.esafirm.imagepicker.model.Image;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import rx.f.b;

/* JADX INFO: renamed from: com.esafirm.rximagepicker.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\"\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R&\u0010\u0003\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/esafirm/rximagepicker/RxImagePicker;", BuildConfig.FLAVOR, "()V", "subject", "Lrx/subjects/SerializedSubject;", BuildConfig.FLAVOR, "Lcom/esafirm/imagepicker/model/Image;", "onHandleResult", BuildConfig.FLAVOR, "images", "start", "Lrx/Observable;", "context", "Landroid/content/Context;", "imagePicker", "Lcom/esafirm/imagepicker/features/ImagePicker;", "startImagePicker", "Companion", "rximagepicker_release"}, k = 1, mv = {1, 4, 0})
public final class RxImagePicker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f4568a = new a(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static RxImagePicker f4569c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<List<Image>, List<Image>> f4570b;

    private RxImagePicker() {
        this.f4570b = new b<>(rx.f.a.b());
    }

    public /* synthetic */ RxImagePicker(g gVar) {
        this();
    }

    public final void a(List<? extends Image> list) {
        j.d(list, "images");
        this.f4570b.b(list);
    }

    /* JADX INFO: renamed from: com.esafirm.rximagepicker.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/esafirm/rximagepicker/RxImagePicker$Companion;", BuildConfig.FLAVOR, "()V", "INSTANCE", "Lcom/esafirm/rximagepicker/RxImagePicker;", "instance", "getInstance", "()Lcom/esafirm/rximagepicker/RxImagePicker;", "rximagepicker_release"}, k = 1, mv = {1, 4, 0})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final RxImagePicker a() {
            RxImagePicker rxImagePicker = RxImagePicker.f4569c;
            if (rxImagePicker != null) {
                return rxImagePicker;
            }
            RxImagePicker rxImagePicker2 = new RxImagePicker(null);
            RxImagePicker.f4569c = rxImagePicker2;
            return rxImagePicker2;
        }
    }
}
