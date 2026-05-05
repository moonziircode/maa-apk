package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class zztb {
    private static final Class<?> zza = zzd();
    private static final zztr<?, ?> zzb = zza(false);
    private static final zztr<?, ?> zzc = zza(true);
    private static final zztr<?, ?> zzd = new zztt();

    public static void zza(Class<?> cls) {
        Class<?> cls2;
        if (!zzrb.class.isAssignableFrom(cls) && (cls2 = zza) != null && !cls2.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Message classes must extend GeneratedMessage or GeneratedMessageLite");
        }
    }

    public static void zza(int i, List<Double> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzg(i, list, z);
    }

    public static void zzb(int i, List<Float> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzf(i, list, z);
    }

    public static void zzc(int i, List<Long> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzc(i, list, z);
    }

    public static void zzd(int i, List<Long> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzd(i, list, z);
    }

    public static void zze(int i, List<Long> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzn(i, list, z);
    }

    public static void zzf(int i, List<Long> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zze(i, list, z);
    }

    public static void zzg(int i, List<Long> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzl(i, list, z);
    }

    public static void zzh(int i, List<Integer> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zza(i, list, z);
    }

    public static void zzi(int i, List<Integer> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzj(i, list, z);
    }

    public static void zzj(int i, List<Integer> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzm(i, list, z);
    }

    public static void zzk(int i, List<Integer> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzb(i, list, z);
    }

    public static void zzl(int i, List<Integer> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzk(i, list, z);
    }

    public static void zzm(int i, List<Integer> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzh(i, list, z);
    }

    public static void zzn(int i, List<Boolean> list, zzul zzulVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzi(i, list, z);
    }

    public static void zza(int i, List<String> list, zzul zzulVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zza(i, list);
    }

    public static void zzb(int i, List<zzqa> list, zzul zzulVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzb(i, list);
    }

    public static void zza(int i, List<?> list, zzul zzulVar, zzsz zzszVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zza(i, list, zzszVar);
    }

    public static void zzb(int i, List<?> list, zzul zzulVar, zzsz zzszVar) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzulVar.zzb(i, list, zzszVar);
    }

    static int zza(List<Long> list) {
        int iZzd;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzrz) {
            zzrz zzrzVar = (zzrz) list;
            iZzd = 0;
            while (i < size) {
                iZzd += zzqn.zzd(zzrzVar.zza(i));
                i++;
            }
        } else {
            iZzd = 0;
            while (i < size) {
                iZzd += zzqn.zzd(list.get(i).longValue());
                i++;
            }
        }
        return iZzd;
    }

    static int zza(int i, List<Long> list, boolean z) {
        if (list.size() == 0) {
            return 0;
        }
        return zza(list) + (list.size() * zzqn.zze(i));
    }

    static int zzb(List<Long> list) {
        int iZze;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzrz) {
            zzrz zzrzVar = (zzrz) list;
            iZze = 0;
            while (i < size) {
                iZze += zzqn.zze(zzrzVar.zza(i));
                i++;
            }
        } else {
            iZze = 0;
            while (i < size) {
                iZze += zzqn.zze(list.get(i).longValue());
                i++;
            }
        }
        return iZze;
    }

    static int zzb(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzb(list) + (size * zzqn.zze(i));
    }

    static int zzc(List<Long> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzrz) {
            zzrz zzrzVar = (zzrz) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzqn.zzf(zzrzVar.zza(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzqn.zzf(list.get(i).longValue());
                i++;
            }
        }
        return iZzf;
    }

    static int zzc(int i, List<Long> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzc(list) + (size * zzqn.zze(i));
    }

    static int zzd(List<Integer> list) {
        int iZzk;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzre) {
            zzre zzreVar = (zzre) list;
            iZzk = 0;
            while (i < size) {
                iZzk += zzqn.zzk(zzreVar.zza(i));
                i++;
            }
        } else {
            iZzk = 0;
            while (i < size) {
                iZzk += zzqn.zzk(list.get(i).intValue());
                i++;
            }
        }
        return iZzk;
    }

    static int zzd(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzd(list) + (size * zzqn.zze(i));
    }

    static int zze(List<Integer> list) {
        int iZzf;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzre) {
            zzre zzreVar = (zzre) list;
            iZzf = 0;
            while (i < size) {
                iZzf += zzqn.zzf(zzreVar.zza(i));
                i++;
            }
        } else {
            iZzf = 0;
            while (i < size) {
                iZzf += zzqn.zzf(list.get(i).intValue());
                i++;
            }
        }
        return iZzf;
    }

    static int zze(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zze(list) + (size * zzqn.zze(i));
    }

    static int zzf(List<Integer> list) {
        int iZzg;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzre) {
            zzre zzreVar = (zzre) list;
            iZzg = 0;
            while (i < size) {
                iZzg += zzqn.zzg(zzreVar.zza(i));
                i++;
            }
        } else {
            iZzg = 0;
            while (i < size) {
                iZzg += zzqn.zzg(list.get(i).intValue());
                i++;
            }
        }
        return iZzg;
    }

    static int zzf(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzf(list) + (size * zzqn.zze(i));
    }

    static int zzg(List<Integer> list) {
        int iZzh;
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (list instanceof zzre) {
            zzre zzreVar = (zzre) list;
            iZzh = 0;
            while (i < size) {
                iZzh += zzqn.zzh(zzreVar.zza(i));
                i++;
            }
        } else {
            iZzh = 0;
            while (i < size) {
                iZzh += zzqn.zzh(list.get(i).intValue());
                i++;
            }
        }
        return iZzh;
    }

    static int zzg(int i, List<Integer> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return zzg(list) + (size * zzqn.zze(i));
    }

    static int zzh(List<?> list) {
        return list.size() << 2;
    }

    static int zzh(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzqn.zzi(i, 0);
    }

    static int zzi(List<?> list) {
        return list.size() << 3;
    }

    static int zzi(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzqn.zzg(i, 0L);
    }

    static int zzj(List<?> list) {
        return list.size();
    }

    static int zzj(int i, List<?> list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * zzqn.zzb(i, true);
    }

    static int zza(int i, List<?> list) {
        int iZzb;
        int iZzb2;
        int size = list.size();
        int i2 = 0;
        if (size == 0) {
            return 0;
        }
        int iZze = zzqn.zze(i) * size;
        if (list instanceof zzrw) {
            zzrw zzrwVar = (zzrw) list;
            while (i2 < size) {
                Object objZza = zzrwVar.zza(i2);
                if (objZza instanceof zzqa) {
                    iZzb2 = zzqn.zzb((zzqa) objZza);
                } else {
                    iZzb2 = zzqn.zzb((String) objZza);
                }
                iZze += iZzb2;
                i2++;
            }
        } else {
            while (i2 < size) {
                Object obj = list.get(i2);
                if (obj instanceof zzqa) {
                    iZzb = zzqn.zzb((zzqa) obj);
                } else {
                    iZzb = zzqn.zzb((String) obj);
                }
                iZze += iZzb;
                i2++;
            }
        }
        return iZze;
    }

    static int zza(int i, Object obj, zzsz zzszVar) {
        if (obj instanceof zzru) {
            return zzqn.zza(i, (zzru) obj);
        }
        return zzqn.zzb(i, (zzsm) obj, zzszVar);
    }

    static int zza(int i, List<?> list, zzsz zzszVar) {
        int iZza;
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = zzqn.zze(i) * size;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = list.get(i2);
            if (obj instanceof zzru) {
                iZza = zzqn.zza((zzru) obj);
            } else {
                iZza = zzqn.zza((zzsm) obj, zzszVar);
            }
            iZze += iZza;
        }
        return iZze;
    }

    static int zzb(int i, List<zzqa> list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZze = size * zzqn.zze(i);
        for (int i2 = 0; i2 < list.size(); i2++) {
            iZze += zzqn.zzb(list.get(i2));
        }
        return iZze;
    }

    static int zzb(int i, List<zzsm> list, zzsz zzszVar) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iZzc = 0;
        for (int i2 = 0; i2 < size; i2++) {
            iZzc += zzqn.zzc(i, list.get(i2), zzszVar);
        }
        return iZzc;
    }

    public static zztr<?, ?> zza() {
        return zzb;
    }

    public static zztr<?, ?> zzb() {
        return zzc;
    }

    public static zztr<?, ?> zzc() {
        return zzd;
    }

    private static zztr<?, ?> zza(boolean z) {
        try {
            Class<?> clsZze = zze();
            if (clsZze == null) {
                return null;
            }
            return (zztr) clsZze.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zzd() {
        try {
            return Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static Class<?> zze() {
        try {
            return Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            return null;
        }
    }

    static boolean zza(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    static <T> void zza(zzsf zzsfVar, T t, T t2, long j) {
        zztx.zza(t, j, zzsfVar.zza(zztx.zzf(t, j), zztx.zzf(t2, j)));
    }

    static <T, FT extends zzqy<FT>> void zza(zzqr<FT> zzqrVar, T t, T t2) {
        zzqw<T> zzqwVarZza = zzqrVar.zza(t2);
        if (zzqwVarZza.zza.isEmpty()) {
            return;
        }
        zzqrVar.zzb(t).zza((zzqw) zzqwVarZza);
    }

    static <T, UT, UB> void zza(zztr<UT, UB> zztrVar, T t, T t2) {
        zztrVar.zza(t, zztrVar.zzb(zztrVar.zza(t), zztrVar.zza(t2)));
    }
}
