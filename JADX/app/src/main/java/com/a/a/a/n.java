package com.a.a.a;

import android.os.SystemClock;
import com.a.a.b;
import com.a.a.r;
import com.a.a.s;
import com.a.a.t;
import com.a.a.u;
import com.a.a.v;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class n {
    static void a(long j, com.a.a.n<?> nVar, byte[] bArr, int i) {
        if (v.f3656b || j > 3000) {
            Object[] objArr = new Object[5];
            objArr[0] = nVar;
            objArr[1] = Long.valueOf(j);
            objArr[2] = bArr != null ? Integer.valueOf(bArr.length) : "null";
            objArr[3] = Integer.valueOf(i);
            objArr[4] = Integer.valueOf(nVar.getRetryPolicy().b());
            v.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", objArr);
        }
    }

    static com.a.a.k a(com.a.a.n<?> nVar, long j, List<com.a.a.g> list) {
        b.a cacheEntry = nVar.getCacheEntry();
        if (cacheEntry == null) {
            return new com.a.a.k(304, (byte[]) null, true, j, list);
        }
        return new com.a.a.k(304, cacheEntry.f3608a, true, j, g.a(list, cacheEntry));
    }

    static byte[] a(InputStream inputStream, int i, d dVar) throws Throwable {
        byte[] bArrA;
        o oVar = new o(dVar, i);
        try {
            bArrA = dVar.a(1024);
            while (true) {
                try {
                    int i2 = inputStream.read(bArrA);
                    if (i2 == -1) {
                        break;
                    }
                    oVar.write(bArrA, 0, i2);
                } catch (Throwable th) {
                    th = th;
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException unused) {
                            v.a("Error occurred when closing InputStream", new Object[0]);
                        }
                    }
                    dVar.a(bArrA);
                    oVar.close();
                    throw th;
                }
            }
            byte[] byteArray = oVar.toByteArray();
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused2) {
                    v.a("Error occurred when closing InputStream", new Object[0]);
                }
            }
            dVar.a(bArrA);
            oVar.close();
            return byteArray;
        } catch (Throwable th2) {
            th = th2;
            bArrA = null;
        }
    }

    static void a(com.a.a.n<?> nVar, a aVar) throws u {
        r retryPolicy = nVar.getRetryPolicy();
        int timeoutMs = nVar.getTimeoutMs();
        try {
            retryPolicy.a(aVar.f3604b);
            nVar.addMarker(String.format("%s-retry [timeout=%s]", aVar.f3603a, Integer.valueOf(timeoutMs)));
        } catch (u e) {
            nVar.addMarker(String.format("%s-timeout-giveup [timeout=%s]", aVar.f3603a, Integer.valueOf(timeoutMs)));
            throw e;
        }
    }

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f3603a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final u f3604b;

        private a(String str, u uVar) {
            this.f3603a = str;
            this.f3604b = uVar;
        }
    }

    static a a(com.a.a.n<?> nVar, IOException iOException, long j, h hVar, byte[] bArr) throws u {
        if (iOException instanceof SocketTimeoutException) {
            return new a("socket", new t());
        }
        if (iOException instanceof MalformedURLException) {
            throw new RuntimeException("Bad URL " + nVar.getUrl(), iOException);
        }
        if (hVar != null) {
            int iA = hVar.a();
            v.c("Unexpected response code %d for %s", Integer.valueOf(iA), nVar.getUrl());
            if (bArr != null) {
                com.a.a.k kVar = new com.a.a.k(iA, bArr, false, SystemClock.elapsedRealtime() - j, hVar.b());
                if (iA == 401 || iA == 403) {
                    return new a("auth", new com.a.a.a(kVar));
                }
                if (iA >= 400 && iA <= 499) {
                    throw new com.a.a.d(kVar);
                }
                if (iA >= 500 && iA <= 599 && nVar.shouldRetryServerErrors()) {
                    return new a("server", new s(kVar));
                }
                throw new s(kVar);
            }
            return new a("network", new com.a.a.j());
        }
        if (nVar.shouldRetryConnectionErrors()) {
            return new a("connection", new com.a.a.l());
        }
        throw new com.a.a.l(iOException);
    }
}
