package com.a.a.a;

import android.os.SystemClock;
import com.a.a.u;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c implements com.a.a.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Deprecated
    protected final i f3578a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final d f3579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f3580c;

    @Deprecated
    public c(i iVar) {
        this(iVar, new d(4096));
    }

    @Deprecated
    public c(i iVar, d dVar) {
        this.f3578a = iVar;
        this.f3580c = new a(iVar);
        this.f3579b = dVar;
    }

    public c(b bVar) {
        this(bVar, new d(4096));
    }

    public c(b bVar, d dVar) {
        this.f3580c = bVar;
        this.f3578a = bVar;
        this.f3579b = dVar;
    }

    @Override // com.a.a.h
    public com.a.a.k a(com.a.a.n<?> nVar) throws u {
        IOException iOException;
        h hVar;
        byte[] bArr;
        h hVarA;
        int iA;
        List<com.a.a.g> listB;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            try {
                hVarA = this.f3580c.a(nVar, g.a(nVar.getCacheEntry()));
                try {
                    iA = hVarA.a();
                    listB = hVarA.b();
                    break;
                } catch (IOException e) {
                    bArr = null;
                    hVar = hVarA;
                    iOException = e;
                }
            } catch (IOException e2) {
                iOException = e2;
                hVar = null;
                bArr = null;
            }
            n.a(nVar, n.a(nVar, iOException, jElapsedRealtime, hVar, bArr));
        }
        if (iA == 304) {
            return n.a(nVar, SystemClock.elapsedRealtime() - jElapsedRealtime, listB);
        }
        InputStream inputStreamD = hVarA.d();
        byte[] bArrA = inputStreamD != null ? n.a(inputStreamD, hVarA.c(), this.f3579b) : new byte[0];
        n.a(SystemClock.elapsedRealtime() - jElapsedRealtime, nVar, bArrA, iA);
        if (iA < 200 || iA > 299) {
            throw new IOException();
        }
        return new com.a.a.k(iA, bArrA, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listB);
    }
}
