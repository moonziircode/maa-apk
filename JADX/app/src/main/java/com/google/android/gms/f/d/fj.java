package com.google.android.gms.f.d;

import com.google.android.gms.f.d.bj;

/* JADX INFO: loaded from: classes.dex */
public final class fj extends bj.d<fj, a> implements cu {
    private static volatile dd<fj> zzbg;
    private static final fj zzsg;
    private byte zzsf = 2;

    public static final class a extends bj.c<fj, a> implements cu {
        private a() {
            super(fj.zzsg);
        }

        /* synthetic */ a(fk fkVar) {
            this();
        }
    }

    static {
        fj fjVar = new fj();
        zzsg = fjVar;
        bj.a((Class<fj>) fj.class, fjVar);
    }

    private fj() {
    }

    public static fj a() {
        return zzsg;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [com.google.android.gms.f.d.bj$b, com.google.android.gms.f.d.dd<com.google.android.gms.f.d.fj>] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    @Override // com.google.android.gms.f.d.bj
    protected final Object a(int i, Object obj, Object obj2) {
        ?? r2;
        fk fkVar = null;
        switch (fk.f5590a[i - 1]) {
            case 1:
                return new fj();
            case 2:
                return new a(fkVar);
            case 3:
                return a(zzsg, "\u0003\u0000", (Object[]) null);
            case 4:
                return zzsg;
            case 5:
                dd<fj> ddVar = zzbg;
                Object obj3 = ddVar;
                if (ddVar == null) {
                    synchronized (fj.class) {
                        dd<fj> ddVar2 = zzbg;
                        r2 = ddVar2;
                        if (ddVar2 == null) {
                            ?? bVar = new bj.b(zzsg);
                            zzbg = bVar;
                            r2 = bVar;
                        }
                        break;
                    }
                    obj3 = r2;
                }
                return obj3;
            case 6:
                return Byte.valueOf(this.zzsf);
            case 7:
                this.zzsf = (byte) (obj == null ? 0 : 1);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
