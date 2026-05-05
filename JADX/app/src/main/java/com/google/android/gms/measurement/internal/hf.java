package com.google.android.gms.measurement.internal;

import java.net.URL;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class hf implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ hg f7939a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final URL f7940b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7941c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ew f7942d;

    public hf(hg hgVar, String str, URL url, byte[] bArr, Map map, ew ewVar, byte[] bArr2) {
        this.f7939a = hgVar;
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(url);
        com.google.android.gms.common.internal.q.a(ewVar);
        this.f7940b = url;
        this.f7942d = ewVar;
        this.f7941c = str;
    }

    private final void b(final int i, final Exception exc, final byte[] bArr, final Map<String, List<String>> map) {
        this.f7939a.s.z_().b(new Runnable() { // from class: com.google.android.gms.measurement.internal.he
            @Override // java.lang.Runnable
            public final void run() {
                this.f7935a.a(i, exc, bArr, map);
            }
        });
    }

    public final /* synthetic */ void a(int i, Exception exc, byte[] bArr, Map map) {
        ew ewVar = this.f7942d;
        ewVar.f7784a.a(this.f7941c, i, exc, bArr, map);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0073  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            r9 = this;
            com.google.android.gms.measurement.internal.hg r0 = r9.f7939a
            r0.t_()
            r0 = 0
            r1 = 0
            com.google.android.gms.measurement.internal.hg r2 = r9.f7939a     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L6c
            java.net.URL r3 = r9.f7940b     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L6c
            java.net.HttpURLConnection r2 = r2.a(r3)     // Catch: java.lang.Throwable -> L5e java.io.IOException -> L6c
            int r3 = r2.getResponseCode()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L59
            java.util.Map r4 = r2.getHeaderFields()     // Catch: java.lang.Throwable -> L4e java.io.IOException -> L51
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L42
            r5.<init>()     // Catch: java.lang.Throwable -> L42
            java.io.InputStream r6 = r2.getInputStream()     // Catch: java.lang.Throwable -> L42
            r7 = 1024(0x400, float:1.435E-42)
            byte[] r7 = new byte[r7]     // Catch: java.lang.Throwable -> L40
        L24:
            int r8 = r6.read(r7)     // Catch: java.lang.Throwable -> L40
            if (r8 <= 0) goto L2e
            r5.write(r7, r0, r8)     // Catch: java.lang.Throwable -> L40
            goto L24
        L2e:
            byte[] r0 = r5.toByteArray()     // Catch: java.lang.Throwable -> L40
            if (r6 == 0) goto L37
            r6.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4c
        L37:
            if (r2 == 0) goto L3c
            r2.disconnect()
        L3c:
            r9.b(r3, r1, r0, r4)
            return
        L40:
            r0 = move-exception
            goto L44
        L42:
            r0 = move-exception
            r6 = r1
        L44:
            if (r6 == 0) goto L49
            r6.close()     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4c
        L49:
            throw r0     // Catch: java.lang.Throwable -> L4a java.io.IOException -> L4c
        L4a:
            r0 = move-exception
            goto L63
        L4c:
            r0 = move-exception
            goto L71
        L4e:
            r0 = move-exception
            r4 = r1
            goto L63
        L51:
            r0 = move-exception
            r4 = r1
            goto L71
        L54:
            r3 = move-exception
            r4 = r1
            r0 = r3
            r3 = 0
            goto L63
        L59:
            r3 = move-exception
            r4 = r1
            r0 = r3
            r3 = 0
            goto L71
        L5e:
            r2 = move-exception
            r4 = r1
            r0 = r2
            r3 = 0
            r2 = r4
        L63:
            if (r2 == 0) goto L68
            r2.disconnect()
        L68:
            r9.b(r3, r1, r1, r4)
            throw r0
        L6c:
            r2 = move-exception
            r4 = r1
            r0 = r2
            r3 = 0
            r2 = r4
        L71:
            if (r2 == 0) goto L76
            r2.disconnect()
        L76:
            r9.b(r3, r0, r1, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.hf.run():void");
    }
}
