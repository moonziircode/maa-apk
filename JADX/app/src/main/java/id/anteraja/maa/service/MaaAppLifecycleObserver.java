package id.anteraja.maa.service;

import androidx.lifecycle.i;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/service/MaaAppLifecycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "()V", "onEnterBackground", BuildConfig.FLAVOR, "onEnterForeground", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaAppLifecycleObserver implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16865a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f16866b;

    @y(a = i.a.ON_START)
    public final void onEnterForeground() {
        com.d.a.a.a.b("IN_BACKGROUND", false);
    }

    @y(a = i.a.ON_STOP)
    public final void onEnterBackground() {
        com.d.a.a.a.b("IN_BACKGROUND", true);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/service/MaaAppLifecycleObserver$Companion;", BuildConfig.FLAVOR, "()V", "TAG", BuildConfig.FLAVOR, "getTAG", "()Ljava/lang/String;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    static {
        String name = MaaAppLifecycleObserver.class.getName();
        j.a((Object) name, "MaaAppLifecycleObserver::class.java.name");
        f16866b = name;
    }
}
