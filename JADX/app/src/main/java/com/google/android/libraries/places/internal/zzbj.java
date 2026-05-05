package com.google.android.libraries.places.internal;

import com.google.gson.d;
import com.google.gson.f;
import com.google.gson.g;
import com.google.gson.t;

/* JADX INFO: loaded from: classes.dex */
public final class zzbj implements zzam {
    private final f zza = new g().a(d.LOWER_CASE_WITH_UNDERSCORES).a();

    @Override // com.google.android.libraries.places.internal.zzam
    public final <T> T zza(String str, Class<T> cls) throws zzal {
        try {
            return (T) this.zza.a(str, (Class) cls);
        } catch (t unused) {
            String name = cls.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 55);
            sb.append("Could not convert JSON string to ");
            sb.append(name);
            sb.append(" due to syntax errors.");
            throw new zzal(sb.toString());
        }
    }
}
