package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
final class zzfx extends zzfu {
    static final zzfx zza = new zzfx();

    private zzfx() {
        super("CharMatcher.none()");
    }

    @Override // com.google.android.libraries.places.internal.zzft
    public final boolean zzb(char c2) {
        return false;
    }

    @Override // com.google.android.libraries.places.internal.zzft
    public final int zza(CharSequence charSequence, int i) {
        zzgg.zza(i, charSequence.length(), "index");
        return -1;
    }
}
