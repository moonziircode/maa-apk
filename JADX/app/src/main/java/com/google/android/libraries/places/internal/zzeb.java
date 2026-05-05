package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class zzeb {
    static final /* synthetic */ int[] zza;

    static {
        int[] iArr = new int[AutocompleteActivityMode.values().length];
        zza = iArr;
        try {
            iArr[AutocompleteActivityMode.OVERLAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            zza[AutocompleteActivityMode.FULLSCREEN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
