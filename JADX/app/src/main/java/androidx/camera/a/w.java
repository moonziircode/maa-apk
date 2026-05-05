package androidx.camera.a;

import androidx.c.a.b;
import androidx.camera.a.a.ah;
import androidx.camera.a.v;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
abstract class w implements ah.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private v.a f1268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f1269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Executor f1270d;
    private final Object e = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected boolean f1267a = true;

    abstract ac a(androidx.camera.a.a.ah ahVar);

    abstract void a();

    abstract void a(ac acVar);

    w() {
    }

    @Override // androidx.camera.a.a.ah.a
    public void onImageAvailable(androidx.camera.a.a.ah ahVar) {
        try {
            ac acVarA = a(ahVar);
            if (acVarA != null) {
                a(acVarA);
            }
        } catch (IllegalStateException e) {
            ai.d("ImageAnalysisAnalyzer", "Failed to acquire image.", e);
        }
    }

    com.google.a.a.a.a<Void> b(final ac acVar) {
        final Executor executor;
        final v.a aVar;
        synchronized (this.e) {
            executor = this.f1270d;
            aVar = this.f1268b;
        }
        if (aVar != null && executor != null) {
            return androidx.c.a.b.a(new b.c() { // from class: androidx.camera.a.-$$Lambda$w$NVfVP6hVZFBYyeAPiR-3IEeJZhE
                @Override // androidx.c.a.b.c
                public final Object attachCompleter(b.a aVar2) {
                    return this.f$0.a(executor, acVar, aVar, aVar2);
                }
            });
        }
        return androidx.camera.a.a.a.b.e.a((Throwable) new androidx.core.c.i("No analyzer or executor currently set."));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(Executor executor, final ac acVar, final v.a aVar, final b.a aVar2) throws Exception {
        executor.execute(new Runnable() { // from class: androidx.camera.a.-$$Lambda$w$EgVJuNhW9ReAm-1CojvulqZ5V00
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(acVar, aVar, aVar2);
            }
        });
        return "analyzeImage";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(ac acVar, v.a aVar, b.a aVar2) {
        if (this.f1267a) {
            aVar.analyze(new ar(acVar, ag.a(acVar.f().a(), acVar.f().b(), this.f1269c)));
            aVar2.a((Object) null);
        } else {
            aVar2.a((Throwable) new androidx.core.c.i("ImageAnalysis is detached"));
        }
    }

    void a(int i) {
        this.f1269c = i;
    }

    void a(Executor executor, v.a aVar) {
        synchronized (this.e) {
            if (aVar == null) {
                a();
                this.f1268b = aVar;
                this.f1270d = executor;
            } else {
                this.f1268b = aVar;
                this.f1270d = executor;
            }
        }
    }

    void b() {
        this.f1267a = true;
    }

    void c() {
        this.f1267a = false;
        a();
    }
}
