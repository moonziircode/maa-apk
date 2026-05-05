package com.google.android.gms.f.j;

/* JADX INFO: loaded from: classes.dex */
final class kp implements kc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final kf f6110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6111b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f6112c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f6113d;

    kp(kf kfVar, String str, Object[] objArr) {
        this.f6110a = kfVar;
        this.f6111b = str;
        this.f6112c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f6113d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f6113d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // com.google.android.gms.f.j.kc
    public final kf a() {
        return this.f6110a;
    }

    @Override // com.google.android.gms.f.j.kc
    public final boolean b() {
        return (this.f6113d & 2) == 2;
    }

    @Override // com.google.android.gms.f.j.kc
    public final int c() {
        return (this.f6113d & 1) == 1 ? 1 : 2;
    }

    final String d() {
        return this.f6111b;
    }

    final Object[] e() {
        return this.f6112c;
    }
}
