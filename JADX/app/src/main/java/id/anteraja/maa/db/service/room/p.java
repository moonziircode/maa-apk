package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.Profile;

/* JADX INFO: loaded from: classes2.dex */
public final class p implements ProfileDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16759b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.b f16760c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.j f16761d;

    public p(androidx.k.f fVar) {
        this.f16758a = fVar;
        this.f16759b = new androidx.k.c<Profile>(fVar) { // from class: id.anteraja.maa.db.service.room.p.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR FAIL INTO `profile`(`id`,`refId`,`phoneNo`,`birthday`,`birthPlace`,`email`,`startWork`,`endWork`,`status`,`npwp`,`branchName`,`bankName`,`bankAcct`,`bankAcctNo`,`marital`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, Profile profile) {
                fVar2.bindLong(1, profile.getId());
                if (profile.getRefId() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, profile.getRefId());
                }
                if (profile.getPhoneNo() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, profile.getPhoneNo());
                }
                if (profile.getBirthday() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, profile.getBirthday());
                }
                if (profile.getBirthPlace() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, profile.getBirthPlace());
                }
                if (profile.getEmail() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, profile.getEmail());
                }
                if (profile.getStartWork() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, profile.getStartWork());
                }
                if (profile.getEndWork() == null) {
                    fVar2.bindNull(8);
                } else {
                    fVar2.bindString(8, profile.getEndWork());
                }
                if (profile.getStatus() == null) {
                    fVar2.bindNull(9);
                } else {
                    fVar2.bindString(9, profile.getStatus());
                }
                if (profile.getNpwp() == null) {
                    fVar2.bindNull(10);
                } else {
                    fVar2.bindString(10, profile.getNpwp());
                }
                if (profile.getBranchName() == null) {
                    fVar2.bindNull(11);
                } else {
                    fVar2.bindString(11, profile.getBranchName());
                }
                if (profile.getBankName() == null) {
                    fVar2.bindNull(12);
                } else {
                    fVar2.bindString(12, profile.getBankName());
                }
                if (profile.getBankAcct() == null) {
                    fVar2.bindNull(13);
                } else {
                    fVar2.bindString(13, profile.getBankAcct());
                }
                if (profile.getBankAcctNo() == null) {
                    fVar2.bindNull(14);
                } else {
                    fVar2.bindString(14, profile.getBankAcctNo());
                }
                if (profile.getMarital() == null) {
                    fVar2.bindNull(15);
                } else {
                    fVar2.bindString(15, profile.getMarital());
                }
            }
        };
        this.f16760c = new androidx.k.b<Profile>(fVar) { // from class: id.anteraja.maa.db.service.room.p.2
            @Override // androidx.k.b, androidx.k.j
            public String a() {
                return "UPDATE OR ABORT `profile` SET `id` = ?,`refId` = ?,`phoneNo` = ?,`birthday` = ?,`birthPlace` = ?,`email` = ?,`startWork` = ?,`endWork` = ?,`status` = ?,`npwp` = ?,`branchName` = ?,`bankName` = ?,`bankAcct` = ?,`bankAcctNo` = ?,`marital` = ? WHERE `id` = ?";
            }

            @Override // androidx.k.b
            public void a(androidx.m.a.f fVar2, Profile profile) {
                fVar2.bindLong(1, profile.getId());
                if (profile.getRefId() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, profile.getRefId());
                }
                if (profile.getPhoneNo() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, profile.getPhoneNo());
                }
                if (profile.getBirthday() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, profile.getBirthday());
                }
                if (profile.getBirthPlace() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, profile.getBirthPlace());
                }
                if (profile.getEmail() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, profile.getEmail());
                }
                if (profile.getStartWork() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, profile.getStartWork());
                }
                if (profile.getEndWork() == null) {
                    fVar2.bindNull(8);
                } else {
                    fVar2.bindString(8, profile.getEndWork());
                }
                if (profile.getStatus() == null) {
                    fVar2.bindNull(9);
                } else {
                    fVar2.bindString(9, profile.getStatus());
                }
                if (profile.getNpwp() == null) {
                    fVar2.bindNull(10);
                } else {
                    fVar2.bindString(10, profile.getNpwp());
                }
                if (profile.getBranchName() == null) {
                    fVar2.bindNull(11);
                } else {
                    fVar2.bindString(11, profile.getBranchName());
                }
                if (profile.getBankName() == null) {
                    fVar2.bindNull(12);
                } else {
                    fVar2.bindString(12, profile.getBankName());
                }
                if (profile.getBankAcct() == null) {
                    fVar2.bindNull(13);
                } else {
                    fVar2.bindString(13, profile.getBankAcct());
                }
                if (profile.getBankAcctNo() == null) {
                    fVar2.bindNull(14);
                } else {
                    fVar2.bindString(14, profile.getBankAcctNo());
                }
                if (profile.getMarital() == null) {
                    fVar2.bindNull(15);
                } else {
                    fVar2.bindString(15, profile.getMarital());
                }
                fVar2.bindLong(16, profile.getId());
            }
        };
        this.f16761d = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.p.3
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM profile";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.ProfileDao
    public void a(Profile profile) {
        this.f16758a.f();
        try {
            this.f16759b.a(profile);
            this.f16758a.i();
        } finally {
            this.f16758a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.ProfileDao
    public void b() {
        androidx.m.a.f fVarC = this.f16761d.c();
        this.f16758a.f();
        try {
            fVarC.executeUpdateDelete();
            this.f16758a.i();
        } finally {
            this.f16758a.g();
            this.f16761d.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.ProfileDao
    public Profile a() throws Throwable {
        androidx.k.i iVar;
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM profile limit 1", 0);
        Cursor cursorA = this.f16758a.a(iVarA);
        try {
            iVar = iVarA;
        } catch (Throwable th) {
            th = th;
            iVar = iVarA;
        }
        try {
            Profile profile = cursorA.moveToFirst() ? new Profile(cursorA.getInt(cursorA.getColumnIndexOrThrow("id")), cursorA.getString(cursorA.getColumnIndexOrThrow("refId")), cursorA.getString(cursorA.getColumnIndexOrThrow("phoneNo")), cursorA.getString(cursorA.getColumnIndexOrThrow("birthday")), cursorA.getString(cursorA.getColumnIndexOrThrow("birthPlace")), cursorA.getString(cursorA.getColumnIndexOrThrow("email")), cursorA.getString(cursorA.getColumnIndexOrThrow("startWork")), cursorA.getString(cursorA.getColumnIndexOrThrow("endWork")), cursorA.getString(cursorA.getColumnIndexOrThrow("status")), cursorA.getString(cursorA.getColumnIndexOrThrow("npwp")), cursorA.getString(cursorA.getColumnIndexOrThrow("branchName")), cursorA.getString(cursorA.getColumnIndexOrThrow("bankName")), cursorA.getString(cursorA.getColumnIndexOrThrow("bankAcct")), cursorA.getString(cursorA.getColumnIndexOrThrow("bankAcctNo")), cursorA.getString(cursorA.getColumnIndexOrThrow("marital"))) : null;
            cursorA.close();
            iVar.a();
            return profile;
        } catch (Throwable th2) {
            th = th2;
            cursorA.close();
            iVar.a();
            throw th;
        }
    }
}
