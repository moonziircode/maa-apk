package com.google.android.gms.f.d;

import com.google.android.gms.f.d.t;
import com.google.android.gms.f.d.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class u<MessageType extends t<MessageType, BuilderType>, BuilderType extends u<MessageType, BuilderType>> implements ct {
    @Override // com.google.android.gms.f.d.ct
    public final /* synthetic */ ct a(cs csVar) {
        if (k().getClass().isInstance(csVar)) {
            return a((t) csVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    @Override // 
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    protected abstract BuilderType a(MessageType messagetype);
}
