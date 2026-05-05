package com.google.android.gms.f.j;

import com.google.android.gms.f.j.is;
import com.google.android.gms.f.j.iw;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class is<MessageType extends iw<MessageType, BuilderType>, BuilderType extends is<MessageType, BuilderType>> extends hc<MessageType, BuilderType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected MessageType f6057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f6058b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final MessageType f6059c;

    protected is(MessageType messagetype) {
        this.f6059c = messagetype;
        this.f6057a = (MessageType) messagetype.a(4, null, null);
    }

    private static final void a(MessageType messagetype, MessageType messagetype2) {
        kn.a().a(messagetype.getClass()).a(messagetype, messagetype2);
    }

    @Override // com.google.android.gms.f.j.hc
    protected final /* bridge */ /* synthetic */ hc a(hd hdVar) {
        a((iw) hdVar);
        return this;
    }

    @Override // com.google.android.gms.f.j.hc
    public final /* synthetic */ hc a(byte[] bArr, int i, int i2) throws jh {
        b(bArr, 0, i2, ii.a());
        return this;
    }

    @Override // com.google.android.gms.f.j.hc
    public final /* synthetic */ hc a(byte[] bArr, int i, int i2, ii iiVar) throws jh {
        b(bArr, 0, i2, iiVar);
        return this;
    }

    public final BuilderType a(MessageType messagetype) {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        a(this.f6057a, messagetype);
        return this;
    }

    public final BuilderType b(byte[] bArr, int i, int i2, ii iiVar) throws jh {
        if (this.f6058b) {
            z();
            this.f6058b = false;
        }
        try {
            kn.a().a(this.f6057a.getClass()).a(this.f6057a, bArr, 0, i2, new hg(iiVar));
            return this;
        } catch (jh e) {
            throw e;
        } catch (IOException e2) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
        } catch (IndexOutOfBoundsException unused) {
            throw jh.f();
        }
    }

    @Override // com.google.android.gms.f.j.kg
    public final /* bridge */ /* synthetic */ kf n_() {
        return this.f6059c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.f.j.hc
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final BuilderType t() {
        BuilderType buildertype = (BuilderType) this.f6059c.a(5, null, null);
        buildertype.a(x());
        return buildertype;
    }

    public final MessageType v() {
        MessageType messagetype = (MessageType) x();
        Boolean bool = Boolean.TRUE;
        boolean z = true;
        byte bByteValue = ((Byte) messagetype.a(1, null, null)).byteValue();
        if (bByteValue != 1) {
            if (bByteValue == 0) {
                z = false;
            } else {
                boolean zE = kn.a().a(messagetype.getClass()).e(messagetype);
                messagetype.a(2, true != zE ? null : messagetype, null);
                z = zE;
            }
        }
        if (z) {
            return messagetype;
        }
        throw new lh(messagetype);
    }

    @Override // com.google.android.gms.f.j.ke
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public MessageType x() {
        if (this.f6058b) {
            return this.f6057a;
        }
        MessageType messagetype = this.f6057a;
        kn.a().a(messagetype.getClass()).d(messagetype);
        this.f6058b = true;
        return this.f6057a;
    }

    protected void z() {
        MessageType messagetype = (MessageType) this.f6057a.a(4, null, null);
        a(messagetype, this.f6057a);
        this.f6057a = messagetype;
    }
}
