package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.a.b;
import com.karumi.dexter.BuildConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class jy extends jm {
    jy(jw jwVar) {
        super(jwVar);
    }

    static int a(com.google.android.gms.f.j.eq eqVar, String str) {
        for (int i = 0; i < eqVar.b(); i++) {
            if (str.equals(eqVar.i(i).f())) {
                return i;
            }
        }
        return -1;
    }

    static Bundle a(Map<String, Object> map, boolean z) {
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            Object obj = map.get(str);
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Double) obj).doubleValue());
            } else if (!(obj instanceof ArrayList)) {
                bundle.putString(str, obj.toString());
            } else if (z) {
                ArrayList arrayList = (ArrayList) obj;
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    arrayList2.add(a((Map<String, Object>) arrayList.get(i), false));
                }
                bundle.putParcelableArrayList(str, arrayList2);
            }
        }
        return bundle;
    }

    static final com.google.android.gms.f.j.el a(com.google.android.gms.f.j.eh ehVar, String str) {
        for (com.google.android.gms.f.j.el elVar : ehVar.h()) {
            if (elVar.g().equals(str)) {
                return elVar;
            }
        }
        return null;
    }

    static <Builder extends com.google.android.gms.f.j.ke> Builder a(Builder builder, byte[] bArr) throws com.google.android.gms.f.j.jh {
        com.google.android.gms.f.j.ii iiVarB = com.google.android.gms.f.j.ii.b();
        return iiVarB != null ? (Builder) builder.a(bArr, iiVarB) : (Builder) builder.a(bArr);
    }

    static u a(com.google.android.gms.f.j.b bVar) {
        Object obj;
        Bundle bundleA = a(bVar.d(), true);
        String string = (!bundleA.containsKey("_o") || (obj = bundleA.get("_o")) == null) ? "app" : obj.toString();
        String strB = fw.b(bVar.c());
        if (strB == null) {
            strB = bVar.c();
        }
        return new u(strB, new s(bundleA), string, bVar.a());
    }

    private static final String a(boolean z, boolean z2, boolean z3) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append("Dynamic ");
        }
        if (z2) {
            sb.append("Sequence ");
        }
        if (z3) {
            sb.append("Session-Scoped ");
        }
        return sb.toString();
    }

    static List<Long> a(BitSet bitSet) {
        int length = (bitSet.length() + 63) / 64;
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2++) {
                int i3 = (i * 64) + i2;
                if (i3 >= bitSet.length()) {
                    break;
                }
                if (bitSet.get(i3)) {
                    j |= 1 << i2;
                }
            }
            arrayList.add(Long.valueOf(j));
        }
        return arrayList;
    }

    static List<com.google.android.gms.f.j.el> a(Bundle[] bundleArr) {
        ArrayList arrayList = new ArrayList();
        for (Bundle bundle : bundleArr) {
            if (bundle != null) {
                com.google.android.gms.f.j.ek ekVarE = com.google.android.gms.f.j.el.e();
                for (String str : bundle.keySet()) {
                    com.google.android.gms.f.j.ek ekVarE2 = com.google.android.gms.f.j.el.e();
                    ekVarE2.a(str);
                    Object obj = bundle.get(str);
                    if (obj instanceof Long) {
                        ekVarE2.a(((Long) obj).longValue());
                    } else if (obj instanceof String) {
                        ekVarE2.b((String) obj);
                    } else if (obj instanceof Double) {
                        ekVarE2.a(((Double) obj).doubleValue());
                    }
                    ekVarE.a(ekVarE2);
                }
                if (ekVarE.a() > 0) {
                    arrayList.add(ekVarE.v());
                }
            }
        }
        return arrayList;
    }

    static Map<String, Object> a(Bundle bundle, boolean z) {
        HashMap map = new HashMap();
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            if ((obj instanceof Bundle[]) || (obj instanceof ArrayList) || (obj instanceof Bundle)) {
                if (z) {
                    ArrayList arrayList = new ArrayList();
                    if (obj instanceof Parcelable[]) {
                        for (Parcelable parcelable : (Parcelable[]) obj) {
                            if (parcelable instanceof Bundle) {
                                arrayList.add(a((Bundle) parcelable, false));
                            }
                        }
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList2 = (ArrayList) obj;
                        int size = arrayList2.size();
                        for (int i = 0; i < size; i++) {
                            Object obj2 = arrayList2.get(i);
                            if (obj2 instanceof Bundle) {
                                arrayList.add(a((Bundle) obj2, false));
                            }
                        }
                    } else if (obj instanceof Bundle) {
                        arrayList.add(a((Bundle) obj, false));
                    }
                    map.put(str, arrayList);
                }
            } else if (obj != null) {
                map.put(str, obj);
            }
        }
        return map;
    }

    static final void a(com.google.android.gms.f.j.eg egVar, String str, Object obj) {
        List<com.google.android.gms.f.j.el> listF = egVar.f();
        int i = 0;
        while (true) {
            if (i >= listF.size()) {
                i = -1;
                break;
            } else if (str.equals(listF.get(i).g())) {
                break;
            } else {
                i++;
            }
        }
        com.google.android.gms.f.j.ek ekVarE = com.google.android.gms.f.j.el.e();
        ekVarE.a(str);
        if (obj instanceof Long) {
            ekVarE.a(((Long) obj).longValue());
        } else if (obj instanceof String) {
            ekVarE.b((String) obj);
        } else if (obj instanceof Double) {
            ekVarE.a(((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            ekVarE.a(a((Bundle[]) obj));
        }
        if (i >= 0) {
            egVar.a(i, ekVarE);
        } else {
            egVar.a(ekVarE);
        }
    }

    private static final void a(StringBuilder sb, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            sb.append("  ");
        }
    }

    private final void a(StringBuilder sb, int i, com.google.android.gms.f.j.dd ddVar) {
        String str;
        if (ddVar == null) {
            return;
        }
        a(sb, i);
        sb.append("filter {\n");
        if (ddVar.g()) {
            a(sb, i, "complement", Boolean.valueOf(ddVar.f()));
        }
        if (ddVar.i()) {
            a(sb, i, "param_name", this.s.j().b(ddVar.e()));
        }
        if (ddVar.j()) {
            int i2 = i + 1;
            com.google.android.gms.f.j.dp dpVarD = ddVar.d();
            if (dpVarD != null) {
                a(sb, i2);
                sb.append("string_filter {\n");
                if (dpVarD.i()) {
                    switch (dpVarD.j()) {
                        case 1:
                            str = "UNKNOWN_MATCH_TYPE";
                            break;
                        case 2:
                            str = "REGEXP";
                            break;
                        case 3:
                            str = "BEGINS_WITH";
                            break;
                        case 4:
                            str = "ENDS_WITH";
                            break;
                        case 5:
                            str = "PARTIAL";
                            break;
                        case 6:
                            str = "EXACT";
                            break;
                        default:
                            str = "IN_LIST";
                            break;
                    }
                    a(sb, i2, "match_type", str);
                }
                if (dpVarD.h()) {
                    a(sb, i2, "expression", dpVarD.d());
                }
                if (dpVarD.g()) {
                    a(sb, i2, "case_sensitive", Boolean.valueOf(dpVarD.f()));
                }
                if (dpVarD.a() > 0) {
                    a(sb, i2 + 1);
                    sb.append("expression_list {\n");
                    for (String str2 : dpVarD.e()) {
                        a(sb, i2 + 2);
                        sb.append(str2);
                        sb.append("\n");
                    }
                    sb.append("}\n");
                }
                a(sb, i2);
                sb.append("}\n");
            }
        }
        if (ddVar.h()) {
            a(sb, i + 1, "number_filter", ddVar.c());
        }
        a(sb, i);
        sb.append("}\n");
    }

    private static final void a(StringBuilder sb, int i, String str, com.google.android.gms.f.j.di diVar) {
        if (diVar == null) {
            return;
        }
        a(sb, i);
        sb.append(str);
        sb.append(" {\n");
        if (diVar.g()) {
            int iL = diVar.l();
            a(sb, i, "comparison_type", iL != 1 ? iL != 2 ? iL != 3 ? iL != 4 ? "BETWEEN" : "EQUAL" : "GREATER_THAN" : "LESS_THAN" : "UNKNOWN_COMPARISON_TYPE");
        }
        if (diVar.i()) {
            a(sb, i, "match_as_float", Boolean.valueOf(diVar.f()));
        }
        if (diVar.h()) {
            a(sb, i, "comparison_value", diVar.c());
        }
        if (diVar.k()) {
            a(sb, i, "min_comparison_value", diVar.e());
        }
        if (diVar.j()) {
            a(sb, i, "max_comparison_value", diVar.d());
        }
        a(sb, i);
        sb.append("}\n");
    }

    private static final void a(StringBuilder sb, int i, String str, com.google.android.gms.f.j.ex exVar) {
        if (exVar == null) {
            return;
        }
        a(sb, 3);
        sb.append(str);
        sb.append(" {\n");
        if (exVar.b() != 0) {
            a(sb, 4);
            sb.append("results: ");
            int i2 = 0;
            for (Long l : exVar.i()) {
                int i3 = i2 + 1;
                if (i2 != 0) {
                    sb.append(", ");
                }
                sb.append(l);
                i2 = i3;
            }
            sb.append('\n');
        }
        if (exVar.d() != 0) {
            a(sb, 4);
            sb.append("status: ");
            int i4 = 0;
            for (Long l2 : exVar.k()) {
                int i5 = i4 + 1;
                if (i4 != 0) {
                    sb.append(", ");
                }
                sb.append(l2);
                i4 = i5;
            }
            sb.append('\n');
        }
        if (exVar.a() != 0) {
            a(sb, 4);
            sb.append("dynamic_filter_timestamps: {");
            int i6 = 0;
            for (com.google.android.gms.f.j.ef efVar : exVar.h()) {
                int i7 = i6 + 1;
                if (i6 != 0) {
                    sb.append(", ");
                }
                sb.append(efVar.f() ? Integer.valueOf(efVar.a()) : null);
                sb.append(":");
                sb.append(efVar.e() ? Long.valueOf(efVar.b()) : null);
                i6 = i7;
            }
            sb.append("}\n");
        }
        if (exVar.c() != 0) {
            a(sb, 4);
            sb.append("sequence_filter_timestamps: {");
            int i8 = 0;
            for (com.google.android.gms.f.j.ez ezVar : exVar.j()) {
                int i9 = i8 + 1;
                if (i8 != 0) {
                    sb.append(", ");
                }
                sb.append(ezVar.f() ? Integer.valueOf(ezVar.b()) : null);
                sb.append(": [");
                Iterator<Long> it = ezVar.e().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    long jLongValue = it.next().longValue();
                    int i11 = i10 + 1;
                    if (i10 != 0) {
                        sb.append(", ");
                    }
                    sb.append(jLongValue);
                    i10 = i11;
                }
                sb.append("]");
                i8 = i9;
            }
            sb.append("}\n");
        }
        a(sb, 3);
        sb.append("}\n");
    }

    private static final void a(StringBuilder sb, int i, String str, Object obj) {
        if (obj == null) {
            return;
        }
        a(sb, i + 1);
        sb.append(str);
        sb.append(": ");
        sb.append(obj);
        sb.append('\n');
    }

    private final void a(StringBuilder sb, int i, List<com.google.android.gms.f.j.el> list) {
        if (list == null) {
            return;
        }
        int i2 = i + 1;
        for (com.google.android.gms.f.j.el elVar : list) {
            if (elVar != null) {
                a(sb, i2);
                sb.append("param {\n");
                a(sb, i2, "name", elVar.m() ? this.s.j().b(elVar.g()) : null);
                a(sb, i2, "string_value", elVar.n() ? elVar.h() : null);
                a(sb, i2, "int_value", elVar.l() ? Long.valueOf(elVar.d()) : null);
                a(sb, i2, "double_value", elVar.j() ? Double.valueOf(elVar.a()) : null);
                if (elVar.c() > 0) {
                    a(sb, i2, elVar.i());
                }
                a(sb, i2);
                sb.append("}\n");
            }
        }
    }

    static final boolean a(u uVar, kk kkVar) {
        com.google.android.gms.common.internal.q.a(uVar);
        com.google.android.gms.common.internal.q.a(kkVar);
        return (TextUtils.isEmpty(kkVar.f8141b) && TextUtils.isEmpty(kkVar.q)) ? false : true;
    }

    static boolean a(String str) {
        return str != null && str.matches("([+-])?([0-9]+\\.?[0-9]*|[0-9]*\\.?[0-9]+)") && str.length() <= 310;
    }

    static boolean a(List<Long> list, int i) {
        if (i < list.size() * 64) {
            return ((1 << (i % 64)) & list.get(i / 64).longValue()) != 0;
        }
        return false;
    }

    static final Object b(com.google.android.gms.f.j.eh ehVar, String str) {
        com.google.android.gms.f.j.el elVarA = a(ehVar, str);
        if (elVarA == null) {
            return null;
        }
        if (elVarA.n()) {
            return elVarA.h();
        }
        if (elVarA.l()) {
            return Long.valueOf(elVarA.d());
        }
        if (elVarA.j()) {
            return Double.valueOf(elVarA.a());
        }
        if (elVarA.c() <= 0) {
            return null;
        }
        List<com.google.android.gms.f.j.el> listI = elVarA.i();
        ArrayList arrayList = new ArrayList();
        for (com.google.android.gms.f.j.el elVar : listI) {
            if (elVar != null) {
                Bundle bundle = new Bundle();
                for (com.google.android.gms.f.j.el elVar2 : elVar.i()) {
                    if (elVar2.n()) {
                        bundle.putString(elVar2.g(), elVar2.h());
                    } else if (elVar2.l()) {
                        bundle.putLong(elVar2.g(), elVar2.d());
                    } else if (elVar2.j()) {
                        bundle.putDouble(elVar2.g(), elVar2.a());
                    }
                }
                if (!bundle.isEmpty()) {
                    arrayList.add(bundle);
                }
            }
        }
        return (Bundle[]) arrayList.toArray(new Bundle[arrayList.size()]);
    }

    final long a(byte[] bArr) {
        com.google.android.gms.common.internal.q.a(bArr);
        this.s.u().u_();
        MessageDigest messageDigestE = kd.e("MD5");
        if (messageDigestE != null) {
            return kd.a(messageDigestE.digest(bArr));
        }
        this.s.y_().K_().a("Failed to get MD5");
        return 0L;
    }

    final <T extends Parcelable> T a(byte[] bArr, Parcelable.Creator<T> creator) {
        if (bArr == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return creator.createFromParcel(parcelObtain);
        } catch (b.a unused) {
            this.s.y_().K_().a("Failed to load parcelable from buffer");
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    final com.google.android.gms.f.j.eh a(p pVar) {
        com.google.android.gms.f.j.eg egVarE = com.google.android.gms.f.j.eh.e();
        egVarE.a(pVar.e);
        r rVar = new r(pVar.f);
        while (rVar.hasNext()) {
            String next = rVar.next();
            com.google.android.gms.f.j.ek ekVarE = com.google.android.gms.f.j.el.e();
            ekVarE.a(next);
            Object objC = pVar.f.c(next);
            com.google.android.gms.common.internal.q.a(objC);
            a(ekVarE, objC);
            egVarE.a(ekVarE);
        }
        return egVarE.v();
    }

    final String a(com.google.android.gms.f.j.db dbVar) {
        if (dbVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nevent_filter {\n");
        if (dbVar.l()) {
            a(sb, 0, "filter_id", Integer.valueOf(dbVar.b()));
        }
        a(sb, 0, "event_name", this.s.j().a(dbVar.f()));
        String strA = a(dbVar.h(), dbVar.i(), dbVar.j());
        if (!strA.isEmpty()) {
            a(sb, 0, "filter_type", strA);
        }
        if (dbVar.k()) {
            a(sb, 1, "event_count_filter", dbVar.e());
        }
        if (dbVar.a() > 0) {
            sb.append("  filters {\n");
            Iterator<com.google.android.gms.f.j.dd> it = dbVar.g().iterator();
            while (it.hasNext()) {
                a(sb, 2, it.next());
            }
        }
        a(sb, 1);
        sb.append("}\n}\n");
        return sb.toString();
    }

    final String a(com.google.android.gms.f.j.dk dkVar) {
        if (dkVar == null) {
            return "null";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nproperty_filter {\n");
        if (dkVar.i()) {
            a(sb, 0, "filter_id", Integer.valueOf(dkVar.a()));
        }
        a(sb, 0, "property_name", this.s.j().c(dkVar.e()));
        String strA = a(dkVar.f(), dkVar.g(), dkVar.h());
        if (!strA.isEmpty()) {
            a(sb, 0, "filter_type", strA);
        }
        a(sb, 1, dkVar.b());
        sb.append("}\n");
        return sb.toString();
    }

    final String a(com.google.android.gms.f.j.ep epVar) {
        if (epVar == null) {
            return BuildConfig.FLAVOR;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("\nbatch {\n");
        for (com.google.android.gms.f.j.er erVar : epVar.c()) {
            if (erVar != null) {
                a(sb, 1);
                sb.append("bundle {\n");
                if (erVar.ab()) {
                    a(sb, 1, "protocol_version", Integer.valueOf(erVar.d()));
                }
                a(sb, 1, "platform", erVar.H());
                if (erVar.X()) {
                    a(sb, 1, "gmp_version", Long.valueOf(erVar.m()));
                }
                if (erVar.ah()) {
                    a(sb, 1, "uploading_gmp_version", Long.valueOf(erVar.r()));
                }
                if (erVar.V()) {
                    a(sb, 1, "dynamite_version", Long.valueOf(erVar.k()));
                }
                if (erVar.S()) {
                    a(sb, 1, "config_version", Long.valueOf(erVar.i()));
                }
                a(sb, 1, "gmp_app_id", erVar.E());
                a(sb, 1, "admob_app_id", erVar.u());
                a(sb, 1, "app_id", erVar.v());
                a(sb, 1, "app_version", erVar.y());
                if (erVar.Q()) {
                    a(sb, 1, "app_version_major", Integer.valueOf(erVar.a()));
                }
                a(sb, 1, "firebase_instance_id", erVar.C());
                if (erVar.U()) {
                    a(sb, 1, "dev_cert_hash", Long.valueOf(erVar.j()));
                }
                a(sb, 1, "app_store", erVar.x());
                if (erVar.ag()) {
                    a(sb, 1, "upload_timestamp_millis", Long.valueOf(erVar.q()));
                }
                if (erVar.ae()) {
                    a(sb, 1, "start_timestamp_millis", Long.valueOf(erVar.p()));
                }
                if (erVar.W()) {
                    a(sb, 1, "end_timestamp_millis", Long.valueOf(erVar.l()));
                }
                if (erVar.aa()) {
                    a(sb, 1, "previous_bundle_start_timestamp_millis", Long.valueOf(erVar.o()));
                }
                if (erVar.Z()) {
                    a(sb, 1, "previous_bundle_end_timestamp_millis", Long.valueOf(erVar.n()));
                }
                a(sb, 1, "app_instance_id", erVar.w());
                a(sb, 1, "resettable_device_id", erVar.I());
                a(sb, 1, "ds_id", erVar.B());
                if (erVar.Y()) {
                    a(sb, 1, "limited_ad_tracking", Boolean.valueOf(erVar.N()));
                }
                a(sb, 1, "os_version", erVar.G());
                a(sb, 1, "device_model", erVar.A());
                a(sb, 1, "user_default_language", erVar.J());
                if (erVar.af()) {
                    a(sb, 1, "time_zone_offset_minutes", Integer.valueOf(erVar.f()));
                }
                if (erVar.R()) {
                    a(sb, 1, "bundle_sequential_index", Integer.valueOf(erVar.b()));
                }
                if (erVar.ad()) {
                    a(sb, 1, "service_upload", Boolean.valueOf(erVar.O()));
                }
                a(sb, 1, "health_monitor", erVar.F());
                if (!this.s.f().e(null, da.an) && erVar.P() && erVar.h() != 0) {
                    a(sb, 1, "android_id", Long.valueOf(erVar.h()));
                }
                if (erVar.ac()) {
                    a(sb, 1, "retry_counter", Integer.valueOf(erVar.e()));
                }
                if (erVar.T()) {
                    a(sb, 1, "consent_signals", erVar.z());
                }
                List<com.google.android.gms.f.j.fb> listM = erVar.M();
                if (listM != null) {
                    for (com.google.android.gms.f.j.fb fbVar : listM) {
                        if (fbVar != null) {
                            a(sb, 2);
                            sb.append("user_property {\n");
                            a(sb, 2, "set_timestamp_millis", fbVar.j() ? Long.valueOf(fbVar.c()) : null);
                            a(sb, 2, "name", this.s.j().c(fbVar.f()));
                            a(sb, 2, "string_value", fbVar.g());
                            a(sb, 2, "int_value", fbVar.i() ? Long.valueOf(fbVar.b()) : null);
                            a(sb, 2, "double_value", fbVar.h() ? Double.valueOf(fbVar.a()) : null);
                            a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.f.j.ed> listK = erVar.K();
                if (listK != null) {
                    for (com.google.android.gms.f.j.ed edVar : listK) {
                        if (edVar != null) {
                            a(sb, 2);
                            sb.append("audience_membership {\n");
                            if (edVar.g()) {
                                a(sb, 2, "audience_id", Integer.valueOf(edVar.a()));
                            }
                            if (edVar.h()) {
                                a(sb, 2, "new_audience", Boolean.valueOf(edVar.f()));
                            }
                            a(sb, 2, "current_data", edVar.d());
                            if (edVar.i()) {
                                a(sb, 2, "previous_data", edVar.e());
                            }
                            a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                List<com.google.android.gms.f.j.eh> listL = erVar.L();
                if (listL != null) {
                    for (com.google.android.gms.f.j.eh ehVar : listL) {
                        if (ehVar != null) {
                            a(sb, 2);
                            sb.append("event {\n");
                            a(sb, 2, "name", this.s.j().a(ehVar.g()));
                            if (ehVar.k()) {
                                a(sb, 2, "timestamp_millis", Long.valueOf(ehVar.d()));
                            }
                            if (ehVar.j()) {
                                a(sb, 2, "previous_timestamp_millis", Long.valueOf(ehVar.c()));
                            }
                            if (ehVar.i()) {
                                a(sb, 2, "count", Integer.valueOf(ehVar.a()));
                            }
                            if (ehVar.b() != 0) {
                                a(sb, 2, ehVar.h());
                            }
                            a(sb, 2);
                            sb.append("}\n");
                        }
                    }
                }
                a(sb, 1);
                sb.append("}\n");
            }
        }
        sb.append("}\n");
        return sb.toString();
    }

    final List<Long> a(List<Long> list, List<Integer> list2) {
        int i;
        ArrayList arrayList = new ArrayList(list);
        for (Integer num : list2) {
            if (num.intValue() < 0) {
                this.s.y_().i().a("Ignoring negative bit index to be cleared", num);
            } else {
                int iIntValue = num.intValue() / 64;
                if (iIntValue >= arrayList.size()) {
                    this.s.y_().i().a("Ignoring bit index greater than bitSet size", num, Integer.valueOf(arrayList.size()));
                } else {
                    arrayList.set(iIntValue, Long.valueOf(((Long) arrayList.get(iIntValue)).longValue() & (~(1 << (num.intValue() % 64)))));
                }
            }
        }
        int size = arrayList.size();
        int size2 = arrayList.size() - 1;
        while (true) {
            int i2 = size2;
            i = size;
            size = i2;
            if (size < 0 || ((Long) arrayList.get(size)).longValue() != 0) {
                break;
            }
            size2 = size - 1;
        }
        return arrayList.subList(0, i);
    }

    final void a(com.google.android.gms.f.j.ek ekVar, Object obj) {
        com.google.android.gms.common.internal.q.a(obj);
        ekVar.e();
        ekVar.c();
        ekVar.b();
        ekVar.d();
        if (obj instanceof String) {
            ekVar.b((String) obj);
            return;
        }
        if (obj instanceof Long) {
            ekVar.a(((Long) obj).longValue());
            return;
        }
        if (obj instanceof Double) {
            ekVar.a(((Double) obj).doubleValue());
        } else if (obj instanceof Bundle[]) {
            ekVar.a(a((Bundle[]) obj));
        } else {
            this.s.y_().K_().a("Ignoring invalid (type) event param value", obj);
        }
    }

    final void a(com.google.android.gms.f.j.fa faVar, Object obj) {
        com.google.android.gms.common.internal.q.a(obj);
        faVar.c();
        faVar.b();
        faVar.a();
        if (obj instanceof String) {
            faVar.b((String) obj);
            return;
        }
        if (obj instanceof Long) {
            faVar.a(((Long) obj).longValue());
        } else if (obj instanceof Double) {
            faVar.a(((Double) obj).doubleValue());
        } else {
            this.s.y_().K_().a("Ignoring invalid (type) user attribute value", obj);
        }
    }

    final boolean a(long j, long j2) {
        return j == 0 || j2 <= 0 || Math.abs(this.s.c().a() - j) > j2;
    }

    final byte[] b(byte[] bArr) throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            byteArrayOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            this.s.y_().K_().a("Failed to gzip content", e);
            throw e;
        }
    }

    @Override // com.google.android.gms.measurement.internal.jm
    protected final boolean m() {
        return false;
    }
}
