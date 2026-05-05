package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzft {
    public static zzft zza(char c2) {
        return new zzfv('.');
    }

    public abstract boolean zzb(char c2);

    protected zzft() {
    }

    public int zza(CharSequence charSequence, int i) {
        int length = charSequence.length();
        zzgg.zza(i, length, "index");
        while (i < length) {
            if (zzb(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String zzd(char c2) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c2 & 15);
            c2 = (char) (c2 >> 4);
        }
        return String.copyValueOf(cArr);
    }
}
