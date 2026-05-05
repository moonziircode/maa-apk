package com.esafirm.imagepicker.helper;

import androidx.core.content.FileProvider;

/* JADX INFO: loaded from: classes.dex */
public class ImagePickerFileProvider extends FileProvider {
    @Override // androidx.core.content.FileProvider, android.content.ContentProvider
    public boolean onCreate() {
        com.esafirm.imagepicker.features.b.a().a(getContext());
        return super.onCreate();
    }
}
