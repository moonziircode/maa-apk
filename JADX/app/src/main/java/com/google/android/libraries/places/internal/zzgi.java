package com.google.android.libraries.places.internal;

import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class zzgi {
    private final zzft zza;
    private final boolean zzb;
    private final zzgm zzc;
    private final int zzd;

    private zzgi(zzgm zzgmVar) {
        this(zzgmVar, false, zzfx.zza, Reader.READ_DONE);
    }

    private zzgi(zzgm zzgmVar, boolean z, zzft zzftVar, int i) {
        this.zzc = zzgmVar;
        this.zzb = false;
        this.zza = zzftVar;
        this.zzd = Reader.READ_DONE;
    }

    public static zzgi zza(zzft zzftVar) {
        zzgg.zza(zzftVar);
        return new zzgi(new zzgh(zzftVar));
    }

    public final List<String> zza(CharSequence charSequence) {
        zzgg.zza(charSequence);
        Iterator<String> itZza = this.zzc.zza(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (itZza.hasNext()) {
            arrayList.add(itZza.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
