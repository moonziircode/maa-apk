package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzpt;
import com.google.android.libraries.places.internal.zzpu;

/* JADX INFO: loaded from: classes.dex */
public abstract class zzpt<MessageType extends zzpu<MessageType, BuilderType>, BuilderType extends zzpt<MessageType, BuilderType>> implements zzsl {
    @Override // 
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType clone();

    protected abstract BuilderType zza(MessageType messagetype);

    @Override // com.google.android.libraries.places.internal.zzsl
    public final /* synthetic */ zzsl zza(zzsm zzsmVar) {
        if (!zzm().getClass().isInstance(zzsmVar)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        return zza((zzpu) zzsmVar);
    }
}
