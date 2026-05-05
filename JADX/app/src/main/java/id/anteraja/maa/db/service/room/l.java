package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.NonFirebaseNotifDb;
import id.anteraja.maa.db.service.room.NonFirebaseNotifDao;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class l implements NonFirebaseNotifDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.b f16746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.j f16747d;

    public l(androidx.k.f fVar) {
        this.f16744a = fVar;
        this.f16745b = new androidx.k.c<NonFirebaseNotifDb>(fVar) { // from class: id.anteraja.maa.db.service.room.l.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR ABORT INTO `nonfirebasenotif`(`id`,`notificationId`,`lastSyncTime`,`title`,`fileUrl`,`description`,`validFrom`,`read`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, NonFirebaseNotifDb nonFirebaseNotifDb) {
                fVar2.bindLong(1, nonFirebaseNotifDb.getId());
                if (nonFirebaseNotifDb.getNotificationId() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, nonFirebaseNotifDb.getNotificationId());
                }
                if (nonFirebaseNotifDb.getLastSyncTime() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, nonFirebaseNotifDb.getLastSyncTime());
                }
                if (nonFirebaseNotifDb.getTitle() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, nonFirebaseNotifDb.getTitle());
                }
                if (nonFirebaseNotifDb.getFileUrl() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, nonFirebaseNotifDb.getFileUrl());
                }
                if (nonFirebaseNotifDb.getDescription() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, nonFirebaseNotifDb.getDescription());
                }
                if (nonFirebaseNotifDb.getValidFrom() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, nonFirebaseNotifDb.getValidFrom());
                }
                fVar2.bindLong(8, nonFirebaseNotifDb.getRead() ? 1L : 0L);
            }
        };
        this.f16746c = new androidx.k.b<NonFirebaseNotifDb>(fVar) { // from class: id.anteraja.maa.db.service.room.l.2
            @Override // androidx.k.b, androidx.k.j
            public String a() {
                return "UPDATE OR ABORT `nonfirebasenotif` SET `id` = ?,`notificationId` = ?,`lastSyncTime` = ?,`title` = ?,`fileUrl` = ?,`description` = ?,`validFrom` = ?,`read` = ? WHERE `id` = ?";
            }

            @Override // androidx.k.b
            public void a(androidx.m.a.f fVar2, NonFirebaseNotifDb nonFirebaseNotifDb) {
                fVar2.bindLong(1, nonFirebaseNotifDb.getId());
                if (nonFirebaseNotifDb.getNotificationId() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, nonFirebaseNotifDb.getNotificationId());
                }
                if (nonFirebaseNotifDb.getLastSyncTime() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, nonFirebaseNotifDb.getLastSyncTime());
                }
                if (nonFirebaseNotifDb.getTitle() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, nonFirebaseNotifDb.getTitle());
                }
                if (nonFirebaseNotifDb.getFileUrl() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, nonFirebaseNotifDb.getFileUrl());
                }
                if (nonFirebaseNotifDb.getDescription() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, nonFirebaseNotifDb.getDescription());
                }
                if (nonFirebaseNotifDb.getValidFrom() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, nonFirebaseNotifDb.getValidFrom());
                }
                fVar2.bindLong(8, nonFirebaseNotifDb.getRead() ? 1L : 0L);
                fVar2.bindLong(9, nonFirebaseNotifDb.getId());
            }
        };
        this.f16747d = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.l.3
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM nonfirebasenotif";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.NonFirebaseNotifDao
    public void a(List<NonFirebaseNotifDb> list) {
        this.f16744a.f();
        try {
            this.f16745b.a((Iterable) list);
            this.f16744a.i();
        } finally {
            this.f16744a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.NonFirebaseNotifDao
    public int a(NonFirebaseNotifDb nonFirebaseNotifDb) {
        this.f16744a.f();
        try {
            int iA = this.f16746c.a(nonFirebaseNotifDb) + 0;
            this.f16744a.i();
            return iA;
        } finally {
            this.f16744a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.NonFirebaseNotifDao
    public void b(List<NonFirebaseNotifDb> list) {
        this.f16744a.f();
        try {
            NonFirebaseNotifDao.a.a(this, list);
            this.f16744a.i();
        } finally {
            this.f16744a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.NonFirebaseNotifDao
    public int b(NonFirebaseNotifDb nonFirebaseNotifDb) {
        this.f16744a.f();
        try {
            int iA = NonFirebaseNotifDao.a.a(this, nonFirebaseNotifDb);
            this.f16744a.i();
            return iA;
        } finally {
            this.f16744a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.NonFirebaseNotifDao
    public int c() {
        androidx.m.a.f fVarC = this.f16747d.c();
        this.f16744a.f();
        try {
            int iExecuteUpdateDelete = fVarC.executeUpdateDelete();
            this.f16744a.i();
            return iExecuteUpdateDelete;
        } finally {
            this.f16744a.g();
            this.f16747d.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.NonFirebaseNotifDao
    public String a() {
        androidx.k.i iVarA = androidx.k.i.a("SELECT lastSyncTime FROM nonfirebasenotif ORDER BY id DESC LIMIT 1", 0);
        Cursor cursorA = this.f16744a.a(iVarA);
        try {
            return cursorA.moveToFirst() ? cursorA.getString(0) : null;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }

    @Override // id.anteraja.maa.db.service.room.NonFirebaseNotifDao
    public List<NonFirebaseNotifDb> b() {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM nonfirebasenotif ORDER BY id DESC", 0);
        Cursor cursorA = this.f16744a.a(iVarA);
        try {
            int columnIndexOrThrow = cursorA.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = cursorA.getColumnIndexOrThrow("notificationId");
            int columnIndexOrThrow3 = cursorA.getColumnIndexOrThrow("lastSyncTime");
            int columnIndexOrThrow4 = cursorA.getColumnIndexOrThrow("title");
            int columnIndexOrThrow5 = cursorA.getColumnIndexOrThrow("fileUrl");
            int columnIndexOrThrow6 = cursorA.getColumnIndexOrThrow("description");
            int columnIndexOrThrow7 = cursorA.getColumnIndexOrThrow("validFrom");
            int columnIndexOrThrow8 = cursorA.getColumnIndexOrThrow("read");
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(new NonFirebaseNotifDb(cursorA.getInt(columnIndexOrThrow), cursorA.getString(columnIndexOrThrow2), cursorA.getString(columnIndexOrThrow3), cursorA.getString(columnIndexOrThrow4), cursorA.getString(columnIndexOrThrow5), cursorA.getString(columnIndexOrThrow6), cursorA.getString(columnIndexOrThrow7), cursorA.getInt(columnIndexOrThrow8) != 0));
            }
            return arrayList;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }
}
