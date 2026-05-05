package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.b;
import com.google.firebase.crashlytics.a.e.c;
import com.google.firebase.crashlytics.a.e.d;
import com.google.firebase.crashlytics.a.e.e;
import com.google.firebase.crashlytics.a.e.f;
import com.google.firebase.crashlytics.a.e.g;
import com.google.firebase.crashlytics.a.e.h;
import com.google.firebase.crashlytics.a.e.j;
import com.google.firebase.crashlytics.a.e.k;
import com.google.firebase.crashlytics.a.e.l;
import com.google.firebase.crashlytics.a.e.m;
import com.google.firebase.crashlytics.a.e.n;
import com.google.firebase.crashlytics.a.e.o;
import com.google.firebase.crashlytics.a.e.p;
import com.google.firebase.crashlytics.a.e.q;
import com.google.firebase.crashlytics.a.e.r;
import com.google.firebase.crashlytics.a.e.s;
import com.google.firebase.crashlytics.a.e.t;
import com.google.firebase.crashlytics.a.e.u;
import com.google.firebase.crashlytics.a.e.v;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Charset f9869a = Charset.forName("UTF-8");

    public static abstract class b {
        public abstract b a(int i);

        public abstract b a(d dVar);

        public abstract b a(e eVar);

        public abstract b a(String str);

        public abstract aa a();

        public abstract b b(String str);

        public abstract b c(String str);

        public abstract b d(String str);

        public abstract b e(String str);
    }

    public abstract String a();

    public abstract String b();

    public abstract int c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract e g();

    public abstract d h();

    protected abstract b i();

    public static b j() {
        return new b.a();
    }

    public aa a(ab<e.d> abVar) {
        if (g() == null) {
            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
        }
        return i().a(g().a(abVar)).a();
    }

    public aa a(d dVar) {
        return i().a((e) null).a(dVar).a();
    }

    public aa a(long j, boolean z, String str) {
        b bVarI = i();
        if (g() != null) {
            bVarI.a(g().a(j, z, str));
        }
        return bVarI.a();
    }

    public static abstract class d {

        public static abstract class a {
            public abstract a a(ab<b> abVar);

            public abstract a a(String str);

            public abstract d a();
        }

        public abstract ab<b> a();

        public abstract String b();

        public static a c() {
            return new e.a();
        }

        public static abstract class b {

            public static abstract class a {
                public abstract a a(String str);

                public abstract a a(byte[] bArr);

                public abstract b a();
            }

            public abstract String a();

            public abstract byte[] b();

            public static a c() {
                return new f.a();
            }
        }
    }

    public static abstract class c {

        public static abstract class a {
            public abstract a a(String str);

            public abstract c a();

            public abstract a b(String str);
        }

        public abstract String a();

        public abstract String b();

        public static a c() {
            return new d.a();
        }
    }

    public static abstract class e {
        public abstract String a();

        public abstract String b();

        public abstract long c();

        public abstract Long d();

        public abstract boolean e();

        public abstract a f();

        public abstract f g();

        public abstract AbstractC0219e h();

        public abstract c i();

        public abstract ab<d> j();

        public abstract int k();

        public abstract b l();

        public static b m() {
            return new g.a().a(false);
        }

        public byte[] n() {
            return b().getBytes(aa.f9869a);
        }

        e a(ab<d> abVar) {
            return l().a(abVar).a();
        }

        e a(long j, boolean z, String str) {
            b bVarL = l();
            bVarL.a(Long.valueOf(j));
            bVarL.a(z);
            if (str != null) {
                bVarL.a(f.b().a(str).a()).a();
            }
            return bVarL.a();
        }

        public static abstract class b {
            public abstract b a(int i);

            public abstract b a(long j);

            public abstract b a(a aVar);

            public abstract b a(c cVar);

            public abstract b a(AbstractC0219e abstractC0219e);

            public abstract b a(f fVar);

            public abstract b a(ab<d> abVar);

            public abstract b a(Long l);

            public abstract b a(String str);

            public abstract b a(boolean z);

            public abstract e a();

            public abstract b b(String str);

            public b a(byte[] bArr) {
                return b(new String(bArr, aa.f9869a));
            }
        }

        public static abstract class f {

            public static abstract class a {
                public abstract a a(String str);

                public abstract f a();
            }

            public abstract String a();

            public static a b() {
                return new v.a();
            }
        }

        public static abstract class a {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$a$a, reason: collision with other inner class name */
            public static abstract class AbstractC0206a {
                public abstract AbstractC0206a a(String str);

                public abstract a a();

                public abstract AbstractC0206a b(String str);

                public abstract AbstractC0206a c(String str);

                public abstract AbstractC0206a d(String str);

                public abstract AbstractC0206a e(String str);

                public abstract AbstractC0206a f(String str);
            }

            public static abstract class b {
                public abstract String a();
            }

            public abstract String a();

            public abstract String b();

            public abstract String c();

            public abstract b d();

            public abstract String e();

            public abstract String f();

            public abstract String g();

            public static AbstractC0206a h() {
                return new h.a();
            }
        }

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$e, reason: collision with other inner class name */
        public static abstract class AbstractC0219e {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$e$a */
            public static abstract class a {
                public abstract a a(int i);

                public abstract a a(String str);

                public abstract a a(boolean z);

                public abstract AbstractC0219e a();

                public abstract a b(String str);
            }

            public abstract int a();

            public abstract String b();

            public abstract String c();

            public abstract boolean d();

            public static a e() {
                return new u.a();
            }
        }

        public static abstract class c {

            public static abstract class a {
                public abstract a a(int i);

                public abstract a a(long j);

                public abstract a a(String str);

                public abstract a a(boolean z);

                public abstract c a();

                public abstract a b(int i);

                public abstract a b(long j);

                public abstract a b(String str);

                public abstract a c(int i);

                public abstract a c(String str);
            }

            public abstract int a();

            public abstract String b();

            public abstract int c();

            public abstract long d();

            public abstract long e();

            public abstract boolean f();

            public abstract int g();

            public abstract String h();

            public abstract String i();

            public static a j() {
                return new j.a();
            }
        }

        public static abstract class d {

            public static abstract class b {
                public abstract b a(long j);

                public abstract b a(a aVar);

                public abstract b a(c cVar);

                public abstract b a(AbstractC0218d abstractC0218d);

                public abstract b a(String str);

                public abstract d a();
            }

            public abstract long a();

            public abstract String b();

            public abstract a c();

            public abstract c d();

            public abstract AbstractC0218d e();

            public abstract b f();

            public static b g() {
                return new k.a();
            }

            public static abstract class a {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$a, reason: collision with other inner class name */
                public static abstract class AbstractC0207a {
                    public abstract AbstractC0207a a(int i);

                    public abstract AbstractC0207a a(b bVar);

                    public abstract AbstractC0207a a(ab<c> abVar);

                    public abstract AbstractC0207a a(Boolean bool);

                    public abstract a a();

                    public abstract AbstractC0207a b(ab<c> abVar);
                }

                public abstract b a();

                public abstract ab<c> b();

                public abstract ab<c> c();

                public abstract Boolean d();

                public abstract int e();

                public abstract AbstractC0207a f();

                public static AbstractC0207a g() {
                    return new l.a();
                }

                public static abstract class b {

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$b, reason: collision with other inner class name */
                    public static abstract class AbstractC0210b {
                        public abstract AbstractC0210b a(a aVar);

                        public abstract AbstractC0210b a(c cVar);

                        public abstract AbstractC0210b a(AbstractC0212d abstractC0212d);

                        public abstract AbstractC0210b a(ab<AbstractC0214e> abVar);

                        public abstract b a();

                        public abstract AbstractC0210b b(ab<AbstractC0208a> abVar);
                    }

                    public abstract ab<AbstractC0214e> a();

                    public abstract c b();

                    public abstract a c();

                    public abstract AbstractC0212d d();

                    public abstract ab<AbstractC0208a> e();

                    public static AbstractC0210b f() {
                        return new m.a();
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$e, reason: collision with other inner class name */
                    public static abstract class AbstractC0214e {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$e$a, reason: collision with other inner class name */
                        public static abstract class AbstractC0215a {
                            public abstract AbstractC0215a a(int i);

                            public abstract AbstractC0215a a(ab<AbstractC0216b> abVar);

                            public abstract AbstractC0215a a(String str);

                            public abstract AbstractC0214e a();
                        }

                        public abstract String a();

                        public abstract int b();

                        public abstract ab<AbstractC0216b> c();

                        public static AbstractC0215a d() {
                            return new q.a();
                        }

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$e$b, reason: collision with other inner class name */
                        public static abstract class AbstractC0216b {

                            /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$e$b$a, reason: collision with other inner class name */
                            public static abstract class AbstractC0217a {
                                public abstract AbstractC0217a a(int i);

                                public abstract AbstractC0217a a(long j);

                                public abstract AbstractC0217a a(String str);

                                public abstract AbstractC0216b a();

                                public abstract AbstractC0217a b(long j);

                                public abstract AbstractC0217a b(String str);
                            }

                            public abstract long a();

                            public abstract String b();

                            public abstract String c();

                            public abstract long d();

                            public abstract int e();

                            public static AbstractC0217a f() {
                                return new r.a();
                            }
                        }
                    }

                    public static abstract class c {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$c$a, reason: collision with other inner class name */
                        public static abstract class AbstractC0211a {
                            public abstract AbstractC0211a a(int i);

                            public abstract AbstractC0211a a(c cVar);

                            public abstract AbstractC0211a a(ab<AbstractC0214e.AbstractC0216b> abVar);

                            public abstract AbstractC0211a a(String str);

                            public abstract c a();

                            public abstract AbstractC0211a b(String str);
                        }

                        public abstract String a();

                        public abstract String b();

                        public abstract ab<AbstractC0214e.AbstractC0216b> c();

                        public abstract c d();

                        public abstract int e();

                        public static AbstractC0211a f() {
                            return new o.a();
                        }
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$d, reason: collision with other inner class name */
                    public static abstract class AbstractC0212d {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$d$a, reason: collision with other inner class name */
                        public static abstract class AbstractC0213a {
                            public abstract AbstractC0213a a(long j);

                            public abstract AbstractC0213a a(String str);

                            public abstract AbstractC0212d a();

                            public abstract AbstractC0213a b(String str);
                        }

                        public abstract String a();

                        public abstract String b();

                        public abstract long c();

                        public static AbstractC0213a d() {
                            return new p.a();
                        }
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$a, reason: collision with other inner class name */
                    public static abstract class AbstractC0208a {
                        public abstract long a();

                        public abstract long b();

                        public abstract String c();

                        public abstract String d();

                        public static AbstractC0209a e() {
                            return new n.a();
                        }

                        public byte[] f() {
                            String strD = d();
                            if (strD != null) {
                                return strD.getBytes(aa.f9869a);
                            }
                            return null;
                        }

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$a$b$a$a, reason: collision with other inner class name */
                        public static abstract class AbstractC0209a {
                            public abstract AbstractC0209a a(long j);

                            public abstract AbstractC0209a a(String str);

                            public abstract AbstractC0208a a();

                            public abstract AbstractC0209a b(long j);

                            public abstract AbstractC0209a b(String str);

                            public AbstractC0209a a(byte[] bArr) {
                                return b(new String(bArr, aa.f9869a));
                            }
                        }
                    }
                }
            }

            public static abstract class c {

                public static abstract class a {
                    public abstract a a(int i);

                    public abstract a a(long j);

                    public abstract a a(Double d2);

                    public abstract a a(boolean z);

                    public abstract c a();

                    public abstract a b(int i);

                    public abstract a b(long j);
                }

                public abstract Double a();

                public abstract int b();

                public abstract boolean c();

                public abstract int d();

                public abstract long e();

                public abstract long f();

                public static a g() {
                    return new s.a();
                }
            }

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$d, reason: collision with other inner class name */
            public static abstract class AbstractC0218d {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$e$d$d$a */
                public static abstract class a {
                    public abstract a a(String str);

                    public abstract AbstractC0218d a();
                }

                public abstract String a();

                public static a b() {
                    return new t.a();
                }
            }
        }
    }

    public static abstract class a {

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.aa$a$a, reason: collision with other inner class name */
        public static abstract class AbstractC0205a {
            public abstract AbstractC0205a a(int i);

            public abstract AbstractC0205a a(long j);

            public abstract AbstractC0205a a(String str);

            public abstract a a();

            public abstract AbstractC0205a b(int i);

            public abstract AbstractC0205a b(long j);

            public abstract AbstractC0205a b(String str);

            public abstract AbstractC0205a c(int i);

            public abstract AbstractC0205a c(long j);
        }

        public abstract int a();

        public abstract String b();

        public abstract int c();

        public abstract int d();

        public abstract long e();

        public abstract long f();

        public abstract long g();

        public abstract String h();

        public static AbstractC0205a i() {
            return new c.a();
        }
    }
}
