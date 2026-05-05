package com.google.b;

/* JADX INFO: loaded from: classes.dex */
final class bg implements ap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ar f8978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f8979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f8980c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f8981d;

    bg(ar arVar, String str, Object[] objArr) {
        this.f8978a = arVar;
        this.f8979b = str;
        this.f8980c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f8981d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.f8981d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    String d() {
        return this.f8979b;
    }

    Object[] e() {
        return this.f8980c;
    }

    @Override // com.google.b.ap
    public ar c() {
        return this.f8978a;
    }

    @Override // com.google.b.ap
    public bc a() {
        return (this.f8981d & 1) == 1 ? bc.PROTO2 : bc.PROTO3;
    }

    @Override // com.google.b.ap
    public boolean b() {
        return (this.f8981d & 2) == 2;
    }
}
