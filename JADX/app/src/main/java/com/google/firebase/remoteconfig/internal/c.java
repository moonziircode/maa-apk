package com.google.firebase.remoteconfig.internal;

import android.text.format.DateUtils;
import com.google.android.gms.j.k;
import com.google.android.gms.j.l;
import com.google.android.gms.j.o;
import com.google.firebase.remoteconfig.internal.e;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f10582a = TimeUnit.HOURS.toSeconds(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final int[] f10583b = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.firebase.installations.d f10584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.firebase.e.b<com.google.firebase.analytics.connector.a> f10585d;
    private final Executor e;
    private final com.google.android.gms.common.util.f f;
    private final Random g;
    private final com.google.firebase.remoteconfig.internal.a h;
    private final ConfigFetchHttpClient i;
    private final e j;
    private final Map<String, String> k;

    private boolean a(int i) {
        return i == 429 || i == 502 || i == 503 || i == 504;
    }

    public c(com.google.firebase.installations.d dVar, com.google.firebase.e.b<com.google.firebase.analytics.connector.a> bVar, Executor executor, com.google.android.gms.common.util.f fVar, Random random, com.google.firebase.remoteconfig.internal.a aVar, ConfigFetchHttpClient configFetchHttpClient, e eVar, Map<String, String> map) {
        this.f10584c = dVar;
        this.f10585d = bVar;
        this.e = executor;
        this.f = fVar;
        this.g = random;
        this.h = aVar;
        this.i = configFetchHttpClient;
        this.j = eVar;
        this.k = map;
    }

    public l<a> a() {
        return a(this.j.b());
    }

    public l<a> a(final long j) {
        return this.h.b().b(this.e, new com.google.android.gms.j.c() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$c$lpxNkG8Cz_xfLFFX4cjaI5zkkKI
            @Override // com.google.android.gms.j.c
            public final Object then(l lVar) {
                return this.f$0.a(j, lVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ l a(long j, l lVar) throws Exception {
        return a((l<b>) lVar, j);
    }

    private l<a> a(l<b> lVar, long j) {
        l lVarB;
        final Date date = new Date(this.f.a());
        if (lVar.b() && a(j, date)) {
            return o.a(a.b(date));
        }
        Date dateA = a(date);
        if (dateA != null) {
            lVarB = o.a((Exception) new com.google.firebase.remoteconfig.d(b(dateA.getTime() - date.getTime()), dateA.getTime()));
        } else {
            final l<String> lVarE = this.f10584c.e();
            final l<com.google.firebase.installations.h> lVarA = this.f10584c.a(false);
            lVarB = o.b((l<?>[]) new l[]{lVarE, lVarA}).b(this.e, new com.google.android.gms.j.c() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$c$rBvC94qwVHHx7t9Pj-aBxl-ws5s
                @Override // com.google.android.gms.j.c
                public final Object then(l lVar2) {
                    return this.f$0.a(lVarE, lVarA, date, lVar2);
                }
            });
        }
        return lVarB.b(this.e, new com.google.android.gms.j.c() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$c$nWooAN9st91PaCeuUTVZRJGVMxo
            @Override // com.google.android.gms.j.c
            public final Object then(l lVar2) {
                return this.f$0.a(date, lVar2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ l a(l lVar, l lVar2, Date date, l lVar3) throws Exception {
        if (!lVar.b()) {
            return o.a((Exception) new com.google.firebase.remoteconfig.b("Firebase Installations failed to get installation ID for fetch.", lVar.e()));
        }
        if (!lVar2.b()) {
            return o.a((Exception) new com.google.firebase.remoteconfig.b("Firebase Installations failed to get installation auth token for fetch.", lVar2.e()));
        }
        return a((String) lVar.d(), ((com.google.firebase.installations.h) lVar2.d()).a(), date);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ l a(Date date, l lVar) throws Exception {
        a((l<a>) lVar, date);
        return lVar;
    }

    private boolean a(long j, Date date) {
        Date dateC = this.j.c();
        if (dateC.equals(e.f10594a)) {
            return false;
        }
        return date.before(new Date(dateC.getTime() + TimeUnit.SECONDS.toMillis(j)));
    }

    private Date a(Date date) {
        Date dateB = this.j.h().b();
        if (date.before(dateB)) {
            return dateB;
        }
        return null;
    }

    private String b(long j) {
        return String.format("Fetch is throttled. Please wait before calling fetch again: %s", DateUtils.formatElapsedTime(TimeUnit.MILLISECONDS.toSeconds(j)));
    }

    private l<a> a(String str, String str2, Date date) {
        try {
            final a aVarB = b(str, str2, date);
            if (aVarB.b() != 0) {
                return o.a(aVarB);
            }
            return this.h.a(aVarB.c()).a(this.e, new k() { // from class: com.google.firebase.remoteconfig.internal.-$$Lambda$c$N6SgwQ6PdbCmnIrHgBCH81Z5jGQ
                @Override // com.google.android.gms.j.k
                public final l then(Object obj) {
                    return c.a(aVarB, (b) obj);
                }
            });
        } catch (com.google.firebase.remoteconfig.c e) {
            return o.a((Exception) e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ l a(a aVar, b bVar) throws Exception {
        return o.a(aVar);
    }

    private a b(String str, String str2, Date date) throws com.google.firebase.remoteconfig.c {
        try {
            a aVarFetch = this.i.fetch(this.i.a(), str, str2, b(), this.j.d(), this.k, date);
            if (aVarFetch.a() != null) {
                this.j.a(aVarFetch.a());
            }
            this.j.i();
            return aVarFetch;
        } catch (com.google.firebase.remoteconfig.f e) {
            e.a aVarA = a(e.a(), date);
            if (a(aVarA, e.a())) {
                throw new com.google.firebase.remoteconfig.d(aVarA.b().getTime());
            }
            throw a(e);
        }
    }

    private com.google.firebase.remoteconfig.f a(com.google.firebase.remoteconfig.f fVar) throws com.google.firebase.remoteconfig.b {
        String str;
        int iA = fVar.a();
        if (iA == 401) {
            str = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
        } else if (iA == 403) {
            str = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
        } else {
            if (iA == 429) {
                throw new com.google.firebase.remoteconfig.b("The throttled response from the server was not handled correctly by the FRC SDK.");
            }
            if (iA != 500) {
                switch (iA) {
                    case 502:
                    case 503:
                    case 504:
                        str = "The server is unavailable. Please try again later.";
                        break;
                    default:
                        str = "The server returned an unexpected error.";
                        break;
                }
            } else {
                str = "There was an internal server error.";
            }
        }
        return new com.google.firebase.remoteconfig.f(fVar.a(), "Fetch failed: " + str, fVar);
    }

    private e.a a(int i, Date date) {
        if (a(i)) {
            b(date);
        }
        return this.j.h();
    }

    private void b(Date date) {
        int iA = this.j.h().a() + 1;
        this.j.a(iA, new Date(date.getTime() + b(iA)));
    }

    private long b(int i) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        int[] iArr = f10583b;
        long millis = timeUnit.toMillis(iArr[Math.min(i, iArr.length) - 1]);
        return (millis / 2) + ((long) this.g.nextInt((int) millis));
    }

    private boolean a(e.a aVar, int i) {
        return aVar.a() > 1 || i == 429;
    }

    private void a(l<a> lVar, Date date) {
        if (lVar.b()) {
            this.j.a(date);
            return;
        }
        Exception excE = lVar.e();
        if (excE == null) {
            return;
        }
        if (excE instanceof com.google.firebase.remoteconfig.d) {
            this.j.g();
        } else {
            this.j.f();
        }
    }

    private Map<String, String> b() {
        HashMap map = new HashMap();
        com.google.firebase.analytics.connector.a aVar = this.f10585d.get();
        if (aVar == null) {
            return map;
        }
        for (Map.Entry<String, Object> entry : aVar.a(false).entrySet()) {
            map.put(entry.getKey(), entry.getValue().toString());
        }
        return map;
    }

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Date f10586a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10587b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final b f10588c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f10589d;

        private a(Date date, int i, b bVar, String str) {
            this.f10586a = date;
            this.f10587b = i;
            this.f10588c = bVar;
            this.f10589d = str;
        }

        public static a a(b bVar, String str) {
            return new a(bVar.b(), 0, bVar, str);
        }

        public static a a(Date date) {
            return new a(date, 1, null, null);
        }

        public static a b(Date date) {
            return new a(date, 2, null, null);
        }

        String a() {
            return this.f10589d;
        }

        int b() {
            return this.f10587b;
        }

        public b c() {
            return this.f10588c;
        }
    }
}
