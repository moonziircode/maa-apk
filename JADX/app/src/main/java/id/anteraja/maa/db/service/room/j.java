package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.MaaUser;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements MaaUserDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.b f16738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.j f16739d;
    private final androidx.k.j e;

    public j(androidx.k.f fVar) {
        this.f16736a = fVar;
        this.f16737b = new androidx.k.c<MaaUser>(fVar) { // from class: id.anteraja.maa.db.service.room.j.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR FAIL INTO `user`(`id`,`userId`,`phoneNo`,`isParent`,`agentShopName`,`email`,`agentNik`,`agentId`,`agentStaffId`,`agentShopAddress`,`agentShopDistrict`,`agentShopDistrictName`,`agentShopCity`,`agentShopPostcode`,`name`,`insurance`,`cashEnabled`,`packingServiceEnabled`,`mainBusiness`,`flightCodeEnabled`,`bizaOrderEnabled`,`ratingEnabled`,`hasChangedPassword`,`claimBulkyEnabled`,`createOrderEnabled`,`mitraTitipPickupEnabled`,`mitraDispatchDeliveryEnabled`,`jointPoint`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, MaaUser maaUser) {
                fVar2.bindLong(1, maaUser.getId());
                if (maaUser.getUserId() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, maaUser.getUserId());
                }
                if (maaUser.getPhoneNo() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, maaUser.getPhoneNo());
                }
                if (maaUser.getIsParent() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, maaUser.getIsParent());
                }
                if (maaUser.getAgentShopName() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, maaUser.getAgentShopName());
                }
                if (maaUser.getEmail() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, maaUser.getEmail());
                }
                if (maaUser.getAgentNik() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, maaUser.getAgentNik());
                }
                if (maaUser.getAgentId() == null) {
                    fVar2.bindNull(8);
                } else {
                    fVar2.bindString(8, maaUser.getAgentId());
                }
                if (maaUser.getAgentStaffId() == null) {
                    fVar2.bindNull(9);
                } else {
                    fVar2.bindString(9, maaUser.getAgentStaffId());
                }
                if (maaUser.getAgentShopAddress() == null) {
                    fVar2.bindNull(10);
                } else {
                    fVar2.bindString(10, maaUser.getAgentShopAddress());
                }
                if (maaUser.getAgentShopDistrict() == null) {
                    fVar2.bindNull(11);
                } else {
                    fVar2.bindString(11, maaUser.getAgentShopDistrict());
                }
                if (maaUser.getAgentShopDistrictName() == null) {
                    fVar2.bindNull(12);
                } else {
                    fVar2.bindString(12, maaUser.getAgentShopDistrictName());
                }
                if (maaUser.getAgentShopCity() == null) {
                    fVar2.bindNull(13);
                } else {
                    fVar2.bindString(13, maaUser.getAgentShopCity());
                }
                if (maaUser.getAgentShopPostcode() == null) {
                    fVar2.bindNull(14);
                } else {
                    fVar2.bindString(14, maaUser.getAgentShopPostcode());
                }
                if (maaUser.getName() == null) {
                    fVar2.bindNull(15);
                } else {
                    fVar2.bindString(15, maaUser.getName());
                }
                if (maaUser.getInsurance() == null) {
                    fVar2.bindNull(16);
                } else {
                    fVar2.bindString(16, maaUser.getInsurance());
                }
                if (maaUser.getCashEnabled() == null) {
                    fVar2.bindNull(17);
                } else {
                    fVar2.bindString(17, maaUser.getCashEnabled());
                }
                if (maaUser.getPackingServiceEnabled() == null) {
                    fVar2.bindNull(18);
                } else {
                    fVar2.bindString(18, maaUser.getPackingServiceEnabled());
                }
                if (maaUser.getMainBusiness() == null) {
                    fVar2.bindNull(19);
                } else {
                    fVar2.bindString(19, maaUser.getMainBusiness());
                }
                if (maaUser.getFlightCodeEnabled() == null) {
                    fVar2.bindNull(20);
                } else {
                    fVar2.bindString(20, maaUser.getFlightCodeEnabled());
                }
                if (maaUser.getBizaOrderEnabled() == null) {
                    fVar2.bindNull(21);
                } else {
                    fVar2.bindString(21, maaUser.getBizaOrderEnabled());
                }
                if (maaUser.getRatingEnabled() == null) {
                    fVar2.bindNull(22);
                } else {
                    fVar2.bindString(22, maaUser.getRatingEnabled());
                }
                if (maaUser.getHasChangedPassword() == null) {
                    fVar2.bindNull(23);
                } else {
                    fVar2.bindString(23, maaUser.getHasChangedPassword());
                }
                if (maaUser.getClaimBulkyEnabled() == null) {
                    fVar2.bindNull(24);
                } else {
                    fVar2.bindString(24, maaUser.getClaimBulkyEnabled());
                }
                if (maaUser.getCreateOrderEnabled() == null) {
                    fVar2.bindNull(25);
                } else {
                    fVar2.bindString(25, maaUser.getCreateOrderEnabled());
                }
                if (maaUser.getMitraTitipPickupEnabled() == null) {
                    fVar2.bindNull(26);
                } else {
                    fVar2.bindString(26, maaUser.getMitraTitipPickupEnabled());
                }
                if (maaUser.getMitraDispatchDeliveryEnabled() == null) {
                    fVar2.bindNull(27);
                } else {
                    fVar2.bindString(27, maaUser.getMitraDispatchDeliveryEnabled());
                }
                if (maaUser.getJointPoint() == null) {
                    fVar2.bindNull(28);
                } else {
                    fVar2.bindString(28, maaUser.getJointPoint());
                }
            }
        };
        this.f16738c = new androidx.k.b<MaaUser>(fVar) { // from class: id.anteraja.maa.db.service.room.j.2
            @Override // androidx.k.b, androidx.k.j
            public String a() {
                return "UPDATE OR ABORT `user` SET `id` = ?,`userId` = ?,`phoneNo` = ?,`isParent` = ?,`agentShopName` = ?,`email` = ?,`agentNik` = ?,`agentId` = ?,`agentStaffId` = ?,`agentShopAddress` = ?,`agentShopDistrict` = ?,`agentShopDistrictName` = ?,`agentShopCity` = ?,`agentShopPostcode` = ?,`name` = ?,`insurance` = ?,`cashEnabled` = ?,`packingServiceEnabled` = ?,`mainBusiness` = ?,`flightCodeEnabled` = ?,`bizaOrderEnabled` = ?,`ratingEnabled` = ?,`hasChangedPassword` = ?,`claimBulkyEnabled` = ?,`createOrderEnabled` = ?,`mitraTitipPickupEnabled` = ?,`mitraDispatchDeliveryEnabled` = ?,`jointPoint` = ? WHERE `id` = ?";
            }

            @Override // androidx.k.b
            public void a(androidx.m.a.f fVar2, MaaUser maaUser) {
                fVar2.bindLong(1, maaUser.getId());
                if (maaUser.getUserId() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, maaUser.getUserId());
                }
                if (maaUser.getPhoneNo() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, maaUser.getPhoneNo());
                }
                if (maaUser.getIsParent() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, maaUser.getIsParent());
                }
                if (maaUser.getAgentShopName() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, maaUser.getAgentShopName());
                }
                if (maaUser.getEmail() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, maaUser.getEmail());
                }
                if (maaUser.getAgentNik() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, maaUser.getAgentNik());
                }
                if (maaUser.getAgentId() == null) {
                    fVar2.bindNull(8);
                } else {
                    fVar2.bindString(8, maaUser.getAgentId());
                }
                if (maaUser.getAgentStaffId() == null) {
                    fVar2.bindNull(9);
                } else {
                    fVar2.bindString(9, maaUser.getAgentStaffId());
                }
                if (maaUser.getAgentShopAddress() == null) {
                    fVar2.bindNull(10);
                } else {
                    fVar2.bindString(10, maaUser.getAgentShopAddress());
                }
                if (maaUser.getAgentShopDistrict() == null) {
                    fVar2.bindNull(11);
                } else {
                    fVar2.bindString(11, maaUser.getAgentShopDistrict());
                }
                if (maaUser.getAgentShopDistrictName() == null) {
                    fVar2.bindNull(12);
                } else {
                    fVar2.bindString(12, maaUser.getAgentShopDistrictName());
                }
                if (maaUser.getAgentShopCity() == null) {
                    fVar2.bindNull(13);
                } else {
                    fVar2.bindString(13, maaUser.getAgentShopCity());
                }
                if (maaUser.getAgentShopPostcode() == null) {
                    fVar2.bindNull(14);
                } else {
                    fVar2.bindString(14, maaUser.getAgentShopPostcode());
                }
                if (maaUser.getName() == null) {
                    fVar2.bindNull(15);
                } else {
                    fVar2.bindString(15, maaUser.getName());
                }
                if (maaUser.getInsurance() == null) {
                    fVar2.bindNull(16);
                } else {
                    fVar2.bindString(16, maaUser.getInsurance());
                }
                if (maaUser.getCashEnabled() == null) {
                    fVar2.bindNull(17);
                } else {
                    fVar2.bindString(17, maaUser.getCashEnabled());
                }
                if (maaUser.getPackingServiceEnabled() == null) {
                    fVar2.bindNull(18);
                } else {
                    fVar2.bindString(18, maaUser.getPackingServiceEnabled());
                }
                if (maaUser.getMainBusiness() == null) {
                    fVar2.bindNull(19);
                } else {
                    fVar2.bindString(19, maaUser.getMainBusiness());
                }
                if (maaUser.getFlightCodeEnabled() == null) {
                    fVar2.bindNull(20);
                } else {
                    fVar2.bindString(20, maaUser.getFlightCodeEnabled());
                }
                if (maaUser.getBizaOrderEnabled() == null) {
                    fVar2.bindNull(21);
                } else {
                    fVar2.bindString(21, maaUser.getBizaOrderEnabled());
                }
                if (maaUser.getRatingEnabled() == null) {
                    fVar2.bindNull(22);
                } else {
                    fVar2.bindString(22, maaUser.getRatingEnabled());
                }
                if (maaUser.getHasChangedPassword() == null) {
                    fVar2.bindNull(23);
                } else {
                    fVar2.bindString(23, maaUser.getHasChangedPassword());
                }
                if (maaUser.getClaimBulkyEnabled() == null) {
                    fVar2.bindNull(24);
                } else {
                    fVar2.bindString(24, maaUser.getClaimBulkyEnabled());
                }
                if (maaUser.getCreateOrderEnabled() == null) {
                    fVar2.bindNull(25);
                } else {
                    fVar2.bindString(25, maaUser.getCreateOrderEnabled());
                }
                if (maaUser.getMitraTitipPickupEnabled() == null) {
                    fVar2.bindNull(26);
                } else {
                    fVar2.bindString(26, maaUser.getMitraTitipPickupEnabled());
                }
                if (maaUser.getMitraDispatchDeliveryEnabled() == null) {
                    fVar2.bindNull(27);
                } else {
                    fVar2.bindString(27, maaUser.getMitraDispatchDeliveryEnabled());
                }
                if (maaUser.getJointPoint() == null) {
                    fVar2.bindNull(28);
                } else {
                    fVar2.bindString(28, maaUser.getJointPoint());
                }
                fVar2.bindLong(29, maaUser.getId());
            }
        };
        this.f16739d = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.j.3
            @Override // androidx.k.j
            public String a() {
                return "UPDATE 'user' set hasChangedPassword = ?";
            }
        };
        this.e = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.j.4
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM user";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.MaaUserDao
    public void a(MaaUser maaUser) {
        this.f16736a.f();
        try {
            this.f16737b.a(maaUser);
            this.f16736a.i();
        } finally {
            this.f16736a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaUserDao
    public void a(String str) {
        androidx.m.a.f fVarC = this.f16739d.c();
        this.f16736a.f();
        try {
            if (str == null) {
                fVarC.bindNull(1);
            } else {
                fVarC.bindString(1, str);
            }
            fVarC.executeUpdateDelete();
            this.f16736a.i();
        } finally {
            this.f16736a.g();
            this.f16739d.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaUserDao
    public void b() {
        androidx.m.a.f fVarC = this.e.c();
        this.f16736a.f();
        try {
            fVarC.executeUpdateDelete();
            this.f16736a.i();
        } finally {
            this.f16736a.g();
            this.e.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaUserDao
    public MaaUser a() throws Throwable {
        androidx.k.i iVar;
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM user limit 1", 0);
        Cursor cursorA = this.f16736a.a(iVarA);
        try {
            iVar = iVarA;
        } catch (Throwable th) {
            th = th;
            iVar = iVarA;
        }
        try {
            MaaUser maaUser = cursorA.moveToFirst() ? new MaaUser(cursorA.getInt(cursorA.getColumnIndexOrThrow("id")), cursorA.getString(cursorA.getColumnIndexOrThrow("userId")), cursorA.getString(cursorA.getColumnIndexOrThrow("phoneNo")), cursorA.getString(cursorA.getColumnIndexOrThrow("isParent")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentShopName")), cursorA.getString(cursorA.getColumnIndexOrThrow("email")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentNik")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentId")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentStaffId")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentShopAddress")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentShopDistrict")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentShopDistrictName")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentShopCity")), cursorA.getString(cursorA.getColumnIndexOrThrow("agentShopPostcode")), cursorA.getString(cursorA.getColumnIndexOrThrow("name")), cursorA.getString(cursorA.getColumnIndexOrThrow("insurance")), cursorA.getString(cursorA.getColumnIndexOrThrow("cashEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("packingServiceEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("mainBusiness")), cursorA.getString(cursorA.getColumnIndexOrThrow("flightCodeEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("bizaOrderEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("ratingEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("hasChangedPassword")), cursorA.getString(cursorA.getColumnIndexOrThrow("claimBulkyEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("createOrderEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("mitraTitipPickupEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("mitraDispatchDeliveryEnabled")), cursorA.getString(cursorA.getColumnIndexOrThrow("jointPoint"))) : null;
            cursorA.close();
            iVar.a();
            return maaUser;
        } catch (Throwable th2) {
            th = th2;
            cursorA.close();
            iVar.a();
            throw th;
        }
    }
}
