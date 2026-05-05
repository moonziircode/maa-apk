package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class zzfz {
    private final String zza;

    public static zzfz zza(String str) {
        return new zzfz(str);
    }

    private zzfz(String str) {
        this.zza = (String) zzgg.zza(str);
    }

    private zzfz(zzfz zzfzVar) {
        this.zza = zzfzVar.zza;
    }

    public <A extends Appendable> A zza(A a2, Iterator<?> it) throws IOException {
        zzgg.zza(a2);
        if (it.hasNext()) {
            a2.append(zza(it.next()));
            while (it.hasNext()) {
                a2.append(this.zza);
                a2.append(zza(it.next()));
            }
        }
        return a2;
    }

    private final StringBuilder zza(StringBuilder sb, Iterator<?> it) {
        try {
            zza(sb, it);
            return sb;
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final String zza(Iterable<?> iterable) {
        return zza(new StringBuilder(), iterable.iterator()).toString();
    }

    public zzfz zza() {
        return new zzgb(this, this);
    }

    public zzga zzb(String str) {
        return new zzga(this, str, null);
    }

    CharSequence zza(Object obj) {
        zzgg.zza(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* synthetic */ zzfz(zzfz zzfzVar, zzfy zzfyVar) {
        this(zzfzVar);
    }
}
