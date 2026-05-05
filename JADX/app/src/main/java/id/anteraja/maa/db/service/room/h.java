package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements MaaPackagingDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.b f16731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.j f16732d;

    public h(androidx.k.f fVar) {
        this.f16729a = fVar;
        this.f16730b = new androidx.k.c<MaaPackaging>(fVar) { // from class: id.anteraja.maa.db.service.room.h.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR REPLACE INTO `packaging`(`label`,`price`,`description`) VALUES (?,?,?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, MaaPackaging maaPackaging) {
                if (maaPackaging.getLabel() == null) {
                    fVar2.bindNull(1);
                } else {
                    fVar2.bindString(1, maaPackaging.getLabel());
                }
                if (maaPackaging.getPrice() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, maaPackaging.getPrice());
                }
                if (maaPackaging.getDescription() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, maaPackaging.getDescription());
                }
            }
        };
        this.f16731c = new androidx.k.b<MaaPackaging>(fVar) { // from class: id.anteraja.maa.db.service.room.h.2
            @Override // androidx.k.b, androidx.k.j
            public String a() {
                return "UPDATE OR ABORT `packaging` SET `label` = ?,`price` = ?,`description` = ? WHERE `label` = ?";
            }

            @Override // androidx.k.b
            public void a(androidx.m.a.f fVar2, MaaPackaging maaPackaging) {
                if (maaPackaging.getLabel() == null) {
                    fVar2.bindNull(1);
                } else {
                    fVar2.bindString(1, maaPackaging.getLabel());
                }
                if (maaPackaging.getPrice() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, maaPackaging.getPrice());
                }
                if (maaPackaging.getDescription() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, maaPackaging.getDescription());
                }
                if (maaPackaging.getLabel() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, maaPackaging.getLabel());
                }
            }
        };
        this.f16732d = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.h.3
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM packaging";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.MaaPackagingDao
    public void a(List<MaaPackaging> list) {
        this.f16729a.f();
        try {
            this.f16730b.a((Iterable) list);
            this.f16729a.i();
        } finally {
            this.f16729a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaPackagingDao
    public void b() {
        androidx.m.a.f fVarC = this.f16732d.c();
        this.f16729a.f();
        try {
            fVarC.executeUpdateDelete();
            this.f16729a.i();
        } finally {
            this.f16729a.g();
            this.f16732d.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaPackagingDao
    public List<MaaPackaging> a() {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM packaging", 0);
        Cursor cursorA = this.f16729a.a(iVarA);
        try {
            int columnIndexOrThrow = cursorA.getColumnIndexOrThrow("label");
            int columnIndexOrThrow2 = cursorA.getColumnIndexOrThrow("price");
            int columnIndexOrThrow3 = cursorA.getColumnIndexOrThrow("description");
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(new MaaPackaging(cursorA.getString(columnIndexOrThrow), cursorA.getString(columnIndexOrThrow2), cursorA.getString(columnIndexOrThrow3)));
            }
            return arrayList;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }
}
