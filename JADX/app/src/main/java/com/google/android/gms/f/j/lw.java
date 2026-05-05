package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class lw extends IllegalArgumentException {
    lw(int i, int i2) {
        StringBuilder sb = new StringBuilder(54);
        sb.append("Unpaired surrogate at index ");
        sb.append(i);
        sb.append(" of ");
        sb.append(i2);
        super(sb.toString());
    }
}
