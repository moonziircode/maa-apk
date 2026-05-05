package id.anteraja.maa.db.service.external;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.District;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.a.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\nJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\nR\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/db/service/external/MaaExternalDatabaseAccess;", BuildConfig.FLAVOR, "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "database", "Landroid/database/sqlite/SQLiteDatabase;", "openHelper", "Lid/anteraja/maa/db/service/external/ExternalDatabaseHelper;", "close", BuildConfig.FLAVOR, "getDistricts", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/MaaDistrict;", "filter", BuildConfig.FLAVOR, "open", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class MaaExternalDatabaseAccess {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16671a = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static MaaExternalDatabaseAccess f16672d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f16673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SQLiteDatabase f16674c;

    public /* synthetic */ MaaExternalDatabaseAccess(Context context, g gVar) {
        this(context);
    }

    private MaaExternalDatabaseAccess(Context context) {
        this.f16673b = new b(context, BuildConfig.FLAVOR);
    }

    public final List<District> a(String str) {
        Cursor cursorRawQuery;
        j.c(str, "filter");
        ArrayList arrayList = new ArrayList();
        try {
            SQLiteDatabase sQLiteDatabase = this.f16674c;
            if (sQLiteDatabase == null) {
                j.a();
            }
            cursorRawQuery = sQLiteDatabase.rawQuery("SELECT id, dist_all, dist_code, dist_name, city_code, city_name, province_code,province_name, postal_code FROM pd_tb_district_aca where dist_all like '%" + str + "%'", null);
            cursorRawQuery.moveToFirst();
        } catch (Exception e) {
            d.a.a.a(">>>").c(String.valueOf(e.getMessage()), new Object[0]);
        }
        while (true) {
            j.a((Object) cursorRawQuery, "cursor");
            if (cursorRawQuery.isAfterLast()) {
                break;
            }
            int i = cursorRawQuery.getInt(0);
            String string = cursorRawQuery.getString(1);
            j.a((Object) string, "cursor.getString(1)");
            String string2 = cursorRawQuery.getString(2);
            j.a((Object) string2, "cursor.getString(2)");
            String string3 = cursorRawQuery.getString(3);
            j.a((Object) string3, "cursor.getString(3)");
            String string4 = cursorRawQuery.getString(4);
            j.a((Object) string4, "cursor.getString(4)");
            String string5 = cursorRawQuery.getString(5);
            j.a((Object) string5, "cursor.getString(5)");
            String string6 = cursorRawQuery.getString(6);
            j.a((Object) string6, "cursor.getString(6)");
            String string7 = cursorRawQuery.getString(7);
            j.a((Object) string7, "cursor.getString(7)");
            String string8 = cursorRawQuery.getString(8);
            if (string8 == null) {
                string8 = BuildConfig.FLAVOR;
            }
            arrayList.add(new District(i, string, string2, string3, string4, string5, string6, string7, string8));
            cursorRawQuery.moveToNext();
            return arrayList;
        }
        cursorRawQuery.close();
        return arrayList;
    }

    public final void a() {
        this.f16674c = this.f16673b.getWritableDatabase();
    }

    public final void b() {
        SQLiteDatabase sQLiteDatabase = this.f16674c;
        if (sQLiteDatabase != null) {
            if (sQLiteDatabase == null) {
                j.a();
            }
            sQLiteDatabase.close();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.a.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lid/anteraja/maa/db/service/external/MaaExternalDatabaseAccess$Companion;", BuildConfig.FLAVOR, "()V", "instance", "Lid/anteraja/maa/db/service/external/MaaExternalDatabaseAccess;", "getInstance", "context", "Landroid/content/Context;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final MaaExternalDatabaseAccess a(Context context) {
            j.c(context, "context");
            if (MaaExternalDatabaseAccess.f16672d == null) {
                MaaExternalDatabaseAccess.f16672d = new MaaExternalDatabaseAccess(context, null);
            }
            MaaExternalDatabaseAccess maaExternalDatabaseAccess = MaaExternalDatabaseAccess.f16672d;
            if (maaExternalDatabaseAccess != null) {
                return maaExternalDatabaseAccess;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.db.service.external.MaaExternalDatabaseAccess");
        }
    }
}
