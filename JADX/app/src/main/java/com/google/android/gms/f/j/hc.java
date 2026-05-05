package com.google.android.gms.f.j;

import com.google.android.gms.f.j.hc;
import com.google.android.gms.f.j.hd;

/* JADX INFO: loaded from: classes.dex */
public abstract class hc<MessageType extends hd<MessageType, BuilderType>, BuilderType extends hc<MessageType, BuilderType>> implements ke {
    protected abstract BuilderType a(MessageType messagetype);

    public BuilderType a(byte[] bArr, int i, int i2) throws jh {
        throw null;
    }

    public BuilderType a(byte[] bArr, int i, int i2, ii iiVar) throws jh {
        throw null;
    }

    @Override // com.google.android.gms.f.j.ke
    public final /* synthetic */ ke a(kf kfVar) {
        if (n_().getClass().isInstance(kfVar)) {
            return a((hd) kfVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // com.google.android.gms.f.j.ke
    public final /* bridge */ /* synthetic */ ke a(byte[] bArr) throws jh {
        return a(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.f.j.ke
    public final /* bridge */ /* synthetic */ ke a(byte[] bArr, ii iiVar) throws jh {
        return a(bArr, 0, bArr.length, iiVar);
    }

    @Override // 
    public abstract BuilderType t();
}
