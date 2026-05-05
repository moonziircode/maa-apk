package com.bumptech.glide.load.d.e;

import android.util.Log;
import com.bumptech.glide.load.b.v;
import com.bumptech.glide.load.l;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class d implements l<c> {
    @Override // com.bumptech.glide.load.l
    public com.bumptech.glide.load.c a(com.bumptech.glide.load.i iVar) {
        return com.bumptech.glide.load.c.SOURCE;
    }

    @Override // com.bumptech.glide.load.d
    public boolean a(v<c> vVar, File file, com.bumptech.glide.load.i iVar) throws Throwable {
        try {
            com.bumptech.glide.h.a.a(vVar.d().c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
