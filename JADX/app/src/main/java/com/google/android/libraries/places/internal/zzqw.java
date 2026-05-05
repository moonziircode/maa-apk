package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzqy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class zzqw<T extends zzqy<T>> {
    private static final zzqw zzd = new zzqw(true);
    final zzte<T, Object> zza;
    private boolean zzb;
    private boolean zzc;

    private zzqw() {
        this.zza = zzte.zza(16);
    }

    private zzqw(boolean z) {
        this(zzte.zza(0));
        zzb();
    }

    private zzqw(zzte<T, Object> zzteVar) {
        this.zza = zzteVar;
        zzb();
    }

    public static <T extends zzqy<T>> zzqw<T> zza() {
        return zzd;
    }

    public final void zzb() {
        if (this.zzb) {
            return;
        }
        this.zza.zza();
        this.zzb = true;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof zzqw) {
            return this.zza.equals(((zzqw) obj).zza);
        }
        return false;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator<Map.Entry<T, Object>> zzd() {
        if (this.zzc) {
            return new zzrr(this.zza.entrySet().iterator());
        }
        return this.zza.entrySet().iterator();
    }

    final Iterator<Map.Entry<T, Object>> zze() {
        if (this.zzc) {
            return new zzrr(this.zza.zze().iterator());
        }
        return this.zza.zze().iterator();
    }

    private final Object zza(T t) {
        Object obj = this.zza.get(t);
        return obj instanceof zzrq ? zzrq.zza() : obj;
    }

    private final void zzb(T t, Object obj) {
        if (t.zzd()) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            ArrayList arrayList2 = arrayList;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                zza(t.zzb(), obj2);
            }
            obj = arrayList;
        } else {
            zza(t.zzb(), obj);
        }
        if (obj instanceof zzrq) {
            this.zzc = true;
        }
        this.zza.put(t, obj);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void zza(com.google.android.libraries.places.internal.zzuf r2, java.lang.Object r3) {
        /*
            com.google.android.libraries.places.internal.zzrd.zza(r3)
            int[] r0 = com.google.android.libraries.places.internal.zzqv.zza
            com.google.android.libraries.places.internal.zzum r2 = r2.zza()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L40;
                case 2: goto L3d;
                case 3: goto L3a;
                case 4: goto L37;
                case 5: goto L34;
                case 6: goto L31;
                case 7: goto L28;
                case 8: goto L1f;
                case 9: goto L16;
                default: goto L14;
            }
        L14:
            r0 = 0
            goto L42
        L16:
            boolean r2 = r3 instanceof com.google.android.libraries.places.internal.zzsm
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.libraries.places.internal.zzrq
            if (r2 == 0) goto L14
            goto L42
        L1f:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof com.google.android.libraries.places.internal.zzrg
            if (r2 == 0) goto L14
            goto L42
        L28:
            boolean r2 = r3 instanceof com.google.android.libraries.places.internal.zzqa
            if (r2 != 0) goto L42
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L14
            goto L42
        L31:
            boolean r0 = r3 instanceof java.lang.String
            goto L42
        L34:
            boolean r0 = r3 instanceof java.lang.Boolean
            goto L42
        L37:
            boolean r0 = r3 instanceof java.lang.Double
            goto L42
        L3a:
            boolean r0 = r3 instanceof java.lang.Float
            goto L42
        L3d:
            boolean r0 = r3 instanceof java.lang.Long
            goto L42
        L40:
            boolean r0 = r3 instanceof java.lang.Integer
        L42:
            if (r0 == 0) goto L45
            return
        L45:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzqw.zza(com.google.android.libraries.places.internal.zzuf, java.lang.Object):void");
    }

    public final boolean zzf() {
        for (int i = 0; i < this.zza.zzc(); i++) {
            if (!zza((Map.Entry) this.zza.zzb(i))) {
                return false;
            }
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            if (!zza((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    private static <T extends zzqy<T>> boolean zza(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        if (key.zzc() == zzum.MESSAGE) {
            if (key.zzd()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((zzsm) it.next()).zzg()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (value instanceof zzsm) {
                    if (!((zzsm) value).zzg()) {
                        return false;
                    }
                } else {
                    if (value instanceof zzrq) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
            }
        }
        return true;
    }

    public final void zza(zzqw<T> zzqwVar) {
        for (int i = 0; i < zzqwVar.zza.zzc(); i++) {
            zzb(zzqwVar.zza.zzb(i));
        }
        Iterator it = zzqwVar.zza.zzd().iterator();
        while (it.hasNext()) {
            zzb((Map.Entry) it.next());
        }
    }

    private static Object zza(Object obj) {
        if (obj instanceof zzss) {
            return ((zzss) obj).zza();
        }
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    private final void zzb(Map.Entry<T, Object> entry) {
        zzsm zzsmVarZzf;
        T key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof zzrq) {
            value = zzrq.zza();
        }
        if (key.zzd()) {
            Object objZza = zza((zzqy) key);
            if (objZza == null) {
                objZza = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objZza).add(zza(it.next()));
            }
            this.zza.put(key, objZza);
            return;
        }
        if (key.zzc() == zzum.MESSAGE) {
            Object objZza2 = zza((zzqy) key);
            if (objZza2 == null) {
                this.zza.put(key, zza(value));
                return;
            }
            if (objZza2 instanceof zzss) {
                zzsmVarZzf = key.zza((zzss) objZza2, (zzss) value);
            } else {
                zzsmVarZzf = key.zza(((zzsm) objZza2).zzl(), (zzsm) value).zzf();
            }
            this.zza.put(key, zzsmVarZzf);
            return;
        }
        this.zza.put(key, zza(value));
    }

    static void zza(zzqn zzqnVar, zzuf zzufVar, int i, Object obj) throws IOException {
        if (zzufVar == zzuf.zzj) {
            zzsm zzsmVar = (zzsm) obj;
            zzrd.zza(zzsmVar);
            zzqnVar.zza(i, 3);
            zzsmVar.zza(zzqnVar);
            zzqnVar.zza(i, 4);
        }
        zzqnVar.zza(i, zzufVar.zzb());
        switch (zzqv.zzb[zzufVar.ordinal()]) {
            case 1:
                zzqnVar.zza(((Double) obj).doubleValue());
                break;
            case 2:
                zzqnVar.zza(((Float) obj).floatValue());
                break;
            case 3:
                zzqnVar.zza(((Long) obj).longValue());
                break;
            case 4:
                zzqnVar.zza(((Long) obj).longValue());
                break;
            case 5:
                zzqnVar.zza(((Integer) obj).intValue());
                break;
            case 6:
                zzqnVar.zzc(((Long) obj).longValue());
                break;
            case 7:
                zzqnVar.zzd(((Integer) obj).intValue());
                break;
            case 8:
                zzqnVar.zza(((Boolean) obj).booleanValue());
                break;
            case 9:
                ((zzsm) obj).zza(zzqnVar);
                break;
            case 10:
                zzqnVar.zza((zzsm) obj);
                break;
            case 11:
                if (obj instanceof zzqa) {
                    zzqnVar.zza((zzqa) obj);
                } else {
                    zzqnVar.zza((String) obj);
                }
                break;
            case 12:
                if (obj instanceof zzqa) {
                    zzqnVar.zza((zzqa) obj);
                } else {
                    byte[] bArr = (byte[]) obj;
                    zzqnVar.zzb(bArr, 0, bArr.length);
                }
                break;
            case 13:
                zzqnVar.zzb(((Integer) obj).intValue());
                break;
            case 14:
                zzqnVar.zzd(((Integer) obj).intValue());
                break;
            case 15:
                zzqnVar.zzc(((Long) obj).longValue());
                break;
            case 16:
                zzqnVar.zzc(((Integer) obj).intValue());
                break;
            case 17:
                zzqnVar.zzb(((Long) obj).longValue());
                break;
            case 18:
                if (obj instanceof zzrg) {
                    zzqnVar.zza(((zzrg) obj).zza());
                } else {
                    zzqnVar.zza(((Integer) obj).intValue());
                }
                break;
        }
    }

    public final int zzg() {
        int iZzc = 0;
        for (int i = 0; i < this.zza.zzc(); i++) {
            iZzc += zzc(this.zza.zzb(i));
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            iZzc += zzc((Map.Entry) it.next());
        }
        return iZzc;
    }

    private static int zzc(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        Object value = entry.getValue();
        if (key.zzc() == zzum.MESSAGE && !key.zzd() && !key.zze()) {
            if (value instanceof zzrq) {
                return zzqn.zzb(entry.getKey().zza(), (zzrq) value);
            }
            return zzqn.zzb(entry.getKey().zza(), (zzsm) value);
        }
        return zza((zzqy<?>) key, value);
    }

    static int zza(zzuf zzufVar, int i, Object obj) {
        int iZze = zzqn.zze(i);
        if (zzufVar == zzuf.zzj) {
            zzrd.zza((zzsm) obj);
            iZze <<= 1;
        }
        return iZze + zzb(zzufVar, obj);
    }

    private static int zzb(zzuf zzufVar, Object obj) {
        switch (zzqv.zzb[zzufVar.ordinal()]) {
            case 1:
                return zzqn.zzb(((Double) obj).doubleValue());
            case 2:
                return zzqn.zzb(((Float) obj).floatValue());
            case 3:
                return zzqn.zzd(((Long) obj).longValue());
            case 4:
                return zzqn.zze(((Long) obj).longValue());
            case 5:
                return zzqn.zzf(((Integer) obj).intValue());
            case 6:
                return zzqn.zzg(((Long) obj).longValue());
            case 7:
                return zzqn.zzi(((Integer) obj).intValue());
            case 8:
                return zzqn.zzb(((Boolean) obj).booleanValue());
            case 9:
                return zzqn.zzc((zzsm) obj);
            case 10:
                if (obj instanceof zzrq) {
                    return zzqn.zza((zzrq) obj);
                }
                return zzqn.zzb((zzsm) obj);
            case 11:
                if (obj instanceof zzqa) {
                    return zzqn.zzb((zzqa) obj);
                }
                return zzqn.zzb((String) obj);
            case 12:
                if (obj instanceof zzqa) {
                    return zzqn.zzb((zzqa) obj);
                }
                return zzqn.zzb((byte[]) obj);
            case 13:
                return zzqn.zzg(((Integer) obj).intValue());
            case 14:
                return zzqn.zzj(((Integer) obj).intValue());
            case 15:
                return zzqn.zzh(((Long) obj).longValue());
            case 16:
                return zzqn.zzh(((Integer) obj).intValue());
            case 17:
                return zzqn.zzf(((Long) obj).longValue());
            case 18:
                if (obj instanceof zzrg) {
                    return zzqn.zzk(((zzrg) obj).zza());
                }
                return zzqn.zzk(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    public static int zza(zzqy<?> zzqyVar, Object obj) {
        zzuf zzufVarZzb = zzqyVar.zzb();
        int iZza = zzqyVar.zza();
        if (zzqyVar.zzd()) {
            int iZza2 = 0;
            if (zzqyVar.zze()) {
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    iZza2 += zzb(zzufVarZzb, it.next());
                }
                return zzqn.zze(iZza) + iZza2 + zzqn.zzl(iZza2);
            }
            Iterator it2 = ((List) obj).iterator();
            while (it2.hasNext()) {
                iZza2 += zza(zzufVarZzb, iZza, it2.next());
            }
            return iZza2;
        }
        return zza(zzufVarZzb, iZza, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzqw zzqwVar = new zzqw();
        for (int i = 0; i < this.zza.zzc(); i++) {
            Map.Entry<K, Object> entryZzb = this.zza.zzb(i);
            zzqwVar.zzb((zzqy) entryZzb.getKey(), entryZzb.getValue());
        }
        Iterator it = this.zza.zzd().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zzqwVar.zzb((zzqy) entry.getKey(), entry.getValue());
        }
        zzqwVar.zzc = this.zzc;
        return zzqwVar;
    }
}
