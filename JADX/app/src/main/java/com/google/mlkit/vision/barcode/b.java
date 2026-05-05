package com.google.mlkit.vision.barcode;

import androidx.lifecycle.i;
import androidx.lifecycle.y;
import com.google.android.gms.j.l;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface b extends com.google.mlkit.vision.common.internal.c<List<a>> {
    l<List<a>> a(com.google.mlkit.vision.common.a aVar);

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @y(a = i.a.ON_DESTROY)
    void close();
}
