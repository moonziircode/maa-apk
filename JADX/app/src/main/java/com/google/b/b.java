package com.google.b;

import com.google.b.ar;

/* JADX INFO: loaded from: classes.dex */
public abstract class b<MessageType extends ar> implements ba<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p f8968a = p.a();

    private bo a(MessageType messagetype) {
        if (messagetype instanceof a) {
            return ((a) messagetype).z();
        }
        return new bo(messagetype);
    }

    private MessageType b(MessageType messagetype) throws ab {
        if (messagetype == null || messagetype.F()) {
            return messagetype;
        }
        throw a(messagetype).a().a(messagetype);
    }

    public MessageType a(h hVar, p pVar) throws ab {
        try {
            i iVarF = hVar.f();
            MessageType messagetypeB = b(iVarF, pVar);
            try {
                iVarF.a(0);
                return messagetypeB;
            } catch (ab e) {
                throw e.a(messagetypeB);
            }
        } catch (ab e2) {
            throw e2;
        }
    }

    @Override // com.google.b.ba
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public MessageType c(h hVar, p pVar) throws ab {
        return (MessageType) b(a(hVar, pVar));
    }
}
