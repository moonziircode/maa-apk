package androidx.camera.a.a.a;

import android.os.Build;
import android.util.Pair;
import androidx.camera.a.a.h;
import androidx.camera.a.ai;
import com.karumi.dexter.BuildConfig;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String[] f913a = {BuildConfig.FLAVOR, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE", "IFD"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final g[] f914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final g[][] f915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final HashSet<String> f916d;
    private static final g[] e;
    private static final g[] f;
    private static final g[] g;
    private static final g[] h;
    private final List<Map<String, d>> i;
    private final ByteOrder j;

    public enum b {
        AUTO,
        MANUAL
    }

    static {
        g[] gVarArr = {new g("ImageWidth", 256, 3, 4), new g("ImageLength", 257, 3, 4), new g("Make", 271, 2), new g("Model", 272, 2), new g("Orientation", 274, 3), new g("XResolution", 282, 5), new g("YResolution", 283, 5), new g("ResolutionUnit", 296, 3), new g("Software", 305, 2), new g("DateTime", 306, 2), new g("YCbCrPositioning", 531, 3), new g("SubIFDPointer", 330, 4), new g("ExifIFDPointer", 34665, 4), new g("GPSInfoIFDPointer", 34853, 4)};
        e = gVarArr;
        g[] gVarArr2 = {new g("ExposureTime", 33434, 5), new g("FNumber", 33437, 5), new g("ExposureProgram", 34850, 3), new g("PhotographicSensitivity", 34855, 3), new g("SensitivityType", 34864, 3), new g("ExifVersion", 36864, 2), new g("DateTimeOriginal", 36867, 2), new g("DateTimeDigitized", 36868, 2), new g("ComponentsConfiguration", 37121, 7), new g("ShutterSpeedValue", 37377, 10), new g("ApertureValue", 37378, 5), new g("BrightnessValue", 37379, 10), new g("ExposureBiasValue", 37380, 10), new g("MaxApertureValue", 37381, 5), new g("MeteringMode", 37383, 3), new g("LightSource", 37384, 3), new g("Flash", 37385, 3), new g("FocalLength", 37386, 5), new g("SubSecTime", 37520, 2), new g("SubSecTimeOriginal", 37521, 2), new g("SubSecTimeDigitized", 37522, 2), new g("FlashpixVersion", 40960, 7), new g("ColorSpace", 40961, 3), new g("PixelXDimension", 40962, 3, 4), new g("PixelYDimension", 40963, 3, 4), new g("InteroperabilityIFDPointer", 40965, 4), new g("FocalPlaneResolutionUnit", 41488, 3), new g("SensingMethod", 41495, 3), new g("FileSource", 41728, 7), new g("SceneType", 41729, 7), new g("CustomRendered", 41985, 3), new g("ExposureMode", 41986, 3), new g("WhiteBalance", 41987, 3), new g("SceneCaptureType", 41990, 3), new g("Contrast", 41992, 3), new g("Saturation", 41993, 3), new g("Sharpness", 41994, 3)};
        f = gVarArr2;
        g[] gVarArr3 = {new g("GPSVersionID", 0, 1), new g("GPSLatitudeRef", 1, 2), new g("GPSLatitude", 2, 5, 10), new g("GPSLongitudeRef", 3, 2), new g("GPSLongitude", 4, 5, 10), new g("GPSAltitudeRef", 5, 1), new g("GPSAltitude", 6, 5), new g("GPSTimeStamp", 7, 5), new g("GPSSpeedRef", 12, 2), new g("GPSTrackRef", 14, 2), new g("GPSImgDirectionRef", 16, 2), new g("GPSDestBearingRef", 23, 2), new g("GPSDestDistanceRef", 25, 2)};
        g = gVarArr3;
        f914b = new g[]{new g("SubIFDPointer", 330, 4), new g("ExifIFDPointer", 34665, 4), new g("GPSInfoIFDPointer", 34853, 4), new g("InteroperabilityIFDPointer", 40965, 4)};
        g[] gVarArr4 = {new g("InteroperabilityIndex", 1, 2)};
        h = gVarArr4;
        f915c = new g[][]{gVarArr, gVarArr2, gVarArr3, gVarArr4};
        f916d = new HashSet<>(Arrays.asList("FNumber", "ExposureTime", "GPSTimeStamp"));
    }

    e(ByteOrder byteOrder, List<Map<String, d>> list) {
        androidx.core.f.f.a(list.size() == f915c.length, "Malformed attributes list. Number of IFDs mismatch.");
        this.j = byteOrder;
        this.i = list;
    }

    public ByteOrder a() {
        return this.j;
    }

    Map<String, d> a(int i) {
        androidx.core.f.f.a(i, 0, f915c.length, "Invalid IFD index: " + i + ". Index should be between [0, EXIF_TAGS.length] ");
        return this.i.get(i);
    }

    public static a b() {
        return new a(ByteOrder.BIG_ENDIAN).a("Orientation", String.valueOf(1)).a("XResolution", "72/1").a("YResolution", "72/1").a("ResolutionUnit", String.valueOf(2)).a("YCbCrPositioning", String.valueOf(1)).a("Make", Build.MANUFACTURER).a("Model", Build.MODEL);
    }

    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final List<Map<String, d>> f922b = Collections.list(new Enumeration<Map<String, d>>() { // from class: androidx.camera.a.a.a.e.a.2

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f924a = 0;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f924a < e.f915c.length;
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Map<String, d> nextElement() {
                this.f924a++;
                return new HashMap();
            }
        });
        private final ByteOrder f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final Pattern f920c = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final Pattern f921d = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
        private static final Pattern e = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final List<HashMap<String, g>> f919a = Collections.list(new Enumeration<HashMap<String, g>>() { // from class: androidx.camera.a.a.a.e.a.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f923a = 0;

            @Override // java.util.Enumeration
            public boolean hasMoreElements() {
                return this.f923a < e.f915c.length;
            }

            @Override // java.util.Enumeration
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public HashMap<String, g> nextElement() {
                HashMap<String, g> map = new HashMap<>();
                for (g gVar : e.f915c[this.f923a]) {
                    map.put(gVar.f936b, gVar);
                }
                this.f923a++;
                return map;
            }
        });

        a(ByteOrder byteOrder) {
            this.f = byteOrder;
        }

        public a a(int i) {
            return a("ImageWidth", String.valueOf(i));
        }

        public a b(int i) {
            return a("ImageLength", String.valueOf(i));
        }

        public a c(int i) {
            int i2;
            if (i == 0) {
                i2 = 1;
            } else if (i == 90) {
                i2 = 6;
            } else if (i == 180) {
                i2 = 3;
            } else if (i != 270) {
                ai.c("ExifData", "Unexpected orientation value: " + i + ". Must be one of 0, 90, 180, 270.");
                i2 = 0;
            } else {
                i2 = 8;
            }
            return a("Orientation", String.valueOf(i2));
        }

        public a a(h.e eVar) {
            int i;
            if (eVar == h.e.UNKNOWN) {
                return this;
            }
            int i2 = AnonymousClass1.f917a[eVar.ordinal()];
            if (i2 == 1) {
                i = 0;
            } else if (i2 == 2) {
                i = 32;
            } else {
                if (i2 != 3) {
                    ai.c("ExifData", "Unknown flash state: " + eVar);
                    return this;
                }
                i = 1;
            }
            if ((i & 1) == 1) {
                a("LightSource", String.valueOf(4));
            }
            return a("Flash", String.valueOf(i));
        }

        public a a(long j) {
            return a("ExposureTime", String.valueOf(j / TimeUnit.SECONDS.toNanos(1L)));
        }

        public a a(float f) {
            return a("FNumber", String.valueOf(f));
        }

        public a d(int i) {
            return a("SensitivityType", String.valueOf(3)).a("PhotographicSensitivity", String.valueOf(Math.min(65535, i)));
        }

        public a b(float f) {
            return a("FocalLength", new h((long) (f * 1000.0f), 1000L).toString());
        }

        public a a(b bVar) {
            String strValueOf;
            int i = AnonymousClass1.f918b[bVar.ordinal()];
            if (i == 1) {
                strValueOf = String.valueOf(0);
            } else {
                strValueOf = i != 2 ? null : String.valueOf(1);
            }
            return a("WhiteBalance", strValueOf);
        }

        public a a(String str, String str2) {
            b(str, str2, this.f922b);
            return this;
        }

        private void a(String str, String str2, List<Map<String, d>> list) {
            Iterator<Map<String, d>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().containsKey(str)) {
                    return;
                }
            }
            b(str, str2, list);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
            	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
            	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
            	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
            */
        private void b(java.lang.String r18, java.lang.String r19, java.util.List<java.util.Map<java.lang.String, androidx.camera.a.a.a.d>> r20) {
            /*
                Method dump skipped, instruction units count: 780
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.camera.a.a.a.e.a.b(java.lang.String, java.lang.String, java.util.List):void");
        }

        public e a() {
            ArrayList list = Collections.list(new Enumeration<Map<String, d>>() { // from class: androidx.camera.a.a.a.e.a.3

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final Enumeration<Map<String, d>> f926a;

                {
                    this.f926a = Collections.enumeration(a.this.f922b);
                }

                @Override // java.util.Enumeration
                public boolean hasMoreElements() {
                    return this.f926a.hasMoreElements();
                }

                @Override // java.util.Enumeration
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Map<String, d> nextElement() {
                    return new HashMap(this.f926a.nextElement());
                }
            });
            if (!list.get(1).isEmpty()) {
                a("ExposureProgram", String.valueOf(0), list);
                a("ExifVersion", "0230", list);
                a("ComponentsConfiguration", "1,2,3,0", list);
                a("MeteringMode", String.valueOf(0), list);
                a("LightSource", String.valueOf(0), list);
                a("FlashpixVersion", "0100", list);
                a("FocalPlaneResolutionUnit", String.valueOf(2), list);
                a("FileSource", String.valueOf(3), list);
                a("SceneType", String.valueOf(1), list);
                a("CustomRendered", String.valueOf(0), list);
                a("SceneCaptureType", String.valueOf(0), list);
                a("Contrast", String.valueOf(0), list);
                a("Saturation", String.valueOf(0), list);
                a("Sharpness", String.valueOf(0), list);
            }
            if (!list.get(2).isEmpty()) {
                a("GPSVersionID", "2300", list);
                a("GPSSpeedRef", "K", list);
                a("GPSTrackRef", "T", list);
                a("GPSImgDirectionRef", "T", list);
                a("GPSDestBearingRef", "T", list);
                a("GPSDestDistanceRef", "K", list);
            }
            return new e(this.f, list);
        }

        private static Pair<Integer, Integer> a(String str) {
            if (str.contains(",")) {
                String[] strArrSplit = str.split(",", -1);
                Pair<Integer, Integer> pairA = a(strArrSplit[0]);
                if (((Integer) pairA.first).intValue() == 2) {
                    return pairA;
                }
                for (int i = 1; i < strArrSplit.length; i++) {
                    Pair<Integer, Integer> pairA2 = a(strArrSplit[i]);
                    int iIntValue = (((Integer) pairA2.first).equals(pairA.first) || ((Integer) pairA2.second).equals(pairA.first)) ? ((Integer) pairA.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairA.second).intValue() == -1 || !(((Integer) pairA2.first).equals(pairA.second) || ((Integer) pairA2.second).equals(pairA.second))) ? -1 : ((Integer) pairA.second).intValue();
                    if (iIntValue == -1 && iIntValue2 == -1) {
                        return new Pair<>(2, -1);
                    }
                    if (iIntValue == -1) {
                        pairA = new Pair<>(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairA = new Pair<>(Integer.valueOf(iIntValue), -1);
                    }
                }
                return pairA;
            }
            if (str.contains("/")) {
                String[] strArrSplit2 = str.split("/", -1);
                if (strArrSplit2.length == 2) {
                    try {
                        long j = (long) Double.parseDouble(strArrSplit2[0]);
                        long j2 = (long) Double.parseDouble(strArrSplit2[1]);
                        if (j >= 0 && j2 >= 0) {
                            if (j <= 2147483647L && j2 <= 2147483647L) {
                                return new Pair<>(10, 5);
                            }
                            return new Pair<>(5, -1);
                        }
                        return new Pair<>(10, -1);
                    } catch (NumberFormatException unused) {
                    }
                }
                return new Pair<>(2, -1);
            }
            try {
                try {
                    long j3 = Long.parseLong(str);
                    if (j3 >= 0 && j3 <= 65535) {
                        return new Pair<>(3, 4);
                    }
                    if (j3 < 0) {
                        return new Pair<>(9, -1);
                    }
                    return new Pair<>(4, -1);
                } catch (NumberFormatException unused2) {
                    Double.parseDouble(str);
                    return new Pair<>(12, -1);
                }
            } catch (NumberFormatException unused3) {
                return new Pair<>(2, -1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.camera.a.a.a.e$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f918b;

        static {
            int[] iArr = new int[b.values().length];
            f918b = iArr;
            try {
                iArr[b.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f918b[b.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[h.e.values().length];
            f917a = iArr2;
            try {
                iArr2[h.e.READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f917a[h.e.NONE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f917a[h.e.FIRED.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
