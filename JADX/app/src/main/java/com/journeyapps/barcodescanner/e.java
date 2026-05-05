package com.journeyapps.barcodescanner;

import com.google.c.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.google.c.m f11033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<com.google.c.q> f11034b = new ArrayList();

    public e(com.google.c.m mVar) {
        this.f11033a = mVar;
    }

    public com.google.c.o a(com.google.c.i iVar) {
        return a(b(iVar));
    }

    protected com.google.c.c b(com.google.c.i iVar) {
        return new com.google.c.c(new com.google.c.c.j(iVar));
    }

    protected com.google.c.o a(com.google.c.c cVar) {
        com.google.c.o oVarA;
        this.f11034b.clear();
        try {
            com.google.c.m mVar = this.f11033a;
            if (mVar instanceof com.google.c.j) {
                oVarA = ((com.google.c.j) mVar).b(cVar);
            } else {
                oVarA = mVar.a(cVar);
            }
        } catch (Exception unused) {
            oVarA = null;
        } catch (Throwable th) {
            this.f11033a.a();
            throw th;
        }
        this.f11033a.a();
        return oVarA;
    }

    public List<com.google.c.q> a() {
        return new ArrayList(this.f11034b);
    }

    @Override // com.google.c.r
    public void a(com.google.c.q qVar) {
        this.f11034b.add(qVar);
    }
}
