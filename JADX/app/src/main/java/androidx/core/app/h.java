package androidx.core.app;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.SparseIntArray;
import android.view.FrameMetrics;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f1877a;

    public h() {
        this(1);
    }

    public h(int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1877a = new a(i);
        } else {
            this.f1877a = new b();
        }
    }

    public void a(Activity activity) {
        this.f1877a.a(activity);
    }

    public SparseIntArray[] a() {
        return this.f1877a.a();
    }

    private static class b {
        public void a(Activity activity) {
        }

        public SparseIntArray[] a() {
            return null;
        }

        b() {
        }
    }

    private static class a extends b {
        private static HandlerThread e;
        private static Handler f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f1878a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        SparseIntArray[] f1879b = new SparseIntArray[9];

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private ArrayList<WeakReference<Activity>> f1881d = new ArrayList<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Window.OnFrameMetricsAvailableListener f1880c = new Window.OnFrameMetricsAvailableListener() { // from class: androidx.core.app.h.a.1
            @Override // android.view.Window.OnFrameMetricsAvailableListener
            public void onFrameMetricsAvailable(Window window, FrameMetrics frameMetrics, int i) {
                if ((a.this.f1878a & 1) != 0) {
                    a aVar = a.this;
                    aVar.a(aVar.f1879b[0], frameMetrics.getMetric(8));
                }
                if ((a.this.f1878a & 2) != 0) {
                    a aVar2 = a.this;
                    aVar2.a(aVar2.f1879b[1], frameMetrics.getMetric(1));
                }
                if ((a.this.f1878a & 4) != 0) {
                    a aVar3 = a.this;
                    aVar3.a(aVar3.f1879b[2], frameMetrics.getMetric(3));
                }
                if ((a.this.f1878a & 8) != 0) {
                    a aVar4 = a.this;
                    aVar4.a(aVar4.f1879b[3], frameMetrics.getMetric(4));
                }
                if ((a.this.f1878a & 16) != 0) {
                    a aVar5 = a.this;
                    aVar5.a(aVar5.f1879b[4], frameMetrics.getMetric(5));
                }
                if ((a.this.f1878a & 64) != 0) {
                    a aVar6 = a.this;
                    aVar6.a(aVar6.f1879b[6], frameMetrics.getMetric(7));
                }
                if ((a.this.f1878a & 32) != 0) {
                    a aVar7 = a.this;
                    aVar7.a(aVar7.f1879b[5], frameMetrics.getMetric(6));
                }
                if ((a.this.f1878a & 128) != 0) {
                    a aVar8 = a.this;
                    aVar8.a(aVar8.f1879b[7], frameMetrics.getMetric(0));
                }
                if ((a.this.f1878a & 256) != 0) {
                    a aVar9 = a.this;
                    aVar9.a(aVar9.f1879b[8], frameMetrics.getMetric(2));
                }
            }
        };

        a(int i) {
            this.f1878a = i;
        }

        void a(SparseIntArray sparseIntArray, long j) {
            if (sparseIntArray != null) {
                int i = (int) ((500000 + j) / 1000000);
                if (j >= 0) {
                    sparseIntArray.put(i, sparseIntArray.get(i) + 1);
                }
            }
        }

        @Override // androidx.core.app.h.b
        public void a(Activity activity) {
            if (e == null) {
                HandlerThread handlerThread = new HandlerThread("FrameMetricsAggregator");
                e = handlerThread;
                handlerThread.start();
                f = new Handler(e.getLooper());
            }
            for (int i = 0; i <= 8; i++) {
                SparseIntArray[] sparseIntArrayArr = this.f1879b;
                if (sparseIntArrayArr[i] == null && (this.f1878a & (1 << i)) != 0) {
                    sparseIntArrayArr[i] = new SparseIntArray();
                }
            }
            activity.getWindow().addOnFrameMetricsAvailableListener(this.f1880c, f);
            this.f1881d.add(new WeakReference<>(activity));
        }

        @Override // androidx.core.app.h.b
        public SparseIntArray[] a() {
            SparseIntArray[] sparseIntArrayArr = this.f1879b;
            this.f1879b = new SparseIntArray[9];
            return sparseIntArrayArr;
        }
    }
}
