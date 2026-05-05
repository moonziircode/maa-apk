package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.a.a.a.k;
import com.a.a.p;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzai extends k {
    private final /* synthetic */ Map zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzai(zzae zzaeVar, String str, p.b bVar, int i, int i2, ImageView.ScaleType scaleType, Bitmap.Config config, p.a aVar, Map map) {
        super(str, bVar, 0, 0, scaleType, config, aVar);
        this.zza = map;
    }

    @Override // com.a.a.n
    public final Map<String, String> getHeaders() {
        return this.zza;
    }
}
