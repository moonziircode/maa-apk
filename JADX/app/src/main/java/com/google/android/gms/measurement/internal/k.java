package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.f.j.ns;
import com.google.crypto.tink.shaded.protobuf.Reader;
import com.karumi.dexter.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class k extends jm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f8116a = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f8117b = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f8118c = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;"};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String[] f8119d = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] e = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] g = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] h = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] i = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final j j;
    private final jh k;

    k(jw jwVar) {
        super(jwVar);
        this.k = new jh(this.s.c());
        this.s.f();
        this.j = new j(this, this.s.O_(), "google_app_measurement.db");
    }

    private final long a(String str, String[] strArr, long j) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = w_().rawQuery(str, strArr);
                if (cursorRawQuery.moveToFirst()) {
                    return cursorRawQuery.getLong(0);
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j;
            } catch (SQLiteException e2) {
                this.s.y_().K_().a("Database error", str, e2);
                throw e2;
            }
        } finally {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
        }
    }

    static final void a(ContentValues contentValues, String str, Object obj) {
        com.google.android.gms.common.internal.q.a("value");
        com.google.android.gms.common.internal.q.a(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    private final long b(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = w_().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j = cursorRawQuery.getLong(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j;
            } catch (SQLiteException e2) {
                this.s.y_().K_().a("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final int a(String str, String str2) {
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(str2);
        u_();
        v();
        try {
            return w_().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            this.s.y_().K_().a("Error deleting conditional property", dn.a(str), this.s.j().c(str2), e2);
            return 0;
        }
    }

    public final long a() {
        return a("select max(bundle_end_timestamp) from queue", (String[]) null, 0L);
    }

    public final long a(String str) {
        com.google.android.gms.common.internal.q.a(str);
        return a("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final i a(long j, String str, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        com.google.android.gms.common.internal.q.a(str);
        u_();
        v();
        String[] strArr = {str};
        i iVar = new i();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseW_ = w_();
                Cursor cursorQuery = sQLiteDatabaseW_.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    this.s.y_().i().a("Not updating daily counts, app is not known. appId", dn.a(str));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return iVar;
                }
                if (cursorQuery.getLong(0) == j) {
                    iVar.f7995b = cursorQuery.getLong(1);
                    iVar.f7994a = cursorQuery.getLong(2);
                    iVar.f7996c = cursorQuery.getLong(3);
                    iVar.f7997d = cursorQuery.getLong(4);
                    iVar.e = cursorQuery.getLong(5);
                }
                if (z) {
                    iVar.f7995b += j2;
                }
                if (z2) {
                    iVar.f7994a += j2;
                }
                if (z3) {
                    iVar.f7996c += j2;
                }
                if (z4) {
                    iVar.f7997d += j2;
                }
                if (z5) {
                    iVar.e += j2;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j));
                contentValues.put("daily_public_events_count", Long.valueOf(iVar.f7994a));
                contentValues.put("daily_events_count", Long.valueOf(iVar.f7995b));
                contentValues.put("daily_conversions_count", Long.valueOf(iVar.f7996c));
                contentValues.put("daily_error_events_count", Long.valueOf(iVar.f7997d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(iVar.e));
                sQLiteDatabaseW_.update("apps", contentValues, "app_id=?", strArr);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return iVar;
            } catch (SQLiteException e2) {
                this.s.y_().K_().a("Error updating daily counts. appId", dn.a(str), e2);
                if (0 != 0) {
                    cursor.close();
                }
                return iVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final i a(long j, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return a(j, str, 1L, false, false, z3, false, z5);
    }

    final Object a(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            this.s.y_().K_().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            this.s.y_().K_().a("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.s.y_().K_().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final List<c> a(String str, String str2, String str3) {
        com.google.android.gms.common.internal.q.a(str);
        u_();
        v();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return a(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0058, code lost:
    
        r2 = r27.s.y_().K_();
        r27.s.f();
        r2.a("Read more than the max allowed conditional properties, ignoring extra", java.lang.Integer.valueOf(com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.c> a(java.lang.String r28, java.lang.String[] r29) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.a(java.lang.String, java.lang.String[]):java.util.List");
    }

    public final void a(fg fgVar) {
        com.google.android.gms.common.internal.q.a(fgVar);
        u_();
        v();
        String strT = fgVar.t();
        com.google.android.gms.common.internal.q.a(strT);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", strT);
        contentValues.put("app_instance_id", fgVar.u());
        contentValues.put("gmp_app_id", fgVar.z());
        contentValues.put("resettable_device_id_hash", fgVar.B());
        contentValues.put("last_bundle_index", Long.valueOf(fgVar.o()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(fgVar.p()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(fgVar.n()));
        contentValues.put("app_version", fgVar.w());
        contentValues.put("app_store", fgVar.v());
        contentValues.put("gmp_version", Long.valueOf(fgVar.m()));
        contentValues.put("dev_cert_hash", Long.valueOf(fgVar.j()));
        contentValues.put("measurement_enabled", Boolean.valueOf(fgVar.G()));
        contentValues.put("day", Long.valueOf(fgVar.i()));
        contentValues.put("daily_public_events_count", Long.valueOf(fgVar.g()));
        contentValues.put("daily_events_count", Long.valueOf(fgVar.f()));
        contentValues.put("daily_conversions_count", Long.valueOf(fgVar.d()));
        contentValues.put("config_fetched_time", Long.valueOf(fgVar.c()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(fgVar.l()));
        contentValues.put("app_version_int", Long.valueOf(fgVar.b()));
        contentValues.put("firebase_instance_id", fgVar.x());
        contentValues.put("daily_error_events_count", Long.valueOf(fgVar.e()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(fgVar.h()));
        contentValues.put("health_monitor_sample", fgVar.A());
        contentValues.put("android_id", Long.valueOf(fgVar.a()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(fgVar.F()));
        contentValues.put("admob_app_id", fgVar.r());
        contentValues.put("dynamite_version", Long.valueOf(fgVar.k()));
        List<String> listC = fgVar.C();
        if (listC != null) {
            if (listC.size() == 0) {
                this.s.y_().i().a("Safelisted events should not be an empty list. appId", strT);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", listC));
            }
        }
        ns.c();
        if (this.s.f().e(strT, da.ad)) {
            contentValues.put("ga_app_id", fgVar.y());
        }
        try {
            SQLiteDatabase sQLiteDatabaseW_ = w_();
            if (sQLiteDatabaseW_.update("apps", contentValues, "app_id = ?", new String[]{strT}) == 0 && sQLiteDatabaseW_.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.s.y_().K_().a("Failed to insert/update app (got -1). appId", dn.a(strT));
            }
        } catch (SQLiteException e2) {
            this.s.y_().K_().a("Error storing app. appId", dn.a(strT), e2);
        }
    }

    public final void a(q qVar) {
        com.google.android.gms.common.internal.q.a(qVar);
        u_();
        v();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", qVar.f8176a);
        contentValues.put("name", qVar.f8177b);
        contentValues.put("lifetime_count", Long.valueOf(qVar.f8178c));
        contentValues.put("current_bundle_count", Long.valueOf(qVar.f8179d));
        contentValues.put("last_fire_timestamp", Long.valueOf(qVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(qVar.g));
        contentValues.put("last_bundled_day", qVar.h);
        contentValues.put("last_sampled_complex_event_id", qVar.i);
        contentValues.put("last_sampling_rate", qVar.j);
        contentValues.put("current_session_count", Long.valueOf(qVar.e));
        Boolean bool = qVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (w_().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.s.y_().K_().a("Failed to insert/update event aggregates (got -1). appId", dn.a(qVar.f8176a));
            }
        } catch (SQLiteException e2) {
            this.s.y_().K_().a("Error storing event aggregates. appId", dn.a(qVar.f8176a), e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x023f: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:106:0x023f */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    public final void a(String str, long j, long j2, jv jvVar) throws Throwable {
        ?? IsEmpty;
        Cursor cursor;
        Cursor cursorRawQuery;
        String string;
        String str2;
        String[] strArr;
        com.google.android.gms.common.internal.q.a(jvVar);
        u_();
        v();
        Cursor cursor2 = null;
        string = null;
        string = null;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseW_ = w_();
                IsEmpty = TextUtils.isEmpty(null);
                String str3 = BuildConfig.FLAVOR;
                try {
                    if (IsEmpty != 0) {
                        String[] strArr2 = j2 != -1 ? new String[]{String.valueOf(j2), String.valueOf(j)} : new String[]{String.valueOf(j)};
                        if (j2 != -1) {
                            str3 = "rowid <= ? and ";
                        }
                        StringBuilder sb = new StringBuilder(str3.length() + 148);
                        sb.append("select app_id, metadata_fingerprint from raw_events where ");
                        sb.append(str3);
                        sb.append("app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseW_.rawQuery(sb.toString(), strArr2);
                        if (!cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                return;
                            }
                            return;
                        } else {
                            string2 = cursorRawQuery.getString(0);
                            string = cursorRawQuery.getString(1);
                            cursorRawQuery.close();
                        }
                    } else {
                        String[] strArr3 = j2 != -1 ? new String[]{null, String.valueOf(j2)} : new String[]{null};
                        if (j2 != -1) {
                            str3 = " and rowid <= ?";
                        }
                        StringBuilder sb2 = new StringBuilder(str3.length() + 84);
                        sb2.append("select metadata_fingerprint from raw_events where app_id = ?");
                        sb2.append(str3);
                        sb2.append(" order by rowid limit 1;");
                        cursorRawQuery = sQLiteDatabaseW_.rawQuery(sb2.toString(), strArr3);
                        if (!cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                return;
                            }
                            return;
                        }
                        string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                    }
                    Cursor cursor3 = cursorRawQuery;
                    String str4 = string;
                    try {
                        Cursor cursorQuery = sQLiteDatabaseW_.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, str4}, null, null, "rowid", "2");
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                this.s.y_().K_().a("Raw event metadata record is missing. appId", dn.a(string2));
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                    return;
                                }
                                return;
                            }
                            try {
                                try {
                                    com.google.android.gms.f.j.er erVarV = ((com.google.android.gms.f.j.eq) jy.a(com.google.android.gms.f.j.er.s(), cursorQuery.getBlob(0))).v();
                                    if (cursorQuery.moveToNext()) {
                                        this.s.y_().i().a("Get multiple raw event metadata records, expected one. appId", dn.a(string2));
                                    }
                                    cursorQuery.close();
                                    com.google.android.gms.common.internal.q.a(erVarV);
                                    jvVar.f8103a = erVarV;
                                    if (j2 != -1) {
                                        str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        strArr = new String[]{string2, str4, String.valueOf(j2)};
                                    } else {
                                        str2 = "app_id = ? and metadata_fingerprint = ?";
                                        strArr = new String[]{string2, str4};
                                    }
                                    Cursor cursorQuery2 = sQLiteDatabaseW_.query("raw_events", new String[]{"rowid", "name", "timestamp", "data"}, str2, strArr, null, null, "rowid", null);
                                    if (!cursorQuery2.moveToFirst()) {
                                        this.s.y_().i().a("Raw event data disappeared while in transaction. appId", dn.a(string2));
                                        if (cursorQuery2 != null) {
                                            cursorQuery2.close();
                                            return;
                                        }
                                        return;
                                    }
                                    do {
                                        long j3 = cursorQuery2.getLong(0);
                                        try {
                                            com.google.android.gms.f.j.eg egVar = (com.google.android.gms.f.j.eg) jy.a(com.google.android.gms.f.j.eh.e(), cursorQuery2.getBlob(3));
                                            egVar.a(cursorQuery2.getString(1));
                                            egVar.b(cursorQuery2.getLong(2));
                                            if (!jvVar.a(j3, egVar.v())) {
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (IOException e2) {
                                            this.s.y_().K_().a("Data loss. Failed to merge raw event. appId", dn.a(string2), e2);
                                        }
                                    } while (cursorQuery2.moveToNext());
                                    if (cursorQuery2 != null) {
                                        cursorQuery2.close();
                                    }
                                } catch (IOException e3) {
                                    this.s.y_().K_().a("Data loss. Failed to merge raw event metadata. appId", dn.a(string2), e3);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                }
                            } catch (SQLiteException e4) {
                                e = e4;
                                IsEmpty = cursorQuery;
                                this.s.y_().K_().a("Data loss. Error selecting raw event. appId", dn.a(string2), e);
                                if (IsEmpty != 0) {
                                    IsEmpty.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor2 = cursorQuery;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e5) {
                            e = e5;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteException e6) {
                        e = e6;
                        IsEmpty = cursor3;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = cursor3;
                    }
                } catch (SQLiteException e7) {
                    e = e7;
                }
            } catch (SQLiteException e8) {
                e = e8;
                IsEmpty = 0;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            cursor2 = cursor;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0343, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0344, code lost:
    
        r11.put("session_scoped", r0);
        r11.put("data", r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0358, code lost:
    
        if (w_().insertWithOnConflict("property_filters", null, r11, 5) != (-1)) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x035a, code lost:
    
        r23.s.y_().K_().a("Failed to insert property filter (got -1). appId", com.google.android.gms.measurement.internal.dn.a(r24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x036e, code lost:
    
        r0 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0372, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0373, code lost:
    
        r23.s.y_().K_().a("Error storing property filter. appId", com.google.android.gms.measurement.internal.dn.a(r24), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0386, code lost:
    
        v();
        u_();
        com.google.android.gms.common.internal.q.a(r24);
        r0 = w_();
        r3 = r17;
        r0.delete("property_filters", r3, new java.lang.String[]{r24, java.lang.String.valueOf(r10)});
        r0.delete("event_filters", r3, new java.lang.String[]{r24, java.lang.String.valueOf(r10)});
        r17 = r3;
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03bd, code lost:
    
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x018b, code lost:
    
        r11 = r0.f().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0197, code lost:
    
        if (r11.hasNext() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01a3, code lost:
    
        if (r11.next().i() != false) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01a5, code lost:
    
        r23.s.y_().i().a("Property filter with no ID. Audience definition ignored. appId, audienceId", com.google.android.gms.measurement.internal.dn.a(r24), java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01be, code lost:
    
        r11 = r0.e().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01d4, code lost:
    
        if (r11.hasNext() == false) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x01d6, code lost:
    
        r12 = r11.next();
        v();
        u_();
        com.google.android.gms.common.internal.q.a(r24);
        com.google.android.gms.common.internal.q.a(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01f0, code lost:
    
        if (android.text.TextUtils.isEmpty(r12.f()) == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01f2, code lost:
    
        r0 = r23.s.y_().i();
        r8 = com.google.android.gms.measurement.internal.dn.a(r24);
        r11 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x020a, code lost:
    
        if (r12.l() == false) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x020c, code lost:
    
        r20 = java.lang.Integer.valueOf(r12.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0217, code lost:
    
        r20 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0219, code lost:
    
        r0.a("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", r8, r11, java.lang.String.valueOf(r20));
        r21 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0224, code lost:
    
        r3 = r12.ak();
        r21 = r4;
        r4 = new android.content.ContentValues();
        r4.put("app_id", r24);
        r4.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x023d, code lost:
    
        if (r12.l() == false) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x023f, code lost:
    
        r8 = java.lang.Integer.valueOf(r12.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0248, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0249, code lost:
    
        r4.put("filter_id", r8);
        r4.put("event_name", r12.f());
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0259, code lost:
    
        if (r12.m() == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x025b, code lost:
    
        r8 = java.lang.Boolean.valueOf(r12.j());
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0264, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0265, code lost:
    
        r4.put("session_scoped", r8);
        r4.put("data", r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0279, code lost:
    
        if (w_().insertWithOnConflict("event_filters", null, r4, 5) != (-1)) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x027b, code lost:
    
        r23.s.y_().K_().a("Failed to insert event filter (got -1). appId", com.google.android.gms.measurement.internal.dn.a(r24));
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x028e, code lost:
    
        r4 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0294, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0295, code lost:
    
        r23.s.y_().K_().a("Error storing event filter. appId", com.google.android.gms.measurement.internal.dn.a(r24), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x02aa, code lost:
    
        r21 = r4;
        r0 = r0.f().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x02b8, code lost:
    
        if (r0.hasNext() == false) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x02ba, code lost:
    
        r3 = r0.next();
        v();
        u_();
        com.google.android.gms.common.internal.q.a(r24);
        com.google.android.gms.common.internal.q.a(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x02d4, code lost:
    
        if (android.text.TextUtils.isEmpty(r3.e()) == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x02d6, code lost:
    
        r0 = r23.s.y_().i();
        r7 = com.google.android.gms.measurement.internal.dn.a(r24);
        r8 = java.lang.Integer.valueOf(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x02ee, code lost:
    
        if (r3.i() == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x02f0, code lost:
    
        r3 = java.lang.Integer.valueOf(r3.a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x02f9, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x02fa, code lost:
    
        r0.a("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", r7, r8, java.lang.String.valueOf(r3));
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0303, code lost:
    
        r4 = r3.ak();
        r11 = new android.content.ContentValues();
        r11.put("app_id", r24);
        r11.put("audience_id", java.lang.Integer.valueOf(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x031a, code lost:
    
        if (r3.i() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x031c, code lost:
    
        r12 = java.lang.Integer.valueOf(r3.a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0325, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0326, code lost:
    
        r11.put("filter_id", r12);
        r22 = r0;
        r11.put("property_name", r3.e());
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0338, code lost:
    
        if (r3.j() == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x033a, code lost:
    
        r0 = java.lang.Boolean.valueOf(r3.h());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void a(java.lang.String r24, java.util.List<com.google.android.gms.f.j.cz> r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1221
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.a(java.lang.String, java.util.List):void");
    }

    public final void a(String str, byte[] bArr, String str2) {
        com.google.android.gms.common.internal.q.a(str);
        u_();
        v();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        try {
            if (w_().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                this.s.y_().K_().a("Failed to update remote config (got 0). appId", dn.a(str));
            }
        } catch (SQLiteException e2) {
            this.s.y_().K_().a("Error storing remote config. appId", dn.a(str), e2);
        }
    }

    final void a(List<Long> list) {
        u_();
        v();
        com.google.android.gms.common.internal.q.a(list);
        com.google.android.gms.common.internal.q.a(list.size());
        if (l()) {
            String strJoin = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(String.valueOf(strJoin).length() + 2);
            sb.append("(");
            sb.append(strJoin);
            sb.append(")");
            String string = sb.toString();
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 80);
            sb2.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb2.append(string);
            sb2.append(" AND retry_count =  2147483647 LIMIT 1");
            if (b(sb2.toString(), (String[]) null) > 0) {
                this.s.y_().i().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase sQLiteDatabaseW_ = w_();
                StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 127);
                sb3.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb3.append(string);
                sb3.append(" AND (retry_count IS NULL OR retry_count < ");
                sb3.append(Reader.READ_DONE);
                sb3.append(")");
                sQLiteDatabaseW_.execSQL(sb3.toString());
            } catch (SQLiteException e2) {
                this.s.y_().K_().a("Error incrementing retry count. error", e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean a(com.google.android.gms.f.j.er r8, boolean r9) {
        /*
            Method dump skipped, instruction units count: 296
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.a(com.google.android.gms.f.j.er, boolean):boolean");
    }

    public final boolean a(c cVar) {
        com.google.android.gms.common.internal.q.a(cVar);
        u_();
        v();
        String str = cVar.f7643a;
        com.google.android.gms.common.internal.q.a(str);
        if (e(str, cVar.f7645c.f8113b) == null) {
            long jB = b("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.s.f();
            if (jB >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("origin", cVar.f7644b);
        contentValues.put("name", cVar.f7645c.f8113b);
        a(contentValues, "value", com.google.android.gms.common.internal.q.a(cVar.f7645c.a()));
        contentValues.put("active", Boolean.valueOf(cVar.e));
        contentValues.put("trigger_event_name", cVar.f);
        contentValues.put("trigger_timeout", Long.valueOf(cVar.h));
        contentValues.put("timed_out_event", this.s.u().a((Parcelable) cVar.g));
        contentValues.put("creation_timestamp", Long.valueOf(cVar.f7646d));
        contentValues.put("triggered_event", this.s.u().a((Parcelable) cVar.i));
        contentValues.put("triggered_timestamp", Long.valueOf(cVar.f7645c.f8114c));
        contentValues.put("time_to_live", Long.valueOf(cVar.j));
        contentValues.put("expired_event", this.s.u().a((Parcelable) cVar.k));
        try {
            if (w_().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                this.s.y_().K_().a("Failed to insert/update conditional user property (got -1)", dn.a(str));
            }
        } catch (SQLiteException e2) {
            this.s.y_().K_().a("Error storing conditional user property", dn.a(str), e2);
        }
        return true;
    }

    public final boolean a(kb kbVar) {
        com.google.android.gms.common.internal.q.a(kbVar);
        u_();
        v();
        if (e(kbVar.f8120a, kbVar.f8122c) == null) {
            if (kd.i(kbVar.f8122c)) {
                if (b("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{kbVar.f8120a}) >= this.s.f().a(kbVar.f8120a, da.F, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(kbVar.f8122c)) {
                long jB = b("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{kbVar.f8120a, kbVar.f8121b});
                this.s.f();
                if (jB >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", kbVar.f8120a);
        contentValues.put("origin", kbVar.f8121b);
        contentValues.put("name", kbVar.f8122c);
        contentValues.put("set_timestamp", Long.valueOf(kbVar.f8123d));
        a(contentValues, "value", kbVar.e);
        try {
            if (w_().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                this.s.y_().K_().a("Failed to insert/update user property (got -1). appId", dn.a(kbVar.f8120a));
            }
        } catch (SQLiteException e2) {
            this.s.y_().K_().a("Error storing user property. appId", dn.a(kbVar.f8120a), e2);
        }
        return true;
    }

    public final boolean a(String str, Long l, long j, com.google.android.gms.f.j.eh ehVar) {
        u_();
        v();
        com.google.android.gms.common.internal.q.a(ehVar);
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(l);
        byte[] bArrAk = ehVar.ak();
        this.s.y_().h().a("Saving complex main event, appId, data size", this.s.j().a(str), Integer.valueOf(bArrAk.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l);
        contentValues.put("children_to_process", Long.valueOf(j));
        contentValues.put("main_event", bArrAk);
        try {
            if (w_().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.s.y_().K_().a("Failed to insert complex main event (got -1). appId", dn.a(str));
            return false;
        } catch (SQLiteException e2) {
            this.s.y_().K_().a("Error storing complex main event. appId", dn.a(str), e2);
            return false;
        }
    }

    protected final long b(String str, String str2) {
        long jA;
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a("first_open_count");
        u_();
        v();
        SQLiteDatabase sQLiteDatabaseW_ = w_();
        sQLiteDatabaseW_.beginTransaction();
        long j = 0;
        try {
            try {
                StringBuilder sb = new StringBuilder(48);
                sb.append("select ");
                sb.append("first_open_count");
                sb.append(" from app2 where app_id=?");
                jA = a(sb.toString(), new String[]{str}, -1L);
            } finally {
                sQLiteDatabaseW_.endTransaction();
            }
        } catch (SQLiteException e2) {
            e = e2;
        }
        if (jA == -1) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("app_id", str);
            contentValues.put("first_open_count", (Integer) 0);
            contentValues.put("previous_install_count", (Integer) 0);
            if (sQLiteDatabaseW_.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                this.s.y_().K_().a("Failed to insert column (got -1). appId", dn.a(str), "first_open_count");
                return -1L;
            }
            jA = 0;
            this.s.y_().K_().a("Error inserting column. appId", dn.a(str), "first_open_count", e);
            sQLiteDatabaseW_.endTransaction();
            return j;
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("app_id", str);
            contentValues2.put("first_open_count", Long.valueOf(1 + jA));
            if (sQLiteDatabaseW_.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                this.s.y_().K_().a("Failed to update column (got 0). appId", dn.a(str), "first_open_count");
                return -1L;
            }
            sQLiteDatabaseW_.setTransactionSuccessful();
            return jA;
        } catch (SQLiteException e3) {
            e = e3;
            j = jA;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00dc: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:47:0x00dc */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle b(java.lang.String r8) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.b(java.lang.String):android.os.Bundle");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x009e, code lost:
    
        r2 = r16.s.y_().K_();
        r16.s.f();
        r2.a("Read more than the max allowed user properties, ignoring excess", java.lang.Integer.valueOf(com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS));
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0121  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.kb> b(java.lang.String r17, java.lang.String r18, java.lang.String r19) {
        /*
            Method dump skipped, instruction units count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.b(java.lang.String, java.lang.String, java.lang.String):java.util.List");
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0125: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:30:0x0125 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.c c(java.lang.String r31, java.lang.String r32) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.c(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.c");
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x020c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:60:0x020c */
    /* JADX WARN: Removed duplicated region for block: B:62:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.fg c(java.lang.String r34) {
        /*
            Method dump skipped, instruction units count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.c(java.lang.String):com.google.android.gms.measurement.internal.fg");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.q d(java.lang.String r28, java.lang.String r29) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.d(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.q");
    }

    public final String d() throws Throwable {
        SQLiteException e2;
        Cursor cursorRawQuery;
        Cursor cursor = null;
        try {
            cursorRawQuery = w_().rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
        } catch (SQLiteException e3) {
            e2 = e3;
            cursorRawQuery = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            try {
                if (!cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
                String string = cursorRawQuery.getString(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return string;
            } catch (Throwable th2) {
                cursor = cursorRawQuery;
                th = th2;
            }
        } catch (SQLiteException e4) {
            e2 = e4;
            this.s.y_().K_().a("Database error getting next bundle app id", e2);
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            return null;
        }
        cursor = cursorRawQuery;
        th = th2;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List<com.google.android.gms.measurement.internal.kb> d(java.lang.String r14) {
        /*
            r13 = this;
            com.google.android.gms.common.internal.q.a(r14)
            r13.u_()
            r13.v()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.String r9 = "1000"
            r10 = 0
            android.database.sqlite.SQLiteDatabase r1 = r13.w_()     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            java.lang.String r2 = "user_attributes"
            java.lang.String r3 = "name"
            java.lang.String r4 = "origin"
            java.lang.String r5 = "set_timestamp"
            java.lang.String r6 = "value"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4, r5, r6}     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            java.lang.String r4 = "app_id=?"
            r11 = 1
            java.lang.String[] r5 = new java.lang.String[r11]     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            r12 = 0
            r5[r12] = r14     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            java.lang.String r8 = "rowid"
            com.google.android.gms.measurement.internal.ey r6 = r13.s     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            r6.f()     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            r6 = 0
            r7 = 0
            android.database.Cursor r10 = r1.query(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            boolean r1 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            if (r1 == 0) goto L81
        L3e:
            java.lang.String r5 = r10.getString(r12)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            java.lang.String r1 = r10.getString(r11)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            if (r1 != 0) goto L4a
            java.lang.String r1 = ""
        L4a:
            r4 = r1
            r1 = 2
            long r6 = r10.getLong(r1)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            r1 = 3
            java.lang.Object r8 = r13.a(r10, r1)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            if (r8 != 0) goto L6b
            com.google.android.gms.measurement.internal.ey r1 = r13.s     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            com.google.android.gms.measurement.internal.dn r1 = r1.y_()     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            com.google.android.gms.measurement.internal.dl r1 = r1.K_()     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            java.lang.String r2 = "Read invalid user property value, ignoring it. appId"
            java.lang.Object r3 = com.google.android.gms.measurement.internal.dn.a(r14)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            r1.a(r2, r3)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            goto L75
        L6b:
            com.google.android.gms.measurement.internal.kb r1 = new com.google.android.gms.measurement.internal.kb     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            r2 = r1
            r3 = r14
            r2.<init>(r3, r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            r0.add(r1)     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
        L75:
            boolean r1 = r10.moveToNext()     // Catch: java.lang.Throwable -> L87 android.database.sqlite.SQLiteException -> L89
            if (r1 != 0) goto L3e
            if (r10 == 0) goto L80
            r10.close()
        L80:
            return r0
        L81:
            if (r10 == 0) goto L86
            r10.close()
        L86:
            return r0
        L87:
            r14 = move-exception
            goto La7
        L89:
            r0 = move-exception
            com.google.android.gms.measurement.internal.ey r1 = r13.s     // Catch: java.lang.Throwable -> L87
            com.google.android.gms.measurement.internal.dn r1 = r1.y_()     // Catch: java.lang.Throwable -> L87
            com.google.android.gms.measurement.internal.dl r1 = r1.K_()     // Catch: java.lang.Throwable -> L87
            java.lang.String r2 = "Error querying user properties. appId"
            java.lang.Object r14 = com.google.android.gms.measurement.internal.dn.a(r14)     // Catch: java.lang.Throwable -> L87
            r1.a(r2, r14, r0)     // Catch: java.lang.Throwable -> L87
            java.util.List r14 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L87
            if (r10 == 0) goto La6
            r10.close()
        La6:
            return r14
        La7:
            if (r10 == 0) goto Lac
            r10.close()
        Lac:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.d(java.lang.String):java.util.List");
    }

    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00a9: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:31:0x00a9 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.measurement.internal.kb e(java.lang.String r20, java.lang.String r21) {
        /*
            r19 = this;
            r1 = r19
            r9 = r21
            com.google.android.gms.common.internal.q.a(r20)
            com.google.android.gms.common.internal.q.a(r21)
            r19.u_()
            r19.v()
            r10 = 0
            android.database.sqlite.SQLiteDatabase r11 = r19.w_()     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteException -> L83
            java.lang.String r0 = "set_timestamp"
            java.lang.String r2 = "value"
            java.lang.String r3 = "origin"
            java.lang.String[] r13 = new java.lang.String[]{r0, r2, r3}     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteException -> L83
            r0 = 2
            java.lang.String[] r15 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteException -> L83
            r2 = 0
            r15[r2] = r20     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteException -> L83
            r3 = 1
            r15[r3] = r9     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteException -> L83
            java.lang.String r12 = "user_attributes"
            java.lang.String r14 = "app_id=? and name=?"
            r16 = 0
            r17 = 0
            r18 = 0
            android.database.Cursor r11 = r11.query(r12, r13, r14, r15, r16, r17, r18)     // Catch: java.lang.Throwable -> L81 android.database.sqlite.SQLiteException -> L83
            boolean r4 = r11.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            if (r4 != 0) goto L42
            if (r11 == 0) goto L41
            r11.close()
        L41:
            return r10
        L42:
            long r6 = r11.getLong(r2)     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            java.lang.Object r8 = r1.a(r11, r3)     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            if (r8 != 0) goto L52
            if (r11 == 0) goto L51
            r11.close()
        L51:
            return r10
        L52:
            java.lang.String r4 = r11.getString(r0)     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            com.google.android.gms.measurement.internal.kb r0 = new com.google.android.gms.measurement.internal.kb     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            r2 = r0
            r3 = r20
            r5 = r21
            r2.<init>(r3, r4, r5, r6, r8)     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            boolean r2 = r11.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            if (r2 == 0) goto L79
            com.google.android.gms.measurement.internal.ey r2 = r1.s     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            com.google.android.gms.measurement.internal.dn r2 = r2.y_()     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            com.google.android.gms.measurement.internal.dl r2 = r2.K_()     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            java.lang.String r3 = "Got multiple records for user property, expected one. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.dn.a(r20)     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
            r2.a(r3, r4)     // Catch: android.database.sqlite.SQLiteException -> L7f java.lang.Throwable -> La8
        L79:
            if (r11 == 0) goto L7e
            r11.close()
        L7e:
            return r0
        L7f:
            r0 = move-exception
            goto L85
        L81:
            r0 = move-exception
            goto Laa
        L83:
            r0 = move-exception
            r11 = r10
        L85:
            com.google.android.gms.measurement.internal.ey r2 = r1.s     // Catch: java.lang.Throwable -> La8
            com.google.android.gms.measurement.internal.dn r2 = r2.y_()     // Catch: java.lang.Throwable -> La8
            com.google.android.gms.measurement.internal.dl r2 = r2.K_()     // Catch: java.lang.Throwable -> La8
            java.lang.String r3 = "Error querying user property. appId"
            java.lang.Object r4 = com.google.android.gms.measurement.internal.dn.a(r20)     // Catch: java.lang.Throwable -> La8
            com.google.android.gms.measurement.internal.ey r5 = r1.s     // Catch: java.lang.Throwable -> La8
            com.google.android.gms.measurement.internal.di r5 = r5.j()     // Catch: java.lang.Throwable -> La8
            java.lang.String r5 = r5.c(r9)     // Catch: java.lang.Throwable -> La8
            r2.a(r3, r4, r5, r0)     // Catch: java.lang.Throwable -> La8
            if (r11 == 0) goto La7
            r11.close()
        La7:
            return r10
        La8:
            r0 = move-exception
            r10 = r11
        Laa:
            if (r10 == 0) goto Laf
            r10.close()
        Laf:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.k.e(java.lang.String, java.lang.String):com.google.android.gms.measurement.internal.kb");
    }

    public final void f() {
        v();
        w_().endTransaction();
    }

    public final void f(String str, String str2) {
        com.google.android.gms.common.internal.q.a(str);
        com.google.android.gms.common.internal.q.a(str2);
        u_();
        v();
        try {
            w_().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            this.s.y_().K_().a("Error deleting user property. appId", dn.a(str), this.s.j().c(str2), e2);
        }
    }

    final void g() {
        u_();
        v();
        if (l()) {
            long jA = this.f.p().f8047a.a();
            long jB = this.s.c().b();
            long jAbs = Math.abs(jB - jA);
            this.s.f();
            if (jAbs > da.x.a(null).longValue()) {
                this.f.p().f8047a.a(jB);
                u_();
                v();
                if (l()) {
                    SQLiteDatabase sQLiteDatabaseW_ = w_();
                    this.s.f();
                    int iDelete = sQLiteDatabaseW_.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(this.s.c().a()), String.valueOf(g.m())});
                    if (iDelete > 0) {
                        this.s.y_().h().a("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    public final void h() {
        v();
        w_().setTransactionSuccessful();
    }

    public final boolean i() {
        return b("select count(1) > 0 from raw_events", (String[]) null) != 0;
    }

    public final boolean j() {
        return b("select count(1) > 0 from queue where has_realtime = 1", (String[]) null) != 0;
    }

    public final boolean k() {
        return b("select count(1) > 0 from raw_events where realtime = 1", (String[]) null) != 0;
    }

    protected final boolean l() {
        Context contextO_ = this.s.O_();
        this.s.f();
        return contextO_.getDatabasePath("google_app_measurement.db").exists();
    }

    @Override // com.google.android.gms.measurement.internal.jm
    protected final boolean m() {
        return false;
    }

    public final long v_() {
        return a("select max(timestamp) from raw_events", (String[]) null, 0L);
    }

    final SQLiteDatabase w_() {
        u_();
        try {
            return this.j.getWritableDatabase();
        } catch (SQLiteException e2) {
            this.s.y_().i().a("Error opening database", e2);
            throw e2;
        }
    }

    public final void x_() {
        v();
        w_().beginTransaction();
    }
}
