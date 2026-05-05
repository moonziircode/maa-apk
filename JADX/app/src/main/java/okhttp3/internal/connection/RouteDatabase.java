package okhttp3.internal.connection;

import com.karumi.dexter.BuildConfig;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import okhttp3.Route;

/* JADX INFO: renamed from: okhttp3.internal.d.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0005J\u000e\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lokhttp3/internal/connection/RouteDatabase;", BuildConfig.FLAVOR, "()V", "failedRoutes", BuildConfig.FLAVOR, "Lokhttp3/Route;", "connected", BuildConfig.FLAVOR, "route", "failed", "failedRoute", "shouldPostpone", BuildConfig.FLAVOR, "okhttp"}, k = 1, mv = {1, 4, 0})
public final class RouteDatabase {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<Route> f17884a = new LinkedHashSet();

    public final synchronized void a(Route route) {
        j.d(route, "failedRoute");
        this.f17884a.add(route);
    }

    public final synchronized void b(Route route) {
        j.d(route, "route");
        this.f17884a.remove(route);
    }

    public final synchronized boolean c(Route route) {
        j.d(route, "route");
        return this.f17884a.contains(route);
    }
}
