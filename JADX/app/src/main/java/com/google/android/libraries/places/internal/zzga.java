package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zzga {
    private final zzfz zza;
    private final String zzb;

    private zzga(zzfz zzfzVar, String str) {
        this.zza = zzfzVar;
        this.zzb = (String) zzgg.zza(str);
    }

    public final StringBuilder zza(StringBuilder sb, Iterator<? extends Map.Entry<?, ?>> it) {
        try {
            zzgg.zza(sb);
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                sb.append(this.zza.zza(next.getKey()));
                sb.append((CharSequence) this.zzb);
                sb.append(this.zza.zza(next.getValue()));
                while (it.hasNext()) {
                    sb.append((CharSequence) this.zza.zza);
                    Map.Entry<?, ?> next2 = it.next();
                    sb.append(this.zza.zza(next2.getKey()));
                    sb.append((CharSequence) this.zzb);
                    sb.append(this.zza.zza(next2.getValue()));
                }
            }
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    /* synthetic */ zzga(zzfz zzfzVar, String str, zzfy zzfyVar) {
        this(zzfzVar, str);
    }
}
