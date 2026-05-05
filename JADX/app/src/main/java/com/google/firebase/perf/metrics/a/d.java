package com.google.firebase.perf.metrics.a;

import com.google.firebase.perf.f.u;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10505a = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f10506b;

    private boolean a(Long l) {
        return l != null;
    }

    d(u uVar) {
        this.f10506b = uVar;
    }

    @Override // com.google.firebase.perf.metrics.a.e
    public boolean a() {
        if (!b(this.f10506b, 0)) {
            f10505a.c("Invalid Trace:" + this.f10506b.a());
            return false;
        }
        if (!a(this.f10506b) || b(this.f10506b)) {
            return true;
        }
        f10505a.c("Invalid Counters for Trace:" + this.f10506b.a());
        return false;
    }

    private boolean a(u uVar) {
        if (uVar.d() > 0) {
            return true;
        }
        Iterator<u> it = uVar.f().iterator();
        while (it.hasNext()) {
            if (it.next().d() > 0) {
                return true;
            }
        }
        return false;
    }

    private boolean b(u uVar) {
        return a(uVar, 0);
    }

    private boolean a(u uVar, int i) {
        if (uVar == null) {
            return false;
        }
        if (i > 1) {
            f10505a.c("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        for (Map.Entry<String, Long> entry : uVar.e().entrySet()) {
            if (!d(entry.getKey())) {
                f10505a.c("invalid CounterId:" + entry.getKey());
                return false;
            }
            if (!a(entry.getValue())) {
                f10505a.c("invalid CounterValue:" + entry.getValue());
                return false;
            }
        }
        Iterator<u> it = uVar.f().iterator();
        while (it.hasNext()) {
            if (!a(it.next(), i + 1)) {
                return false;
            }
        }
        return true;
    }

    private boolean b(u uVar, int i) {
        if (uVar == null) {
            f10505a.c("TraceMetric is null");
            return false;
        }
        if (i > 1) {
            f10505a.c("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        if (!c(uVar.a())) {
            f10505a.c("invalid TraceId:" + uVar.a());
            return false;
        }
        if (!c(uVar)) {
            f10505a.c("invalid TraceDuration:" + uVar.c());
            return false;
        }
        if (!uVar.b()) {
            f10505a.c("clientStartTimeUs is null.");
            return false;
        }
        Iterator<u> it = uVar.f().iterator();
        while (it.hasNext()) {
            if (!b(it.next(), i + 1)) {
                return false;
            }
        }
        return a(uVar.g());
    }

    private boolean c(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        return !strTrim.isEmpty() && strTrim.length() <= 100;
    }

    private boolean c(u uVar) {
        return uVar != null && uVar.c() > 0;
    }

    private boolean d(String str) {
        if (str == null) {
            return false;
        }
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            f10505a.c("counterId is empty");
            return false;
        }
        if (strTrim.length() <= 100) {
            return true;
        }
        f10505a.c("counterId exceeded max length 100");
        return false;
    }

    private boolean a(Map<String, String> map) {
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String strA = e.a(it.next());
            if (strA != null) {
                f10505a.c(strA);
                return false;
            }
        }
        return true;
    }
}
