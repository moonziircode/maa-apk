package androidx.camera.camera2.b;

import android.hardware.camera2.CameraCharacteristics;
import android.util.Pair;
import androidx.camera.a.a.at;
import androidx.camera.a.az;
import androidx.lifecycle.LiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class g implements androidx.camera.a.a.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.camera.camera2.b.a.e f1547b;
    private d e;
    private final at i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f1549d = new Object();
    private a<Integer> f = null;
    private a<az> g = null;
    private List<Pair<androidx.camera.a.a.e, Executor>> h = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.camera.camera2.c.b f1548c = new androidx.camera.camera2.c.b(this);

    g(String str, androidx.camera.camera2.b.a.e eVar) {
        this.f1546a = (String) androidx.core.f.f.a(str);
        this.f1547b = eVar;
        this.i = androidx.camera.camera2.b.a.b.c.a(str, eVar);
    }

    void a(d dVar) {
        synchronized (this.f1549d) {
            this.e = dVar;
            a<az> aVar = this.g;
            if (aVar != null) {
                aVar.a(dVar.d().b());
            }
            a<Integer> aVar2 = this.f;
            if (aVar2 != null) {
                aVar2.a(this.e.e().a());
            }
            List<Pair<androidx.camera.a.a.e, Executor>> list = this.h;
            if (list != null) {
                for (Pair<androidx.camera.a.a.e, Executor> pair : list) {
                    this.e.a((Executor) pair.second, (androidx.camera.a.a.e) pair.first);
                }
                this.h = null;
            }
        }
        j();
    }

    @Override // androidx.camera.a.a.o
    public String a() {
        return this.f1546a;
    }

    public androidx.camera.camera2.b.a.e b() {
        return this.f1547b;
    }

    @Override // androidx.camera.a.a.o
    public Integer c() {
        Integer num = (Integer) this.f1547b.a(CameraCharacteristics.LENS_FACING);
        androidx.core.f.f.a(num);
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            return iIntValue != 1 ? null : 1;
        }
        return 0;
    }

    @Override // androidx.camera.a.l
    public int a(int i) {
        Integer numValueOf = Integer.valueOf(d());
        int iA = androidx.camera.a.a.a.b.a(i);
        Integer numC = c();
        return androidx.camera.a.a.a.b.a(iA, numValueOf.intValue(), numC != null && 1 == numC.intValue());
    }

    int d() {
        Integer num = (Integer) this.f1547b.a(CameraCharacteristics.SENSOR_ORIENTATION);
        androidx.core.f.f.a(num);
        return num.intValue();
    }

    int e() {
        Integer num = (Integer) this.f1547b.a(CameraCharacteristics.INFO_SUPPORTED_HARDWARE_LEVEL);
        androidx.core.f.f.a(num);
        return num.intValue();
    }

    private void j() {
        k();
    }

    private void k() {
        String str;
        int iE = e();
        if (iE == 0) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LIMITED";
        } else if (iE == 1) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_FULL";
        } else if (iE == 2) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_LEGACY";
        } else if (iE == 3) {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_3";
        } else if (iE != 4) {
            str = "Unknown value: " + iE;
        } else {
            str = "INFO_SUPPORTED_HARDWARE_LEVEL_EXTERNAL";
        }
        androidx.camera.a.ai.b("Camera2CameraInfo", "Device Level: " + str);
    }

    @Override // androidx.camera.a.l
    public LiveData<Integer> f() {
        synchronized (this.f1549d) {
            d dVar = this.e;
            if (dVar == null) {
                if (this.f == null) {
                    this.f = new a<>(0);
                }
                return this.f;
            }
            a<Integer> aVar = this.f;
            if (aVar != null) {
                return aVar;
            }
            return dVar.e().a();
        }
    }

    @Override // androidx.camera.a.l
    public LiveData<az> g() {
        synchronized (this.f1549d) {
            d dVar = this.e;
            if (dVar == null) {
                if (this.g == null) {
                    this.g = new a<>(ak.a(this.f1547b));
                }
                return this.g;
            }
            a<az> aVar = this.g;
            if (aVar != null) {
                return aVar;
            }
            return dVar.d().b();
        }
    }

    @Override // androidx.camera.a.l
    public String h() {
        return e() == 2 ? "androidx.camera.camera2.legacy" : "androidx.camera.camera2";
    }

    @Override // androidx.camera.a.a.o
    public void a(Executor executor, androidx.camera.a.a.e eVar) {
        synchronized (this.f1549d) {
            d dVar = this.e;
            if (dVar == null) {
                if (this.h == null) {
                    this.h = new ArrayList();
                }
                this.h.add(new Pair<>(eVar, executor));
                return;
            }
            dVar.a(executor, eVar);
        }
    }

    @Override // androidx.camera.a.a.o
    public void a(androidx.camera.a.a.e eVar) {
        synchronized (this.f1549d) {
            d dVar = this.e;
            if (dVar == null) {
                List<Pair<androidx.camera.a.a.e, Executor>> list = this.h;
                if (list == null) {
                    return;
                }
                Iterator<Pair<androidx.camera.a.a.e, Executor>> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().first == eVar) {
                        it.remove();
                    }
                }
                return;
            }
            dVar.a(eVar);
        }
    }

    @Override // androidx.camera.a.a.o
    public at i() {
        return this.i;
    }

    static class a<T> extends androidx.lifecycle.u<T> {
        private LiveData<T> e;
        private T f;

        a(T t) {
            this.f = t;
        }

        /* JADX WARN: Multi-variable type inference failed */
        void a(LiveData<T> liveData) {
            LiveData<T> liveData2 = this.e;
            if (liveData2 != null) {
                super.b((LiveData) liveData2);
            }
            this.e = liveData;
            super.a(liveData, new androidx.lifecycle.x() { // from class: androidx.camera.camera2.b.-$$Lambda$LBHOqu7RGbO8zo9YvjjZuLmyjPE
                @Override // androidx.lifecycle.x
                public final void onChanged(Object obj) {
                    this.f$0.b(obj);
                }
            });
        }

        @Override // androidx.lifecycle.u
        public <S> void a(LiveData<S> liveData, androidx.lifecycle.x<? super S> xVar) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.lifecycle.LiveData
        public T a() {
            LiveData<T> liveData = this.e;
            return liveData == null ? this.f : liveData.a();
        }
    }
}
