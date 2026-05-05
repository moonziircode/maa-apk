package com.google.b;

import com.google.b.a;
import com.google.b.a.AbstractC0191a;
import com.google.b.ar;
import com.google.b.h;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0191a<MessageType, BuilderType>> implements ar {
    protected int memoizedHashCode = 0;

    @Override // com.google.b.ar
    public h w() {
        try {
            h.f fVarC = h.c(H());
            a(fVarC.b());
            return fVarC.a();
        } catch (IOException e) {
            throw new RuntimeException(a("ByteString"), e);
        }
    }

    public byte[] x() {
        try {
            byte[] bArr = new byte[H()];
            k kVarA = k.a(bArr);
            a(kVarA);
            kVarA.c();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(a("byte array"), e);
        }
    }

    int y() {
        throw new UnsupportedOperationException();
    }

    void b(int i) {
        throw new UnsupportedOperationException();
    }

    int a(bi biVar) {
        int iY = y();
        if (iY != -1) {
            return iY;
        }
        int iB = biVar.b(this);
        b(iB);
        return iB;
    }

    bo z() {
        return new bo(this);
    }

    private String a(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    protected static <T> void a(Iterable<T> iterable, List<? super T> list) {
        AbstractC0191a.a(iterable, list);
    }

    /* JADX INFO: renamed from: com.google.b.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0191a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0191a<MessageType, BuilderType>> implements ar.a {
        protected abstract BuilderType a(MessageType messagetype);

        @Override // 
        public abstract BuilderType i();

        @Override // com.google.b.ar.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public BuilderType c(ar arVar) {
            if (!N().getClass().isInstance(arVar)) {
                throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
            }
            return (BuilderType) a((a) arVar);
        }

        private static <T> void b(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t : iterable) {
                if (t == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t);
            }
        }

        protected static bo b(ar arVar) {
            return new bo(arVar);
        }

        protected static <T> void a(Iterable<T> iterable, List<? super T> list) {
            aa.a(iterable);
            if (iterable instanceof ag) {
                List<?> listD = ((ag) iterable).d();
                ag agVar = (ag) list;
                int size = list.size();
                for (Object obj : listD) {
                    if (obj == null) {
                        String str = "Element at index " + (agVar.size() - size) + " is null.";
                        for (int size2 = agVar.size() - 1; size2 >= size; size2--) {
                            agVar.remove(size2);
                        }
                        throw new NullPointerException(str);
                    }
                    if (obj instanceof h) {
                        agVar.a((h) obj);
                    } else {
                        agVar.add((String) obj);
                    }
                }
                return;
            }
            if (iterable instanceof bb) {
                list.addAll((Collection) iterable);
            } else {
                b(iterable, list);
            }
        }
    }
}
