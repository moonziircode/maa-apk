package androidx.f.a;

import android.content.res.AssetManager;
import android.location.Location;
import android.util.Log;
import android.util.Pair;
import com.karumi.dexter.BuildConfig;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final d A;
    private static final d B;
    private static final HashMap<Integer, d>[] C;
    private static final HashMap<String, d>[] D;
    private static final HashSet<String> E;
    private static final HashMap<Integer, Integer> F;
    private static final Pattern X;
    private static final Pattern Y;
    static final d[][] h;
    static final Charset i;
    static final byte[] j;
    private static SimpleDateFormat o;
    private static final d[] p;
    private static final d[] q;
    private static final d[] r;
    private static final d[] s;
    private static final d[] t;
    private static final d u;
    private static final d[] v;
    private static final d[] w;
    private static final d[] x;
    private static final d[] y;
    private static final d[] z;
    private final String G;
    private final AssetManager.AssetInputStream H;
    private int I;
    private final HashMap<String, c>[] J;
    private Set<Integer> K;
    private ByteOrder L;
    private boolean M;
    private int N;
    private int O;
    private byte[] P;
    private int Q;
    private int R;
    private int S;
    private int T;
    private int U;
    private int V;
    private boolean W;
    private static final List<Integer> k = Arrays.asList(1, 6, 3, 8);
    private static final List<Integer> l = Arrays.asList(2, 7, 4, 5);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f2253a = {8, 8, 8};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f2254b = {4};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f2255c = {8};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final byte[] f2256d = {-1, -40, -1};
    private static final byte[] m = {79, 76, 89, 77, 80, 0};
    private static final byte[] n = {79, 76, 89, 77, 80, 85, 83, 0, 73, 73};
    static final String[] e = {BuildConfig.FLAVOR, "BYTE", "STRING", "USHORT", "ULONG", "URATIONAL", "SBYTE", "UNDEFINED", "SSHORT", "SLONG", "SRATIONAL", "SINGLE", "DOUBLE"};
    static final int[] f = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8, 1};
    static final byte[] g = {65, 83, 67, 73, 73, 0, 0, 0};

    static {
        d[] dVarArr = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ImageWidth", 256, 3, 4), new d("ImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("SensorTopBorder", 4, 4), new d("SensorLeftBorder", 5, 4), new d("SensorBottomBorder", 6, 4), new d("SensorRightBorder", 7, 4), new d("ISO", 23, 3), new d("JpgFromRaw", 46, 7)};
        p = dVarArr;
        d[] dVarArr2 = {new d("ExposureTime", 33434, 5), new d("FNumber", 33437, 5), new d("ExposureProgram", 34850, 3), new d("SpectralSensitivity", 34852, 2), new d("PhotographicSensitivity", 34855, 3), new d("OECF", 34856, 7), new d("ExifVersion", 36864, 2), new d("DateTimeOriginal", 36867, 2), new d("DateTimeDigitized", 36868, 2), new d("ComponentsConfiguration", 37121, 7), new d("CompressedBitsPerPixel", 37122, 5), new d("ShutterSpeedValue", 37377, 10), new d("ApertureValue", 37378, 5), new d("BrightnessValue", 37379, 10), new d("ExposureBiasValue", 37380, 10), new d("MaxApertureValue", 37381, 5), new d("SubjectDistance", 37382, 5), new d("MeteringMode", 37383, 3), new d("LightSource", 37384, 3), new d("Flash", 37385, 3), new d("FocalLength", 37386, 5), new d("SubjectArea", 37396, 3), new d("MakerNote", 37500, 7), new d("UserComment", 37510, 7), new d("SubSecTime", 37520, 2), new d("SubSecTimeOriginal", 37521, 2), new d("SubSecTimeDigitized", 37522, 2), new d("FlashpixVersion", 40960, 7), new d("ColorSpace", 40961, 3), new d("PixelXDimension", 40962, 3, 4), new d("PixelYDimension", 40963, 3, 4), new d("RelatedSoundFile", 40964, 2), new d("InteroperabilityIFDPointer", 40965, 4), new d("FlashEnergy", 41483, 5), new d("SpatialFrequencyResponse", 41484, 7), new d("FocalPlaneXResolution", 41486, 5), new d("FocalPlaneYResolution", 41487, 5), new d("FocalPlaneResolutionUnit", 41488, 3), new d("SubjectLocation", 41492, 3), new d("ExposureIndex", 41493, 5), new d("SensingMethod", 41495, 3), new d("FileSource", 41728, 7), new d("SceneType", 41729, 7), new d("CFAPattern", 41730, 7), new d("CustomRendered", 41985, 3), new d("ExposureMode", 41986, 3), new d("WhiteBalance", 41987, 3), new d("DigitalZoomRatio", 41988, 5), new d("FocalLengthIn35mmFilm", 41989, 3), new d("SceneCaptureType", 41990, 3), new d("GainControl", 41991, 3), new d("Contrast", 41992, 3), new d("Saturation", 41993, 3), new d("Sharpness", 41994, 3), new d("DeviceSettingDescription", 41995, 7), new d("SubjectDistanceRange", 41996, 3), new d("ImageUniqueID", 42016, 2), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        q = dVarArr2;
        d[] dVarArr3 = {new d("GPSVersionID", 0, 1), new d("GPSLatitudeRef", 1, 2), new d("GPSLatitude", 2, 5), new d("GPSLongitudeRef", 3, 2), new d("GPSLongitude", 4, 5), new d("GPSAltitudeRef", 5, 1), new d("GPSAltitude", 6, 5), new d("GPSTimeStamp", 7, 5), new d("GPSSatellites", 8, 2), new d("GPSStatus", 9, 2), new d("GPSMeasureMode", 10, 2), new d("GPSDOP", 11, 5), new d("GPSSpeedRef", 12, 2), new d("GPSSpeed", 13, 5), new d("GPSTrackRef", 14, 2), new d("GPSTrack", 15, 5), new d("GPSImgDirectionRef", 16, 2), new d("GPSImgDirection", 17, 5), new d("GPSMapDatum", 18, 2), new d("GPSDestLatitudeRef", 19, 2), new d("GPSDestLatitude", 20, 5), new d("GPSDestLongitudeRef", 21, 2), new d("GPSDestLongitude", 22, 5), new d("GPSDestBearingRef", 23, 2), new d("GPSDestBearing", 24, 5), new d("GPSDestDistanceRef", 25, 2), new d("GPSDestDistance", 26, 5), new d("GPSProcessingMethod", 27, 7), new d("GPSAreaInformation", 28, 7), new d("GPSDateStamp", 29, 2), new d("GPSDifferential", 30, 3)};
        r = dVarArr3;
        d[] dVarArr4 = {new d("InteroperabilityIndex", 1, 2)};
        s = dVarArr4;
        d[] dVarArr5 = {new d("NewSubfileType", 254, 4), new d("SubfileType", 255, 4), new d("ThumbnailImageWidth", 256, 3, 4), new d("ThumbnailImageLength", 257, 3, 4), new d("BitsPerSample", 258, 3), new d("Compression", 259, 3), new d("PhotometricInterpretation", 262, 3), new d("ImageDescription", 270, 2), new d("Make", 271, 2), new d("Model", 272, 2), new d("StripOffsets", 273, 3, 4), new d("Orientation", 274, 3), new d("SamplesPerPixel", 277, 3), new d("RowsPerStrip", 278, 3, 4), new d("StripByteCounts", 279, 3, 4), new d("XResolution", 282, 5), new d("YResolution", 283, 5), new d("PlanarConfiguration", 284, 3), new d("ResolutionUnit", 296, 3), new d("TransferFunction", 301, 3), new d("Software", 305, 2), new d("DateTime", 306, 2), new d("Artist", 315, 2), new d("WhitePoint", 318, 5), new d("PrimaryChromaticities", 319, 5), new d("SubIFDPointer", 330, 4), new d("JPEGInterchangeFormat", 513, 4), new d("JPEGInterchangeFormatLength", 514, 4), new d("YCbCrCoefficients", 529, 5), new d("YCbCrSubSampling", 530, 3), new d("YCbCrPositioning", 531, 3), new d("ReferenceBlackWhite", 532, 5), new d("Copyright", 33432, 2), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("DNGVersion", 50706, 1), new d("DefaultCropSize", 50720, 3, 4)};
        t = dVarArr5;
        u = new d("StripOffsets", 273, 3);
        d[] dVarArr6 = {new d("ThumbnailImage", 256, 7), new d("CameraSettingsIFDPointer", 8224, 4), new d("ImageProcessingIFDPointer", 8256, 4)};
        v = dVarArr6;
        d[] dVarArr7 = {new d("PreviewImageStart", 257, 4), new d("PreviewImageLength", 258, 4)};
        w = dVarArr7;
        d[] dVarArr8 = {new d("AspectFrame", 4371, 3)};
        x = dVarArr8;
        d[] dVarArr9 = {new d("ColorSpace", 55, 3)};
        y = dVarArr9;
        d[][] dVarArr10 = {dVarArr, dVarArr2, dVarArr3, dVarArr4, dVarArr5, dVarArr, dVarArr6, dVarArr7, dVarArr8, dVarArr9};
        h = dVarArr10;
        z = new d[]{new d("SubIFDPointer", 330, 4), new d("ExifIFDPointer", 34665, 4), new d("GPSInfoIFDPointer", 34853, 4), new d("InteroperabilityIFDPointer", 40965, 4), new d("CameraSettingsIFDPointer", 8224, 1), new d("ImageProcessingIFDPointer", 8256, 1)};
        A = new d("JPEGInterchangeFormat", 513, 4);
        B = new d("JPEGInterchangeFormatLength", 514, 4);
        C = new HashMap[dVarArr10.length];
        D = new HashMap[dVarArr10.length];
        E = new HashSet<>(Arrays.asList("FNumber", "DigitalZoomRatio", "ExposureTime", "SubjectDistance", "GPSTimeStamp"));
        F = new HashMap<>();
        Charset charsetForName = Charset.forName("US-ASCII");
        i = charsetForName;
        j = "Exif\u0000\u0000".getBytes(charsetForName);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
        o = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        int i2 = 0;
        while (true) {
            d[][] dVarArr11 = h;
            if (i2 < dVarArr11.length) {
                C[i2] = new HashMap<>();
                D[i2] = new HashMap<>();
                for (d dVar : dVarArr11[i2]) {
                    C[i2].put(Integer.valueOf(dVar.f2266a), dVar);
                    D[i2].put(dVar.f2267b, dVar);
                }
                i2++;
            } else {
                HashMap<Integer, Integer> map = F;
                d[] dVarArr12 = z;
                map.put(Integer.valueOf(dVarArr12[0].f2266a), 5);
                map.put(Integer.valueOf(dVarArr12[1].f2266a), 1);
                map.put(Integer.valueOf(dVarArr12[2].f2266a), 2);
                map.put(Integer.valueOf(dVarArr12[3].f2266a), 3);
                map.put(Integer.valueOf(dVarArr12[4].f2266a), 7);
                map.put(Integer.valueOf(dVarArr12[5].f2266a), 8);
                X = Pattern.compile(".*[1-9].*");
                Y = Pattern.compile("^([0-9][0-9]):([0-9][0-9]):([0-9][0-9])$");
                return;
            }
        }
    }

    private static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f2270a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2271b;

        e(double d2) {
            this((long) (d2 * 10000.0d), 10000L);
        }

        e(long j, long j2) {
            if (j2 == 0) {
                this.f2270a = 0L;
                this.f2271b = 1L;
            } else {
                this.f2270a = j;
                this.f2271b = j2;
            }
        }

        public String toString() {
            return this.f2270a + "/" + this.f2271b;
        }

        public double a() {
            return this.f2270a / this.f2271b;
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f2264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f2265c;

        c(int i, int i2, byte[] bArr) {
            this.f2263a = i;
            this.f2264b = i2;
            this.f2265c = bArr;
        }

        public static c a(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f[3] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putShort((short) i);
            }
            return new c(3, iArr.length, byteBufferWrap.array());
        }

        public static c a(int i, ByteOrder byteOrder) {
            return a(new int[]{i}, byteOrder);
        }

        public static c a(long[] jArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f[4] * jArr.length]);
            byteBufferWrap.order(byteOrder);
            for (long j : jArr) {
                byteBufferWrap.putInt((int) j);
            }
            return new c(4, jArr.length, byteBufferWrap.array());
        }

        public static c a(long j, ByteOrder byteOrder) {
            return a(new long[]{j}, byteOrder);
        }

        public static c b(int[] iArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f[9] * iArr.length]);
            byteBufferWrap.order(byteOrder);
            for (int i : iArr) {
                byteBufferWrap.putInt(i);
            }
            return new c(9, iArr.length, byteBufferWrap.array());
        }

        public static c a(String str) {
            if (str.length() == 1 && str.charAt(0) >= '0' && str.charAt(0) <= '1') {
                return new c(1, 1, new byte[]{(byte) (str.charAt(0) - '0')});
            }
            byte[] bytes = str.getBytes(a.i);
            return new c(1, bytes.length, bytes);
        }

        public static c b(String str) {
            byte[] bytes = (str + (char) 0).getBytes(a.i);
            return new c(2, bytes.length, bytes);
        }

        public static c a(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f[5] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f2270a);
                byteBufferWrap.putInt((int) eVar.f2271b);
            }
            return new c(5, eVarArr.length, byteBufferWrap.array());
        }

        public static c a(e eVar, ByteOrder byteOrder) {
            return a(new e[]{eVar}, byteOrder);
        }

        public static c b(e[] eVarArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f[10] * eVarArr.length]);
            byteBufferWrap.order(byteOrder);
            for (e eVar : eVarArr) {
                byteBufferWrap.putInt((int) eVar.f2270a);
                byteBufferWrap.putInt((int) eVar.f2271b);
            }
            return new c(10, eVarArr.length, byteBufferWrap.array());
        }

        public static c a(double[] dArr, ByteOrder byteOrder) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[a.f[12] * dArr.length]);
            byteBufferWrap.order(byteOrder);
            for (double d2 : dArr) {
                byteBufferWrap.putDouble(d2);
            }
            return new c(12, dArr.length, byteBufferWrap.array());
        }

        public String toString() {
            return "(" + a.e[this.f2263a] + ", data length:" + this.f2265c.length + ")";
        }

        /* JADX WARN: Not initialized variable reg: 3, insn: 0x01a4: MOVE (r2 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]), block:B:152:0x01a4 */
        /* JADX WARN: Removed duplicated region for block: B:169:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        java.lang.Object a(java.nio.ByteOrder r11) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 460
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.f.a.a.c.a(java.nio.ByteOrder):java.lang.Object");
        }

        public double b(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                throw new NumberFormatException("NULL can't be converted to a double value");
            }
            if (objA instanceof String) {
                return Double.parseDouble((String) objA);
            }
            if (objA instanceof long[]) {
                if (((long[]) objA).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objA instanceof int[]) {
                if (((int[]) objA).length == 1) {
                    return r5[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objA instanceof double[]) {
                double[] dArr = (double[]) objA;
                if (dArr.length == 1) {
                    return dArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objA instanceof e[]) {
                e[] eVarArr = (e[]) objA;
                if (eVarArr.length == 1) {
                    return eVarArr[0].a();
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a double value");
        }

        public int c(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                throw new NumberFormatException("NULL can't be converted to a integer value");
            }
            if (objA instanceof String) {
                return Integer.parseInt((String) objA);
            }
            if (objA instanceof long[]) {
                long[] jArr = (long[]) objA;
                if (jArr.length == 1) {
                    return (int) jArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            if (objA instanceof int[]) {
                int[] iArr = (int[]) objA;
                if (iArr.length == 1) {
                    return iArr[0];
                }
                throw new NumberFormatException("There are more than one component");
            }
            throw new NumberFormatException("Couldn't find a integer value");
        }

        public String d(ByteOrder byteOrder) throws Throwable {
            Object objA = a(byteOrder);
            if (objA == null) {
                return null;
            }
            if (objA instanceof String) {
                return (String) objA;
            }
            StringBuilder sb = new StringBuilder();
            int i = 0;
            if (objA instanceof long[]) {
                long[] jArr = (long[]) objA;
                while (i < jArr.length) {
                    sb.append(jArr[i]);
                    i++;
                    if (i != jArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objA instanceof int[]) {
                int[] iArr = (int[]) objA;
                while (i < iArr.length) {
                    sb.append(iArr[i]);
                    i++;
                    if (i != iArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (objA instanceof double[]) {
                double[] dArr = (double[]) objA;
                while (i < dArr.length) {
                    sb.append(dArr[i]);
                    i++;
                    if (i != dArr.length) {
                        sb.append(",");
                    }
                }
                return sb.toString();
            }
            if (!(objA instanceof e[])) {
                return null;
            }
            e[] eVarArr = (e[]) objA;
            while (i < eVarArr.length) {
                sb.append(eVarArr[i].f2270a);
                sb.append('/');
                sb.append(eVarArr[i].f2271b);
                i++;
                if (i != eVarArr.length) {
                    sb.append(",");
                }
            }
            return sb.toString();
        }

        public int a() {
            return a.f[this.f2263a] * this.f2264b;
        }
    }

    static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2266a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2267b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f2268c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f2269d;

        d(String str, int i, int i2) {
            this.f2267b = str;
            this.f2266a = i;
            this.f2268c = i2;
            this.f2269d = -1;
        }

        d(String str, int i, int i2, int i3) {
            this.f2267b = str;
            this.f2266a = i;
            this.f2268c = i2;
            this.f2269d = i3;
        }

        boolean a(int i) {
            int i2;
            int i3 = this.f2268c;
            if (i3 == 7 || i == 7 || i3 == i || (i2 = this.f2269d) == i) {
                return true;
            }
            if ((i3 == 4 || i2 == 4) && i == 3) {
                return true;
            }
            if ((i3 == 9 || i2 == 9) && i == 8) {
                return true;
            }
            return (i3 == 12 || i2 == 12) && i == 11;
        }
    }

    public a(String str) throws Throwable {
        FileInputStream fileInputStream;
        d[][] dVarArr = h;
        this.J = new HashMap[dVarArr.length];
        this.K = new HashSet(dVarArr.length);
        this.L = ByteOrder.BIG_ENDIAN;
        if (str == null) {
            throw new IllegalArgumentException("filename cannot be null");
        }
        FileInputStream fileInputStream2 = null;
        this.H = null;
        this.G = str;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable th) {
            th = th;
        }
        try {
            a((InputStream) fileInputStream);
            a((Closeable) fileInputStream);
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            a((Closeable) fileInputStream2);
            throw th;
        }
    }

    public a(InputStream inputStream) throws IOException {
        d[][] dVarArr = h;
        this.J = new HashMap[dVarArr.length];
        this.K = new HashSet(dVarArr.length);
        this.L = ByteOrder.BIG_ENDIAN;
        if (inputStream == null) {
            throw new IllegalArgumentException("inputStream cannot be null");
        }
        this.G = null;
        if (inputStream instanceof AssetManager.AssetInputStream) {
            this.H = (AssetManager.AssetInputStream) inputStream;
        } else {
            this.H = null;
        }
        a(inputStream);
    }

    private c b(String str) {
        if ("ISOSpeedRatings".equals(str)) {
            str = "PhotographicSensitivity";
        }
        for (int i2 = 0; i2 < h.length; i2++) {
            c cVar = this.J[i2].get(str);
            if (cVar != null) {
                return cVar;
            }
        }
        return null;
    }

    public String a(String str) {
        c cVarB = b(str);
        if (cVarB != null) {
            if (!E.contains(str)) {
                return cVarB.d(this.L);
            }
            if (str.equals("GPSTimeStamp")) {
                if (cVarB.f2263a != 5 && cVarB.f2263a != 10) {
                    Log.w("ExifInterface", "GPS Timestamp format is not rational. format=" + cVarB.f2263a);
                    return null;
                }
                e[] eVarArr = (e[]) cVarB.a(this.L);
                if (eVarArr == null || eVarArr.length != 3) {
                    Log.w("ExifInterface", "Invalid GPS Timestamp array. array=" + Arrays.toString(eVarArr));
                    return null;
                }
                return String.format("%02d:%02d:%02d", Integer.valueOf((int) (eVarArr[0].f2270a / eVarArr[0].f2271b)), Integer.valueOf((int) (eVarArr[1].f2270a / eVarArr[1].f2271b)), Integer.valueOf((int) (eVarArr[2].f2270a / eVarArr[2].f2271b)));
            }
            try {
                return Double.toString(cVarB.b(this.L));
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public int a(String str, int i2) {
        c cVarB = b(str);
        if (cVarB == null) {
            return i2;
        }
        try {
            return cVarB.c(this.L);
        } catch (NumberFormatException unused) {
            return i2;
        }
    }

    public double a(String str, double d2) {
        c cVarB = b(str);
        if (cVarB == null) {
            return d2;
        }
        try {
            return cVarB.b(this.L);
        } catch (NumberFormatException unused) {
            return d2;
        }
    }

    public void a(String str, String str2) {
        d dVar;
        int i2;
        String str3;
        String str4;
        String string = str2;
        String str5 = "ISOSpeedRatings".equals(str) ? "PhotographicSensitivity" : str;
        int i3 = 2;
        String str6 = "ExifInterface";
        int i4 = 1;
        if (string != null && E.contains(str5)) {
            if (str5.equals("GPSTimeStamp")) {
                Matcher matcher = Y.matcher(string);
                if (!matcher.find()) {
                    Log.w("ExifInterface", "Invalid value for " + str5 + " : " + string);
                    return;
                }
                string = Integer.parseInt(matcher.group(1)) + "/1," + Integer.parseInt(matcher.group(2)) + "/1," + Integer.parseInt(matcher.group(3)) + "/1";
            } else {
                try {
                    string = new e(Double.parseDouble(str2)).toString();
                } catch (NumberFormatException unused) {
                    Log.w("ExifInterface", "Invalid value for " + str5 + " : " + string);
                    return;
                }
            }
        }
        char c2 = 0;
        int i5 = 0;
        while (i5 < h.length) {
            if ((i5 != 4 || this.M) && (dVar = D[i5].get(str5)) != null) {
                if (string == null) {
                    this.J[i5].remove(str5);
                } else {
                    Pair<Integer, Integer> pairD = d(string);
                    int i6 = -1;
                    if (dVar.f2268c == ((Integer) pairD.first).intValue() || dVar.f2268c == ((Integer) pairD.second).intValue()) {
                        i2 = dVar.f2268c;
                    } else if (dVar.f2269d != -1 && (dVar.f2269d == ((Integer) pairD.first).intValue() || dVar.f2269d == ((Integer) pairD.second).intValue())) {
                        i2 = dVar.f2269d;
                    } else if (dVar.f2268c == i4 || dVar.f2268c == 7 || dVar.f2268c == i3) {
                        i2 = dVar.f2268c;
                    } else {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Given tag (");
                        sb.append(str5);
                        sb.append(") value didn't match with one of expected ");
                        sb.append("formats: ");
                        String[] strArr = e;
                        sb.append(strArr[dVar.f2268c]);
                        int i7 = dVar.f2269d;
                        String str7 = BuildConfig.FLAVOR;
                        sb.append(i7 == -1 ? BuildConfig.FLAVOR : ", " + strArr[dVar.f2269d]);
                        sb.append(" (guess: ");
                        sb.append(strArr[((Integer) pairD.first).intValue()]);
                        if (((Integer) pairD.second).intValue() != -1) {
                            str7 = ", " + strArr[((Integer) pairD.second).intValue()];
                        }
                        sb.append(str7);
                        sb.append(")");
                        Log.w(str6, sb.toString());
                    }
                    switch (i2) {
                        case 1:
                            str3 = str6;
                            this.J[i5].put(str5, c.a(string));
                            str6 = str3;
                            break;
                        case 2:
                        case 7:
                            str3 = str6;
                            this.J[i5].put(str5, c.b(string));
                            str6 = str3;
                            break;
                        case 3:
                            str3 = str6;
                            String[] strArrSplit = string.split(",", -1);
                            int[] iArr = new int[strArrSplit.length];
                            for (int i8 = 0; i8 < strArrSplit.length; i8++) {
                                iArr[i8] = Integer.parseInt(strArrSplit[i8]);
                            }
                            this.J[i5].put(str5, c.a(iArr, this.L));
                            str6 = str3;
                            break;
                        case 4:
                            str3 = str6;
                            String[] strArrSplit2 = string.split(",", -1);
                            long[] jArr = new long[strArrSplit2.length];
                            for (int i9 = 0; i9 < strArrSplit2.length; i9++) {
                                jArr[i9] = Long.parseLong(strArrSplit2[i9]);
                            }
                            this.J[i5].put(str5, c.a(jArr, this.L));
                            str6 = str3;
                            break;
                        case 5:
                            str3 = str6;
                            String[] strArrSplit3 = string.split(",", -1);
                            e[] eVarArr = new e[strArrSplit3.length];
                            int i10 = 0;
                            while (i10 < strArrSplit3.length) {
                                String[] strArrSplit4 = strArrSplit3[i10].split("/", i6);
                                eVarArr[i10] = new e((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[1]));
                                i10++;
                                i6 = -1;
                            }
                            this.J[i5].put(str5, c.a(eVarArr, this.L));
                            str6 = str3;
                            break;
                        case 6:
                        case 8:
                        case 11:
                        default:
                            str6 = str6;
                            Log.w(str6, "Data format isn't one of expected formats: " + i2);
                            break;
                        case 9:
                            str4 = str6;
                            String[] strArrSplit5 = string.split(",", -1);
                            int[] iArr2 = new int[strArrSplit5.length];
                            for (int i11 = 0; i11 < strArrSplit5.length; i11++) {
                                iArr2[i11] = Integer.parseInt(strArrSplit5[i11]);
                            }
                            this.J[i5].put(str5, c.b(iArr2, this.L));
                            str6 = str4;
                            break;
                        case 10:
                            String[] strArrSplit6 = string.split(",", -1);
                            e[] eVarArr2 = new e[strArrSplit6.length];
                            int i12 = 0;
                            while (i12 < strArrSplit6.length) {
                                String[] strArrSplit7 = strArrSplit6[i12].split("/", -1);
                                eVarArr2[i12] = new e((long) Double.parseDouble(strArrSplit7[c2]), (long) Double.parseDouble(strArrSplit7[i4]));
                                i12++;
                                str6 = str6;
                                i4 = 1;
                                c2 = 0;
                            }
                            str4 = str6;
                            this.J[i5].put(str5, c.b(eVarArr2, this.L));
                            str6 = str4;
                            break;
                        case 12:
                            String[] strArrSplit8 = string.split(",", -1);
                            double[] dArr = new double[strArrSplit8.length];
                            for (int i13 = 0; i13 < strArrSplit8.length; i13++) {
                                dArr[i13] = Double.parseDouble(strArrSplit8[i13]);
                            }
                            this.J[i5].put(str5, c.a(dArr, this.L));
                            break;
                    }
                }
            }
            i5++;
            i3 = 2;
            i4 = 1;
            c2 = 0;
        }
    }

    private void c(String str) {
        for (int i2 = 0; i2 < h.length; i2++) {
            this.J[i2].remove(str);
        }
    }

    private void a(InputStream inputStream) throws IOException {
        for (int i2 = 0; i2 < h.length; i2++) {
            try {
                try {
                    this.J[i2] = new HashMap<>();
                } catch (IOException unused) {
                    this.W = false;
                }
            } finally {
                e();
            }
        }
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, 5000);
        this.I = a(bufferedInputStream);
        C0056a c0056a = new C0056a(bufferedInputStream);
        switch (this.I) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 5:
            case 6:
            case 8:
            case 11:
                a(c0056a);
                break;
            case 4:
                a(c0056a, 0, 0);
                break;
            case 7:
                c(c0056a);
                break;
            case 9:
                b(c0056a);
                break;
            case 10:
                d(c0056a);
                break;
        }
        f(c0056a);
        this.W = true;
    }

    public void a() throws Throwable {
        FileOutputStream fileOutputStream;
        Throwable th;
        FileInputStream fileInputStream;
        if (!this.W || this.I != 4) {
            throw new IOException("ExifInterface only supports saving attributes on JPEG formats.");
        }
        if (this.G == null) {
            throw new IOException("ExifInterface does not support saving attributes for the current input.");
        }
        this.P = b();
        File file = new File(this.G + ".tmp");
        if (!new File(this.G).renameTo(file)) {
            throw new IOException("Could not rename to " + file.getAbsolutePath());
        }
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(this.G);
            } catch (Throwable th2) {
                fileOutputStream = null;
                th = th2;
            }
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
            fileInputStream = null;
        }
        try {
            a(fileInputStream, fileOutputStream);
            a((Closeable) fileInputStream);
            a((Closeable) fileOutputStream);
            file.delete();
            this.P = null;
        } catch (Throwable th4) {
            th = th4;
            a((Closeable) fileInputStream);
            a((Closeable) fileOutputStream);
            file.delete();
            throw th;
        }
    }

    public byte[] b() {
        int i2 = this.Q;
        if (i2 == 6 || i2 == 7) {
            return c();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    public byte[] c() throws Throwable {
        InputStream fileInputStream;
        ?? r2 = 0;
        if (!this.M) {
            return null;
        }
        byte[] bArr = this.P;
        try {
            if (bArr != null) {
                return bArr;
            }
            try {
                fileInputStream = this.H;
                if (fileInputStream != null) {
                    try {
                        if (fileInputStream.markSupported()) {
                            fileInputStream.reset();
                        } else {
                            Log.d("ExifInterface", "Cannot read thumbnail from inputstream without mark/reset support");
                            a((Closeable) fileInputStream);
                            return null;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        Log.d("ExifInterface", "Encountered exception while getting thumbnail", e);
                        a((Closeable) fileInputStream);
                        return null;
                    }
                } else {
                    fileInputStream = this.G != null ? new FileInputStream(this.G) : null;
                }
                if (fileInputStream == null) {
                    throw new FileNotFoundException();
                }
                if (fileInputStream.skip(this.N) != this.N) {
                    throw new IOException("Corrupted image");
                }
                byte[] bArr2 = new byte[this.O];
                if (fileInputStream.read(bArr2) != this.O) {
                    throw new IOException("Corrupted image");
                }
                this.P = bArr2;
                a((Closeable) fileInputStream);
                return bArr2;
            } catch (IOException e3) {
                e = e3;
                fileInputStream = null;
            } catch (Throwable th) {
                th = th;
                a((Closeable) r2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            r2 = bArr;
        }
    }

    public double[] d() {
        String strA = a("GPSLatitude");
        String strA2 = a("GPSLatitudeRef");
        String strA3 = a("GPSLongitude");
        String strA4 = a("GPSLongitudeRef");
        if (strA == null || strA2 == null || strA3 == null || strA4 == null) {
            return null;
        }
        try {
            return new double[]{b(strA, strA2), b(strA3, strA4)};
        } catch (IllegalArgumentException unused) {
            Log.w("ExifInterface", "Latitude/longitude values are not parseable. " + String.format("latValue=%s, latRef=%s, lngValue=%s, lngRef=%s", strA, strA2, strA3, strA4));
            return null;
        }
    }

    public void a(Location location) {
        if (location == null) {
            return;
        }
        a("GPSProcessingMethod", location.getProvider());
        a(location.getLatitude(), location.getLongitude());
        b(location.getAltitude());
        a("GPSSpeedRef", "K");
        a("GPSSpeed", new e((location.getSpeed() * TimeUnit.HOURS.toSeconds(1L)) / 1000.0f).toString());
        String[] strArrSplit = o.format(new Date(location.getTime())).split("\\s+", -1);
        a("GPSDateStamp", strArrSplit[0]);
        a("GPSTimeStamp", strArrSplit[1]);
    }

    public void a(double d2, double d3) {
        if (d2 < -90.0d || d2 > 90.0d || Double.isNaN(d2)) {
            throw new IllegalArgumentException("Latitude value " + d2 + " is not valid.");
        }
        if (d3 < -180.0d || d3 > 180.0d || Double.isNaN(d3)) {
            throw new IllegalArgumentException("Longitude value " + d3 + " is not valid.");
        }
        a("GPSLatitudeRef", d2 >= 0.0d ? "N" : "S");
        a("GPSLatitude", c(Math.abs(d2)));
        a("GPSLongitudeRef", d3 >= 0.0d ? "E" : "W");
        a("GPSLongitude", c(Math.abs(d3)));
    }

    public double a(double d2) {
        double dA = a("GPSAltitude", -1.0d);
        int iA = a("GPSAltitudeRef", -1);
        if (dA < 0.0d || iA < 0) {
            return d2;
        }
        return dA * ((double) (iA != 1 ? 1 : -1));
    }

    public void b(double d2) {
        String str = d2 >= 0.0d ? "0" : "1";
        a("GPSAltitude", new e(Math.abs(d2)).toString());
        a("GPSAltitudeRef", str);
    }

    private static double b(String str, String str2) {
        try {
            String[] strArrSplit = str.split(",", -1);
            String[] strArrSplit2 = strArrSplit[0].split("/", -1);
            double d2 = Double.parseDouble(strArrSplit2[0].trim()) / Double.parseDouble(strArrSplit2[1].trim());
            String[] strArrSplit3 = strArrSplit[1].split("/", -1);
            double d3 = Double.parseDouble(strArrSplit3[0].trim()) / Double.parseDouble(strArrSplit3[1].trim());
            String[] strArrSplit4 = strArrSplit[2].split("/", -1);
            double d4 = d2 + (d3 / 60.0d) + ((Double.parseDouble(strArrSplit4[0].trim()) / Double.parseDouble(strArrSplit4[1].trim())) / 3600.0d);
            if (!str2.equals("S") && !str2.equals("W")) {
                if (!str2.equals("N") && !str2.equals("E")) {
                    throw new IllegalArgumentException();
                }
                return d4;
            }
            return -d4;
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException unused) {
            throw new IllegalArgumentException();
        }
    }

    private String c(double d2) {
        long j2 = (long) d2;
        double d3 = d2 - j2;
        long j3 = (long) (d3 * 60.0d);
        return j2 + "/1," + j3 + "/1," + Math.round((d3 - (j3 / 60.0d)) * 3600.0d * 1.0E7d) + "/10000000";
    }

    private int a(BufferedInputStream bufferedInputStream) throws IOException {
        bufferedInputStream.mark(5000);
        byte[] bArr = new byte[5000];
        bufferedInputStream.read(bArr);
        bufferedInputStream.reset();
        if (a(bArr)) {
            return 4;
        }
        if (b(bArr)) {
            return 9;
        }
        if (c(bArr)) {
            return 7;
        }
        return d(bArr) ? 10 : 0;
    }

    private static boolean a(byte[] bArr) throws IOException {
        int i2 = 0;
        while (true) {
            byte[] bArr2 = f2256d;
            if (i2 >= bArr2.length) {
                return true;
            }
            if (bArr[i2] != bArr2[i2]) {
                return false;
            }
            i2++;
        }
    }

    private boolean b(byte[] bArr) throws IOException {
        byte[] bytes = "FUJIFILMCCD-RAW".getBytes(Charset.defaultCharset());
        for (int i2 = 0; i2 < bytes.length; i2++) {
            if (bArr[i2] != bytes[i2]) {
                return false;
            }
        }
        return true;
    }

    private boolean c(byte[] bArr) throws IOException {
        C0056a c0056a = new C0056a(bArr);
        ByteOrder byteOrderE = e(c0056a);
        this.L = byteOrderE;
        c0056a.a(byteOrderE);
        short s2 = c0056a.readShort();
        c0056a.close();
        return s2 == 20306 || s2 == 21330;
    }

    private boolean d(byte[] bArr) throws IOException {
        C0056a c0056a = new C0056a(bArr);
        ByteOrder byteOrderE = e(c0056a);
        this.L = byteOrderE;
        c0056a.a(byteOrderE);
        short s2 = c0056a.readShort();
        c0056a.close();
        return s2 == 85;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[FALL_THROUGH] */
    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1093)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:390)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:23)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:370)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:85)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:33)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:70)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at java.base/java.util.Collections$UnmodifiableCollection.forEach(Collections.java:1118)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.lambda$traverseInternal$0(DepthRegionTraversal.java:68)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1604)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:68)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:19)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:23)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(androidx.f.a.a.C0056a r10, int r11, int r12) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.f.a.a.a(androidx.f.a.a$a, int, int):void");
    }

    private void a(C0056a c0056a) throws Throwable {
        c cVar;
        a(c0056a, c0056a.available());
        b(c0056a, 0);
        d(c0056a, 0);
        d(c0056a, 5);
        d(c0056a, 4);
        b((InputStream) c0056a);
        if (this.I != 8 || (cVar = this.J[1].get("MakerNote")) == null) {
            return;
        }
        C0056a c0056a2 = new C0056a(cVar.f2265c);
        c0056a2.a(this.L);
        c0056a2.a(6L);
        b(c0056a2, 9);
        c cVar2 = this.J[9].get("ColorSpace");
        if (cVar2 != null) {
            this.J[1].put("ColorSpace", cVar2);
        }
    }

    private void b(C0056a c0056a) throws IOException {
        c0056a.skipBytes(84);
        byte[] bArr = new byte[4];
        byte[] bArr2 = new byte[4];
        c0056a.read(bArr);
        c0056a.skipBytes(4);
        c0056a.read(bArr2);
        int i2 = ByteBuffer.wrap(bArr).getInt();
        int i3 = ByteBuffer.wrap(bArr2).getInt();
        a(c0056a, i2, 5);
        c0056a.a(i3);
        c0056a.a(ByteOrder.BIG_ENDIAN);
        int i4 = c0056a.readInt();
        for (int i5 = 0; i5 < i4; i5++) {
            int unsignedShort = c0056a.readUnsignedShort();
            int unsignedShort2 = c0056a.readUnsignedShort();
            if (unsignedShort == u.f2266a) {
                short s2 = c0056a.readShort();
                short s3 = c0056a.readShort();
                c cVarA = c.a((int) s2, this.L);
                c cVarA2 = c.a((int) s3, this.L);
                this.J[0].put("ImageLength", cVarA);
                this.J[0].put("ImageWidth", cVarA2);
                return;
            }
            c0056a.skipBytes(unsignedShort2);
        }
    }

    private void c(C0056a c0056a) throws Throwable {
        a(c0056a);
        c cVar = this.J[1].get("MakerNote");
        if (cVar != null) {
            C0056a c0056a2 = new C0056a(cVar.f2265c);
            c0056a2.a(this.L);
            byte[] bArr = m;
            byte[] bArr2 = new byte[bArr.length];
            c0056a2.readFully(bArr2);
            c0056a2.a(0L);
            byte[] bArr3 = n;
            byte[] bArr4 = new byte[bArr3.length];
            c0056a2.readFully(bArr4);
            if (Arrays.equals(bArr2, bArr)) {
                c0056a2.a(8L);
            } else if (Arrays.equals(bArr4, bArr3)) {
                c0056a2.a(12L);
            }
            b(c0056a2, 6);
            c cVar2 = this.J[7].get("PreviewImageStart");
            c cVar3 = this.J[7].get("PreviewImageLength");
            if (cVar2 != null && cVar3 != null) {
                this.J[5].put("JPEGInterchangeFormat", cVar2);
                this.J[5].put("JPEGInterchangeFormatLength", cVar3);
            }
            c cVar4 = this.J[8].get("AspectFrame");
            if (cVar4 != null) {
                int[] iArr = (int[]) cVar4.a(this.L);
                if (iArr == null || iArr.length != 4) {
                    Log.w("ExifInterface", "Invalid aspect frame values. frame=" + Arrays.toString(iArr));
                    return;
                }
                if (iArr[2] <= iArr[0] || iArr[3] <= iArr[1]) {
                    return;
                }
                int i2 = (iArr[2] - iArr[0]) + 1;
                int i3 = (iArr[3] - iArr[1]) + 1;
                if (i2 < i3) {
                    int i4 = i2 + i3;
                    i3 = i4 - i3;
                    i2 = i4 - i3;
                }
                c cVarA = c.a(i2, this.L);
                c cVarA2 = c.a(i3, this.L);
                this.J[0].put("ImageWidth", cVarA);
                this.J[0].put("ImageLength", cVarA2);
            }
        }
    }

    private void d(C0056a c0056a) throws Throwable {
        a(c0056a);
        if (this.J[0].get("JpgFromRaw") != null) {
            a(c0056a, this.V, 5);
        }
        c cVar = this.J[0].get("ISO");
        c cVar2 = this.J[1].get("PhotographicSensitivity");
        if (cVar == null || cVar2 != null) {
            return;
        }
        this.J[1].put("PhotographicSensitivity", cVar);
    }

    private void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        b bVar = new b(outputStream, ByteOrder.BIG_ENDIAN);
        if (dataInputStream.readByte() != -1) {
            throw new IOException("Invalid marker");
        }
        bVar.a(-1);
        if (dataInputStream.readByte() != -40) {
            throw new IOException("Invalid marker");
        }
        bVar.a(-40);
        bVar.a(-1);
        bVar.a(-31);
        a(bVar, 6);
        byte[] bArr = new byte[4096];
        while (dataInputStream.readByte() == -1) {
            byte b2 = dataInputStream.readByte();
            if (b2 == -39 || b2 == -38) {
                bVar.a(-1);
                bVar.a((int) b2);
                b(dataInputStream, bVar);
                return;
            }
            if (b2 == -31) {
                int unsignedShort = dataInputStream.readUnsignedShort() - 2;
                if (unsignedShort < 0) {
                    throw new IOException("Invalid length");
                }
                byte[] bArr2 = new byte[6];
                if (unsignedShort >= 6) {
                    if (dataInputStream.read(bArr2) != 6) {
                        throw new IOException("Invalid exif");
                    }
                    if (Arrays.equals(bArr2, j)) {
                        int i2 = unsignedShort - 6;
                        if (dataInputStream.skipBytes(i2) != i2) {
                            throw new IOException("Invalid length");
                        }
                    }
                }
                bVar.a(-1);
                bVar.a((int) b2);
                bVar.c(unsignedShort + 2);
                if (unsignedShort >= 6) {
                    unsignedShort -= 6;
                    bVar.write(bArr2);
                }
                while (unsignedShort > 0) {
                    int i3 = dataInputStream.read(bArr, 0, Math.min(unsignedShort, 4096));
                    if (i3 >= 0) {
                        bVar.write(bArr, 0, i3);
                        unsignedShort -= i3;
                    }
                }
            } else {
                bVar.a(-1);
                bVar.a((int) b2);
                int unsignedShort2 = dataInputStream.readUnsignedShort();
                bVar.c(unsignedShort2);
                int i4 = unsignedShort2 - 2;
                if (i4 < 0) {
                    throw new IOException("Invalid length");
                }
                while (i4 > 0) {
                    int i5 = dataInputStream.read(bArr, 0, Math.min(i4, 4096));
                    if (i5 >= 0) {
                        bVar.write(bArr, 0, i5);
                        i4 -= i5;
                    }
                }
            }
        }
        throw new IOException("Invalid marker");
    }

    private void a(byte[] bArr, int i2) throws IOException {
        C0056a c0056a = new C0056a(bArr);
        a(c0056a, bArr.length);
        b(c0056a, i2);
    }

    private void e() {
        String strA = a("DateTimeOriginal");
        if (strA != null && a("DateTime") == null) {
            this.J[0].put("DateTime", c.b(strA));
        }
        if (a("ImageWidth") == null) {
            this.J[0].put("ImageWidth", c.a(0L, this.L));
        }
        if (a("ImageLength") == null) {
            this.J[0].put("ImageLength", c.a(0L, this.L));
        }
        if (a("Orientation") == null) {
            this.J[0].put("Orientation", c.a(0L, this.L));
        }
        if (a("LightSource") == null) {
            this.J[1].put("LightSource", c.a(0L, this.L));
        }
    }

    private ByteOrder e(C0056a c0056a) throws IOException {
        short s2 = c0056a.readShort();
        if (s2 == 18761) {
            return ByteOrder.LITTLE_ENDIAN;
        }
        if (s2 == 19789) {
            return ByteOrder.BIG_ENDIAN;
        }
        throw new IOException("Invalid byte order: " + Integer.toHexString(s2));
    }

    private void a(C0056a c0056a, int i2) throws IOException {
        ByteOrder byteOrderE = e(c0056a);
        this.L = byteOrderE;
        c0056a.a(byteOrderE);
        int unsignedShort = c0056a.readUnsignedShort();
        int i3 = this.I;
        if (i3 != 7 && i3 != 10 && unsignedShort != 42) {
            throw new IOException("Invalid start code: " + Integer.toHexString(unsignedShort));
        }
        int i4 = c0056a.readInt();
        if (i4 < 8 || i4 >= i2) {
            throw new IOException("Invalid first Ifd offset: " + i4);
        }
        int i5 = i4 - 8;
        if (i5 <= 0 || c0056a.skipBytes(i5) == i5) {
            return;
        }
        throw new IOException("Couldn't jump to first Ifd: " + i5);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0230  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(androidx.f.a.a.C0056a r25, int r26) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 808
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.f.a.a.b(androidx.f.a.a$a, int):void");
    }

    private void c(C0056a c0056a, int i2) throws IOException {
        c cVar;
        c cVar2 = this.J[i2].get("ImageLength");
        c cVar3 = this.J[i2].get("ImageWidth");
        if ((cVar2 == null || cVar3 == null) && (cVar = this.J[i2].get("JPEGInterchangeFormat")) != null) {
            a(c0056a, cVar.c(this.L), i2);
        }
    }

    private void f(C0056a c0056a) throws Throwable {
        HashMap<String, c> map = this.J[4];
        c cVar = map.get("Compression");
        if (cVar != null) {
            int iC = cVar.c(this.L);
            this.Q = iC;
            if (iC != 1) {
                if (iC == 6) {
                    a(c0056a, map);
                    return;
                } else if (iC != 7) {
                    return;
                }
            }
            if (a((HashMap) map)) {
                b(c0056a, map);
                return;
            }
            return;
        }
        this.Q = 6;
        a(c0056a, map);
    }

    private void a(C0056a c0056a, HashMap map) throws Throwable {
        int i2;
        c cVar = (c) map.get("JPEGInterchangeFormat");
        c cVar2 = (c) map.get("JPEGInterchangeFormatLength");
        if (cVar == null || cVar2 == null) {
            return;
        }
        int iC = cVar.c(this.L);
        int iMin = Math.min(cVar2.c(this.L), c0056a.available() - iC);
        int i3 = this.I;
        if (i3 != 4 && i3 != 9 && i3 != 10) {
            if (i3 == 7) {
                i2 = this.S;
            }
            if (iC > 0 || iMin <= 0) {
            }
            this.M = true;
            this.N = iC;
            this.O = iMin;
            if (this.G == null && this.H == null) {
                byte[] bArr = new byte[iMin];
                c0056a.a(iC);
                c0056a.readFully(bArr);
                this.P = bArr;
                return;
            }
            return;
        }
        i2 = this.R;
        iC += i2;
        if (iC > 0) {
        }
    }

    private void b(C0056a c0056a, HashMap map) throws IOException {
        c cVar = (c) map.get("StripOffsets");
        c cVar2 = (c) map.get("StripByteCounts");
        if (cVar == null || cVar2 == null) {
            return;
        }
        long[] jArrA = a(cVar.a(this.L));
        long[] jArrA2 = a(cVar2.a(this.L));
        if (jArrA == null) {
            Log.w("ExifInterface", "stripOffsets should not be null.");
            return;
        }
        if (jArrA2 == null) {
            Log.w("ExifInterface", "stripByteCounts should not be null.");
            return;
        }
        long j2 = 0;
        for (long j3 : jArrA2) {
            j2 += j3;
        }
        int i2 = (int) j2;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < jArrA.length; i5++) {
            int i6 = (int) jArrA[i5];
            int i7 = (int) jArrA2[i5];
            int i8 = i6 - i3;
            if (i8 < 0) {
                Log.d("ExifInterface", "Invalid strip offset value");
            }
            c0056a.a(i8);
            int i9 = i3 + i8;
            byte[] bArr2 = new byte[i7];
            c0056a.read(bArr2);
            i3 = i9 + i7;
            System.arraycopy(bArr2, 0, bArr, i4, i7);
            i4 += i7;
        }
        this.M = true;
        this.P = bArr;
        this.O = i2;
    }

    private boolean a(HashMap map) throws Throwable {
        c cVar;
        c cVar2 = (c) map.get("BitsPerSample");
        if (cVar2 == null) {
            return false;
        }
        int[] iArr = (int[]) cVar2.a(this.L);
        int[] iArr2 = f2253a;
        if (Arrays.equals(iArr2, iArr)) {
            return true;
        }
        if (this.I != 3 || (cVar = (c) map.get("PhotometricInterpretation")) == null) {
            return false;
        }
        int iC = cVar.c(this.L);
        return (iC == 1 && Arrays.equals(iArr, f2255c)) || (iC == 6 && Arrays.equals(iArr, iArr2));
    }

    private boolean b(HashMap map) throws IOException {
        c cVar = (c) map.get("ImageLength");
        c cVar2 = (c) map.get("ImageWidth");
        if (cVar == null || cVar2 == null) {
            return false;
        }
        return cVar.c(this.L) <= 512 && cVar2.c(this.L) <= 512;
    }

    private void b(InputStream inputStream) throws Throwable {
        a(0, 5);
        a(0, 4);
        a(5, 4);
        c cVar = this.J[1].get("PixelXDimension");
        c cVar2 = this.J[1].get("PixelYDimension");
        if (cVar != null && cVar2 != null) {
            this.J[0].put("ImageWidth", cVar);
            this.J[0].put("ImageLength", cVar2);
        }
        if (this.J[4].isEmpty() && b(this.J[5])) {
            HashMap<String, c>[] mapArr = this.J;
            mapArr[4] = mapArr[5];
            mapArr[5] = new HashMap<>();
        }
        if (b(this.J[4])) {
            return;
        }
        Log.d("ExifInterface", "No image meets the size requirements of a thumbnail image.");
    }

    private void d(C0056a c0056a, int i2) throws Throwable {
        c cVarA;
        c cVarA2;
        c cVar = this.J[i2].get("DefaultCropSize");
        c cVar2 = this.J[i2].get("SensorTopBorder");
        c cVar3 = this.J[i2].get("SensorLeftBorder");
        c cVar4 = this.J[i2].get("SensorBottomBorder");
        c cVar5 = this.J[i2].get("SensorRightBorder");
        if (cVar == null) {
            if (cVar2 != null && cVar3 != null && cVar4 != null && cVar5 != null) {
                int iC = cVar2.c(this.L);
                int iC2 = cVar4.c(this.L);
                int iC3 = cVar5.c(this.L);
                int iC4 = cVar3.c(this.L);
                if (iC2 <= iC || iC3 <= iC4) {
                    return;
                }
                c cVarA3 = c.a(iC2 - iC, this.L);
                c cVarA4 = c.a(iC3 - iC4, this.L);
                this.J[i2].put("ImageLength", cVarA3);
                this.J[i2].put("ImageWidth", cVarA4);
                return;
            }
            c(c0056a, i2);
            return;
        }
        if (cVar.f2263a == 5) {
            e[] eVarArr = (e[]) cVar.a(this.L);
            if (eVarArr == null || eVarArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(eVarArr));
                return;
            }
            cVarA = c.a(eVarArr[0], this.L);
            cVarA2 = c.a(eVarArr[1], this.L);
        } else {
            int[] iArr = (int[]) cVar.a(this.L);
            if (iArr == null || iArr.length != 2) {
                Log.w("ExifInterface", "Invalid crop size values. cropSize=" + Arrays.toString(iArr));
                return;
            }
            cVarA = c.a(iArr[0], this.L);
            cVarA2 = c.a(iArr[1], this.L);
        }
        this.J[i2].put("ImageWidth", cVarA);
        this.J[i2].put("ImageLength", cVarA2);
    }

    private int a(b bVar, int i2) throws IOException {
        d[][] dVarArr = h;
        int[] iArr = new int[dVarArr.length];
        int[] iArr2 = new int[dVarArr.length];
        for (d dVar : z) {
            c(dVar.f2267b);
        }
        c(A.f2267b);
        c(B.f2267b);
        for (int i3 = 0; i3 < h.length; i3++) {
            for (Object obj : this.J[i3].entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                if (entry.getValue() == null) {
                    this.J[i3].remove(entry.getKey());
                }
            }
        }
        if (!this.J[1].isEmpty()) {
            this.J[0].put(z[1].f2267b, c.a(0L, this.L));
        }
        if (!this.J[2].isEmpty()) {
            this.J[0].put(z[2].f2267b, c.a(0L, this.L));
        }
        if (!this.J[3].isEmpty()) {
            this.J[1].put(z[3].f2267b, c.a(0L, this.L));
        }
        if (this.M) {
            this.J[4].put(A.f2267b, c.a(0L, this.L));
            this.J[4].put(B.f2267b, c.a(this.O, this.L));
        }
        for (int i4 = 0; i4 < h.length; i4++) {
            Iterator<Map.Entry<String, c>> it = this.J[i4].entrySet().iterator();
            int i5 = 0;
            while (it.hasNext()) {
                int iA = it.next().getValue().a();
                if (iA > 4) {
                    i5 += iA;
                }
            }
            iArr2[i4] = iArr2[i4] + i5;
        }
        int size = 8;
        for (int i6 = 0; i6 < h.length; i6++) {
            if (!this.J[i6].isEmpty()) {
                iArr[i6] = size;
                size += (this.J[i6].size() * 12) + 2 + 4 + iArr2[i6];
            }
        }
        if (this.M) {
            this.J[4].put(A.f2267b, c.a(size, this.L));
            this.N = i2 + size;
            size += this.O;
        }
        int i7 = size + 8;
        if (!this.J[1].isEmpty()) {
            this.J[0].put(z[1].f2267b, c.a(iArr[1], this.L));
        }
        if (!this.J[2].isEmpty()) {
            this.J[0].put(z[2].f2267b, c.a(iArr[2], this.L));
        }
        if (!this.J[3].isEmpty()) {
            this.J[1].put(z[3].f2267b, c.a(iArr[3], this.L));
        }
        bVar.c(i7);
        bVar.write(j);
        bVar.a(this.L == ByteOrder.BIG_ENDIAN ? (short) 19789 : (short) 18761);
        bVar.a(this.L);
        bVar.c(42);
        bVar.a(8L);
        for (int i8 = 0; i8 < h.length; i8++) {
            if (!this.J[i8].isEmpty()) {
                bVar.c(this.J[i8].size());
                int size2 = iArr[i8] + 2 + (this.J[i8].size() * 12) + 4;
                for (Map.Entry<String, c> entry2 : this.J[i8].entrySet()) {
                    int i9 = D[i8].get(entry2.getKey()).f2266a;
                    c value = entry2.getValue();
                    int iA2 = value.a();
                    bVar.c(i9);
                    bVar.c(value.f2263a);
                    bVar.b(value.f2264b);
                    if (iA2 > 4) {
                        bVar.a(size2);
                        size2 += iA2;
                    } else {
                        bVar.write(value.f2265c);
                        if (iA2 < 4) {
                            while (iA2 < 4) {
                                bVar.a(0);
                                iA2++;
                            }
                        }
                    }
                }
                if (i8 == 0 && !this.J[4].isEmpty()) {
                    bVar.a(iArr[4]);
                } else {
                    bVar.a(0L);
                }
                Iterator<Map.Entry<String, c>> it2 = this.J[i8].entrySet().iterator();
                while (it2.hasNext()) {
                    c value2 = it2.next().getValue();
                    if (value2.f2265c.length > 4) {
                        bVar.write(value2.f2265c, 0, value2.f2265c.length);
                    }
                }
            }
        }
        if (this.M) {
            bVar.write(c());
        }
        bVar.a(ByteOrder.BIG_ENDIAN);
        return i7;
    }

    private static Pair<Integer, Integer> d(String str) {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair<Integer, Integer> pairD = d(strArrSplit[0]);
            if (((Integer) pairD.first).intValue() == 2) {
                return pairD;
            }
            for (int i2 = 1; i2 < strArrSplit.length; i2++) {
                Pair<Integer, Integer> pairD2 = d(strArrSplit[i2]);
                int iIntValue = (((Integer) pairD2.first).equals(pairD.first) || ((Integer) pairD2.second).equals(pairD.first)) ? ((Integer) pairD.first).intValue() : -1;
                int iIntValue2 = (((Integer) pairD.second).intValue() == -1 || !(((Integer) pairD2.first).equals(pairD.second) || ((Integer) pairD2.second).equals(pairD.second))) ? -1 : ((Integer) pairD.second).intValue();
                if (iIntValue == -1 && iIntValue2 == -1) {
                    return new Pair<>(2, -1);
                }
                if (iIntValue == -1) {
                    pairD = new Pair<>(Integer.valueOf(iIntValue2), -1);
                } else if (iIntValue2 == -1) {
                    pairD = new Pair<>(Integer.valueOf(iIntValue), -1);
                }
            }
            return pairD;
        }
        if (str.contains("/")) {
            String[] strArrSplit2 = str.split("/", -1);
            if (strArrSplit2.length == 2) {
                try {
                    long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                    long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                    if (j2 >= 0 && j3 >= 0) {
                        if (j2 <= 2147483647L && j3 <= 2147483647L) {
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
                Long lValueOf = Long.valueOf(Long.parseLong(str));
                if (lValueOf.longValue() >= 0 && lValueOf.longValue() <= 65535) {
                    return new Pair<>(3, 4);
                }
                if (lValueOf.longValue() < 0) {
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

    /* JADX INFO: renamed from: androidx.f.a.a$a, reason: collision with other inner class name */
    private static class C0056a extends InputStream implements DataInput {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final ByteOrder f2257c = ByteOrder.LITTLE_ENDIAN;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final ByteOrder f2258d = ByteOrder.BIG_ENDIAN;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f2259a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2260b;
        private DataInputStream e;
        private ByteOrder f;

        public C0056a(InputStream inputStream) throws IOException {
            this.f = ByteOrder.BIG_ENDIAN;
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            this.e = dataInputStream;
            int iAvailable = dataInputStream.available();
            this.f2259a = iAvailable;
            this.f2260b = 0;
            this.e.mark(iAvailable);
        }

        public C0056a(byte[] bArr) throws IOException {
            this(new ByteArrayInputStream(bArr));
        }

        public void a(ByteOrder byteOrder) {
            this.f = byteOrder;
        }

        public void a(long j) throws IOException {
            int i = this.f2260b;
            if (i > j) {
                this.f2260b = 0;
                this.e.reset();
                this.e.mark(this.f2259a);
            } else {
                j -= (long) i;
            }
            int i2 = (int) j;
            if (skipBytes(i2) != i2) {
                throw new IOException("Couldn't seek up to the byteCount");
            }
        }

        public int a() {
            return this.f2260b;
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            return this.e.available();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            this.f2260b++;
            return this.e.read();
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.e.read(bArr, i, i2);
            this.f2260b += i3;
            return i3;
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() throws IOException {
            this.f2260b++;
            return this.e.readUnsignedByte();
        }

        @Override // java.io.DataInput
        public String readLine() throws IOException {
            Log.d("ExifInterface", "Currently unsupported");
            return null;
        }

        @Override // java.io.DataInput
        public boolean readBoolean() throws IOException {
            this.f2260b++;
            return this.e.readBoolean();
        }

        @Override // java.io.DataInput
        public char readChar() throws IOException {
            this.f2260b += 2;
            return this.e.readChar();
        }

        @Override // java.io.DataInput
        public String readUTF() throws IOException {
            this.f2260b += 2;
            return this.e.readUTF();
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i, int i2) throws IOException {
            int i3 = this.f2260b + i2;
            this.f2260b = i3;
            if (i3 > this.f2259a) {
                throw new EOFException();
            }
            if (this.e.read(bArr, i, i2) != i2) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) throws IOException {
            int length = this.f2260b + bArr.length;
            this.f2260b = length;
            if (length > this.f2259a) {
                throw new EOFException();
            }
            if (this.e.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
        }

        @Override // java.io.DataInput
        public byte readByte() throws IOException {
            int i = this.f2260b + 1;
            this.f2260b = i;
            if (i > this.f2259a) {
                throw new EOFException();
            }
            int i2 = this.e.read();
            if (i2 >= 0) {
                return (byte) i2;
            }
            throw new EOFException();
        }

        @Override // java.io.DataInput
        public short readShort() throws IOException {
            int i = this.f2260b + 2;
            this.f2260b = i;
            if (i > this.f2259a) {
                throw new EOFException();
            }
            int i2 = this.e.read();
            int i3 = this.e.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f;
            if (byteOrder == f2257c) {
                return (short) ((i3 << 8) + i2);
            }
            if (byteOrder == f2258d) {
                return (short) ((i2 << 8) + i3);
            }
            throw new IOException("Invalid byte order: " + this.f);
        }

        @Override // java.io.DataInput
        public int readInt() throws IOException {
            int i = this.f2260b + 4;
            this.f2260b = i;
            if (i > this.f2259a) {
                throw new EOFException();
            }
            int i2 = this.e.read();
            int i3 = this.e.read();
            int i4 = this.e.read();
            int i5 = this.e.read();
            if ((i2 | i3 | i4 | i5) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f;
            if (byteOrder == f2257c) {
                return (i5 << 24) + (i4 << 16) + (i3 << 8) + i2;
            }
            if (byteOrder == f2258d) {
                return (i2 << 24) + (i3 << 16) + (i4 << 8) + i5;
            }
            throw new IOException("Invalid byte order: " + this.f);
        }

        @Override // java.io.DataInput
        public int skipBytes(int i) throws IOException {
            int iMin = Math.min(i, this.f2259a - this.f2260b);
            int iSkipBytes = 0;
            while (iSkipBytes < iMin) {
                iSkipBytes += this.e.skipBytes(iMin - iSkipBytes);
            }
            this.f2260b += iSkipBytes;
            return iSkipBytes;
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() throws IOException {
            int i = this.f2260b + 2;
            this.f2260b = i;
            if (i > this.f2259a) {
                throw new EOFException();
            }
            int i2 = this.e.read();
            int i3 = this.e.read();
            if ((i2 | i3) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f;
            if (byteOrder == f2257c) {
                return (i3 << 8) + i2;
            }
            if (byteOrder == f2258d) {
                return (i2 << 8) + i3;
            }
            throw new IOException("Invalid byte order: " + this.f);
        }

        public long b() throws IOException {
            return ((long) readInt()) & 4294967295L;
        }

        @Override // java.io.DataInput
        public long readLong() throws IOException {
            int i = this.f2260b + 8;
            this.f2260b = i;
            if (i > this.f2259a) {
                throw new EOFException();
            }
            int i2 = this.e.read();
            int i3 = this.e.read();
            int i4 = this.e.read();
            int i5 = this.e.read();
            int i6 = this.e.read();
            int i7 = this.e.read();
            int i8 = this.e.read();
            int i9 = this.e.read();
            if ((i2 | i3 | i4 | i5 | i6 | i7 | i8 | i9) < 0) {
                throw new EOFException();
            }
            ByteOrder byteOrder = this.f;
            if (byteOrder == f2257c) {
                return (((long) i9) << 56) + (((long) i8) << 48) + (((long) i7) << 40) + (((long) i6) << 32) + (((long) i5) << 24) + (((long) i4) << 16) + (((long) i3) << 8) + ((long) i2);
            }
            if (byteOrder == f2258d) {
                return (((long) i2) << 56) + (((long) i3) << 48) + (((long) i4) << 40) + (((long) i5) << 32) + (((long) i6) << 24) + (((long) i7) << 16) + (((long) i8) << 8) + ((long) i9);
            }
            throw new IOException("Invalid byte order: " + this.f);
        }

        @Override // java.io.DataInput
        public float readFloat() throws IOException {
            return Float.intBitsToFloat(readInt());
        }

        @Override // java.io.DataInput
        public double readDouble() throws IOException {
            return Double.longBitsToDouble(readLong());
        }
    }

    private static class b extends FilterOutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final OutputStream f2261a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ByteOrder f2262b;

        public b(OutputStream outputStream, ByteOrder byteOrder) {
            super(outputStream);
            this.f2261a = outputStream;
            this.f2262b = byteOrder;
        }

        public void a(ByteOrder byteOrder) {
            this.f2262b = byteOrder;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f2261a.write(bArr);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f2261a.write(bArr, i, i2);
        }

        public void a(int i) throws IOException {
            this.f2261a.write(i);
        }

        public void a(short s) throws IOException {
            if (this.f2262b == ByteOrder.LITTLE_ENDIAN) {
                this.f2261a.write((s >>> 0) & 255);
                this.f2261a.write((s >>> 8) & 255);
            } else if (this.f2262b == ByteOrder.BIG_ENDIAN) {
                this.f2261a.write((s >>> 8) & 255);
                this.f2261a.write((s >>> 0) & 255);
            }
        }

        public void b(int i) throws IOException {
            if (this.f2262b == ByteOrder.LITTLE_ENDIAN) {
                this.f2261a.write((i >>> 0) & 255);
                this.f2261a.write((i >>> 8) & 255);
                this.f2261a.write((i >>> 16) & 255);
                this.f2261a.write((i >>> 24) & 255);
                return;
            }
            if (this.f2262b == ByteOrder.BIG_ENDIAN) {
                this.f2261a.write((i >>> 24) & 255);
                this.f2261a.write((i >>> 16) & 255);
                this.f2261a.write((i >>> 8) & 255);
                this.f2261a.write((i >>> 0) & 255);
            }
        }

        public void c(int i) throws IOException {
            a((short) i);
        }

        public void a(long j) throws IOException {
            b((int) j);
        }
    }

    private void a(int i2, int i3) throws Throwable {
        if (this.J[i2].isEmpty() || this.J[i3].isEmpty()) {
            return;
        }
        c cVar = this.J[i2].get("ImageLength");
        c cVar2 = this.J[i2].get("ImageWidth");
        c cVar3 = this.J[i3].get("ImageLength");
        c cVar4 = this.J[i3].get("ImageWidth");
        if (cVar == null || cVar2 == null || cVar3 == null || cVar4 == null) {
            return;
        }
        int iC = cVar.c(this.L);
        int iC2 = cVar2.c(this.L);
        int iC3 = cVar3.c(this.L);
        int iC4 = cVar4.c(this.L);
        if (iC >= iC3 || iC2 >= iC4) {
            return;
        }
        HashMap<String, c>[] mapArr = this.J;
        HashMap<String, c> map = mapArr[i2];
        mapArr[i2] = mapArr[i3];
        mapArr[i3] = map;
    }

    private static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e2) {
                throw e2;
            } catch (Exception unused) {
            }
        }
    }

    private static int b(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        int i2 = 0;
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 == -1) {
                return i2;
            }
            i2 += i3;
            outputStream.write(bArr, 0, i3);
        }
    }

    private static long[] a(Object obj) {
        if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            long[] jArr = new long[iArr.length];
            for (int i2 = 0; i2 < iArr.length; i2++) {
                jArr[i2] = iArr[i2];
            }
            return jArr;
        }
        if (obj instanceof long[]) {
            return (long[]) obj;
        }
        return null;
    }
}
