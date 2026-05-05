package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b<C, T, A> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<C> f2227a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f2228b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f2229c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2230d;
    private final a<C, T, A> e;

    public static abstract class a<C, T, A> {
        public abstract void a(C c2, T t, int i, A a2);
    }

    public b(a<C, T, A> aVar) {
        this.e = aVar;
    }

    public synchronized void a(T t, int i, A a2) {
        this.f2230d++;
        c(t, i, a2);
        int i2 = this.f2230d - 1;
        this.f2230d = i2;
        if (i2 == 0) {
            long[] jArr = this.f2229c;
            if (jArr != null) {
                for (int length = jArr.length - 1; length >= 0; length--) {
                    long j = this.f2229c[length];
                    if (j != 0) {
                        a((length + 1) * 64, j);
                        this.f2229c[length] = 0;
                    }
                }
            }
            long j2 = this.f2228b;
            if (j2 != 0) {
                a(0, j2);
                this.f2228b = 0L;
            }
        }
    }

    private void b(T t, int i, A a2) {
        a(t, i, a2, 0, Math.min(64, this.f2227a.size()), this.f2228b);
    }

    private void c(T t, int i, A a2) {
        int size = this.f2227a.size();
        int length = this.f2229c == null ? -1 : r0.length - 1;
        a(t, i, a2, length);
        a(t, i, a2, (length + 2) * 64, size, 0L);
    }

    private void a(T t, int i, A a2, int i2) {
        if (i2 < 0) {
            b(t, i, a2);
            return;
        }
        long j = this.f2229c[i2];
        int i3 = (i2 + 1) * 64;
        int iMin = Math.min(this.f2227a.size(), i3 + 64);
        a(t, i, a2, i2 - 1);
        a(t, i, a2, i3, iMin, j);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void a(T t, int i, A a2, int i2, int i3, long j) {
        long j2 = 1;
        while (i2 < i3) {
            if ((j & j2) == 0) {
                this.e.a(this.f2227a.get(i2), t, i, a2);
            }
            j2 <<= 1;
            i2++;
        }
    }

    public synchronized void a(C c2) {
        if (c2 == null) {
            throw new IllegalArgumentException("callback cannot be null");
        }
        int iLastIndexOf = this.f2227a.lastIndexOf(c2);
        if (iLastIndexOf < 0 || a(iLastIndexOf)) {
            this.f2227a.add(c2);
        }
    }

    private boolean a(int i) {
        int i2;
        if (i < 64) {
            return ((1 << i) & this.f2228b) != 0;
        }
        long[] jArr = this.f2229c;
        if (jArr != null && (i2 = (i / 64) - 1) < jArr.length) {
            return ((1 << (i % 64)) & jArr[i2]) != 0;
        }
        return false;
    }

    private void a(int i, long j) {
        long j2 = Long.MIN_VALUE;
        for (int i2 = (i + 64) - 1; i2 >= i; i2--) {
            if ((j & j2) != 0) {
                this.f2227a.remove(i2);
            }
            j2 >>>= 1;
        }
    }

    public synchronized void b(C c2) {
        if (this.f2230d == 0) {
            this.f2227a.remove(c2);
        } else {
            int iLastIndexOf = this.f2227a.lastIndexOf(c2);
            if (iLastIndexOf >= 0) {
                b(iLastIndexOf);
            }
        }
    }

    private void b(int i) {
        if (i < 64) {
            this.f2228b = (1 << i) | this.f2228b;
            return;
        }
        int i2 = (i / 64) - 1;
        long[] jArr = this.f2229c;
        if (jArr == null) {
            this.f2229c = new long[this.f2227a.size() / 64];
        } else if (jArr.length <= i2) {
            long[] jArr2 = new long[this.f2227a.size() / 64];
            long[] jArr3 = this.f2229c;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.f2229c = jArr2;
        }
        long j = 1 << (i % 64);
        long[] jArr4 = this.f2229c;
        jArr4[i2] = j | jArr4[i2];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized b<C, T, A> clone() {
        b<C, T, A> bVar;
        CloneNotSupportedException e;
        try {
            bVar = (b) super.clone();
        } catch (CloneNotSupportedException e2) {
            bVar = null;
            e = e2;
        }
        try {
            bVar.f2228b = 0L;
            bVar.f2229c = null;
            bVar.f2230d = 0;
            bVar.f2227a = new ArrayList();
            int size = this.f2227a.size();
            for (int i = 0; i < size; i++) {
                if (!a(i)) {
                    bVar.f2227a.add(this.f2227a.get(i));
                }
            }
        } catch (CloneNotSupportedException e3) {
            e = e3;
            e.printStackTrace();
        }
        return bVar;
    }
}
