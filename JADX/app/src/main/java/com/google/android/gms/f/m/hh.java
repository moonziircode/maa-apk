package com.google.android.gms.f.m;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public final class hh {
    public static void a(gu guVar, final int i, final int i2, long j, final int i3, final int i4, final int i5, final int i6) {
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        guVar.a(new gs(i, i2, i5, i3, i4, jElapsedRealtime, i6) { // from class: com.google.android.gms.f.m.hg

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f7334a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f7335b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f7336c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final int f7337d;
            private final int e;
            private final long f;
            private final int g;

            {
                this.f7334a = i;
                this.f7335b = i2;
                this.f7336c = i5;
                this.f7337d = i3;
                this.e = i4;
                this.f = jElapsedRealtime;
                this.g = i6;
            }

            @Override // com.google.android.gms.f.m.gs
            public final gv a() {
                int i7 = this.f7334a;
                int i8 = this.f7335b;
                int i9 = this.f7336c;
                int i10 = this.f7337d;
                int i11 = this.e;
                long j2 = this.f;
                int i12 = this.g;
                ep epVar = new ep();
                epVar.a(i7 != -1 ? i7 != 35 ? i7 != 842094169 ? i7 != 16 ? i7 != 17 ? el.UNKNOWN_FORMAT : el.NV21 : el.NV16 : el.YV12 : el.YUV_420_888 : el.BITMAP);
                epVar.a(i8 != 1 ? i8 != 2 ? i8 != 3 ? i8 != 4 ? eq.ANDROID_MEDIA_IMAGE : eq.FILEPATH : eq.BYTEBUFFER : eq.BYTEARRAY : eq.BITMAP);
                epVar.a(Integer.valueOf(i9));
                epVar.c(Integer.valueOf(i10));
                epVar.b(Integer.valueOf(i11));
                epVar.a(Long.valueOf(j2));
                epVar.d(Integer.valueOf(i12));
                er erVarA = epVar.a();
                ex exVar = new ex();
                exVar.a(erVarA);
                return gv.a(exVar);
            }
        }, ev.INPUT_IMAGE_CONSTRUCTION);
    }
}
