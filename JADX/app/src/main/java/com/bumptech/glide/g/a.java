package com.bumptech.glide.g;

import android.content.Context;
import com.bumptech.glide.h.k;
import com.bumptech.glide.load.g;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g f3875c;

    public static g a(Context context) {
        return new a(context.getResources().getConfiguration().uiMode & 48, b.a(context));
    }

    private a(int i, g gVar) {
        this.f3874b = i;
        this.f3875c = gVar;
    }

    @Override // com.bumptech.glide.load.g
    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f3874b == aVar.f3874b && this.f3875c.equals(aVar.f3875c);
    }

    @Override // com.bumptech.glide.load.g
    public int hashCode() {
        return k.a(this.f3875c, this.f3874b);
    }

    @Override // com.bumptech.glide.load.g
    public void a(MessageDigest messageDigest) {
        this.f3875c.a(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f3874b).array());
    }
}
