package androidx.m.a;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
public interface c {

    /* JADX INFO: renamed from: androidx.m.a.c$c, reason: collision with other inner class name */
    public interface InterfaceC0069c {
        c create(b bVar);
    }

    androidx.m.a.b getWritableDatabase();

    void setWriteAheadLoggingEnabled(boolean z);

    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2751a;

        public void a(androidx.m.a.b bVar) {
        }

        public abstract void a(androidx.m.a.b bVar, int i, int i2);

        public abstract void b(androidx.m.a.b bVar);

        public void c(androidx.m.a.b bVar) {
        }

        public a(int i) {
            this.f2751a = i;
        }

        public void b(androidx.m.a.b bVar, int i, int i2) {
            throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
        }

        public void d(androidx.m.a.b bVar) {
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + bVar.getPath());
            if (!bVar.isOpen()) {
                a(bVar.getPath());
                return;
            }
            List<Pair<String, String>> attachedDbs = null;
            try {
                try {
                    attachedDbs = bVar.getAttachedDbs();
                } finally {
                    if (attachedDbs != null) {
                        Iterator<Pair<String, String>> it = attachedDbs.iterator();
                        while (it.hasNext()) {
                            a((String) it.next().second);
                        }
                    } else {
                        a(bVar.getPath());
                    }
                }
            } catch (SQLiteException unused) {
            }
            try {
                bVar.close();
            } catch (IOException unused2) {
            }
        }

        private void a(String str) {
            if (str.equalsIgnoreCase(SQLiteDatabase.MEMORY) || str.trim().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                if (Build.VERSION.SDK_INT >= 16) {
                    android.database.sqlite.SQLiteDatabase.deleteDatabase(new File(str));
                } else {
                    try {
                        if (!new File(str).delete()) {
                            Log.e("SupportSQLite", "Could not delete the database file " + str);
                        }
                    } catch (Exception e) {
                        Log.e("SupportSQLite", "error while deleting corrupted database file", e);
                    }
                }
            } catch (Exception e2) {
                Log.w("SupportSQLite", "delete failed: ", e2);
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f2752a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f2753b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final a f2754c;

        b(Context context, String str, a aVar) {
            this.f2752a = context;
            this.f2753b = str;
            this.f2754c = aVar;
        }

        public static a a(Context context) {
            return new a(context);
        }

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Context f2755a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            String f2756b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            a f2757c;

            public b a() {
                a aVar = this.f2757c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                Context context = this.f2755a;
                if (context == null) {
                    throw new IllegalArgumentException("Must set a non-null context to create the configuration.");
                }
                return new b(context, this.f2756b, aVar);
            }

            a(Context context) {
                this.f2755a = context;
            }

            public a a(String str) {
                this.f2756b = str;
                return this;
            }

            public a a(a aVar) {
                this.f2757c = aVar;
                return this;
            }
        }
    }
}
