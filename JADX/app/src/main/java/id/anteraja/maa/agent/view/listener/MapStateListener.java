package id.anteraja.maa.agent.view.listener;

import android.app.Activity;
import com.google.android.gms.maps.c;
import com.google.android.gms.maps.model.CameraPosition;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.utils.TouchableWrapper;
import id.anteraja.maa.agent.view.ui.TouchableMapFragment;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.b.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b&\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u0010\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0011H&J\b\u0010\u0013\u001a\u00020\u0011H&J\b\u0010\u0014\u001a\u00020\u0011H&J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0011H\u0002J\u0006\u0010\u0017\u001a\u00020\u0011J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\u0006\u0010\u0019\u001a\u00020\u0011J\b\u0010\u001a\u001a\u00020\u0011H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lid/anteraja/maa/agent/view/listener/MapStateListener;", BuildConfig.FLAVOR, "mMap", "Lcom/google/android/gms/maps/GoogleMap;", "touchableMapFragment", "Lid/anteraja/maa/agent/view/ui/TouchableMapFragment;", "mActivity", "Landroid/app/Activity;", "(Lcom/google/android/gms/maps/GoogleMap;Lid/anteraja/maa/agent/view/ui/TouchableMapFragment;Landroid/app/Activity;)V", "mLastPosition", "Lcom/google/android/gms/maps/model/CameraPosition;", "mMapSettled", BuildConfig.FLAVOR, "mMapTouched", "mTimer", "Ljava/util/Timer;", "onMapReleased", BuildConfig.FLAVOR, "onMapSettled", "onMapTouched", "onMapUnsettled", "releaseMap", "runSettleTimer", "settleMap", "touchMap", "unsettleMap", "updateLastPosition", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public abstract class MapStateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f13224a = new a(null);
    private static final long h = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f13225b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13226c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Timer f13227d;
    private CameraPosition e;
    private final com.google.android.gms.maps.c f;
    private final Activity g;

    public abstract void c();

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public MapStateListener(com.google.android.gms.maps.c cVar, TouchableMapFragment touchableMapFragment, Activity activity) {
        j.c(cVar, "mMap");
        j.c(touchableMapFragment, "touchableMapFragment");
        j.c(activity, "mActivity");
        this.f = cVar;
        this.g = activity;
        cVar.a(new c.b() { // from class: id.anteraja.maa.agent.view.b.a.1
            @Override // com.google.android.gms.maps.c.b
            public final void a(CameraPosition cameraPosition) {
                MapStateListener.this.a();
                if (MapStateListener.this.f13225b) {
                    return;
                }
                MapStateListener.this.h();
            }
        });
        touchableMapFragment.a(new TouchableWrapper.a() { // from class: id.anteraja.maa.agent.view.b.a.2
            @Override // id.anteraja.maa.agent.utils.TouchableWrapper.a
            public void a() {
                MapStateListener.this.j();
                MapStateListener.this.a();
            }

            @Override // id.anteraja.maa.agent.utils.TouchableWrapper.a
            public void b() {
                MapStateListener.this.i();
                MapStateListener.this.h();
            }
        });
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.b.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            MapStateListener mapStateListener = MapStateListener.this;
            mapStateListener.e = mapStateListener.f.a();
        }
    }

    private final void g() {
        this.g.runOnUiThread(new c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        g();
        Timer timer = this.f13227d;
        if (timer != null) {
            if (timer == null) {
                j.a();
            }
            timer.cancel();
            Timer timer2 = this.f13227d;
            if (timer2 == null) {
                j.a();
            }
            timer2.purge();
        }
        Timer timer3 = new Timer("schedule", true);
        this.f13227d = timer3;
        if (timer3 == null) {
            j.a();
        }
        timer3.schedule(new b(), h);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.b.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/listener/MapStateListener$runSettleTimer$1", "Ljava/util/TimerTask;", "run", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b extends TimerTask {
        b() {
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.b.a$b$a */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
        static final class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (j.a(MapStateListener.this.f.a(), MapStateListener.this.e)) {
                    MapStateListener.this.b();
                }
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            MapStateListener.this.g.runOnUiThread(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final synchronized void i() {
        if (this.f13225b) {
            this.f13225b = false;
            d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        if (this.f13225b) {
            return;
        }
        Timer timer = this.f13227d;
        if (timer != null) {
            if (timer == null) {
                j.a();
            }
            timer.cancel();
            Timer timer2 = this.f13227d;
            if (timer2 == null) {
                j.a();
            }
            timer2.purge();
        }
        this.f13225b = true;
        c();
    }

    public final void a() {
        if (this.f13226c) {
            Timer timer = this.f13227d;
            if (timer != null) {
                if (timer == null) {
                    j.a();
                }
                timer.cancel();
                Timer timer2 = this.f13227d;
                if (timer2 == null) {
                    j.a();
                }
                timer2.purge();
            }
            this.f13226c = false;
            this.e = (CameraPosition) null;
            e();
        }
    }

    public final void b() {
        if (this.f13226c) {
            return;
        }
        this.f13226c = true;
        f();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.b.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/listener/MapStateListener$Companion;", BuildConfig.FLAVOR, "()V", "SETTLE_TIME", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }
}
