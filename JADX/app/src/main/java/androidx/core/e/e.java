package androidx.core.e;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.core.e.d f2021a = new C0044e(null, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.core.e.d f2022b = new C0044e(null, true);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final androidx.core.e.d f2023c = new C0044e(b.f2027a, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final androidx.core.e.d f2024d = new C0044e(b.f2027a, true);
    public static final androidx.core.e.d e = new C0044e(a.f2025a, false);
    public static final androidx.core.e.d f = f.f2030a;

    private interface c {
        int a(CharSequence charSequence, int i, int i2);
    }

    static int a(int i) {
        if (i != 0) {
            return (i == 1 || i == 2) ? 0 : 2;
        }
        return 1;
    }

    static int b(int i) {
        if (i != 0) {
            if (i == 1 || i == 2) {
                return 0;
            }
            switch (i) {
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                    return 0;
                default:
                    return 2;
            }
        }
        return 1;
    }

    private static abstract class d implements androidx.core.e.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final c f2028a;

        protected abstract boolean a();

        d(c cVar) {
            this.f2028a = cVar;
        }

        @Override // androidx.core.e.d
        public boolean a(CharSequence charSequence, int i, int i2) {
            if (charSequence == null || i < 0 || i2 < 0 || charSequence.length() - i2 < i) {
                throw new IllegalArgumentException();
            }
            if (this.f2028a == null) {
                return a();
            }
            return b(charSequence, i, i2);
        }

        private boolean b(CharSequence charSequence, int i, int i2) {
            int iA = this.f2028a.a(charSequence, i, i2);
            if (iA == 0) {
                return true;
            }
            if (iA != 1) {
                return a();
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.core.e.e$e, reason: collision with other inner class name */
    private static class C0044e extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final boolean f2029a;

        C0044e(c cVar, boolean z) {
            super(cVar);
            this.f2029a = z;
        }

        @Override // androidx.core.e.e.d
        protected boolean a() {
            return this.f2029a;
        }
    }

    private static class b implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f2027a = new b();

        @Override // androidx.core.e.e.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            int iB = 2;
            while (i < i3 && iB == 2) {
                iB = e.b(Character.getDirectionality(charSequence.charAt(i)));
                i++;
            }
            return iB;
        }

        private b() {
        }
    }

    private static class a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f2025a = new a(true);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f2026b;

        @Override // androidx.core.e.e.c
        public int a(CharSequence charSequence, int i, int i2) {
            int i3 = i2 + i;
            boolean z = false;
            while (i < i3) {
                int iA = e.a(Character.getDirectionality(charSequence.charAt(i)));
                if (iA != 0) {
                    if (iA != 1) {
                        continue;
                        i++;
                    } else if (!this.f2026b) {
                        return 1;
                    }
                } else if (this.f2026b) {
                    return 0;
                }
                z = true;
                i++;
            }
            if (z) {
                return this.f2026b ? 1 : 0;
            }
            return 2;
        }

        private a(boolean z) {
            this.f2026b = z;
        }
    }

    private static class f extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f2030a = new f();

        f() {
            super(null);
        }

        @Override // androidx.core.e.e.d
        protected boolean a() {
            return androidx.core.e.f.a(Locale.getDefault()) == 1;
        }
    }
}
