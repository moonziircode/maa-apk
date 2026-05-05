package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zzrx extends zzrv {
    private static final Class<?> zza = Collections.unmodifiableList(Collections.emptyList()).getClass();

    private zzrx() {
        super();
    }

    @Override // com.google.android.libraries.places.internal.zzrv
    final void zza(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) zztx.zzf(obj, j);
        if (list instanceof zzrw) {
            objUnmodifiableList = ((zzrw) list).zze();
        } else {
            if (zza.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof zzsv) && (list instanceof zzrm)) {
                zzrm zzrmVar = (zzrm) list;
                if (zzrmVar.zza()) {
                    zzrmVar.zzb();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        zztx.zza(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.libraries.places.internal.zzrv
    final <E> void zza(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listZzb;
        List listZzb2 = zzb(obj2, j);
        int size = listZzb2.size();
        List listZzb3 = zzb(obj, j);
        if (listZzb3.isEmpty()) {
            if (listZzb3 instanceof zzrw) {
                listZzb = new zzrt(size);
            } else if ((listZzb3 instanceof zzsv) && (listZzb3 instanceof zzrm)) {
                listZzb = ((zzrm) listZzb3).zzb(size);
            } else {
                listZzb = new ArrayList(size);
            }
            zztx.zza(obj, j, listZzb);
            list2 = listZzb;
        } else {
            if (zza.isAssignableFrom(listZzb3.getClass())) {
                ArrayList arrayList = new ArrayList(listZzb3.size() + size);
                arrayList.addAll(listZzb3);
                zztx.zza(obj, j, arrayList);
                list = arrayList;
            } else if (listZzb3 instanceof zztw) {
                zzrt zzrtVar = new zzrt(listZzb3.size() + size);
                zzrtVar.addAll((zztw) listZzb3);
                zztx.zza(obj, j, zzrtVar);
                list = zzrtVar;
            } else {
                boolean z = listZzb3 instanceof zzsv;
                list2 = listZzb3;
                if (z) {
                    boolean z2 = listZzb3 instanceof zzrm;
                    list2 = listZzb3;
                    if (z2) {
                        zzrm zzrmVar = (zzrm) listZzb3;
                        list2 = listZzb3;
                        if (!zzrmVar.zza()) {
                            zzrm<E> zzrmVarZzb = zzrmVar.zzb(listZzb3.size() + size);
                            zztx.zza(obj, j, zzrmVarZzb);
                            list2 = zzrmVarZzb;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = listZzb2.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(listZzb2);
        }
        if (size2 > 0) {
            listZzb2 = list2;
        }
        zztx.zza(obj, j, listZzb2);
    }

    private static <E> List<E> zzb(Object obj, long j) {
        return (List) zztx.zzf(obj, j);
    }
}
