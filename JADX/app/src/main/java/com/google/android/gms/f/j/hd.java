package com.google.android.gms.f.j;

import com.google.android.gms.f.j.hc;
import com.google.android.gms.f.j.hd;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class hd<MessageType extends hd<MessageType, BuilderType>, BuilderType extends hc<MessageType, BuilderType>> implements kf {
    protected int zzb = 0;

    /* JADX WARN: Multi-variable type inference failed */
    protected static <T> void a(Iterable<T> iterable, List<? super T> list) {
        jf.a(iterable);
        if (iterable instanceof jm) {
            List<?> listE = ((jm) iterable).e();
            jm jmVar = (jm) list;
            int size = list.size();
            for (Object obj : listE) {
                if (obj == null) {
                    int size2 = jmVar.size();
                    StringBuilder sb = new StringBuilder(37);
                    sb.append("Element at index ");
                    sb.append(size2 - size);
                    sb.append(" is null.");
                    String string = sb.toString();
                    int size3 = jmVar.size();
                    while (true) {
                        size3--;
                        if (size3 < size) {
                            throw new NullPointerException(string);
                        }
                        jmVar.remove(size3);
                    }
                } else if (obj instanceof hu) {
                    jmVar.a((hu) obj);
                } else {
                    jmVar.add((String) obj);
                }
            }
            return;
        }
        if (iterable instanceof km) {
            list.addAll(iterable);
            return;
        }
        if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
            ((ArrayList) list).ensureCapacity(list.size() + iterable.size());
        }
        int size4 = list.size();
        for (T t : iterable) {
            if (t == null) {
                int size5 = list.size();
                StringBuilder sb2 = new StringBuilder(37);
                sb2.append("Element at index ");
                sb2.append(size5 - size4);
                sb2.append(" is null.");
                String string2 = sb2.toString();
                int size6 = list.size();
                while (true) {
                    size6--;
                    if (size6 < size4) {
                        throw new NullPointerException(string2);
                    }
                    list.remove(size6);
                }
            } else {
                list.add(t);
            }
        }
    }

    int ai() {
        throw null;
    }

    @Override // com.google.android.gms.f.j.kf
    public final hu aj() {
        try {
            int iAl = al();
            hu huVar = hu.f6015b;
            byte[] bArr = new byte[iAl];
            id idVarA = id.a(bArr);
            a(idVarA);
            idVarA.b();
            return new hr(bArr);
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a ByteString threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public final byte[] ak() {
        try {
            byte[] bArr = new byte[al()];
            id idVarA = id.a(bArr);
            a(idVarA);
            idVarA.b();
            return bArr;
        } catch (IOException e) {
            String name = getClass().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 72);
            sb.append("Serializing ");
            sb.append(name);
            sb.append(" to a byte array threw an IOException (should never happen).");
            throw new RuntimeException(sb.toString(), e);
        }
    }

    void c(int i) {
        throw null;
    }
}
