package com.google.firebase.crashlytics.a.e;

import com.google.firebase.crashlytics.a.e.aa;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.google.firebase.b.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.firebase.b.a.a f9792a = new a();

    private a() {
    }

    @Override // com.google.firebase.b.a.a
    public void a(com.google.firebase.b.a.b<?> bVar) {
        bVar.a(aa.class, c.f9800a);
        bVar.a(com.google.firebase.crashlytics.a.e.b.class, c.f9800a);
        bVar.a(aa.e.class, i.f9820a);
        bVar.a(com.google.firebase.crashlytics.a.e.g.class, i.f9820a);
        bVar.a(aa.e.a.class, f.f9810a);
        bVar.a(com.google.firebase.crashlytics.a.e.h.class, f.f9810a);
        bVar.a(aa.e.a.b.class, g.f9814a);
        bVar.a(com.google.firebase.crashlytics.a.e.i.class, g.f9814a);
        bVar.a(aa.e.f.class, u.f9866a);
        bVar.a(v.class, u.f9866a);
        bVar.a(aa.e.AbstractC0219e.class, t.f9862a);
        bVar.a(com.google.firebase.crashlytics.a.e.u.class, t.f9862a);
        bVar.a(aa.e.c.class, h.f9816a);
        bVar.a(com.google.firebase.crashlytics.a.e.j.class, h.f9816a);
        bVar.a(aa.e.d.class, r.f9856a);
        bVar.a(com.google.firebase.crashlytics.a.e.k.class, r.f9856a);
        bVar.a(aa.e.d.a.class, j.f9824a);
        bVar.a(com.google.firebase.crashlytics.a.e.l.class, j.f9824a);
        bVar.a(aa.e.d.a.b.class, l.f9832a);
        bVar.a(com.google.firebase.crashlytics.a.e.m.class, l.f9832a);
        bVar.a(aa.e.d.a.b.AbstractC0214e.class, o.f9844a);
        bVar.a(com.google.firebase.crashlytics.a.e.q.class, o.f9844a);
        bVar.a(aa.e.d.a.b.AbstractC0214e.AbstractC0216b.class, p.f9848a);
        bVar.a(com.google.firebase.crashlytics.a.e.r.class, p.f9848a);
        bVar.a(aa.e.d.a.b.c.class, m.f9836a);
        bVar.a(com.google.firebase.crashlytics.a.e.o.class, m.f9836a);
        bVar.a(aa.a.class, C0203a.f9793a);
        bVar.a(com.google.firebase.crashlytics.a.e.c.class, C0203a.f9793a);
        bVar.a(aa.e.d.a.b.AbstractC0212d.class, n.f9840a);
        bVar.a(com.google.firebase.crashlytics.a.e.p.class, n.f9840a);
        bVar.a(aa.e.d.a.b.AbstractC0208a.class, k.f9828a);
        bVar.a(com.google.firebase.crashlytics.a.e.n.class, k.f9828a);
        bVar.a(aa.c.class, b.f9797a);
        bVar.a(com.google.firebase.crashlytics.a.e.d.class, b.f9797a);
        bVar.a(aa.e.d.c.class, q.f9852a);
        bVar.a(com.google.firebase.crashlytics.a.e.s.class, q.f9852a);
        bVar.a(aa.e.d.AbstractC0218d.class, s.f9860a);
        bVar.a(com.google.firebase.crashlytics.a.e.t.class, s.f9860a);
        bVar.a(aa.d.class, d.f9804a);
        bVar.a(com.google.firebase.crashlytics.a.e.e.class, d.f9804a);
        bVar.a(aa.d.b.class, e.f9807a);
        bVar.a(com.google.firebase.crashlytics.a.e.f.class, e.f9807a);
    }

    private static final class c implements com.google.firebase.b.e<aa> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f9800a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9801b = com.google.firebase.b.d.a("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9802c = com.google.firebase.b.d.a("gmpAppId");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9803d = com.google.firebase.b.d.a("platform");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("installationUuid");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("buildVersion");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("displayVersion");
        private static final com.google.firebase.b.d h = com.google.firebase.b.d.a("session");
        private static final com.google.firebase.b.d i = com.google.firebase.b.d.a("ndkPayload");

        private c() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa aaVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9801b, aaVar.a());
            fVar.a(f9802c, aaVar.b());
            fVar.a(f9803d, aaVar.c());
            fVar.a(e, aaVar.d());
            fVar.a(f, aaVar.e());
            fVar.a(g, aaVar.f());
            fVar.a(h, aaVar.g());
            fVar.a(i, aaVar.h());
        }
    }

    private static final class i implements com.google.firebase.b.e<aa.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final i f9820a = new i();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9821b = com.google.firebase.b.d.a("generator");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9822c = com.google.firebase.b.d.a("identifier");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9823d = com.google.firebase.b.d.a("startedAt");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("endedAt");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("crashed");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("app");
        private static final com.google.firebase.b.d h = com.google.firebase.b.d.a("user");
        private static final com.google.firebase.b.d i = com.google.firebase.b.d.a("os");
        private static final com.google.firebase.b.d j = com.google.firebase.b.d.a("device");
        private static final com.google.firebase.b.d k = com.google.firebase.b.d.a("events");
        private static final com.google.firebase.b.d l = com.google.firebase.b.d.a("generatorType");

        private i() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e eVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9821b, eVar.a());
            fVar.a(f9822c, eVar.n());
            fVar.a(f9823d, eVar.c());
            fVar.a(e, eVar.d());
            fVar.a(f, eVar.e());
            fVar.a(g, eVar.f());
            fVar.a(h, eVar.g());
            fVar.a(i, eVar.h());
            fVar.a(j, eVar.i());
            fVar.a(k, eVar.j());
            fVar.a(l, eVar.k());
        }
    }

    private static final class f implements com.google.firebase.b.e<aa.e.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f9810a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9811b = com.google.firebase.b.d.a("identifier");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9812c = com.google.firebase.b.d.a("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9813d = com.google.firebase.b.d.a("displayVersion");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("organization");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("installationUuid");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("developmentPlatform");
        private static final com.google.firebase.b.d h = com.google.firebase.b.d.a("developmentPlatformVersion");

        private f() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.a aVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9811b, aVar.a());
            fVar.a(f9812c, aVar.b());
            fVar.a(f9813d, aVar.c());
            fVar.a(e, aVar.d());
            fVar.a(f, aVar.e());
            fVar.a(g, aVar.f());
            fVar.a(h, aVar.g());
        }
    }

    private static final class g implements com.google.firebase.b.e<aa.e.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f9814a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9815b = com.google.firebase.b.d.a("clsId");

        private g() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.a.b bVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9815b, bVar.a());
        }
    }

    private static final class u implements com.google.firebase.b.e<aa.e.f> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final u f9866a = new u();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9867b = com.google.firebase.b.d.a("identifier");

        private u() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.f fVar, com.google.firebase.b.f fVar2) throws IOException {
            fVar2.a(f9867b, fVar.a());
        }
    }

    private static final class t implements com.google.firebase.b.e<aa.e.AbstractC0219e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final t f9862a = new t();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9863b = com.google.firebase.b.d.a("platform");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9864c = com.google.firebase.b.d.a("version");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9865d = com.google.firebase.b.d.a("buildVersion");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("jailbroken");

        private t() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.AbstractC0219e abstractC0219e, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9863b, abstractC0219e.a());
            fVar.a(f9864c, abstractC0219e.b());
            fVar.a(f9865d, abstractC0219e.c());
            fVar.a(e, abstractC0219e.d());
        }
    }

    private static final class h implements com.google.firebase.b.e<aa.e.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final h f9816a = new h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9817b = com.google.firebase.b.d.a("arch");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9818c = com.google.firebase.b.d.a("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9819d = com.google.firebase.b.d.a("cores");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("ram");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("diskSpace");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("simulator");
        private static final com.google.firebase.b.d h = com.google.firebase.b.d.a("state");
        private static final com.google.firebase.b.d i = com.google.firebase.b.d.a("manufacturer");
        private static final com.google.firebase.b.d j = com.google.firebase.b.d.a("modelClass");

        private h() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.c cVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9817b, cVar.a());
            fVar.a(f9818c, cVar.b());
            fVar.a(f9819d, cVar.c());
            fVar.a(e, cVar.d());
            fVar.a(f, cVar.e());
            fVar.a(g, cVar.f());
            fVar.a(h, cVar.g());
            fVar.a(i, cVar.h());
            fVar.a(j, cVar.i());
        }
    }

    private static final class r implements com.google.firebase.b.e<aa.e.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final r f9856a = new r();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9857b = com.google.firebase.b.d.a("timestamp");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9858c = com.google.firebase.b.d.a("type");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9859d = com.google.firebase.b.d.a("app");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("device");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("log");

        private r() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d dVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9857b, dVar.a());
            fVar.a(f9858c, dVar.b());
            fVar.a(f9859d, dVar.c());
            fVar.a(e, dVar.d());
            fVar.a(f, dVar.e());
        }
    }

    private static final class j implements com.google.firebase.b.e<aa.e.d.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f9824a = new j();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9825b = com.google.firebase.b.d.a("execution");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9826c = com.google.firebase.b.d.a("customAttributes");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9827d = com.google.firebase.b.d.a("internalKeys");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("background");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("uiOrientation");

        private j() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.a aVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9825b, aVar.a());
            fVar.a(f9826c, aVar.b());
            fVar.a(f9827d, aVar.c());
            fVar.a(e, aVar.d());
            fVar.a(f, aVar.e());
        }
    }

    private static final class l implements com.google.firebase.b.e<aa.e.d.a.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f9832a = new l();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9833b = com.google.firebase.b.d.a("threads");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9834c = com.google.firebase.b.d.a("exception");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9835d = com.google.firebase.b.d.a("appExitInfo");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("signal");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("binaries");

        private l() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.a.b bVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9833b, bVar.a());
            fVar.a(f9834c, bVar.b());
            fVar.a(f9835d, bVar.c());
            fVar.a(e, bVar.d());
            fVar.a(f, bVar.e());
        }
    }

    private static final class o implements com.google.firebase.b.e<aa.e.d.a.b.AbstractC0214e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final o f9844a = new o();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9845b = com.google.firebase.b.d.a("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9846c = com.google.firebase.b.d.a("importance");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9847d = com.google.firebase.b.d.a("frames");

        private o() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.a.b.AbstractC0214e abstractC0214e, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9845b, abstractC0214e.a());
            fVar.a(f9846c, abstractC0214e.b());
            fVar.a(f9847d, abstractC0214e.c());
        }
    }

    private static final class p implements com.google.firebase.b.e<aa.e.d.a.b.AbstractC0214e.AbstractC0216b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final p f9848a = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9849b = com.google.firebase.b.d.a("pc");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9850c = com.google.firebase.b.d.a("symbol");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9851d = com.google.firebase.b.d.a("file");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("offset");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("importance");

        private p() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.a.b.AbstractC0214e.AbstractC0216b abstractC0216b, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9849b, abstractC0216b.a());
            fVar.a(f9850c, abstractC0216b.b());
            fVar.a(f9851d, abstractC0216b.c());
            fVar.a(e, abstractC0216b.d());
            fVar.a(f, abstractC0216b.e());
        }
    }

    private static final class m implements com.google.firebase.b.e<aa.e.d.a.b.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final m f9836a = new m();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9837b = com.google.firebase.b.d.a("type");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9838c = com.google.firebase.b.d.a("reason");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9839d = com.google.firebase.b.d.a("frames");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("causedBy");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("overflowCount");

        private m() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.a.b.c cVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9837b, cVar.a());
            fVar.a(f9838c, cVar.b());
            fVar.a(f9839d, cVar.c());
            fVar.a(e, cVar.d());
            fVar.a(f, cVar.e());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.a.e.a$a, reason: collision with other inner class name */
    private static final class C0203a implements com.google.firebase.b.e<aa.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0203a f9793a = new C0203a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9794b = com.google.firebase.b.d.a("pid");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9795c = com.google.firebase.b.d.a("processName");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9796d = com.google.firebase.b.d.a("reasonCode");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("importance");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("pss");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("rss");
        private static final com.google.firebase.b.d h = com.google.firebase.b.d.a("timestamp");
        private static final com.google.firebase.b.d i = com.google.firebase.b.d.a("traceFile");

        private C0203a() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.a aVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9794b, aVar.a());
            fVar.a(f9795c, aVar.b());
            fVar.a(f9796d, aVar.c());
            fVar.a(e, aVar.d());
            fVar.a(f, aVar.e());
            fVar.a(g, aVar.f());
            fVar.a(h, aVar.g());
            fVar.a(i, aVar.h());
        }
    }

    private static final class n implements com.google.firebase.b.e<aa.e.d.a.b.AbstractC0212d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final n f9840a = new n();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9841b = com.google.firebase.b.d.a("name");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9842c = com.google.firebase.b.d.a("code");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9843d = com.google.firebase.b.d.a("address");

        private n() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.a.b.AbstractC0212d abstractC0212d, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9841b, abstractC0212d.a());
            fVar.a(f9842c, abstractC0212d.b());
            fVar.a(f9843d, abstractC0212d.c());
        }
    }

    private static final class k implements com.google.firebase.b.e<aa.e.d.a.b.AbstractC0208a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final k f9828a = new k();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9829b = com.google.firebase.b.d.a("baseAddress");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9830c = com.google.firebase.b.d.a("size");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9831d = com.google.firebase.b.d.a("name");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("uuid");

        private k() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.a.b.AbstractC0208a abstractC0208a, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9829b, abstractC0208a.a());
            fVar.a(f9830c, abstractC0208a.b());
            fVar.a(f9831d, abstractC0208a.c());
            fVar.a(e, abstractC0208a.f());
        }
    }

    private static final class b implements com.google.firebase.b.e<aa.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f9797a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9798b = com.google.firebase.b.d.a("key");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9799c = com.google.firebase.b.d.a("value");

        private b() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.c cVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9798b, cVar.a());
            fVar.a(f9799c, cVar.b());
        }
    }

    private static final class q implements com.google.firebase.b.e<aa.e.d.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final q f9852a = new q();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9853b = com.google.firebase.b.d.a("batteryLevel");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9854c = com.google.firebase.b.d.a("batteryVelocity");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f9855d = com.google.firebase.b.d.a("proximityOn");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("orientation");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("ramUsed");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("diskUsed");

        private q() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.c cVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9853b, cVar.a());
            fVar.a(f9854c, cVar.b());
            fVar.a(f9855d, cVar.c());
            fVar.a(e, cVar.d());
            fVar.a(f, cVar.e());
            fVar.a(g, cVar.f());
        }
    }

    private static final class s implements com.google.firebase.b.e<aa.e.d.AbstractC0218d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final s f9860a = new s();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9861b = com.google.firebase.b.d.a("content");

        private s() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.e.d.AbstractC0218d abstractC0218d, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9861b, abstractC0218d.a());
        }
    }

    private static final class d implements com.google.firebase.b.e<aa.d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f9804a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9805b = com.google.firebase.b.d.a("files");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9806c = com.google.firebase.b.d.a("orgId");

        private d() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.d dVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9805b, dVar.a());
            fVar.a(f9806c, dVar.b());
        }
    }

    private static final class e implements com.google.firebase.b.e<aa.d.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f9807a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f9808b = com.google.firebase.b.d.a("filename");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f9809c = com.google.firebase.b.d.a("contents");

        private e() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(aa.d.b bVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f9808b, bVar.a());
            fVar.a(f9809c, bVar.b());
        }
    }
}
