package com.google.android.datatransport.runtime.scheduling.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class l extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static int f4803a = 4;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final a f4804d;
    private static final a e;
    private static final a f;
    private static final a g;
    private static final List<a> h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f4806c;

    public interface a {
        void upgrade(SQLiteDatabase sQLiteDatabase);
    }

    static {
        $$Lambda$l$eYDCBdl9QX4zG_UrzCE8MSdLt1k __lambda_l_eydcbdl9qx4zg_urzce8msdlt1k = new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$l$eYDCBdl9QX4zG_UrzCE8MSdLt1k
            @Override // com.google.android.datatransport.runtime.scheduling.a.l.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                l.e(sQLiteDatabase);
            }
        };
        f4804d = __lambda_l_eydcbdl9qx4zg_urzce8msdlt1k;
        $$Lambda$l$1VCS2cbcQqiNLjMY1hfnMjd_T3A __lambda_l_1vcs2cbcqqinljmy1hfnmjd_t3a = new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$l$1VCS2cbcQqiNLjMY1hfnMjd_T3A
            @Override // com.google.android.datatransport.runtime.scheduling.a.l.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                l.d(sQLiteDatabase);
            }
        };
        e = __lambda_l_1vcs2cbcqqinljmy1hfnmjd_t3a;
        $$Lambda$l$UPELZ2cJH5WhDEG_dQO0uxiSRQ8 __lambda_l_upelz2cjh5whdeg_dqo0uxisrq8 = new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$l$UPELZ2cJH5WhDEG_dQO0uxiSRQ8
            @Override // com.google.android.datatransport.runtime.scheduling.a.l.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        f = __lambda_l_upelz2cjh5whdeg_dqo0uxisrq8;
        $$Lambda$l$OvaOrNDnmjd0xCXgymEGdzIdMyY __lambda_l_ovaorndnmjd0xcxgymegdzidmyy = new a() { // from class: com.google.android.datatransport.runtime.scheduling.a.-$$Lambda$l$OvaOrNDnmjd0xCXgymEGdzIdMyY
            @Override // com.google.android.datatransport.runtime.scheduling.a.l.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                l.b(sQLiteDatabase);
            }
        };
        g = __lambda_l_ovaorndnmjd0xcxgymegdzidmyy;
        h = Arrays.asList(__lambda_l_eydcbdl9qx4zg_urzce8msdlt1k, __lambda_l_1vcs2cbcqqinljmy1hfnmjd_t3a, __lambda_l_upelz2cjh5whdeg_dqo0uxisrq8, __lambda_l_ovaorndnmjd0xcxgymegdzidmyy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)");
        sQLiteDatabase.execSQL("CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)");
        sQLiteDatabase.execSQL("CREATE INDEX events_backend_id on events(context_id)");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        sQLiteDatabase.execSQL("CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))");
    }

    l(Context context, String str, int i) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.f4806c = false;
        this.f4805b = i;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.f4806c = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        if (Build.VERSION.SDK_INT >= 16) {
            sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
        }
    }

    private void a(SQLiteDatabase sQLiteDatabase) {
        if (this.f4806c) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase, this.f4805b);
    }

    private void a(SQLiteDatabase sQLiteDatabase, int i) {
        a(sQLiteDatabase);
        a(sQLiteDatabase, 0, i);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        a(sQLiteDatabase);
        a(sQLiteDatabase, i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE events");
        sQLiteDatabase.execSQL("DROP TABLE event_metadata");
        sQLiteDatabase.execSQL("DROP TABLE transport_contexts");
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS event_payloads");
        a(sQLiteDatabase, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        a(sQLiteDatabase);
    }

    private void a(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        List<a> list = h;
        if (i2 <= list.size()) {
            while (i < i2) {
                h.get(i).upgrade(sQLiteDatabase);
                i++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i + " to " + i2 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }
}
