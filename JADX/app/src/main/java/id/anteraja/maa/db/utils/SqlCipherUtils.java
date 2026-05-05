package id.anteraja.maa.db.utils;

import android.content.Context;
import com.karumi.dexter.BuildConfig;
import java.io.File;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SQLiteStatement;

/* JADX INFO: renamed from: id.anteraja.maa.db.b.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ(\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\b¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/db/utils/SqlCipherUtils;", BuildConfig.FLAVOR, "()V", "decryptTo", BuildConfig.FLAVOR, "ctxt", "Landroid/content/Context;", "originalFile", "Ljava/io/File;", "targetFile", "passphrase", BuildConfig.FLAVOR, "encryptTo", "getDatabaseState", "Lid/anteraja/maa/db/utils/SqlCipherUtils$State;", "dbPath", "State", "db_release"}, k = 1, mv = {1, 1, 15})
public final class SqlCipherUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SqlCipherUtils f16663a = new SqlCipherUtils();

    /* JADX INFO: renamed from: id.anteraja.maa.db.b.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/db/utils/SqlCipherUtils$State;", BuildConfig.FLAVOR, "(Ljava/lang/String;I)V", "DOES_NOT_EXIST", "UNENCRYPTED", "ENCRYPTED", "db_release"}, k = 1, mv = {1, 1, 15})
    public enum a {
        DOES_NOT_EXIST,
        UNENCRYPTED,
        ENCRYPTED
    }

    private SqlCipherUtils() {
    }

    public final a a(Context context, File file) {
        a aVar;
        j.c(context, "ctxt");
        j.c(file, "dbPath");
        SQLiteDatabase.loadLibs(context);
        if (file.exists()) {
            SQLiteDatabase sQLiteDatabaseOpenDatabase = (SQLiteDatabase) null;
            try {
                try {
                    sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), BuildConfig.FLAVOR, (SQLiteDatabase.CursorFactory) null, 1);
                    j.a((Object) sQLiteDatabaseOpenDatabase, "db");
                    sQLiteDatabaseOpenDatabase.getVersion();
                    aVar = a.UNENCRYPTED;
                } catch (Exception unused) {
                    aVar = a.ENCRYPTED;
                    if (sQLiteDatabaseOpenDatabase != null) {
                    }
                    return aVar;
                }
                sQLiteDatabaseOpenDatabase.close();
                return aVar;
            } catch (Throwable th) {
                if (sQLiteDatabaseOpenDatabase != null) {
                    sQLiteDatabaseOpenDatabase.close();
                }
                throw th;
            }
        }
        return a.DOES_NOT_EXIST;
    }

    public final void a(Context context, File file, File file2, byte[] bArr) {
        j.c(context, "ctxt");
        j.c(file, "originalFile");
        j.c(file2, "targetFile");
        SQLiteDatabase.loadLibs(context);
        if (file.exists()) {
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(file.getAbsolutePath(), BuildConfig.FLAVOR, (SQLiteDatabase.CursorFactory) null, 0);
            j.a((Object) sQLiteDatabaseOpenDatabase, "originalDb");
            int version = sQLiteDatabaseOpenDatabase.getVersion();
            sQLiteDatabaseOpenDatabase.close();
            SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openOrCreateDatabase(file2.getAbsolutePath(), bArr, (SQLiteDatabase.CursorFactory) null);
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabaseOpenOrCreateDatabase.compileStatement("ATTACH DATABASE ? AS plaintext KEY ''");
            sQLiteStatementCompileStatement.bindString(1, file.getAbsolutePath());
            sQLiteStatementCompileStatement.execute();
            sQLiteDatabaseOpenOrCreateDatabase.rawExecSQL("SELECT sqlcipher_export('main', 'plaintext')");
            sQLiteDatabaseOpenOrCreateDatabase.rawExecSQL("DETACH DATABASE plaintext");
            j.a((Object) sQLiteDatabaseOpenOrCreateDatabase, "db");
            sQLiteDatabaseOpenOrCreateDatabase.setVersion(version);
            sQLiteStatementCompileStatement.close();
            sQLiteDatabaseOpenOrCreateDatabase.close();
            return;
        }
        throw new FileNotFoundException(file.getAbsolutePath() + " not found");
    }
}
