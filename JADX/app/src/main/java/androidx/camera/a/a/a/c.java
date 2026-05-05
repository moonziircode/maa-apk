package androidx.camera.a.a.a;

import android.location.Location;
import androidx.camera.a.ai;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f904a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f905b = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.a.a.a.c.1
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f906c = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.a.a.a.c.2
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("HH:mm:ss", Locale.US);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final ThreadLocal<SimpleDateFormat> f907d = new ThreadLocal<SimpleDateFormat>() { // from class: androidx.camera.a.a.a.c.3
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public SimpleDateFormat initialValue() {
            return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
        }
    };
    private final androidx.f.a.a e;
    private boolean f = false;

    private c(androidx.f.a.a aVar) {
        this.e = aVar;
    }

    public static c a(File file) throws IOException {
        return a(file.toString());
    }

    public static c a(String str) throws IOException {
        return new c(new androidx.f.a.a(str));
    }

    public static c a(InputStream inputStream) throws IOException {
        return new c(new androidx.f.a.a(inputStream));
    }

    private static String a(long j) {
        return f907d.get().format(new Date(j));
    }

    private static Date b(String str) throws ParseException {
        return f907d.get().parse(str);
    }

    private static Date c(String str) throws ParseException {
        return f905b.get().parse(str);
    }

    private static Date d(String str) throws ParseException {
        return f906c.get().parse(str);
    }

    public void a() throws Throwable {
        if (!this.f) {
            n();
        }
        this.e.a();
    }

    public String toString() {
        return String.format(Locale.ENGLISH, "Exif{width=%s, height=%s, rotation=%d, isFlippedVertically=%s, isFlippedHorizontally=%s, location=%s, timestamp=%s, description=%s}", Integer.valueOf(c()), Integer.valueOf(d()), Integer.valueOf(f()), Boolean.valueOf(g()), Boolean.valueOf(h()), j(), Long.valueOf(i()), e());
    }

    public int b() {
        return this.e.a("Orientation", 0);
    }

    public void a(int i) {
        this.e.a("Orientation", String.valueOf(i));
    }

    public int c() {
        return this.e.a("ImageWidth", 0);
    }

    public int d() {
        return this.e.a("ImageLength", 0);
    }

    public String e() {
        return this.e.a("ImageDescription");
    }

    public int f() {
        switch (b()) {
            case 3:
            case 4:
                return 180;
            case 5:
                return 270;
            case 6:
            case 7:
                return 90;
            case 8:
                return 270;
            default:
                return 0;
        }
    }

    public boolean g() {
        int iB = b();
        return iB == 4 || iB == 5 || iB == 7;
    }

    public boolean h() {
        return b() == 2;
    }

    private void n() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = a(jCurrentTimeMillis);
        this.e.a("DateTime", strA);
        try {
            this.e.a("SubSecTime", Long.toString(jCurrentTimeMillis - b(strA).getTime()));
        } catch (ParseException unused) {
        }
    }

    public long i() {
        long jE = e(this.e.a("DateTimeOriginal"));
        if (jE == -1) {
            return -1L;
        }
        String strA = this.e.a("SubSecTimeOriginal");
        if (strA == null) {
            return jE;
        }
        try {
            long j = Long.parseLong(strA);
            while (j > 1000) {
                j /= 10;
            }
            return jE + j;
        } catch (NumberFormatException unused) {
            return jE;
        }
    }

    public Location j() {
        double dA;
        String strA = this.e.a("GPSProcessingMethod");
        double[] dArrD = this.e.d();
        double dA2 = this.e.a(0.0d);
        double dA3 = this.e.a("GPSSpeed", 0.0d);
        String strA2 = this.e.a("GPSSpeedRef");
        if (strA2 == null) {
            strA2 = "K";
        }
        long jA = a(this.e.a("GPSDateStamp"), this.e.a("GPSTimeStamp"));
        if (dArrD == null) {
            return null;
        }
        if (strA == null) {
            strA = f904a;
        }
        Location location = new Location(strA);
        location.setLatitude(dArrD[0]);
        location.setLongitude(dArrD[1]);
        if (dA2 != 0.0d) {
            location.setAltitude(dA2);
        }
        if (dA3 != 0.0d) {
            byte b2 = -1;
            int iHashCode = strA2.hashCode();
            if (iHashCode != 75) {
                if (iHashCode != 77) {
                    if (iHashCode == 78 && strA2.equals("N")) {
                        b2 = 1;
                    }
                } else if (strA2.equals("M")) {
                    b2 = 0;
                }
            } else if (strA2.equals("K")) {
                b2 = 2;
            }
            if (b2 == 0) {
                dA = a.b(dA3).a();
            } else if (b2 == 1) {
                dA = a.c(dA3).a();
            } else {
                dA = a.a(dA3).a();
            }
            location.setSpeed((float) dA);
        }
        if (jA != -1) {
            location.setTime(jA);
        }
        return location;
    }

    public void b(int i) {
        if (i % 90 != 0) {
            ai.c(f904a, String.format(Locale.US, "Can only rotate in right angles (eg. 0, 90, 180, 270). %d is unsupported.", Integer.valueOf(i)));
            this.e.a("Orientation", String.valueOf(0));
            return;
        }
        int i2 = i % 360;
        int iB = b();
        while (i2 < 0) {
            i2 += 90;
            switch (iB) {
                case 2:
                    iB = 5;
                    break;
                case 3:
                case 8:
                    iB = 6;
                    break;
                case 4:
                    iB = 7;
                    break;
                case 5:
                    iB = 4;
                    break;
                case 6:
                    iB = 1;
                    break;
                case 7:
                    iB = 2;
                    break;
                default:
                    iB = 8;
                    break;
            }
        }
        while (i2 > 0) {
            i2 -= 90;
            switch (iB) {
                case 2:
                    iB = 7;
                    break;
                case 3:
                    iB = 8;
                    break;
                case 4:
                    iB = 5;
                    break;
                case 5:
                    iB = 2;
                    break;
                case 6:
                    iB = 3;
                    break;
                case 7:
                    iB = 4;
                    break;
                case 8:
                    iB = 1;
                    break;
                default:
                    iB = 6;
                    break;
            }
        }
        this.e.a("Orientation", String.valueOf(iB));
    }

    public void k() {
        int i;
        switch (b()) {
            case 2:
                i = 3;
                break;
            case 3:
                i = 2;
                break;
            case 4:
                i = 1;
                break;
            case 5:
                i = 8;
                break;
            case 6:
                i = 7;
                break;
            case 7:
                i = 6;
                break;
            case 8:
                i = 5;
                break;
            default:
                i = 4;
                break;
        }
        this.e.a("Orientation", String.valueOf(i));
    }

    public void l() {
        int i;
        switch (b()) {
            case 2:
                i = 1;
                break;
            case 3:
                i = 4;
                break;
            case 4:
                i = 3;
                break;
            case 5:
                i = 6;
                break;
            case 6:
                i = 5;
                break;
            case 7:
                i = 8;
                break;
            case 8:
                i = 7;
                break;
            default:
                i = 2;
                break;
        }
        this.e.a("Orientation", String.valueOf(i));
    }

    public void m() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strA = a(jCurrentTimeMillis);
        this.e.a("DateTimeOriginal", strA);
        this.e.a("DateTimeDigitized", strA);
        try {
            String string = Long.toString(jCurrentTimeMillis - b(strA).getTime());
            this.e.a("SubSecTimeOriginal", string);
            this.e.a("SubSecTimeDigitized", string);
        } catch (ParseException unused) {
        }
        this.f = false;
    }

    public void a(Location location) {
        this.e.a(location);
    }

    private long a(String str, String str2) {
        if (str == null && str2 == null) {
            return -1L;
        }
        if (str2 == null) {
            try {
                return c(str).getTime();
            } catch (ParseException unused) {
                return -1L;
            }
        }
        if (str == null) {
            try {
                return d(str2).getTime();
            } catch (ParseException unused2) {
                return -1L;
            }
        }
        return e(str + " " + str2);
    }

    private long e(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return b(str).getTime();
        } catch (ParseException unused) {
            return -1L;
        }
    }

    private static final class a {
        static C0023a a(double d2) {
            return new C0023a(d2 * 0.621371d);
        }

        static C0023a b(double d2) {
            return new C0023a(d2);
        }

        static C0023a c(double d2) {
            return new C0023a(d2 * 1.15078d);
        }

        /* JADX INFO: renamed from: androidx.camera.a.a.a.c$a$a, reason: collision with other inner class name */
        static final class C0023a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final double f908a;

            C0023a(double d2) {
                this.f908a = d2;
            }

            double a() {
                return this.f908a / 2.23694d;
            }
        }
    }
}
