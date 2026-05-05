package com.google.mlkit.vision.common.internal;

import android.os.SystemClock;
import com.google.android.gms.common.internal.q;
import com.karumi.dexter.BuildConfig;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.android.gms.common.internal.j f10932a = new com.google.android.gms.common.internal.j("StreamingFormatChecker", BuildConfig.FLAVOR);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final LinkedList<Long> f10933b = new LinkedList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f10934c = -1;

    public void a(com.google.mlkit.vision.common.a aVar) {
        if (aVar.h() != -1) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f10933b.add(Long.valueOf(jElapsedRealtime));
        if (this.f10933b.size() > 5) {
            this.f10933b.removeFirst();
        }
        if (this.f10933b.size() != 5 || jElapsedRealtime - ((Long) q.a(this.f10933b.peekFirst())).longValue() >= 5000) {
            return;
        }
        long j = this.f10934c;
        if (j == -1 || jElapsedRealtime - j >= TimeUnit.SECONDS.toMillis(5L)) {
            this.f10934c = jElapsedRealtime;
            f10932a.c("StreamingFormatChecker", "ML Kit has detected that you seem to pass camera frames to the detector as a Bitmap object. This is inefficient. Please use YUV_420_888 format for camera2 API or NV21 format for (legacy) camera API and directly pass down the byte array to ML Kit.");
        }
    }
}
