package com.google.android.libraries.places.internal;

import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class zzqc implements Comparator<zzqa> {
    zzqc() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(zzqa zzqaVar, zzqa zzqaVar2) {
        zzqa zzqaVar3 = zzqaVar;
        zzqa zzqaVar4 = zzqaVar2;
        zzqf zzqfVar = (zzqf) zzqaVar3.iterator();
        zzqf zzqfVar2 = (zzqf) zzqaVar4.iterator();
        while (zzqfVar.hasNext() && zzqfVar2.hasNext()) {
            int iCompare = Integer.compare(zzqa.zzb(zzqfVar.zza()), zzqa.zzb(zzqfVar2.zza()));
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzqaVar3.zza(), zzqaVar4.zza());
    }
}
