package com.esafirm.imagepicker.listeners;

import com.esafirm.imagepicker.model.Image;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.esafirm.imagepicker.b.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0010\u0010\u0004\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u0005H&¨\u0006\u0007"}, d2 = {"Lcom/esafirm/imagepicker/listeners/OnImageSelectedListener;", BuildConfig.FLAVOR, "onSelectionUpdate", BuildConfig.FLAVOR, "selectedImage", BuildConfig.FLAVOR, "Lcom/esafirm/imagepicker/model/Image;", "imagepicker_release"}, k = 1, mv = {1, 4, 0})
public interface OnImageSelectedListener {
    void onSelectionUpdate(List<? extends Image> selectedImage);
}
