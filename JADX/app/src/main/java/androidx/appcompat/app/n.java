package androidx.appcompat.app;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static n f285a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f286b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LocationManager f287c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f288d = new a();

    static n a(Context context) {
        if (f285a == null) {
            Context applicationContext = context.getApplicationContext();
            f285a = new n(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f285a;
    }

    n(Context context, LocationManager locationManager) {
        this.f286b = context;
        this.f287c = locationManager;
    }

    boolean a() {
        a aVar = this.f288d;
        if (c()) {
            return aVar.f289a;
        }
        Location locationB = b();
        if (locationB != null) {
            a(locationB);
            return aVar.f289a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i = Calendar.getInstance().get(11);
        return i < 6 || i >= 22;
    }

    private Location b() {
        Location locationA = androidx.core.content.b.a(this.f286b, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? a("network") : null;
        Location locationA2 = androidx.core.content.b.a(this.f286b, "android.permission.ACCESS_FINE_LOCATION") == 0 ? a("gps") : null;
        return (locationA2 == null || locationA == null) ? locationA2 != null ? locationA2 : locationA : locationA2.getTime() > locationA.getTime() ? locationA2 : locationA;
    }

    private Location a(String str) {
        try {
            if (this.f287c.isProviderEnabled(str)) {
                return this.f287c.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e) {
            Log.d("TwilightManager", "Failed to get last known location", e);
            return null;
        }
    }

    private boolean c() {
        return this.f288d.f > System.currentTimeMillis();
    }

    private void a(Location location) {
        long j;
        a aVar = this.f288d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        m mVarA = m.a();
        mVarA.a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        long j2 = mVarA.f282a;
        mVarA.a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z = mVarA.f284c == 1;
        long j3 = mVarA.f283b;
        long j4 = mVarA.f282a;
        boolean z2 = z;
        mVarA.a(86400000 + jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        long j5 = mVarA.f283b;
        if (j3 == -1 || j4 == -1) {
            j = 43200000 + jCurrentTimeMillis;
        } else {
            j = (jCurrentTimeMillis > j4 ? 0 + j5 : jCurrentTimeMillis > j3 ? 0 + j4 : 0 + j3) + 60000;
        }
        aVar.f289a = z2;
        aVar.f290b = j2;
        aVar.f291c = j3;
        aVar.f292d = j4;
        aVar.e = j5;
        aVar.f = j;
    }

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f291c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f292d;
        long e;
        long f;

        a() {
        }
    }
}
