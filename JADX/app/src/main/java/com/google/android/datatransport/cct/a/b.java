package com.google.android.datatransport.cct.a;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.google.firebase.b.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.firebase.b.a.a f4606a = new b();

    private b() {
    }

    @Override // com.google.firebase.b.a.a
    public void a(com.google.firebase.b.a.b<?> bVar) {
        bVar.a(j.class, C0117b.f4611a);
        bVar.a(com.google.android.datatransport.cct.a.d.class, C0117b.f4611a);
        bVar.a(m.class, e.f4620a);
        bVar.a(g.class, e.f4620a);
        bVar.a(k.class, c.f4613a);
        bVar.a(com.google.android.datatransport.cct.a.e.class, c.f4613a);
        bVar.a(com.google.android.datatransport.cct.a.a.class, a.f4607a);
        bVar.a(com.google.android.datatransport.cct.a.c.class, a.f4607a);
        bVar.a(l.class, d.f4616a);
        bVar.a(com.google.android.datatransport.cct.a.f.class, d.f4616a);
        bVar.a(o.class, f.f4624a);
        bVar.a(i.class, f.f4624a);
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.cct.a.b$b, reason: collision with other inner class name */
    private static final class C0117b implements com.google.firebase.b.e<j> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0117b f4611a = new C0117b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f4612b = com.google.firebase.b.d.a("logRequest");

        private C0117b() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(j jVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f4612b, jVar.a());
        }
    }

    private static final class e implements com.google.firebase.b.e<m> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f4620a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f4621b = com.google.firebase.b.d.a("requestTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f4622c = com.google.firebase.b.d.a("requestUptimeMs");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f4623d = com.google.firebase.b.d.a("clientInfo");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("logSource");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("logSourceName");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("logEvent");
        private static final com.google.firebase.b.d h = com.google.firebase.b.d.a("qosTier");

        private e() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(m mVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f4621b, mVar.a());
            fVar.a(f4622c, mVar.b());
            fVar.a(f4623d, mVar.c());
            fVar.a(e, mVar.d());
            fVar.a(f, mVar.e());
            fVar.a(g, mVar.f());
            fVar.a(h, mVar.g());
        }
    }

    private static final class c implements com.google.firebase.b.e<k> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f4613a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f4614b = com.google.firebase.b.d.a("clientType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f4615c = com.google.firebase.b.d.a("androidClientInfo");

        private c() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(k kVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f4614b, kVar.a());
            fVar.a(f4615c, kVar.b());
        }
    }

    private static final class a implements com.google.firebase.b.e<com.google.android.datatransport.cct.a.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final a f4607a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f4608b = com.google.firebase.b.d.a("sdkVersion");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f4609c = com.google.firebase.b.d.a("model");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f4610d = com.google.firebase.b.d.a("hardware");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("device");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("product");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("osBuild");
        private static final com.google.firebase.b.d h = com.google.firebase.b.d.a("manufacturer");
        private static final com.google.firebase.b.d i = com.google.firebase.b.d.a("fingerprint");
        private static final com.google.firebase.b.d j = com.google.firebase.b.d.a("locale");
        private static final com.google.firebase.b.d k = com.google.firebase.b.d.a("country");
        private static final com.google.firebase.b.d l = com.google.firebase.b.d.a("mccMnc");
        private static final com.google.firebase.b.d m = com.google.firebase.b.d.a("applicationBuild");

        private a() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(com.google.android.datatransport.cct.a.a aVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f4608b, aVar.a());
            fVar.a(f4609c, aVar.b());
            fVar.a(f4610d, aVar.c());
            fVar.a(e, aVar.d());
            fVar.a(f, aVar.e());
            fVar.a(g, aVar.f());
            fVar.a(h, aVar.g());
            fVar.a(i, aVar.h());
            fVar.a(j, aVar.i());
            fVar.a(k, aVar.j());
            fVar.a(l, aVar.k());
            fVar.a(m, aVar.l());
        }
    }

    private static final class d implements com.google.firebase.b.e<l> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f4616a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f4617b = com.google.firebase.b.d.a("eventTimeMs");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f4618c = com.google.firebase.b.d.a("eventCode");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final com.google.firebase.b.d f4619d = com.google.firebase.b.d.a("eventUptimeMs");
        private static final com.google.firebase.b.d e = com.google.firebase.b.d.a("sourceExtension");
        private static final com.google.firebase.b.d f = com.google.firebase.b.d.a("sourceExtensionJsonProto3");
        private static final com.google.firebase.b.d g = com.google.firebase.b.d.a("timezoneOffsetSeconds");
        private static final com.google.firebase.b.d h = com.google.firebase.b.d.a("networkConnectionInfo");

        private d() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(l lVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f4617b, lVar.a());
            fVar.a(f4618c, lVar.b());
            fVar.a(f4619d, lVar.c());
            fVar.a(e, lVar.d());
            fVar.a(f, lVar.e());
            fVar.a(g, lVar.f());
            fVar.a(h, lVar.g());
        }
    }

    private static final class f implements com.google.firebase.b.e<o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f4624a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.b.d f4625b = com.google.firebase.b.d.a("networkType");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final com.google.firebase.b.d f4626c = com.google.firebase.b.d.a("mobileSubtype");

        private f() {
        }

        @Override // com.google.firebase.b.b
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void encode(o oVar, com.google.firebase.b.f fVar) throws IOException {
            fVar.a(f4625b, oVar.a());
            fVar.a(f4626c, oVar.b());
        }
    }
}
