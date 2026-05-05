package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.firebase.perf.d.d;
import com.google.firebase.perf.e.g;
import com.google.firebase.perf.metrics.a.e;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class Trace extends com.google.firebase.perf.a.b implements Parcelable, com.google.firebase.perf.session.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final WeakReference<com.google.firebase.perf.session.b> f10496d;
    private final Trace e;
    private final GaugeManager f;
    private final String g;
    private final Map<String, a> h;
    private final Map<String, String> i;
    private final List<com.google.firebase.perf.session.a> j;
    private final List<Trace> k;
    private final d l;
    private final com.google.firebase.perf.e.a m;
    private g n;
    private g o;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.firebase.perf.c.a f10494b = com.google.firebase.perf.c.a.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Map<String, Trace> f10495c = new ConcurrentHashMap();
    public static final Parcelable.Creator<Trace> CREATOR = new Parcelable.Creator<Trace>() { // from class: com.google.firebase.perf.metrics.Trace.1
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, false);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i) {
            return new Trace[i];
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Parcelable.Creator<Trace> f10493a = new Parcelable.Creator<Trace>() { // from class: com.google.firebase.perf.metrics.Trace.2
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace createFromParcel(Parcel parcel) {
            return new Trace(parcel, true);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Trace[] newArray(int i) {
            return new Trace[i];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.firebase.perf.session.b
    public void a(com.google.firebase.perf.session.a aVar) {
        if (aVar == null) {
            f10494b.c("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (!g() || f()) {
                return;
            }
            this.j.add(aVar);
        }
    }

    public Trace(String str, d dVar, com.google.firebase.perf.e.a aVar, com.google.firebase.perf.a.a aVar2) {
        this(str, dVar, aVar, aVar2, GaugeManager.getInstance());
    }

    public Trace(String str, d dVar, com.google.firebase.perf.e.a aVar, com.google.firebase.perf.a.a aVar2, GaugeManager gaugeManager) {
        super(aVar2);
        this.f10496d = new WeakReference<>(this);
        this.e = null;
        this.g = str.trim();
        this.k = new ArrayList();
        this.h = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
        this.m = aVar;
        this.l = dVar;
        this.j = Collections.synchronizedList(new ArrayList());
        this.f = gaugeManager;
    }

    private Trace(Parcel parcel, boolean z) {
        super(z ? null : com.google.firebase.perf.a.a.a());
        this.f10496d = new WeakReference<>(this);
        this.e = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.g = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.h = concurrentHashMap;
        this.i = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, a.class.getClassLoader());
        this.n = (g) parcel.readParcelable(g.class.getClassLoader());
        this.o = (g) parcel.readParcelable(g.class.getClassLoader());
        List<com.google.firebase.perf.session.a> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.j = listSynchronizedList;
        parcel.readList(listSynchronizedList, com.google.firebase.perf.session.a.class.getClassLoader());
        if (z) {
            this.l = null;
            this.m = null;
            this.f = null;
        } else {
            this.l = d.a();
            this.m = new com.google.firebase.perf.e.a();
            this.f = GaugeManager.getInstance();
        }
    }

    public void start() {
        if (!com.google.firebase.perf.config.a.a().b()) {
            f10494b.a("Trace feature is disabled.");
            return;
        }
        String strA = e.a(this.g);
        if (strA != null) {
            f10494b.d("Cannot start trace '%s'. Trace name is invalid.(%s)", this.g, strA);
            return;
        }
        if (this.n != null) {
            f10494b.d("Trace '%s' has already started, should not start again!", this.g);
            return;
        }
        this.n = this.m.a();
        registerForAppState();
        com.google.firebase.perf.session.a aVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.f10496d);
        a(aVarPerfSession);
        if (aVarPerfSession.d()) {
            this.f.collectGaugeMetricOnce(aVarPerfSession.c());
        }
    }

    public void stop() {
        if (!g()) {
            f10494b.d("Trace '%s' has not been started so unable to stop!", this.g);
            return;
        }
        if (f()) {
            f10494b.d("Trace '%s' has already stopped, should not stop again!", this.g);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.f10496d);
        unregisterForAppState();
        g gVarA = this.m.a();
        this.o = gVarA;
        if (this.e == null) {
            a(gVarA);
            if (!this.g.isEmpty()) {
                this.l.a(new c(this).a(), getAppState());
                if (SessionManager.getInstance().perfSession().d()) {
                    this.f.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().c());
                    return;
                }
                return;
            }
            f10494b.d("Trace name is empty, no log is sent to server");
        }
    }

    private void a(g gVar) {
        if (this.k.isEmpty()) {
            return;
        }
        Trace trace = this.k.get(this.k.size() - 1);
        if (trace.o == null) {
            trace.o = gVar;
        }
    }

    private a a(String str) {
        a aVar = this.h.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(str);
        this.h.put(str, aVar2);
        return aVar2;
    }

    public void incrementMetric(String str, long j) {
        String strB = e.b(str);
        if (strB != null) {
            f10494b.d("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strB);
            return;
        }
        if (!g()) {
            f10494b.c("Cannot increment metric '%s' for trace '%s' because it's not started", str, this.g);
        } else {
            if (f()) {
                f10494b.c("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, this.g);
                return;
            }
            a aVarA = a(str.trim());
            aVarA.a(j);
            f10494b.a("Incrementing metric '%s' to %d on trace '%s'", str, Long.valueOf(aVarA.b()), this.g);
        }
    }

    public long getLongMetric(String str) {
        a aVar = str != null ? this.h.get(str.trim()) : null;
        if (aVar == null) {
            return 0L;
        }
        return aVar.b();
    }

    public void putMetric(String str, long j) {
        String strB = e.b(str);
        if (strB != null) {
            f10494b.d("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strB);
            return;
        }
        if (!g()) {
            f10494b.c("Cannot set value for metric '%s' for trace '%s' because it's not started", str, this.g);
        } else if (f()) {
            f10494b.c("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, this.g);
        } else {
            a(str.trim()).b(j);
            f10494b.a("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j), this.g);
        }
    }

    protected void finalize() throws Throwable {
        try {
            if (h()) {
                f10494b.c("Trace '%s' is started but not stopped when it is destructed!", this.g);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    String a() {
        return this.g;
    }

    Map<String, a> b() {
        return this.h;
    }

    g c() {
        return this.n;
    }

    g d() {
        return this.o;
    }

    List<Trace> e() {
        return this.k;
    }

    boolean f() {
        return this.o != null;
    }

    boolean g() {
        return this.n != null;
    }

    boolean h() {
        return g() && !f();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.e, 0);
        parcel.writeString(this.g);
        parcel.writeList(this.k);
        parcel.writeMap(this.h);
        parcel.writeParcelable(this.n, 0);
        parcel.writeParcelable(this.o, 0);
        synchronized (this.j) {
            parcel.writeList(this.j);
        }
    }

    public void putAttribute(String str, String str2) {
        boolean z = false;
        try {
            str = str.trim();
            str2 = str2.trim();
            a(str, str2);
            f10494b.a("Setting attribute '%s' to '%s' on trace '%s'", str, str2, this.g);
            z = true;
        } catch (Exception e) {
            f10494b.d("Can not set attribute '%s' with value '%s' (%s)", str, str2, e.getMessage());
        }
        if (z) {
            this.i.put(str, str2);
        }
    }

    private void a(String str, String str2) {
        if (f()) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Trace '%s' has been stopped", this.g));
        }
        if (!this.i.containsKey(str) && this.i.size() >= 5) {
            throw new IllegalArgumentException(String.format(Locale.ENGLISH, "Exceeds max limit of number of attributes - %d", 5));
        }
        String strA = e.a(new AbstractMap.SimpleEntry(str, str2));
        if (strA != null) {
            throw new IllegalArgumentException(strA);
        }
    }

    public void removeAttribute(String str) {
        if (f()) {
            f10494b.d("Can't remove a attribute from a Trace that's stopped.");
        } else {
            this.i.remove(str);
        }
    }

    public String getAttribute(String str) {
        return this.i.get(str);
    }

    public Map<String, String> getAttributes() {
        return new HashMap(this.i);
    }

    List<com.google.firebase.perf.session.a> i() {
        List<com.google.firebase.perf.session.a> listUnmodifiableList;
        synchronized (this.j) {
            ArrayList arrayList = new ArrayList();
            for (com.google.firebase.perf.session.a aVar : this.j) {
                if (aVar != null) {
                    arrayList.add(aVar);
                }
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        }
        return listUnmodifiableList;
    }
}
