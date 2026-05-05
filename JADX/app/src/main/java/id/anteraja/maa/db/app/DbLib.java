package id.anteraja.maa.db.app;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import androidx.k.f;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.repository.UserPreferenceRepository;
import id.anteraja.maa.db.service.room.MitraAjaDb;
import id.anteraja.maa.db.utils.SqlCipherUtils;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.Charsets;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SupportFactory;

/* JADX INFO: renamed from: id.anteraja.maa.db.a.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010!\u001a\u00020\"H\u0002J\u000e\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&J\u0016\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020)2\u0006\u0010%\u001a\u00020&R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0011\u0010\u0011\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0011\u0010\u0013\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0011\u0010\u0015\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0011\u0010\u0017\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0011\u0010\u0019\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006R\u0011\u0010\u001b\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u0011\u0010\u001d\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0006R\u0011\u0010\u001f\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0006¨\u0006+"}, d2 = {"Lid/anteraja/maa/db/app/DbLib;", "Landroidx/multidex/MultiDexApplication;", "()V", "MIGRATION_10_11", "Landroidx/room/migration/Migration;", "getMIGRATION_10_11", "()Landroidx/room/migration/Migration;", "MIGRATION_11_12", "getMIGRATION_11_12", "MIGRATION_12_13", "getMIGRATION_12_13", "MIGRATION_13_14", "getMIGRATION_13_14", "MIGRATION_14_15", "getMIGRATION_14_15", "MIGRATION_1_2", "getMIGRATION_1_2", "MIGRATION_2_3", "getMIGRATION_2_3", "MIGRATION_3_4", "getMIGRATION_3_4", "MIGRATION_4_5", "getMIGRATION_4_5", "MIGRATION_5_6", "getMIGRATION_5_6", "MIGRATION_6_7", "getMIGRATION_6_7", "MIGRATION_7_8", "getMIGRATION_7_8", "MIGRATION_8_9", "getMIGRATION_8_9", "MIGRATION_9_10", "getMIGRATION_9_10", "checkDb", BuildConfig.FLAVOR, "generatePass", BuildConfig.FLAVOR, "encSharedPrefs", "Landroid/content/SharedPreferences;", "init", "context", "Landroid/content/Context;", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class DbLib extends androidx.j.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Context f16659a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static MitraAjaDb f16660b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16661c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.a.a f16662d = new g(1, 2);
    private final androidx.k.a.a e = new h(2, 3);
    private final androidx.k.a.a f = new i(3, 4);
    private final androidx.k.a.a g = new j(4, 5);
    private final androidx.k.a.a h = new k(5, 6);
    private final androidx.k.a.a i = new l(6, 7);
    private final androidx.k.a.a j = new m(7, 8);
    private final androidx.k.a.a k = new n(8, 9);
    private final androidx.k.a.a l = new o(9, 10);
    private final androidx.k.a.a m = new b(10, 11);
    private final androidx.k.a.a n = new c(11, 12);
    private final androidx.k.a.a o = new d(12, 13);
    private final androidx.k.a.a p = new e(13, 14);
    private final androidx.k.a.a q = new f(14, 15);

    public final void a(Context context, SharedPreferences sharedPreferences) throws IOException {
        kotlin.jvm.internal.j.c(context, "context");
        kotlin.jvm.internal.j.c(sharedPreferences, "encSharedPrefs");
        f16659a = context;
        if (kotlin.jvm.internal.j.a((Object) "release", (Object) "release")) {
            String strA = a(sharedPreferences);
            File databasePath = context.getDatabasePath("mitraAja.db");
            SqlCipherUtils sqlCipherUtils = SqlCipherUtils.f16663a;
            kotlin.jvm.internal.j.a((Object) databasePath, "dbFile");
            if (sqlCipherUtils.a(context, databasePath) == SqlCipherUtils.a.UNENCRYPTED) {
                File databasePath2 = context.getDatabasePath("_temp.db");
                databasePath2.delete();
                SqlCipherUtils sqlCipherUtils2 = SqlCipherUtils.f16663a;
                kotlin.jvm.internal.j.a((Object) databasePath2, "dbTemp");
                Charset charset = Charsets.f17438a;
                if (strA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
                byte[] bytes = strA.getBytes(charset);
                kotlin.jvm.internal.j.a((Object) bytes, "(this as java.lang.String).getBytes(charset)");
                sqlCipherUtils2.a(context, databasePath, databasePath2, bytes);
                File databasePath3 = context.getDatabasePath("_backup.db");
                if (databasePath.renameTo(databasePath3)) {
                    if (databasePath2.renameTo(databasePath)) {
                        databasePath3.delete();
                    } else {
                        databasePath3.renameTo(databasePath);
                        throw new IOException("Could not rename " + databasePath2 + " to " + databasePath);
                    }
                } else {
                    databasePath2.delete();
                    throw new IOException("Could not rename " + databasePath + " to " + databasePath3);
                }
            }
            Context context2 = f16659a;
            if (context2 == null) {
                kotlin.jvm.internal.j.b("mContext");
            }
            f.a aVarA = androidx.k.e.a(context2, MitraAjaDb.class, "mitraAja.db").a().a(this.f16662d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
            kotlin.jvm.internal.j.a((Object) aVarA, "Room.databaseBuilder(mCo…15\n\n                    )");
            if (strA != null) {
                char[] charArray = strA.toCharArray();
                kotlin.jvm.internal.j.a((Object) charArray, "(this as java.lang.String).toCharArray()");
                aVarA.a(new SupportFactory(SQLiteDatabase.getBytes(charArray)));
                androidx.k.f fVarB = aVarA.b();
                kotlin.jvm.internal.j.a((Object) fVarB, "builder.build()");
                f16660b = (MitraAjaDb) fVarB;
                b();
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strA2 = a(sharedPreferences);
        File databasePath4 = context.getDatabasePath("mitraAja.db");
        SqlCipherUtils sqlCipherUtils3 = SqlCipherUtils.f16663a;
        kotlin.jvm.internal.j.a((Object) databasePath4, "dbFile");
        if (sqlCipherUtils3.a(context, databasePath4) == SqlCipherUtils.a.UNENCRYPTED) {
            File databasePath5 = context.getDatabasePath("_temp.db");
            databasePath5.delete();
            SqlCipherUtils sqlCipherUtils4 = SqlCipherUtils.f16663a;
            kotlin.jvm.internal.j.a((Object) databasePath5, "dbTemp");
            Charset charset2 = Charsets.f17438a;
            if (strA2 == null) {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            byte[] bytes2 = strA2.getBytes(charset2);
            kotlin.jvm.internal.j.a((Object) bytes2, "(this as java.lang.String).getBytes(charset)");
            sqlCipherUtils4.a(context, databasePath4, databasePath5, bytes2);
            File databasePath6 = context.getDatabasePath("_backup.db");
            if (databasePath4.renameTo(databasePath6)) {
                if (databasePath5.renameTo(databasePath4)) {
                    databasePath6.delete();
                } else {
                    databasePath6.renameTo(databasePath4);
                    throw new IOException("Could not rename " + databasePath5 + " to " + databasePath4);
                }
            } else {
                databasePath5.delete();
                throw new IOException("Could not rename " + databasePath4 + " to " + databasePath6);
            }
        }
        Context context3 = f16659a;
        if (context3 == null) {
            kotlin.jvm.internal.j.b("mContext");
        }
        f.a aVarA2 = androidx.k.e.a(context3, MitraAjaDb.class, "mitraAja.db").a().a(this.f16662d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
        kotlin.jvm.internal.j.a((Object) aVarA2, "Room.databaseBuilder(mCo…_14_15\n\n                )");
        if (strA2 != null) {
            char[] charArray2 = strA2.toCharArray();
            kotlin.jvm.internal.j.a((Object) charArray2, "(this as java.lang.String).toCharArray()");
            aVarA2.a(new SupportFactory(SQLiteDatabase.getBytes(charArray2)));
            androidx.k.f fVarB2 = aVarA2.b();
            kotlin.jvm.internal.j.a((Object) fVarB2, "builder.build()");
            f16660b = (MitraAjaDb) fVarB2;
            b();
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    private final void b() {
        try {
            UserPreferenceRepository.f16698a.a(this).a("orderSettingVersion");
        } catch (Exception e2) {
            d.a.a.a("DBerror").a(e2);
            try {
                if (19 <= Build.VERSION.SDK_INT) {
                    Object systemService = getSystemService("activity");
                    if (systemService == null) {
                        throw new TypeCastException("null cannot be cast to non-null type android.app.ActivityManager");
                    }
                    ((ActivityManager) systemService).clearApplicationUserData();
                    return;
                }
                Context applicationContext = getApplicationContext();
                kotlin.jvm.internal.j.a((Object) applicationContext, "applicationContext");
                String packageName = applicationContext.getPackageName();
                Runtime.getRuntime().exec("pm clear " + packageName);
            } catch (Exception e3) {
                d.a.a.a("Cleardata").a(e3);
            }
        }
    }

    public final String a(SharedPreferences sharedPreferences) {
        kotlin.jvm.internal.j.c(sharedPreferences, "encSharedPrefs");
        String string = sharedPreferences.getString("KeyPhrase", null);
        String str = string;
        if (!(str == null || kotlin.text.n.a((CharSequence) str))) {
            return string;
        }
        SecureRandom secureRandom = new SecureRandom();
        int iNextInt = secureRandom.nextInt(20) + 8;
        String str2 = BuildConfig.FLAVOR;
        for (int i2 = 0; i2 < iNextInt; i2++) {
            str2 = str2 + "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ~@#$%^&*()!".charAt(secureRandom.nextInt(73));
        }
        sharedPreferences.edit().putString("KeyPhrase", str2).apply();
        return str2;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_1_2$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class g extends androidx.k.a.a {
        g(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("ALTER TABLE userPreference ADD COLUMN apkUrl TEXT DEFAULT '' NOT NULL");
            bVar.execSQL("ALTER TABLE userPreference ADD COLUMN mouUrl TEXT DEFAULT '' NOT NULL");
            bVar.execSQL("ALTER TABLE userPreference ADD COLUMN sopUrl TEXT DEFAULT '' NOT NULL");
            bVar.execSQL("ALTER TABLE userPreference ADD COLUMN csNumber TEXT DEFAULT '02150603333' NOT NULL");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_2_3$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class h extends androidx.k.a.a {
        h(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("ALTER TABLE user ADD COLUMN insurance TEXT DEFAULT '' NOT NULL");
            bVar.execSQL("ALTER TABLE user ADD COLUMN packingServiceEnabled TEXT DEFAULT '' NOT NULL");
            bVar.execSQL("ALTER TABLE user ADD COLUMN cashEnabled TEXT DEFAULT '' NOT NULL");
            bVar.execSQL("ALTER TABLE user ADD COLUMN mainBusiness TEXT DEFAULT '' NOT NULL");
            bVar.execSQL("ALTER TABLE user ADD COLUMN flightCodeEnabled TEXT DEFAULT '' NOT NULL");
            bVar.execSQL("ALTER TABLE user ADD COLUMN settings TEXT DEFAULT ''");
            bVar.execSQL("DROP TABLE userPreference");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS userPreference (preferenceKey TEXT NOT NULL, preferenceValue TEXT NOT NULL, PRIMARY KEY(preferenceKey))");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS packaging (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, label TEXT NOT NULL, price TEXT NOT NULL, description TEXT NOT NULL)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_3_4$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class i extends androidx.k.a.a {
        i(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("DROP TABLE packaging");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS packaging (label TEXT PRIMARY KEY NOT NULL, price TEXT NOT NULL, description TEXT NOT NULL)");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS itemValue (itemPrice INTEGER PRIMARY KEY NOT NULL)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_4_5$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class j extends androidx.k.a.a {
        j(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("ALTER TABLE user ADD COLUMN hasChangedPassword TEXT DEFAULT '' NOT NULL");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_5_6$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class k extends androidx.k.a.a {
        k(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("ALTER TABLE user ADD COLUMN ratingEnabled TEXT DEFAULT '' NOT NULL");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_6_7$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class l extends androidx.k.a.a {
        l(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("ALTER TABLE user ADD COLUMN bizaOrderEnabled TEXT DEFAULT 'false' NOT NULL");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_7_8$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class m extends androidx.k.a.a {
        m(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS profile (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, refId TEXT NOT NULL, phoneNo TEXT NOT NULL, birthday TEXT NOT NULL, birthPlace TEXT NOT NULL, email TEXT NOT NULL, startWork TEXT NOT NULL, endWork TEXT, status TEXT NOT NULL, npwp TEXT NOT NULL, branchName TEXT NOT NULL, bankName TEXT NOT NULL, bankAcct TEXT NOT NULL, bankAcctNo TEXT NOT NULL, marital TEXT NOT NULL )");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS partner (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, nir TEXT NOT NULL, agentStaffId TEXT NOT NULL, authToken TEXT NOT NULL, code TEXT NOT NULL, name TEXT NOT NULL, description TEXT NOT NULL)");
            bVar.execSQL("DROP TABLE user");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS user (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, userId TEXT NOT NULL, phoneNo TEXT NOT NULL, agenShopName TEXT NOT NULL, agentId TEXT NOT NULL, agentStaffId TEXT NOT NULL, agentShopAddress TEXT NOT NULL, agentShopDistrict TEXT NOT NULL, name TEXT NOT NULL, insurance TEXT NOT NULL, cashEnabled TEXT NOT NULL, packingServiceEnabled TEXT NOT NULL, mainBusiness TEXT NOT NULL, flightCodeEnabled TEXT NOT NULL, bizaOrderEnabled TEXT NOT NULL, ratingEnabled TEXT NOT NULL, hasChangedPassword TEXT NOT NULL)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$n */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_8_9$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class n extends androidx.k.a.a {
        n(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("DROP TABLE user");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS user (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, userId TEXT NOT NULL, phoneNo TEXT NOT NULL, agenShopName TEXT NOT NULL, agentId TEXT NOT NULL, agentStaffId TEXT NOT NULL, agentShopAddress TEXT NOT NULL, agentShopDistrict TEXT NOT NULL, name TEXT NOT NULL,insurance TEXT NOT NULL, cashEnabled TEXT NOT NULL, packingServiceEnabled TEXT NOT NULL, mainBusiness TEXT NOT NULL, flightCodeEnabled TEXT NOT NULL, bizaOrderEnabled TEXT NOT NULL, ratingEnabled TEXT NOT NULL, hasChangedPassword TEXT NOT NULL,createOrderEnabled TEXT NOT NULL,claimBulkyEnabled TEXT NOT NULL )");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$o */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_9_10$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class o extends androidx.k.a.a {
        o(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("DROP TABLE user");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS user (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, userId TEXT NOT NULL, phoneNo TEXT NOT NULL, agenShopName TEXT NOT NULL, agentId TEXT NOT NULL, agentStaffId TEXT NOT NULL, agentShopAddress TEXT NOT NULL, agentShopDistrict TEXT NOT NULL, name TEXT NOT NULL,insurance TEXT NOT NULL, cashEnabled TEXT NOT NULL, packingServiceEnabled TEXT NOT NULL, mainBusiness TEXT NOT NULL, flightCodeEnabled TEXT NOT NULL, bizaOrderEnabled TEXT NOT NULL, ratingEnabled TEXT NOT NULL, hasChangedPassword TEXT NOT NULL,createOrderEnabled TEXT NOT NULL,claimBulkyEnabled TEXT NOT NULL,mitraTitipPickupEnabled TEXT,mitraTitipDeliveryEnabled TEXT)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_10_11$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class b extends androidx.k.a.a {
        b(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("DROP TABLE user");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS user (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, userId TEXT NOT NULL, phoneNo TEXT NOT NULL, email TEXT NOT NULL, agentShopName TEXT NOT NULL, agentId TEXT NOT NULL, agentStaffId TEXT NOT NULL, agentShopAddress TEXT NOT NULL, agentShopDistrict TEXT NOT NULL, agentShopDistrictName TEXT NOT NULL,agentShopCity TEXT NOT NULL,agentShopPostcode TEXT NOT NULL,name TEXT NOT NULL,insurance TEXT NOT NULL, cashEnabled TEXT NOT NULL, packingServiceEnabled TEXT NOT NULL, mainBusiness TEXT NOT NULL, flightCodeEnabled TEXT NOT NULL, bizaOrderEnabled TEXT NOT NULL, ratingEnabled TEXT NOT NULL, hasChangedPassword TEXT NOT NULL,createOrderEnabled TEXT NOT NULL,claimBulkyEnabled TEXT NOT NULL,mitraTitipPickupEnabled TEXT,mitraTitipDeliveryEnabled TEXT)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_11_12$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class c extends androidx.k.a.a {
        c(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS nonfirebasenotif (\n    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    notificationId TEXT NOT NULL,\n    title TEXT NOT NULL,\n    description TEXT NOT NULL,\n    read INTEGER NOT NULL,\n    fileUrl TEXT,\n    lastSyncTime TEXT NOT NULL,\n    validFrom TEXT NOT NULL\n)");
            bVar.execSQL("CREATE UNIQUE INDEX index_nonfirebasenotif_notificationId \nON nonfirebasenotif(notificationId)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_12_13$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class d extends androidx.k.a.a {
        d(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("DROP TABLE user");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS user (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, userId TEXT NOT NULL, phoneNo TEXT NOT NULL, email TEXT NOT NULL, agentShopName TEXT NOT NULL, agentNik TEXT NOT NULL, agentId TEXT NOT NULL, agentStaffId TEXT NOT NULL, agentShopAddress TEXT NOT NULL, agentShopDistrict TEXT NOT NULL, agentShopDistrictName TEXT NOT NULL,agentShopCity TEXT NOT NULL,agentShopPostcode TEXT NOT NULL,name TEXT NOT NULL,insurance TEXT NOT NULL, cashEnabled TEXT NOT NULL, packingServiceEnabled TEXT NOT NULL, mainBusiness TEXT NOT NULL, flightCodeEnabled TEXT NOT NULL, bizaOrderEnabled TEXT NOT NULL, ratingEnabled TEXT NOT NULL, hasChangedPassword TEXT NOT NULL,createOrderEnabled TEXT NOT NULL,claimBulkyEnabled TEXT NOT NULL,mitraTitipPickupEnabled TEXT,mitraTitipDeliveryEnabled TEXT)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_13_14$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class e extends androidx.k.a.a {
        e(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("DROP TABLE user");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS user (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, userId TEXT NOT NULL, phoneNo TEXT NOT NULL, email TEXT NOT NULL, agentShopName TEXT NOT NULL, agentId TEXT NOT NULL, agentNik TEXT NOT NULL, agentStaffId TEXT NOT NULL, agentShopAddress TEXT NOT NULL, agentShopDistrict TEXT NOT NULL, agentShopDistrictName TEXT NOT NULL,agentShopCity TEXT NOT NULL,agentShopPostcode TEXT NOT NULL,name TEXT NOT NULL,insurance TEXT NOT NULL, cashEnabled TEXT NOT NULL, packingServiceEnabled TEXT NOT NULL, mainBusiness TEXT NOT NULL, flightCodeEnabled TEXT NOT NULL, bizaOrderEnabled TEXT NOT NULL, ratingEnabled TEXT NOT NULL, hasChangedPassword TEXT NOT NULL,createOrderEnabled TEXT NOT NULL,claimBulkyEnabled TEXT NOT NULL,mitraTitipPickupEnabled TEXT,mitraTitipDeliveryEnabled TEXT)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/db/app/DbLib$MIGRATION_14_15$1", "Landroidx/room/migration/Migration;", "migrate", BuildConfig.FLAVOR, "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class f extends androidx.k.a.a {
        f(int i, int i2) {
            super(i, i2);
        }

        @Override // androidx.k.a.a
        public void a(androidx.m.a.b bVar) {
            kotlin.jvm.internal.j.c(bVar, "database");
            bVar.execSQL("DROP TABLE user");
            bVar.execSQL("CREATE TABLE IF NOT EXISTS user (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, userId TEXT NOT NULL, phoneNo TEXT NOT NULL, email TEXT NOT NULL, agentShopName TEXT NOT NULL, agentId TEXT NOT NULL, agentNik TEXT NOT NULL, agentStaffId TEXT NOT NULL, agentShopAddress TEXT NOT NULL, agentShopDistrict TEXT NOT NULL, agentShopDistrictName TEXT NOT NULL,agentShopCity TEXT NOT NULL,agentShopPostcode TEXT NOT NULL,name TEXT NOT NULL,insurance TEXT NOT NULL, cashEnabled TEXT NOT NULL, packingServiceEnabled TEXT NOT NULL, mainBusiness TEXT NOT NULL, flightCodeEnabled TEXT NOT NULL, bizaOrderEnabled TEXT NOT NULL, ratingEnabled TEXT NOT NULL, hasChangedPassword TEXT NOT NULL,createOrderEnabled TEXT NOT NULL,claimBulkyEnabled TEXT NOT NULL,mitraTitipPickupEnabled TEXT,mitraDispatchDeliveryEnabled TEXT,jointPoint TEXT,isParent TEXT NOT NULL)");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.db.a.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/db/app/DbLib$Companion;", BuildConfig.FLAVOR, "()V", "database", "Lid/anteraja/maa/db/service/room/MitraAjaDb;", "getDatabase", "()Lid/anteraja/maa/db/service/room/MitraAjaDb;", "setDatabase", "(Lid/anteraja/maa/db/service/room/MitraAjaDb;)V", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        public final MitraAjaDb a() {
            MitraAjaDb mitraAjaDb = DbLib.f16660b;
            if (mitraAjaDb == null) {
                kotlin.jvm.internal.j.b("database");
            }
            return mitraAjaDb;
        }
    }
}
