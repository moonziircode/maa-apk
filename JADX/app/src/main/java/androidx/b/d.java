package androidx.b;

/* JADX INFO: loaded from: classes.dex */
public class d<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f779a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long[] f781c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f782d;
    private int e;

    public d() {
        this(10);
    }

    public d(int i) {
        this.f780b = false;
        if (i == 0) {
            this.f781c = c.f777b;
            this.f782d = c.f778c;
        } else {
            int iB = c.b(i);
            this.f781c = new long[iB];
            this.f782d = new Object[iB];
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public d<E> clone() {
        try {
            d<E> dVar = (d) super.clone();
            dVar.f781c = (long[]) this.f781c.clone();
            dVar.f782d = (Object[]) this.f782d.clone();
            return dVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public E a(long j) {
        return a(j, null);
    }

    public E a(long j, E e) {
        int iA = c.a(this.f781c, this.e, j);
        if (iA >= 0) {
            Object[] objArr = this.f782d;
            if (objArr[iA] != f779a) {
                return (E) objArr[iA];
            }
        }
        return e;
    }

    public void b(long j) {
        int iA = c.a(this.f781c, this.e, j);
        if (iA >= 0) {
            Object[] objArr = this.f782d;
            Object obj = objArr[iA];
            Object obj2 = f779a;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.f780b = true;
            }
        }
    }

    public void a(int i) {
        Object[] objArr = this.f782d;
        Object obj = objArr[i];
        Object obj2 = f779a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f780b = true;
        }
    }

    private void e() {
        int i = this.e;
        long[] jArr = this.f781c;
        Object[] objArr = this.f782d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f779a) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f780b = false;
        this.e = i2;
    }

    public void b(long j, E e) {
        int iA = c.a(this.f781c, this.e, j);
        if (iA >= 0) {
            this.f782d[iA] = e;
            return;
        }
        int i = ~iA;
        int i2 = this.e;
        if (i < i2) {
            Object[] objArr = this.f782d;
            if (objArr[i] == f779a) {
                this.f781c[i] = j;
                objArr[i] = e;
                return;
            }
        }
        if (this.f780b && i2 >= this.f781c.length) {
            e();
            i = ~c.a(this.f781c, this.e, j);
        }
        int i3 = this.e;
        if (i3 >= this.f781c.length) {
            int iB = c.b(i3 + 1);
            long[] jArr = new long[iB];
            Object[] objArr2 = new Object[iB];
            long[] jArr2 = this.f781c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.f782d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f781c = jArr;
            this.f782d = objArr2;
        }
        int i4 = this.e;
        if (i4 - i != 0) {
            long[] jArr3 = this.f781c;
            int i5 = i + 1;
            System.arraycopy(jArr3, i, jArr3, i5, i4 - i);
            Object[] objArr4 = this.f782d;
            System.arraycopy(objArr4, i, objArr4, i5, this.e - i);
        }
        this.f781c[i] = j;
        this.f782d[i] = e;
        this.e++;
    }

    public int b() {
        if (this.f780b) {
            e();
        }
        return this.e;
    }

    public boolean c() {
        return b() == 0;
    }

    public long b(int i) {
        if (this.f780b) {
            e();
        }
        return this.f781c[i];
    }

    public E c(int i) {
        if (this.f780b) {
            e();
        }
        return (E) this.f782d[i];
    }

    public int c(long j) {
        if (this.f780b) {
            e();
        }
        return c.a(this.f781c, this.e, j);
    }

    public boolean d(long j) {
        return c(j) >= 0;
    }

    public void d() {
        int i = this.e;
        Object[] objArr = this.f782d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.e = 0;
        this.f780b = false;
    }

    public void c(long j, E e) {
        int i = this.e;
        if (i != 0 && j <= this.f781c[i - 1]) {
            b(j, e);
            return;
        }
        if (this.f780b && i >= this.f781c.length) {
            e();
        }
        int i2 = this.e;
        if (i2 >= this.f781c.length) {
            int iB = c.b(i2 + 1);
            long[] jArr = new long[iB];
            Object[] objArr = new Object[iB];
            long[] jArr2 = this.f781c;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr2 = this.f782d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f781c = jArr;
            this.f782d = objArr;
        }
        this.f781c[i2] = j;
        this.f782d[i2] = e;
        this.e = i2 + 1;
    }

    public String toString() {
        if (b() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.e * 28);
        sb.append('{');
        for (int i = 0; i < this.e; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(b(i));
            sb.append('=');
            E eC = c(i);
            if (eC != this) {
                sb.append(eC);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
