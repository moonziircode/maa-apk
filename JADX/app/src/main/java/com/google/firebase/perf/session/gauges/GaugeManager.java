package com.google.firebase.perf.session.gauges;

import android.content.Context;
import com.google.firebase.perf.d.d;
import com.google.firebase.perf.f.g;
import com.google.firebase.perf.f.j;
import com.google.firebase.perf.f.l;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class GaugeManager {
    private static final long APPROX_NUMBER_OF_DATA_POINTS_PER_GAUGE_METRIC = 20;
    private static final long INVALID_GAUGE_COLLECTION_FREQUENCY = -1;
    private static final long TIME_TO_WAIT_BEFORE_FLUSHING_GAUGES_QUEUE_MS = 20;
    private g applicationProcessState;
    private final com.google.firebase.perf.config.a configResolver;
    private final a cpuGaugeCollector;
    private ScheduledFuture gaugeManagerDataCollectionJob;
    private final ScheduledExecutorService gaugeManagerExecutor;
    private b gaugeMetadataManager;
    private final c memoryGaugeCollector;
    private String sessionId;
    private final d transportManager;
    private static final com.google.firebase.perf.c.a logger = com.google.firebase.perf.c.a.a();
    private static final GaugeManager instance = new GaugeManager();

    private GaugeManager() {
        this(Executors.newSingleThreadScheduledExecutor(), d.a(), com.google.firebase.perf.config.a.a(), null, a.a(), c.a());
    }

    GaugeManager(ScheduledExecutorService scheduledExecutorService, d dVar, com.google.firebase.perf.config.a aVar, b bVar, a aVar2, c cVar) {
        this.gaugeManagerDataCollectionJob = null;
        this.sessionId = null;
        this.applicationProcessState = g.APPLICATION_PROCESS_STATE_UNKNOWN;
        this.gaugeManagerExecutor = scheduledExecutorService;
        this.transportManager = dVar;
        this.configResolver = aVar;
        this.gaugeMetadataManager = bVar;
        this.cpuGaugeCollector = aVar2;
        this.memoryGaugeCollector = cVar;
    }

    public void setApplicationContext(Context context) {
        this.gaugeMetadataManager = new b(context);
    }

    public static synchronized GaugeManager getInstance() {
        return instance;
    }

    public void startCollectingGauges(com.google.firebase.perf.session.a aVar, final g gVar) {
        if (this.sessionId != null) {
            stopCollectingGauges();
        }
        long jStartCollectingGauges = startCollectingGauges(gVar, aVar.c());
        if (jStartCollectingGauges == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.c("Invalid gauge collection frequency. Unable to start collecting Gauges.");
            return;
        }
        final String strB = aVar.b();
        this.sessionId = strB;
        this.applicationProcessState = gVar;
        try {
            long j = jStartCollectingGauges * 20;
            this.gaugeManagerDataCollectionJob = this.gaugeManagerExecutor.scheduleAtFixedRate(new Runnable() { // from class: com.google.firebase.perf.session.gauges.-$$Lambda$GaugeManager$HVWeDZerIONYQaQRwYPtuCUcvYw
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$startCollectingGauges$0$GaugeManager(strB, gVar);
                }
            }, j, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            logger.c("Unable to start collecting Gauges: " + e.getMessage());
        }
    }

    private long startCollectingGauges(g gVar, com.google.firebase.perf.e.g gVar2) {
        long cpuGaugeCollectionFrequencyMs = getCpuGaugeCollectionFrequencyMs(gVar);
        if (!startCollectingCpuMetrics(cpuGaugeCollectionFrequencyMs, gVar2)) {
            cpuGaugeCollectionFrequencyMs = -1;
        }
        long memoryGaugeCollectionFrequencyMs = getMemoryGaugeCollectionFrequencyMs(gVar);
        return startCollectingMemoryMetrics(memoryGaugeCollectionFrequencyMs, gVar2) ? cpuGaugeCollectionFrequencyMs == INVALID_GAUGE_COLLECTION_FREQUENCY ? memoryGaugeCollectionFrequencyMs : Math.min(cpuGaugeCollectionFrequencyMs, memoryGaugeCollectionFrequencyMs) : cpuGaugeCollectionFrequencyMs;
    }

    public void stopCollectingGauges() {
        final String str = this.sessionId;
        if (str == null) {
            return;
        }
        final g gVar = this.applicationProcessState;
        this.cpuGaugeCollector.b();
        this.memoryGaugeCollector.b();
        ScheduledFuture scheduledFuture = this.gaugeManagerDataCollectionJob;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.gaugeManagerExecutor.schedule(new Runnable() { // from class: com.google.firebase.perf.session.gauges.-$$Lambda$GaugeManager$7_vkIujTDCJH6EaJl6IiOynCBK0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$stopCollectingGauges$1$GaugeManager(str, gVar);
            }
        }, 20L, TimeUnit.MILLISECONDS);
        this.sessionId = null;
        this.applicationProcessState = g.APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: syncFlush, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$stopCollectingGauges$1$GaugeManager(String str, g gVar) {
        l.a aVarF = l.f();
        while (!this.cpuGaugeCollector.f10542a.isEmpty()) {
            aVarF.a(this.cpuGaugeCollector.f10542a.poll());
        }
        while (!this.memoryGaugeCollector.f10549a.isEmpty()) {
            aVarF.a(this.memoryGaugeCollector.f10549a.poll());
        }
        aVarF.a(str);
        this.transportManager.a(aVarF.q(), gVar);
    }

    public boolean logGaugeMetadata(String str, g gVar) {
        if (this.gaugeMetadataManager == null) {
            return false;
        }
        this.transportManager.a(l.f().a(str).a(getGaugeMetadata()).q(), gVar);
        return true;
    }

    private j getGaugeMetadata() {
        return j.b().a(this.gaugeMetadataManager.a()).a(this.gaugeMetadataManager.d()).b(this.gaugeMetadataManager.b()).c(this.gaugeMetadataManager.c()).q();
    }

    private boolean startCollectingCpuMetrics(long j, com.google.firebase.perf.e.g gVar) {
        if (j == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Cpu Metrics collection frequency. Did not collect Cpu Metrics.");
            return false;
        }
        this.cpuGaugeCollector.a(j, gVar);
        return true;
    }

    private boolean startCollectingMemoryMetrics(long j, com.google.firebase.perf.e.g gVar) {
        if (j == INVALID_GAUGE_COLLECTION_FREQUENCY) {
            logger.a("Invalid Memory Metrics collection frequency. Did not collect Memory Metrics.");
            return false;
        }
        this.memoryGaugeCollector.a(j, gVar);
        return true;
    }

    public void collectGaugeMetricOnce(com.google.firebase.perf.e.g gVar) {
        collectGaugeMetricOnce(this.cpuGaugeCollector, this.memoryGaugeCollector, gVar);
    }

    private static void collectGaugeMetricOnce(a aVar, c cVar, com.google.firebase.perf.e.g gVar) {
        aVar.a(gVar);
        cVar.a(gVar);
    }

    /* JADX INFO: renamed from: com.google.firebase.perf.session.gauges.GaugeManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10538a;

        static {
            int[] iArr = new int[g.values().length];
            f10538a = iArr;
            try {
                iArr[g.BACKGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10538a[g.FOREGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private long getCpuGaugeCollectionFrequencyMs(g gVar) {
        long j;
        int i = AnonymousClass1.f10538a[gVar.ordinal()];
        if (i == 1) {
            j = this.configResolver.j();
        } else {
            j = i != 2 ? -1L : this.configResolver.i();
        }
        return a.a(j) ? INVALID_GAUGE_COLLECTION_FREQUENCY : j;
    }

    private long getMemoryGaugeCollectionFrequencyMs(g gVar) {
        long jL;
        int i = AnonymousClass1.f10538a[gVar.ordinal()];
        if (i == 1) {
            jL = this.configResolver.l();
        } else {
            jL = i != 2 ? -1L : this.configResolver.k();
        }
        return c.a(jL) ? INVALID_GAUGE_COLLECTION_FREQUENCY : jL;
    }
}
