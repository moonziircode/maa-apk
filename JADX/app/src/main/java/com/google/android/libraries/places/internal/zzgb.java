package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class zzgb extends zzfz {
    private final /* synthetic */ zzfz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgb(zzfz zzfzVar, zzfz zzfzVar2) {
        super(zzfzVar2, null);
        this.zza = zzfzVar;
    }

    @Override // com.google.android.libraries.places.internal.zzfz
    public final <A extends Appendable> A zza(A a2, Iterator<?> it) throws IOException {
        zzgg.zza(a2, "appendable");
        zzgg.zza(it, "parts");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                a2.append(this.zza.zza(next));
                break;
            }
        }
        while (it.hasNext()) {
            Object next2 = it.next();
            if (next2 != null) {
                a2.append(this.zza.zza);
                a2.append(this.zza.zza(next2));
            }
        }
        return a2;
    }

    @Override // com.google.android.libraries.places.internal.zzfz
    public final zzga zzb(String str) {
        throw new UnsupportedOperationException("can't use .skipNulls() with maps");
    }
}
