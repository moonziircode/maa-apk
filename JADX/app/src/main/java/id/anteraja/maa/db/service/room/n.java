package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.Partner;

/* JADX INFO: loaded from: classes2.dex */
public final class n implements PartnerDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.b f16753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.j f16754d;

    public n(androidx.k.f fVar) {
        this.f16751a = fVar;
        this.f16752b = new androidx.k.c<Partner>(fVar) { // from class: id.anteraja.maa.db.service.room.n.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR FAIL INTO `partner`(`id`,`nir`,`agentStaffId`,`authToken`,`code`,`name`,`description`) VALUES (?,?,?,?,?,?,?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, Partner partner) {
                fVar2.bindLong(1, partner.getId());
                if (partner.getNir() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, partner.getNir());
                }
                if (partner.getAgentStaffId() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, partner.getAgentStaffId());
                }
                if (partner.getAuthToken() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, partner.getAuthToken());
                }
                if (partner.getCode() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, partner.getCode());
                }
                if (partner.getName() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, partner.getName());
                }
                if (partner.getDescription() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, partner.getDescription());
                }
            }
        };
        this.f16753c = new androidx.k.b<Partner>(fVar) { // from class: id.anteraja.maa.db.service.room.n.2
            @Override // androidx.k.b, androidx.k.j
            public String a() {
                return "UPDATE OR ABORT `partner` SET `id` = ?,`nir` = ?,`agentStaffId` = ?,`authToken` = ?,`code` = ?,`name` = ?,`description` = ? WHERE `id` = ?";
            }

            @Override // androidx.k.b
            public void a(androidx.m.a.f fVar2, Partner partner) {
                fVar2.bindLong(1, partner.getId());
                if (partner.getNir() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, partner.getNir());
                }
                if (partner.getAgentStaffId() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, partner.getAgentStaffId());
                }
                if (partner.getAuthToken() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, partner.getAuthToken());
                }
                if (partner.getCode() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, partner.getCode());
                }
                if (partner.getName() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, partner.getName());
                }
                if (partner.getDescription() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, partner.getDescription());
                }
                fVar2.bindLong(8, partner.getId());
            }
        };
        this.f16754d = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.n.3
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM partner";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.PartnerDao
    public void a(Partner partner) {
        this.f16751a.f();
        try {
            this.f16752b.a(partner);
            this.f16751a.i();
        } finally {
            this.f16751a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.PartnerDao
    public void b() {
        androidx.m.a.f fVarC = this.f16754d.c();
        this.f16751a.f();
        try {
            fVarC.executeUpdateDelete();
            this.f16751a.i();
        } finally {
            this.f16751a.g();
            this.f16754d.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.PartnerDao
    public Partner a() {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM partner limit 1", 0);
        Cursor cursorA = this.f16751a.a(iVarA);
        try {
            return cursorA.moveToFirst() ? new Partner(cursorA.getInt(cursorA.getColumnIndexOrThrow("id")), cursorA.getString(cursorA.getColumnIndexOrThrow("nir")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentStaffId")), cursorA.getString(cursorA.getColumnIndexOrThrow("authToken")), cursorA.getString(cursorA.getColumnIndexOrThrow("code")), cursorA.getString(cursorA.getColumnIndexOrThrow("name")), cursorA.getString(cursorA.getColumnIndexOrThrow("description"))) : null;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }
}
