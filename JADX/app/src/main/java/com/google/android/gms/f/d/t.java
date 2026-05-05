package com.google.android.gms.f.d;

import com.google.android.gms.f.d.t;
import com.google.android.gms.f.d.u;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class t<MessageType extends t<MessageType, BuilderType>, BuilderType extends u<MessageType, BuilderType>> implements cs {
    private static boolean zzey = false;
    protected int zzex = 0;

    void a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.f.d.cs
    public final ad b() {
        try {
            ai aiVarB = ad.b(e());
            a(aiVarB.b());
            return aiVarB.a();
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 62 + "ByteString".length());
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ");
            sb.append("ByteString");
            sb.append(" threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    int c() {
        throw new UnsupportedOperationException();
    }
}
