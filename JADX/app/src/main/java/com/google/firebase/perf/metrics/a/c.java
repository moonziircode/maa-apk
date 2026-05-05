package com.google.firebase.perf.metrics.a;

import android.content.Context;
import com.google.firebase.perf.e.h;
import com.google.firebase.perf.f.n;
import java.net.URI;

/* JADX INFO: loaded from: classes2.dex */
final class c extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10502a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n f10503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f10504c;

    private boolean a(int i) {
        return i == -1 || i > 0;
    }

    private boolean a(long j) {
        return j >= 0;
    }

    private boolean b(int i) {
        return i > 0;
    }

    private boolean b(long j) {
        return j >= 0;
    }

    private boolean f(String str) {
        return str == null;
    }

    c(n nVar, Context context) {
        this.f10504c = context;
        this.f10503b = nVar;
    }

    @Override // com.google.firebase.perf.metrics.a.e
    public boolean a() {
        if (c(this.f10503b.a())) {
            f10502a.c("URL is missing:" + this.f10503b.a());
            return false;
        }
        URI uriD = d(this.f10503b.a());
        if (uriD == null) {
            f10502a.c("URL cannot be parsed");
            return false;
        }
        if (!a(uriD, this.f10504c)) {
            f10502a.c("URL fails allowlist rule: " + uriD);
            return false;
        }
        if (!e(uriD.getHost())) {
            f10502a.c("URL host is null or invalid");
            return false;
        }
        if (!g(uriD.getScheme())) {
            f10502a.c("URL scheme is null or invalid");
            return false;
        }
        if (!f(uriD.getUserInfo())) {
            f10502a.c("URL user info is null");
            return false;
        }
        if (!a(uriD.getPort())) {
            f10502a.c("URL port is less than or equal to 0");
            return false;
        }
        if (!a(this.f10503b.b() ? this.f10503b.c() : null)) {
            f10502a.c("HTTP Method is null or invalid: " + this.f10503b.c());
            return false;
        }
        if (this.f10503b.h() && !b(this.f10503b.i())) {
            f10502a.c("HTTP ResponseCode is a negative value:" + this.f10503b.i());
            return false;
        }
        if (this.f10503b.d() && !b(this.f10503b.e())) {
            f10502a.c("Request Payload is a negative value:" + this.f10503b.e());
            return false;
        }
        if (this.f10503b.f() && !b(this.f10503b.g())) {
            f10502a.c("Response Payload is a negative value:" + this.f10503b.g());
            return false;
        }
        if (!this.f10503b.k() || this.f10503b.l() <= 0) {
            f10502a.c("Start time of the request is null, or zero, or a negative value:" + this.f10503b.l());
            return false;
        }
        if (this.f10503b.m() && !a(this.f10503b.n())) {
            f10502a.c("Time to complete the request is a negative value:" + this.f10503b.n());
            return false;
        }
        if (this.f10503b.o() && !a(this.f10503b.p())) {
            f10502a.c("Time from the start of the request to the start of the response is null or a negative value:" + this.f10503b.p());
            return false;
        }
        if (!this.f10503b.q() || this.f10503b.r() <= 0) {
            f10502a.c("Time from the start of the request to the end of the response is null, negative or zero:" + this.f10503b.r());
            return false;
        }
        if (this.f10503b.h()) {
            return true;
        }
        f10502a.c("Did not receive a HTTP Response Code");
        return false;
    }

    private boolean c(String str) {
        return h(str);
    }

    private URI d(String str) {
        if (str == null) {
            return null;
        }
        try {
            return URI.create(str);
        } catch (IllegalArgumentException | IllegalStateException e) {
            f10502a.c("getResultUrl throws exception %s", e.getMessage());
            return null;
        }
    }

    private boolean a(URI uri, Context context) {
        if (uri == null) {
            return false;
        }
        return h.a(uri, context);
    }

    private boolean e(String str) {
        return (str == null || h(str) || str.length() > 255) ? false : true;
    }

    private boolean g(String str) {
        if (str == null) {
            return false;
        }
        return "http".equalsIgnoreCase(str) || "https".equalsIgnoreCase(str);
    }

    boolean a(n.c cVar) {
        return (cVar == null || cVar == n.c.HTTP_METHOD_UNKNOWN) ? false : true;
    }

    private boolean h(String str) {
        if (str == null) {
            return true;
        }
        return str.trim().isEmpty();
    }
}
