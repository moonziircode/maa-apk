package io.b.e.h;

/* JADX INFO: loaded from: classes2.dex */
public final class g {
    public static int a(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
