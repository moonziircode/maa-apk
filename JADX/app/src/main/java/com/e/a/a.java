package com.e.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4434a = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f4436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SQLiteDatabase.CursorFactory f4437d;
    private final int e;
    private SQLiteDatabase f;
    private boolean g;
    private String h;
    private String i;
    private String j;
    private int k;

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    public a(Context context, String str, String str2, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        super(context, str, cursorFactory, i);
        this.f = null;
        this.g = false;
        this.k = 0;
        if (i < 1) {
            throw new IllegalArgumentException("Version must be >= 1, was " + i);
        }
        if (str == null) {
            throw new IllegalArgumentException("Database name cannot be null");
        }
        this.f4435b = context;
        this.f4436c = str;
        this.f4437d = cursorFactory;
        this.e = i;
        this.i = "databases/" + str;
        if (str2 != null) {
            this.h = str2;
        } else {
            this.h = context.getApplicationInfo().dataDir + "/databases";
        }
        this.j = "databases/" + str + "_upgrade_%s-%s.sql";
    }

    public a(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i) {
        this(context, str, null, cursorFactory, i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getWritableDatabase() {
        SQLiteDatabase sQLiteDatabase = this.f;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen() && !this.f.isReadOnly()) {
            return this.f;
        }
        if (this.g) {
            throw new IllegalStateException("getWritableDatabase called recursively");
        }
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            this.g = true;
            sQLiteDatabaseA = a(false);
            int version = sQLiteDatabaseA.getVersion();
            if (version != 0 && version < this.k) {
                sQLiteDatabaseA = a(true);
                sQLiteDatabaseA.setVersion(this.e);
                version = sQLiteDatabaseA.getVersion();
            }
            if (version != this.e) {
                sQLiteDatabaseA.beginTransaction();
                try {
                    if (version == 0) {
                        onCreate(sQLiteDatabaseA);
                    } else {
                        if (version > this.e) {
                            Log.w(f4434a, "Can't downgrade read-only database from version " + version + " to " + this.e + ": " + sQLiteDatabaseA.getPath());
                        }
                        onUpgrade(sQLiteDatabaseA, version, this.e);
                    }
                    sQLiteDatabaseA.setVersion(this.e);
                    sQLiteDatabaseA.setTransactionSuccessful();
                    sQLiteDatabaseA.endTransaction();
                } catch (Throwable th) {
                    sQLiteDatabaseA.endTransaction();
                    throw th;
                }
            }
            onOpen(sQLiteDatabaseA);
            this.g = false;
            SQLiteDatabase sQLiteDatabase2 = this.f;
            if (sQLiteDatabase2 != null) {
                try {
                    sQLiteDatabase2.close();
                } catch (Exception unused) {
                }
            }
            this.f = sQLiteDatabaseA;
            return sQLiteDatabaseA;
        } catch (Throwable th2) {
            this.g = false;
            if (sQLiteDatabaseA != null) {
                sQLiteDatabaseA.close();
            }
            throw th2;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public synchronized SQLiteDatabase getReadableDatabase() {
        SQLiteDatabase sQLiteDatabase = this.f;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            return this.f;
        }
        if (this.g) {
            throw new IllegalStateException("getReadableDatabase called recursively");
        }
        try {
            return getWritableDatabase();
        } catch (SQLiteException e) {
            if (this.f4436c == null) {
                throw e;
            }
            String str = f4434a;
            Log.e(str, "Couldn't open " + this.f4436c + " for writing (will try read-only):", e);
            SQLiteDatabase sQLiteDatabase2 = null;
            try {
                this.g = true;
                String path = this.f4435b.getDatabasePath(this.f4436c).getPath();
                SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(path, this.f4437d, 1);
                if (sQLiteDatabaseOpenDatabase.getVersion() != this.e) {
                    throw new SQLiteException("Can't upgrade read-only database from version " + sQLiteDatabaseOpenDatabase.getVersion() + " to " + this.e + ": " + path);
                }
                onOpen(sQLiteDatabaseOpenDatabase);
                Log.w(str, "Opened " + this.f4436c + " in read-only mode");
                this.f = sQLiteDatabaseOpenDatabase;
                this.g = false;
                if (sQLiteDatabaseOpenDatabase != null && sQLiteDatabaseOpenDatabase != sQLiteDatabaseOpenDatabase) {
                    sQLiteDatabaseOpenDatabase.close();
                }
                return sQLiteDatabaseOpenDatabase;
            } catch (Throwable th) {
                this.g = false;
                if (0 != 0 && null != this.f) {
                    sQLiteDatabase2.close();
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        if (this.g) {
            throw new IllegalStateException("Closed during initialization");
        }
        SQLiteDatabase sQLiteDatabase = this.f;
        if (sQLiteDatabase != null && sQLiteDatabase.isOpen()) {
            this.f.close();
            this.f = null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        String str = f4434a;
        Log.w(str, "Upgrading database " + this.f4436c + " from version " + i + " to " + i2 + "...");
        ArrayList<String> arrayList = new ArrayList<>();
        a(i, i2 + (-1), i2, arrayList);
        if (arrayList.isEmpty()) {
            Log.e(str, "no upgrade script path from " + i + " to " + i2);
            throw new C0111a("no upgrade script path from " + i + " to " + i2);
        }
        Collections.sort(arrayList, new c());
        for (String str2 : arrayList) {
            try {
                Log.w(f4434a, "processing upgrade: " + str2);
                String strB = b.b(this.f4435b.getAssets().open(str2));
                if (strB != null) {
                    for (String str3 : b.a(strB, ';')) {
                        if (str3.trim().length() > 0) {
                            sQLiteDatabase.execSQL(str3);
                        }
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        Log.w(f4434a, "Successfully upgraded database " + this.f4436c + " from version " + i + " to " + i2);
    }

    private SQLiteDatabase a(boolean z) throws C0111a {
        StringBuilder sb = new StringBuilder();
        sb.append(this.h);
        sb.append("/");
        sb.append(this.f4436c);
        SQLiteDatabase sQLiteDatabaseA = new File(sb.toString()).exists() ? a() : null;
        if (sQLiteDatabaseA == null) {
            b();
            return a();
        }
        if (!z) {
            return sQLiteDatabaseA;
        }
        Log.w(f4434a, "forcing database upgrade!");
        b();
        return a();
    }

    private SQLiteDatabase a() {
        try {
            SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(this.h + "/" + this.f4436c, this.f4437d, 0);
            Log.i(f4434a, "successfully opened database " + this.f4436c);
            return sQLiteDatabaseOpenDatabase;
        } catch (SQLiteException e) {
            Log.w(f4434a, "could not open database " + this.f4436c + " - " + e.getMessage());
            return null;
        }
    }

    private void b() throws C0111a {
        InputStream inputStreamOpen;
        Log.w(f4434a, "copying database from assets...");
        String str = this.i;
        String str2 = this.h + "/" + this.f4436c;
        boolean z = false;
        try {
            try {
                try {
                    inputStreamOpen = this.f4435b.getAssets().open(str);
                } catch (IOException unused) {
                    inputStreamOpen = this.f4435b.getAssets().open(str + ".zip");
                    z = true;
                }
            } catch (IOException e) {
                C0111a c0111a = new C0111a("Missing " + this.i + " file (or .zip, .gz archive) in assets, or target folder not writable");
                c0111a.setStackTrace(e.getStackTrace());
                throw c0111a;
            }
        } catch (IOException unused2) {
            inputStreamOpen = this.f4435b.getAssets().open(str + ".gz");
        }
        try {
            File file = new File(this.h + "/");
            if (!file.exists()) {
                file.mkdir();
            }
            if (z) {
                ZipInputStream zipInputStreamA = b.a(inputStreamOpen);
                if (zipInputStreamA == null) {
                    throw new C0111a("Archive is missing a SQLite database file");
                }
                b.a(zipInputStreamA, new FileOutputStream(str2));
            } else {
                b.a(inputStreamOpen, new FileOutputStream(str2));
            }
            Log.w(f4434a, "database copy complete");
        } catch (IOException e2) {
            C0111a c0111a2 = new C0111a("Unable to write " + str2 + " to data directory");
            c0111a2.setStackTrace(e2.getStackTrace());
            throw c0111a2;
        }
    }

    private InputStream a(int i, int i2) {
        String str = String.format(this.j, Integer.valueOf(i), Integer.valueOf(i2));
        try {
            return this.f4435b.getAssets().open(str);
        } catch (IOException unused) {
            Log.w(f4434a, "missing database upgrade script: " + str);
            return null;
        }
    }

    private void a(int i, int i2, int i3, ArrayList<String> arrayList) {
        int i4;
        if (a(i2, i3) != null) {
            arrayList.add(String.format(this.j, Integer.valueOf(i2), Integer.valueOf(i3)));
            i4 = i2 - 1;
        } else {
            i4 = i2 - 1;
            i2 = i3;
        }
        if (i4 < i) {
            return;
        }
        a(i, i4, i2, arrayList);
    }

    /* JADX INFO: renamed from: com.e.a.a$a, reason: collision with other inner class name */
    public static class C0111a extends SQLiteException {
        public C0111a() {
        }

        public C0111a(String str) {
            super(str);
        }
    }
}
