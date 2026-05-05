package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.f.j.ns;
import java.io.ByteArrayInputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Pattern;
import javax.security.auth.x500.X500Principal;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

/* JADX INFO: loaded from: classes.dex */
public final class kd extends ft {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8124a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f8125b = {"firebase_", "google_", "ga_"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f8126c = {"_err"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f8127d = Pattern.compile("^([^\\s@]+)@([^\\s@]+\\.[^\\s@]+)$");
    private static final Pattern e = Pattern.compile("^(gmail|googlemail)\\.");
    private static final Pattern f = Pattern.compile("[\\s-()/.]+");
    private static final Pattern g = Pattern.compile("^\\+\\d{11,15}$");
    private static final Pattern h = Pattern.compile("[0-9`~!@#$%^&*()_\\-+=:;<>,.?|/\\\\\\[\\]]+");
    private static final Pattern i = Pattern.compile("\\s+");
    private SecureRandom j;
    private final AtomicLong k;
    private int l;
    private Integer m;

    kd(ey eyVar) {
        super(eyVar);
        this.m = null;
        this.k = new AtomicLong(0L);
    }

    static long a(byte[] bArr) {
        com.google.android.gms.common.internal.q.a(bArr);
        int length = bArr.length;
        int i2 = 0;
        com.google.android.gms.common.internal.q.a(length > 0);
        long j = 0;
        for (int i3 = length - 1; i3 >= 0 && i3 >= bArr.length - 8; i3--) {
            j += (((long) bArr[i3]) & 255) << i2;
            i2 += 8;
        }
        return j;
    }

    private final Object a(int i2, Object obj, boolean z, boolean z2) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof Long) || (obj instanceof Double)) {
            return obj;
        }
        if (obj instanceof Integer) {
            return Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return Long.valueOf(((Byte) obj).byteValue());
        }
        if (obj instanceof Short) {
            return Long.valueOf(((Short) obj).shortValue());
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(true != ((Boolean) obj).booleanValue() ? 0L : 1L);
        }
        if (obj instanceof Float) {
            return Double.valueOf(((Float) obj).doubleValue());
        }
        if ((obj instanceof String) || (obj instanceof Character) || (obj instanceof CharSequence)) {
            return a(String.valueOf(obj), i2, z);
        }
        if (!z2 || (!(obj instanceof Bundle[]) && !(obj instanceof Parcelable[]))) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Parcelable parcelable : (Parcelable[]) obj) {
            if (parcelable instanceof Bundle) {
                Bundle bundleA = a((Bundle) parcelable);
                if (!bundleA.isEmpty()) {
                    arrayList.add(bundleA);
                }
            }
        }
        return arrayList.toArray(new Bundle[arrayList.size()]);
    }

    public static ArrayList<Bundle> a(List<c> list) {
        if (list == null) {
            return new ArrayList<>(0);
        }
        ArrayList<Bundle> arrayList = new ArrayList<>(list.size());
        for (c cVar : list) {
            Bundle bundle = new Bundle();
            bundle.putString("app_id", cVar.f7643a);
            bundle.putString("origin", cVar.f7644b);
            bundle.putLong("creation_timestamp", cVar.f7646d);
            bundle.putString("name", cVar.f7645c.f8113b);
            fv.a(bundle, cVar.f7645c.a());
            bundle.putBoolean("active", cVar.e);
            String str = cVar.f;
            if (str != null) {
                bundle.putString("trigger_event_name", str);
            }
            u uVar = cVar.g;
            if (uVar != null) {
                bundle.putString("timed_out_event_name", uVar.f8183a);
                s sVar = cVar.g.f8184b;
                if (sVar != null) {
                    bundle.putBundle("timed_out_event_params", sVar.b());
                }
            }
            bundle.putLong("trigger_timeout", cVar.h);
            u uVar2 = cVar.i;
            if (uVar2 != null) {
                bundle.putString("triggered_event_name", uVar2.f8183a);
                s sVar2 = cVar.i.f8184b;
                if (sVar2 != null) {
                    bundle.putBundle("triggered_event_params", sVar2.b());
                }
            }
            bundle.putLong("triggered_timestamp", cVar.f7645c.f8114c);
            bundle.putLong("time_to_live", cVar.j);
            u uVar3 = cVar.k;
            if (uVar3 != null) {
                bundle.putString("expired_event_name", uVar3.f8183a);
                s sVar3 = cVar.k.f8184b;
                if (sVar3 != null) {
                    bundle.putBundle("expired_event_params", sVar3.b());
                }
            }
            arrayList.add(bundle);
        }
        return arrayList;
    }

    public static void a(hk hkVar, Bundle bundle, boolean z) {
        if (bundle != null && hkVar != null) {
            if (!bundle.containsKey("_sc") || z) {
                String str = hkVar.f7948a;
                if (str != null) {
                    bundle.putString("_sn", str);
                } else {
                    bundle.remove("_sn");
                }
                String str2 = hkVar.f7949b;
                if (str2 != null) {
                    bundle.putString("_sc", str2);
                } else {
                    bundle.remove("_sc");
                }
                bundle.putLong("_si", hkVar.f7950c);
                return;
            }
            z = false;
        }
        if (bundle != null && hkVar == null && z) {
            bundle.remove("_sn");
            bundle.remove("_sc");
            bundle.remove("_si");
        }
    }

    static boolean a(Context context) {
        ActivityInfo receiverInfo;
        com.google.android.gms.common.internal.q.a(context);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (receiverInfo = packageManager.getReceiverInfo(new ComponentName(context, "com.google.android.gms.measurement.AppMeasurementReceiver"), 0)) != null) {
                if (receiverInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    static boolean a(Context context, boolean z) {
        com.google.android.gms.common.internal.q.a(context);
        return Build.VERSION.SDK_INT >= 24 ? b(context, "com.google.android.gms.measurement.AppMeasurementJobService") : b(context, "com.google.android.gms.measurement.AppMeasurementService");
    }

    static final boolean a(Bundle bundle, int i2) {
        if (bundle.getLong("_err") != 0) {
            return false;
        }
        bundle.putLong("_err", i2);
        return true;
    }

    private static boolean a(String str, String[] strArr) {
        com.google.android.gms.common.internal.q.a(strArr);
        for (String str2 : strArr) {
            if (c(str, str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean b(Context context, String str) {
        ServiceInfo serviceInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, str), 0)) != null) {
                if (serviceInfo.enabled) {
                    return true;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    static boolean c(String str, String str2) {
        if (str == null && str2 == null) {
            return true;
        }
        if (str == null) {
            return false;
        }
        return str.equals(str2);
    }

    static MessageDigest e(String str) {
        MessageDigest messageDigest;
        for (int i2 = 0; i2 < 2; i2++) {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
            } catch (NoSuchAlgorithmException unused) {
            }
            if (messageDigest != null) {
                return messageDigest;
            }
        }
        return null;
    }

    static boolean h(String str) {
        return !TextUtils.isEmpty(str) && str.startsWith("_");
    }

    static boolean i(String str) {
        com.google.android.gms.common.internal.q.a(str);
        return str.charAt(0) != '_' || str.equals("_ep");
    }

    public static boolean j(String str) {
        return !f8126c[0].equals(str);
    }

    static final boolean k(String str) {
        com.google.android.gms.common.internal.q.a(str);
        return str.matches("^(1:\\d+:android:[a-f0-9]+|ca-app-pub-.*)$");
    }

    private final int l(String str) {
        if ("_ldl".equals(str)) {
            this.s.f();
            return RecyclerView.f.FLAG_MOVED;
        }
        if ("_id".equals(str)) {
            this.s.f();
            return 256;
        }
        if (this.s.f().e(null, da.ab) && "_lgclid".equals(str)) {
            this.s.f();
            return 100;
        }
        this.s.f();
        return 36;
    }

    public final int a(int i2) {
        return com.google.android.gms.common.f.b().b(this.s.O_(), 12451000);
    }

    final int a(String str) {
        if (!a("event", str)) {
            return 2;
        }
        if (!a("event", fw.f7849a, fw.f7850b, str)) {
            return 13;
        }
        this.s.f();
        return !a("event", 40, str) ? 2 : 0;
    }

    final int a(String str, Object obj) {
        return "_ldl".equals(str) ? a("user property referrer", str, l(str), obj) : a("user property", str, l(str), obj) ? 0 : 7;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final int a(java.lang.String r15, java.lang.String r16, java.lang.String r17, java.lang.Object r18, android.os.Bundle r19, java.util.List<java.lang.String> r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.kd.a(java.lang.String, java.lang.String, java.lang.String, java.lang.Object, android.os.Bundle, java.util.List, boolean, boolean):int");
    }

    public final long a(long j, long j2) {
        return (j + (j2 * 60000)) / 86400000;
    }

    final Bundle a(Uri uri) {
        String queryParameter;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        if (uri != null) {
            try {
                if (uri.isHierarchical()) {
                    queryParameter = uri.getQueryParameter("utm_campaign");
                    queryParameter2 = uri.getQueryParameter("utm_source");
                    queryParameter3 = uri.getQueryParameter("utm_medium");
                    queryParameter4 = uri.getQueryParameter("gclid");
                } else {
                    queryParameter = null;
                    queryParameter2 = null;
                    queryParameter3 = null;
                    queryParameter4 = null;
                }
                if (TextUtils.isEmpty(queryParameter) && TextUtils.isEmpty(queryParameter2) && TextUtils.isEmpty(queryParameter3) && TextUtils.isEmpty(queryParameter4)) {
                    return null;
                }
                Bundle bundle = new Bundle();
                if (!TextUtils.isEmpty(queryParameter)) {
                    bundle.putString("campaign", queryParameter);
                }
                if (!TextUtils.isEmpty(queryParameter2)) {
                    bundle.putString("source", queryParameter2);
                }
                if (!TextUtils.isEmpty(queryParameter3)) {
                    bundle.putString("medium", queryParameter3);
                }
                if (!TextUtils.isEmpty(queryParameter4)) {
                    bundle.putString("gclid", queryParameter4);
                }
                String queryParameter5 = uri.getQueryParameter("utm_term");
                if (!TextUtils.isEmpty(queryParameter5)) {
                    bundle.putString("term", queryParameter5);
                }
                String queryParameter6 = uri.getQueryParameter("utm_content");
                if (!TextUtils.isEmpty(queryParameter6)) {
                    bundle.putString("content", queryParameter6);
                }
                String queryParameter7 = uri.getQueryParameter("aclid");
                if (!TextUtils.isEmpty(queryParameter7)) {
                    bundle.putString("aclid", queryParameter7);
                }
                String queryParameter8 = uri.getQueryParameter("cp1");
                if (!TextUtils.isEmpty(queryParameter8)) {
                    bundle.putString("cp1", queryParameter8);
                }
                String queryParameter9 = uri.getQueryParameter("anid");
                if (!TextUtils.isEmpty(queryParameter9)) {
                    bundle.putString("anid", queryParameter9);
                }
                return bundle;
            } catch (UnsupportedOperationException e2) {
                this.s.y_().i().a("Install referrer url isn't a hierarchical URI", e2);
            }
        }
        return null;
    }

    final Bundle a(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            for (String str : bundle.keySet()) {
                Object objB = b(str, bundle.get(str));
                if (objB == null) {
                    this.s.y_().j().a("Param value can't be null", this.s.j().b(str));
                } else {
                    a(bundle2, str, objB);
                }
            }
        }
        return bundle2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010a A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final android.os.Bundle a(java.lang.String r21, java.lang.String r22, android.os.Bundle r23, java.util.List<java.lang.String> r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.kd.a(java.lang.String, java.lang.String, android.os.Bundle, java.util.List, boolean):android.os.Bundle");
    }

    final u a(String str, String str2, Bundle bundle, String str3, long j, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (a(str2) != 0) {
            this.s.y_().K_().a("Invalid conditional property event name", this.s.j().c(str2));
            throw new IllegalArgumentException();
        }
        Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
        bundle2.putString("_o", str3);
        Bundle bundleA = a(str, str2, bundle2, com.google.android.gms.common.util.g.a("_o"), true);
        if (z) {
            bundleA = a(bundleA);
        }
        com.google.android.gms.common.internal.q.a(bundleA);
        return new u(str2, new s(bundleA), str3, j);
    }

    public final String a(String str, int i2, boolean z) {
        if (str == null) {
            return null;
        }
        if (str.codePointCount(0, str.length()) <= i2) {
            return str;
        }
        if (z) {
            return String.valueOf(str.substring(0, str.offsetByCodePoints(0, i2))).concat("...");
        }
        return null;
    }

    public final URL a(long j, String str, String str2, long j2) {
        try {
            com.google.android.gms.common.internal.q.a(str2);
            com.google.android.gms.common.internal.q.a(str);
            String strConcat = String.format("https://www.googleadservices.com/pagead/conversion/app/deeplink?id_type=adid&sdk_version=%s&rdid=%s&bundleid=%s&retry=%s", String.format("v%s.%s", 42097L, Integer.valueOf(d())), str2, str, Long.valueOf(j2));
            if (str.equals(this.s.f().r_())) {
                strConcat = strConcat.concat("&ddl_test=1");
            }
            return new URL(strConcat);
        } catch (IllegalArgumentException | MalformedURLException e2) {
            this.s.y_().K_().a("Failed to create BOW URL for Deferred Deep Link. exception", e2.getMessage());
            return null;
        }
    }

    final void a(Bundle bundle, int i2, String str, String str2, Object obj) {
        if (a(bundle, i2)) {
            this.s.f();
            bundle.putString("_ev", a(str, 40, true));
            if (obj != null) {
                com.google.android.gms.common.internal.q.a(bundle);
                if ((obj instanceof String) || (obj instanceof CharSequence)) {
                    bundle.putLong("_el", String.valueOf(obj).length());
                }
            }
        }
    }

    final void a(Bundle bundle, long j) {
        long j2 = bundle.getLong("_et");
        if (j2 != 0) {
            this.s.y_().i().a("Params already contained engagement", Long.valueOf(j2));
        }
        bundle.putLong("_et", j + j2);
    }

    final void a(Bundle bundle, Bundle bundle2) {
        if (bundle2 == null) {
            return;
        }
        for (String str : bundle2.keySet()) {
            if (!bundle.containsKey(str)) {
                this.s.u().a(bundle, str, bundle2.get(str));
            }
        }
    }

    final void a(Bundle bundle, String str, Object obj) {
        if (bundle == null) {
            return;
        }
        if (obj instanceof Long) {
            bundle.putLong(str, ((Long) obj).longValue());
            return;
        }
        if (obj instanceof String) {
            bundle.putString(str, String.valueOf(obj));
            return;
        }
        if (obj instanceof Double) {
            bundle.putDouble(str, ((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            bundle.putParcelableArray(str, (Bundle[]) obj);
        } else if (str != null) {
            this.s.y_().j().a("Not putting event parameter. Invalid value type. name, type", this.s.j().b(str), obj != null ? obj.getClass().getSimpleName() : null);
        }
    }

    public final void a(com.google.android.gms.f.j.bi biVar, int i2) {
        Bundle bundle = new Bundle();
        bundle.putInt("r", i2);
        try {
            biVar.a(bundle);
        } catch (RemoteException e2) {
            this.s.y_().i().a("Error returning int value to wrapper", e2);
        }
    }

    public final void a(com.google.android.gms.f.j.bi biVar, long j) {
        Bundle bundle = new Bundle();
        bundle.putLong("r", j);
        try {
            biVar.a(bundle);
        } catch (RemoteException e2) {
            this.s.y_().i().a("Error returning long value to wrapper", e2);
        }
    }

    public final void a(com.google.android.gms.f.j.bi biVar, Bundle bundle) {
        try {
            biVar.a(bundle);
        } catch (RemoteException e2) {
            this.s.y_().i().a("Error returning bundle value to wrapper", e2);
        }
    }

    public final void a(com.google.android.gms.f.j.bi biVar, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("r", str);
        try {
            biVar.a(bundle);
        } catch (RemoteException e2) {
            this.s.y_().i().a("Error returning string value to wrapper", e2);
        }
    }

    public final void a(com.google.android.gms.f.j.bi biVar, ArrayList<Bundle> arrayList) {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("r", arrayList);
        try {
            biVar.a(bundle);
        } catch (RemoteException e2) {
            this.s.y_().i().a("Error returning bundle list to wrapper", e2);
        }
    }

    public final void a(com.google.android.gms.f.j.bi biVar, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("r", z);
        try {
            biVar.a(bundle);
        } catch (RemoteException e2) {
            this.s.y_().i().a("Error returning boolean value to wrapper", e2);
        }
    }

    public final void a(com.google.android.gms.f.j.bi biVar, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("r", bArr);
        try {
            biVar.a(bundle);
        } catch (RemoteException e2) {
            this.s.y_().i().a("Error returning byte array to wrapper", e2);
        }
    }

    final void a(Cdo cdo, int i2) {
        int i3 = 0;
        for (String str : new TreeSet(cdo.f7706d.keySet())) {
            if (i(str) && (i3 = i3 + 1) > i2) {
                StringBuilder sb = new StringBuilder(48);
                sb.append("Event can't contain more than ");
                sb.append(i2);
                sb.append(" params");
                this.s.y_().d().a(sb.toString(), this.s.j().a(cdo.f7703a), this.s.j().a(cdo.f7706d));
                a(cdo.f7706d, 5);
                cdo.f7706d.remove(str);
            }
        }
    }

    final void a(kc kcVar, String str, int i2, String str2, String str3, int i3) {
        Bundle bundle = new Bundle();
        a(bundle, i2);
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            bundle.putString(str2, str3);
        }
        if (i2 == 6 || i2 == 7 || i2 == 2) {
            bundle.putLong("_el", i3);
        }
        kcVar.a(str, "_err", bundle);
    }

    final void a(String str, String str2, String str3, Bundle bundle, List<String> list, boolean z) {
        int i2;
        String str4;
        int iA;
        if (bundle == null) {
            return;
        }
        this.s.f();
        int i3 = 0;
        for (String str5 : new TreeSet(bundle.keySet())) {
            if (list == null || !list.contains(str5)) {
                int iC = !z ? c(str5) : 0;
                if (iC == 0) {
                    iC = b(str5);
                }
                i2 = iC;
            } else {
                i2 = 0;
            }
            if (i2 != 0) {
                a(bundle, i2, str5, str5, i2 == 3 ? str5 : null);
                bundle.remove(str5);
            } else {
                if (a(bundle.get(str5))) {
                    this.s.y_().j().a("Nested Bundle parameters are not allowed; discarded. event name, param name, child param name", str2, str3, str5);
                    str4 = str5;
                    iA = 22;
                } else {
                    str4 = str5;
                    iA = a(str, str2, str5, bundle.get(str5), bundle, list, z, false);
                }
                if (iA != 0 && !"_ev".equals(str4)) {
                    a(bundle, iA, str4, str4, bundle.get(str4));
                    bundle.remove(str4);
                } else if (i(str4) && !a(str4, fx.f7856d) && (i3 = i3 + 1) > 0) {
                    this.s.y_().d().a("Item cannot contain custom parameters", this.s.j().a(str2), this.s.j().a(bundle));
                    a(bundle, 23);
                    bundle.remove(str4);
                }
            }
        }
    }

    final boolean a(Context context, String str) {
        X500Principal x500Principal = new X500Principal("CN=Android Debug,O=Android,C=US");
        try {
            PackageInfo packageInfoB = com.google.android.gms.common.c.c.a(context).b(str, 64);
            if (packageInfoB == null || packageInfoB.signatures == null || packageInfoB.signatures.length <= 0) {
                return true;
            }
            return ((X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(packageInfoB.signatures[0].toByteArray()))).getSubjectX500Principal().equals(x500Principal);
        } catch (PackageManager.NameNotFoundException e2) {
            this.s.y_().K_().a("Package name not found", e2);
            return true;
        } catch (CertificateException e3) {
            this.s.y_().K_().a("Error obtaining certificate", e3);
            return true;
        }
    }

    final boolean a(Object obj) {
        return (obj instanceof Parcelable[]) || (obj instanceof ArrayList) || (obj instanceof Bundle);
    }

    final boolean a(String str, int i2, String str2) {
        if (str2 == null) {
            this.s.y_().d().a("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.codePointCount(0, str2.length()) <= i2) {
            return true;
        }
        this.s.y_().d().a("Name is too long. Type, maximum supported length, name", str, Integer.valueOf(i2), str2);
        return false;
    }

    final boolean a(String str, String str2) {
        if (str2 == null) {
            this.s.y_().d().a("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.s.y_().d().a("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            if (iCodePointAt != 95) {
                this.s.y_().d().a("Name must start with a letter or _ (underscore). Type, name", str, str2);
                return false;
            }
            iCodePointAt = 95;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.s.y_().d().a("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final boolean a(String str, String str2, int i2, Object obj) {
        if (obj != null && !(obj instanceof Long) && !(obj instanceof Float) && !(obj instanceof Integer) && !(obj instanceof Byte) && !(obj instanceof Short) && !(obj instanceof Boolean) && !(obj instanceof Double)) {
            if (!(obj instanceof String) && !(obj instanceof Character) && !(obj instanceof CharSequence)) {
                return false;
            }
            String strValueOf = String.valueOf(obj);
            if (strValueOf.codePointCount(0, strValueOf.length()) > i2) {
                this.s.y_().j().a("Value is too long; discarded. Value kind, name, value length", str, str2, Integer.valueOf(strValueOf.length()));
                return false;
            }
        }
        return true;
    }

    final boolean a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str)) {
            if (k(str)) {
                return true;
            }
            if (this.s.F()) {
                this.s.y_().d().a("Invalid google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI. provided id", dn.a(str));
            }
            return false;
        }
        ns.c();
        if (this.s.f().e(null, da.ad) && !TextUtils.isEmpty(str3)) {
            return true;
        }
        if (TextUtils.isEmpty(str2)) {
            if (this.s.F()) {
                this.s.y_().d().a("Missing google_app_id. Firebase Analytics disabled. See https://goo.gl/NAOOOI");
            }
            return false;
        }
        if (k(str2)) {
            return true;
        }
        this.s.y_().d().a("Invalid admob_app_id. Analytics disabled.", dn.a(str2));
        return false;
    }

    final boolean a(String str, String str2, String str3, String str4) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        boolean zIsEmpty2 = TextUtils.isEmpty(str2);
        if (!zIsEmpty && !zIsEmpty2) {
            com.google.android.gms.common.internal.q.a(str);
            return !str.equals(str2);
        }
        if (zIsEmpty && zIsEmpty2) {
            return (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) ? !TextUtils.isEmpty(str4) : !str3.equals(str4);
        }
        if (zIsEmpty) {
            return TextUtils.isEmpty(str3) || !str3.equals(str4);
        }
        if (TextUtils.isEmpty(str4)) {
            return false;
        }
        return TextUtils.isEmpty(str3) || !str3.equals(str4);
    }

    final boolean a(String str, String[] strArr, String[] strArr2, String str2) {
        if (str2 == null) {
            this.s.y_().d().a("Name is required and can't be null. Type", str);
            return false;
        }
        com.google.android.gms.common.internal.q.a(str2);
        String[] strArr3 = f8125b;
        for (int i2 = 0; i2 < 3; i2++) {
            if (str2.startsWith(strArr3[i2])) {
                this.s.y_().d().a("Name starts with reserved prefix. Type, name", str, str2);
                return false;
            }
        }
        if (strArr == null || !a(str2, strArr)) {
            return true;
        }
        if (strArr2 != null && a(str2, strArr2)) {
            return true;
        }
        this.s.y_().d().a("Name is reserved. Type, name", str, str2);
        return false;
    }

    final byte[] a(Parcelable parcelable) {
        if (parcelable == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelable.writeToParcel(parcelObtain, 0);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }

    final int b(String str) {
        if (!a("event param", str)) {
            return 3;
        }
        if (!a("event param", (String[]) null, (String[]) null, str)) {
            return 14;
        }
        this.s.f();
        return !a("event param", 40, str) ? 3 : 0;
    }

    final Object b(String str, Object obj) {
        int i2 = 256;
        if ("_ev".equals(str)) {
            this.s.f();
            return a(256, obj, true, true);
        }
        if (h(str)) {
            this.s.f();
        } else {
            this.s.f();
            i2 = 100;
        }
        return a(i2, obj, false, true);
    }

    final boolean b(String str, String str2) {
        if (str2 == null) {
            this.s.y_().d().a("Name is required and can't be null. Type", str);
            return false;
        }
        if (str2.length() == 0) {
            this.s.y_().d().a("Name is required and can't be empty. Type", str);
            return false;
        }
        int iCodePointAt = str2.codePointAt(0);
        if (!Character.isLetter(iCodePointAt)) {
            this.s.y_().d().a("Name must start with a letter. Type, name", str, str2);
            return false;
        }
        int length = str2.length();
        int iCharCount = Character.charCount(iCodePointAt);
        while (iCharCount < length) {
            int iCodePointAt2 = str2.codePointAt(iCharCount);
            if (iCodePointAt2 != 95 && !Character.isLetterOrDigit(iCodePointAt2)) {
                this.s.y_().d().a("Name must consist of letters, digits or _ (underscores). Type, name", str, str2);
                return false;
            }
            iCharCount += Character.charCount(iCodePointAt2);
        }
        return true;
    }

    final int c(String str) {
        if (!b("event param", str)) {
            return 3;
        }
        if (!a("event param", (String[]) null, (String[]) null, str)) {
            return 14;
        }
        this.s.f();
        return !a("event param", 40, str) ? 3 : 0;
    }

    final Object c(String str, Object obj) {
        return "_ldl".equals(str) ? a(l(str), obj, true, false) : a(l(str), obj, false, false);
    }

    @EnsuresNonNull({"this.apkVersion"})
    public final int d() {
        if (this.m == null) {
            this.m = Integer.valueOf(com.google.android.gms.common.f.b().c(this.s.O_()) / com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS);
        }
        return this.m.intValue();
    }

    final int d(String str) {
        if (!a("user property", str)) {
            return 6;
        }
        if (!a("user property", fy.f7857a, (String[]) null, str)) {
            return 15;
        }
        this.s.f();
        return !a("user property", 24, str) ? 6 : 0;
    }

    @Override // com.google.android.gms.measurement.internal.ft
    protected final void e() {
        u_();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                this.s.y_().i().a("Utils falling back to Random for random id");
            }
        }
        this.k.set(jNextLong);
    }

    @Override // com.google.android.gms.measurement.internal.ft
    protected final boolean f() {
        return true;
    }

    final boolean f(String str) {
        u_();
        if (com.google.android.gms.common.c.c.a(this.s.O_()).a(str) == 0) {
            return true;
        }
        this.s.y_().J_().a("Permission not granted", str);
        return false;
    }

    public final long g() {
        long andIncrement;
        long j;
        if (this.k.get() != 0) {
            synchronized (this.k) {
                this.k.compareAndSet(-1L, 1L);
                andIncrement = this.k.getAndIncrement();
            }
            return andIncrement;
        }
        synchronized (this.k) {
            long jNextLong = new Random(System.nanoTime() ^ this.s.c().a()).nextLong();
            int i2 = this.l + 1;
            this.l = i2;
            j = jNextLong + ((long) i2);
        }
        return j;
    }

    final boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String strD = this.s.f().d();
        this.s.D_();
        return strD.equals(str);
    }

    @EnsuresNonNull({"this.secureRandom"})
    final SecureRandom h() {
        u_();
        if (this.j == null) {
            this.j = new SecureRandom();
        }
        return this.j;
    }
}
