package androidx.b;

/* JADX INFO: loaded from: classes.dex */
public class h<E> implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f804a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f806c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object[] f807d;
    private int e;

    public h() {
        this(10);
    }

    public h(int i) {
        this.f805b = false;
        if (i == 0) {
            this.f806c = c.f776a;
            this.f807d = c.f778c;
        } else {
            int iA = c.a(i);
            this.f806c = new int[iA];
            this.f807d = new Object[iA];
        }
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public h<E> clone() {
        try {
            h<E> hVar = (h) super.clone();
            hVar.f806c = (int[]) this.f806c.clone();
            hVar.f807d = (Object[]) this.f807d.clone();
            return hVar;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public E a(int i) {
        return a(i, null);
    }

    public E a(int i, E e) {
        int iA = c.a(this.f806c, this.e, i);
        if (iA >= 0) {
            Object[] objArr = this.f807d;
            if (objArr[iA] != f804a) {
                return (E) objArr[iA];
            }
        }
        return e;
    }

    public void b(int i) {
        int iA = c.a(this.f806c, this.e, i);
        if (iA >= 0) {
            Object[] objArr = this.f807d;
            Object obj = objArr[iA];
            Object obj2 = f804a;
            if (obj != obj2) {
                objArr[iA] = obj2;
                this.f805b = true;
            }
        }
    }

    public void c(int i) {
        Object[] objArr = this.f807d;
        Object obj = objArr[i];
        Object obj2 = f804a;
        if (obj != obj2) {
            objArr[i] = obj2;
            this.f805b = true;
        }
    }

    private void d() {
        int i = this.e;
        int[] iArr = this.f806c;
        Object[] objArr = this.f807d;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != f804a) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.f805b = false;
        this.e = i2;
    }

    public void b(int i, E e) {
        int iA = c.a(this.f806c, this.e, i);
        if (iA >= 0) {
            this.f807d[iA] = e;
            return;
        }
        int i2 = ~iA;
        int i3 = this.e;
        if (i2 < i3) {
            Object[] objArr = this.f807d;
            if (objArr[i2] == f804a) {
                this.f806c[i2] = i;
                objArr[i2] = e;
                return;
            }
        }
        if (this.f805b && i3 >= this.f806c.length) {
            d();
            i2 = ~c.a(this.f806c, this.e, i);
        }
        int i4 = this.e;
        if (i4 >= this.f806c.length) {
            int iA2 = c.a(i4 + 1);
            int[] iArr = new int[iA2];
            Object[] objArr2 = new Object[iA2];
            int[] iArr2 = this.f806c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.f807d;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.f806c = iArr;
            this.f807d = objArr2;
        }
        int i5 = this.e;
        if (i5 - i2 != 0) {
            int[] iArr3 = this.f806c;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr4 = this.f807d;
            System.arraycopy(objArr4, i2, objArr4, i6, this.e - i2);
        }
        this.f806c[i2] = i;
        this.f807d[i2] = e;
        this.e++;
    }

    public int b() {
        if (this.f805b) {
            d();
        }
        return this.e;
    }

    public int d(int i) {
        if (this.f805b) {
            d();
        }
        return this.f806c[i];
    }

    public E e(int i) {
        if (this.f805b) {
            d();
        }
        return (E) this.f807d[i];
    }

    public int f(int i) {
        if (this.f805b) {
            d();
        }
        return c.a(this.f806c, this.e, i);
    }

    public int a(E e) {
        if (this.f805b) {
            d();
        }
        for (int i = 0; i < this.e; i++) {
            if (this.f807d[i] == e) {
                return i;
            }
        }
        return -1;
    }

    public void c() {
        int i = this.e;
        Object[] objArr = this.f807d;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.e = 0;
        this.f805b = false;
    }

    public void c(int i, E e) {
        int i2 = this.e;
        if (i2 != 0 && i <= this.f806c[i2 - 1]) {
            b(i, e);
            return;
        }
        if (this.f805b && i2 >= this.f806c.length) {
            d();
        }
        int i3 = this.e;
        if (i3 >= this.f806c.length) {
            int iA = c.a(i3 + 1);
            int[] iArr = new int[iA];
            Object[] objArr = new Object[iA];
            int[] iArr2 = this.f806c;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr2 = this.f807d;
            System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
            this.f806c = iArr;
            this.f807d = objArr;
        }
        this.f806c[i3] = i;
        this.f807d[i3] = e;
        this.e = i3 + 1;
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
            sb.append(d(i));
            sb.append('=');
            E e = e(i);
            if (e != this) {
                sb.append(e);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
