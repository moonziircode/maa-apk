package rx;

import rx.c.c.k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {

    public static abstract class a implements j {
    }

    public abstract a createWorker();

    public long now() {
        return System.currentTimeMillis();
    }

    public <S extends g & j> S when(rx.b.d<d<d<b>>, b> dVar) {
        return new k(dVar, this);
    }
}
