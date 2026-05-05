package com.google.b;

import com.google.b.y;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final p f9087a = new p(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile boolean f9088b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f9089c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile p f9090d;
    private final Map<a, y.f<?, ?>> e;

    public static p a() {
        p pVarB = f9090d;
        if (pVarB == null) {
            synchronized (p.class) {
                pVarB = f9090d;
                if (pVarB == null) {
                    pVarB = f9089c ? o.b() : f9087a;
                    f9090d = pVarB;
                }
            }
        }
        return pVarB;
    }

    public <ContainingType extends ar> y.f<ContainingType, ?> a(ContainingType containingtype, int i) {
        return (y.f) this.e.get(new a(containingtype, i));
    }

    p() {
        this.e = new HashMap();
    }

    p(boolean z) {
        this.e = Collections.emptyMap();
    }

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f9091a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9092b;

        a(Object obj, int i) {
            this.f9091a = obj;
            this.f9092b = i;
        }

        public int hashCode() {
            return (System.identityHashCode(this.f9091a) * 65535) + this.f9092b;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9091a == aVar.f9091a && this.f9092b == aVar.f9092b;
        }
    }
}
