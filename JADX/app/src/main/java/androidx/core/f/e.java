package androidx.core.f;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    public interface a<T> {
        T a();

        boolean a(T t);
    }

    public static class b<T> implements a<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object[] f2034a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f2035b;

        public b(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f2034a = new Object[i];
        }

        @Override // androidx.core.f.e.a
        public T a() {
            int i = this.f2035b;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f2034a;
            T t = (T) objArr[i2];
            objArr[i2] = null;
            this.f2035b = i - 1;
            return t;
        }

        @Override // androidx.core.f.e.a
        public boolean a(T t) {
            if (b(t)) {
                throw new IllegalStateException("Already in the pool!");
            }
            int i = this.f2035b;
            Object[] objArr = this.f2034a;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = t;
            this.f2035b = i + 1;
            return true;
        }

        private boolean b(T t) {
            for (int i = 0; i < this.f2035b; i++) {
                if (this.f2034a[i] == t) {
                    return true;
                }
            }
            return false;
        }
    }

    public static class c<T> extends b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f2036a;

        public c(int i) {
            super(i);
            this.f2036a = new Object();
        }

        @Override // androidx.core.f.e.b, androidx.core.f.e.a
        public T a() {
            T t;
            synchronized (this.f2036a) {
                t = (T) super.a();
            }
            return t;
        }

        @Override // androidx.core.f.e.b, androidx.core.f.e.a
        public boolean a(T t) {
            boolean zA;
            synchronized (this.f2036a) {
                zA = super.a(t);
            }
            return zA;
        }
    }
}
