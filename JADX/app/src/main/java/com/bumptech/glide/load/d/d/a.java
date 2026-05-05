package com.bumptech.glide.load.d.d;

import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.k;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class a implements k<File, File> {
    @Override // com.bumptech.glide.load.k
    public boolean a(File file, i iVar) {
        return true;
    }

    @Override // com.bumptech.glide.load.k
    public v<File> a(File file, int i, int i2, i iVar) {
        return new b(file);
    }
}
