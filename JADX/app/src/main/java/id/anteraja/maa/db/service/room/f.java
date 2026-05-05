package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.MaaNotificationDb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements MaaNotificationDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.j f16724c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.j f16725d;

    public f(androidx.k.f fVar) {
        this.f16722a = fVar;
        this.f16723b = new androidx.k.c<MaaNotificationDb>(fVar) { // from class: id.anteraja.maa.db.service.room.f.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR REPLACE INTO `notification`(`id`,`title`,`body`,`event`,`type`,`code`,`group`,`timestamp`,`unread`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, MaaNotificationDb maaNotificationDb) {
                fVar2.bindLong(1, maaNotificationDb.getId());
                if (maaNotificationDb.getTitle() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, maaNotificationDb.getTitle());
                }
                if (maaNotificationDb.getBody() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, maaNotificationDb.getBody());
                }
                if (maaNotificationDb.getEvent() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, maaNotificationDb.getEvent());
                }
                if (maaNotificationDb.getType() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, maaNotificationDb.getType());
                }
                if (maaNotificationDb.getCode() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, maaNotificationDb.getCode());
                }
                if (maaNotificationDb.getGroup() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, maaNotificationDb.getGroup());
                }
                fVar2.bindLong(8, maaNotificationDb.getTimestamp());
                fVar2.bindLong(9, maaNotificationDb.getUnread() ? 1L : 0L);
            }
        };
        this.f16724c = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.f.2
            @Override // androidx.k.j
            public String a() {
                return "UPDATE notification SET unread = 0 WHERE id = ?";
            }
        };
        this.f16725d = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.f.3
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM notification";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.MaaNotificationDao
    public void a(MaaNotificationDb maaNotificationDb) {
        this.f16722a.f();
        try {
            this.f16723b.a(maaNotificationDb);
            this.f16722a.i();
        } finally {
            this.f16722a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaNotificationDao
    public void a(int i) {
        androidx.m.a.f fVarC = this.f16724c.c();
        this.f16722a.f();
        try {
            fVarC.bindLong(1, i);
            fVarC.executeUpdateDelete();
            this.f16722a.i();
        } finally {
            this.f16722a.g();
            this.f16724c.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaNotificationDao
    public void c() {
        androidx.m.a.f fVarC = this.f16725d.c();
        this.f16722a.f();
        try {
            fVarC.executeUpdateDelete();
            this.f16722a.i();
        } finally {
            this.f16722a.g();
            this.f16725d.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaNotificationDao
    public List<MaaNotificationDb> a() {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM notification ORDER BY timestamp DESC", 0);
        Cursor cursorA = this.f16722a.a(iVarA);
        try {
            int columnIndexOrThrow = cursorA.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = cursorA.getColumnIndexOrThrow("title");
            int columnIndexOrThrow3 = cursorA.getColumnIndexOrThrow("body");
            int columnIndexOrThrow4 = cursorA.getColumnIndexOrThrow("event");
            int columnIndexOrThrow5 = cursorA.getColumnIndexOrThrow("type");
            int columnIndexOrThrow6 = cursorA.getColumnIndexOrThrow("code");
            int columnIndexOrThrow7 = cursorA.getColumnIndexOrThrow("group");
            int columnIndexOrThrow8 = cursorA.getColumnIndexOrThrow("timestamp");
            int columnIndexOrThrow9 = cursorA.getColumnIndexOrThrow("unread");
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(new MaaNotificationDb(cursorA.getInt(columnIndexOrThrow), cursorA.getString(columnIndexOrThrow2), cursorA.getString(columnIndexOrThrow3), cursorA.getString(columnIndexOrThrow4), cursorA.getString(columnIndexOrThrow5), cursorA.getString(columnIndexOrThrow6), cursorA.getString(columnIndexOrThrow7), cursorA.getLong(columnIndexOrThrow8), cursorA.getInt(columnIndexOrThrow9) != 0));
            }
            return arrayList;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaNotificationDao
    public MaaNotificationDb a(long j, String str) {
        MaaNotificationDb maaNotificationDb;
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM notification WHERE timestamp = ? AND code = ? LIMIT 1", 2);
        iVarA.bindLong(1, j);
        if (str == null) {
            iVarA.bindNull(2);
        } else {
            iVarA.bindString(2, str);
        }
        Cursor cursorA = this.f16722a.a(iVarA);
        try {
            int columnIndexOrThrow = cursorA.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = cursorA.getColumnIndexOrThrow("title");
            int columnIndexOrThrow3 = cursorA.getColumnIndexOrThrow("body");
            int columnIndexOrThrow4 = cursorA.getColumnIndexOrThrow("event");
            int columnIndexOrThrow5 = cursorA.getColumnIndexOrThrow("type");
            int columnIndexOrThrow6 = cursorA.getColumnIndexOrThrow("code");
            int columnIndexOrThrow7 = cursorA.getColumnIndexOrThrow("group");
            int columnIndexOrThrow8 = cursorA.getColumnIndexOrThrow("timestamp");
            int columnIndexOrThrow9 = cursorA.getColumnIndexOrThrow("unread");
            if (cursorA.moveToFirst()) {
                maaNotificationDb = new MaaNotificationDb(cursorA.getInt(columnIndexOrThrow), cursorA.getString(columnIndexOrThrow2), cursorA.getString(columnIndexOrThrow3), cursorA.getString(columnIndexOrThrow4), cursorA.getString(columnIndexOrThrow5), cursorA.getString(columnIndexOrThrow6), cursorA.getString(columnIndexOrThrow7), cursorA.getLong(columnIndexOrThrow8), cursorA.getInt(columnIndexOrThrow9) != 0);
            } else {
                maaNotificationDb = null;
            }
            return maaNotificationDb;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaNotificationDao
    public int b() {
        androidx.k.i iVarA = androidx.k.i.a("SELECT COUNT(unread) FROM notification WHERE unread = 1", 0);
        Cursor cursorA = this.f16722a.a(iVarA);
        try {
            return cursorA.moveToFirst() ? cursorA.getInt(0) : 0;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }
}
