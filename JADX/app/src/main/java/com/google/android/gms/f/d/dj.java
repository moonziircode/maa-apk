package com.google.android.gms.f.d;

/* JADX INFO: loaded from: classes.dex */
final class dj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f5515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5516b = 0;

    dj(String str) {
        this.f5515a = str;
    }

    final boolean a() {
        return this.f5516b < this.f5515a.length();
    }

    final int b() {
        String str = this.f5515a;
        int i = this.f5516b;
        this.f5516b = i + 1;
        char cCharAt = str.charAt(i);
        if (cCharAt < 55296) {
            return cCharAt;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        while (true) {
            String str2 = this.f5515a;
            int i4 = this.f5516b;
            this.f5516b = i4 + 1;
            char cCharAt2 = str2.charAt(i4);
            if (cCharAt2 < 55296) {
                return i2 | (cCharAt2 << i3);
            }
            i2 |= (cCharAt2 & 8191) << i3;
            i3 += 13;
        }
    }
}
