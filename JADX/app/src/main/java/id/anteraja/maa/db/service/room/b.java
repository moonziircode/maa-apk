package id.anteraja.maa.db.service.room;

import android.database.Cursor;
import id.anteraja.maa.db.service.model.District;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements MaaDistrictDao {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.k.f f16709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.k.c f16710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final androidx.k.b f16711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final androidx.k.b f16712d;
    private final androidx.k.j e;

    public b(androidx.k.f fVar) {
        this.f16709a = fVar;
        this.f16710b = new androidx.k.c<District>(fVar) { // from class: id.anteraja.maa.db.service.room.b.1
            @Override // androidx.k.j
            public String a() {
                return "INSERT OR REPLACE INTO `district`(`id`,`fullName`,`code`,`name`,`cityCode`,`cityName`,`provinceCode`,`provinceName`,`postalCode`) VALUES (?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.k.c
            public void a(androidx.m.a.f fVar2, District district) {
                fVar2.bindLong(1, district.getId());
                if (district.getFullName() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, district.getFullName());
                }
                if (district.getCode() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, district.getCode());
                }
                if (district.getName() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, district.getName());
                }
                if (district.getCityCode() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, district.getCityCode());
                }
                if (district.getCityName() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, district.getCityName());
                }
                if (district.getProvinceCode() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, district.getProvinceCode());
                }
                if (district.getProvinceName() == null) {
                    fVar2.bindNull(8);
                } else {
                    fVar2.bindString(8, district.getProvinceName());
                }
                if (district.getPostalCode() == null) {
                    fVar2.bindNull(9);
                } else {
                    fVar2.bindString(9, district.getPostalCode());
                }
            }
        };
        this.f16711c = new androidx.k.b<District>(fVar) { // from class: id.anteraja.maa.db.service.room.b.2
            @Override // androidx.k.b, androidx.k.j
            public String a() {
                return "DELETE FROM `district` WHERE `id` = ?";
            }

            @Override // androidx.k.b
            public void a(androidx.m.a.f fVar2, District district) {
                fVar2.bindLong(1, district.getId());
            }
        };
        this.f16712d = new androidx.k.b<District>(fVar) { // from class: id.anteraja.maa.db.service.room.b.3
            @Override // androidx.k.b, androidx.k.j
            public String a() {
                return "UPDATE OR ABORT `district` SET `id` = ?,`fullName` = ?,`code` = ?,`name` = ?,`cityCode` = ?,`cityName` = ?,`provinceCode` = ?,`provinceName` = ?,`postalCode` = ? WHERE `id` = ?";
            }

            @Override // androidx.k.b
            public void a(androidx.m.a.f fVar2, District district) {
                fVar2.bindLong(1, district.getId());
                if (district.getFullName() == null) {
                    fVar2.bindNull(2);
                } else {
                    fVar2.bindString(2, district.getFullName());
                }
                if (district.getCode() == null) {
                    fVar2.bindNull(3);
                } else {
                    fVar2.bindString(3, district.getCode());
                }
                if (district.getName() == null) {
                    fVar2.bindNull(4);
                } else {
                    fVar2.bindString(4, district.getName());
                }
                if (district.getCityCode() == null) {
                    fVar2.bindNull(5);
                } else {
                    fVar2.bindString(5, district.getCityCode());
                }
                if (district.getCityName() == null) {
                    fVar2.bindNull(6);
                } else {
                    fVar2.bindString(6, district.getCityName());
                }
                if (district.getProvinceCode() == null) {
                    fVar2.bindNull(7);
                } else {
                    fVar2.bindString(7, district.getProvinceCode());
                }
                if (district.getProvinceName() == null) {
                    fVar2.bindNull(8);
                } else {
                    fVar2.bindString(8, district.getProvinceName());
                }
                if (district.getPostalCode() == null) {
                    fVar2.bindNull(9);
                } else {
                    fVar2.bindString(9, district.getPostalCode());
                }
                fVar2.bindLong(10, district.getId());
            }
        };
        this.e = new androidx.k.j(fVar) { // from class: id.anteraja.maa.db.service.room.b.4
            @Override // androidx.k.j
            public String a() {
                return "DELETE FROM district";
            }
        };
    }

    @Override // id.anteraja.maa.db.service.room.MaaDistrictDao
    public void a(List<District> list) {
        this.f16709a.f();
        try {
            this.f16710b.a((Iterable) list);
            this.f16709a.i();
        } finally {
            this.f16709a.g();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaDistrictDao
    public void b() {
        androidx.m.a.f fVarC = this.e.c();
        this.f16709a.f();
        try {
            fVarC.executeUpdateDelete();
            this.f16709a.i();
        } finally {
            this.f16709a.g();
            this.e.a(fVarC);
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaDistrictDao
    public List<District> a() {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM district", 0);
        Cursor cursorA = this.f16709a.a(iVarA);
        try {
            int columnIndexOrThrow = cursorA.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = cursorA.getColumnIndexOrThrow("fullName");
            int columnIndexOrThrow3 = cursorA.getColumnIndexOrThrow("code");
            int columnIndexOrThrow4 = cursorA.getColumnIndexOrThrow("name");
            int columnIndexOrThrow5 = cursorA.getColumnIndexOrThrow("cityCode");
            int columnIndexOrThrow6 = cursorA.getColumnIndexOrThrow("cityName");
            int columnIndexOrThrow7 = cursorA.getColumnIndexOrThrow("provinceCode");
            int columnIndexOrThrow8 = cursorA.getColumnIndexOrThrow("provinceName");
            int columnIndexOrThrow9 = cursorA.getColumnIndexOrThrow("postalCode");
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(new District(cursorA.getInt(columnIndexOrThrow), cursorA.getString(columnIndexOrThrow2), cursorA.getString(columnIndexOrThrow3), cursorA.getString(columnIndexOrThrow4), cursorA.getString(columnIndexOrThrow5), cursorA.getString(columnIndexOrThrow6), cursorA.getString(columnIndexOrThrow7), cursorA.getString(columnIndexOrThrow8), cursorA.getString(columnIndexOrThrow9)));
            }
            return arrayList;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaDistrictDao
    public List<District> a(String str) {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM district where fullName like ?", 1);
        if (str == null) {
            iVarA.bindNull(1);
        } else {
            iVarA.bindString(1, str);
        }
        Cursor cursorA = this.f16709a.a(iVarA);
        try {
            int columnIndexOrThrow = cursorA.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = cursorA.getColumnIndexOrThrow("fullName");
            int columnIndexOrThrow3 = cursorA.getColumnIndexOrThrow("code");
            int columnIndexOrThrow4 = cursorA.getColumnIndexOrThrow("name");
            int columnIndexOrThrow5 = cursorA.getColumnIndexOrThrow("cityCode");
            int columnIndexOrThrow6 = cursorA.getColumnIndexOrThrow("cityName");
            int columnIndexOrThrow7 = cursorA.getColumnIndexOrThrow("provinceCode");
            int columnIndexOrThrow8 = cursorA.getColumnIndexOrThrow("provinceName");
            int columnIndexOrThrow9 = cursorA.getColumnIndexOrThrow("postalCode");
            ArrayList arrayList = new ArrayList(cursorA.getCount());
            while (cursorA.moveToNext()) {
                arrayList.add(new District(cursorA.getInt(columnIndexOrThrow), cursorA.getString(columnIndexOrThrow2), cursorA.getString(columnIndexOrThrow3), cursorA.getString(columnIndexOrThrow4), cursorA.getString(columnIndexOrThrow5), cursorA.getString(columnIndexOrThrow6), cursorA.getString(columnIndexOrThrow7), cursorA.getString(columnIndexOrThrow8), cursorA.getString(columnIndexOrThrow9)));
            }
            return arrayList;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }

    @Override // id.anteraja.maa.db.service.room.MaaDistrictDao
    public District b(String str) {
        androidx.k.i iVarA = androidx.k.i.a("SELECT * FROM district where code = ?", 1);
        if (str == null) {
            iVarA.bindNull(1);
        } else {
            iVarA.bindString(1, str);
        }
        Cursor cursorA = this.f16709a.a(iVarA);
        try {
            return cursorA.moveToFirst() ? new District(cursorA.getInt(cursorA.getColumnIndexOrThrow("id")), cursorA.getString(cursorA.getColumnIndexOrThrow("fullName")), cursorA.getString(cursorA.getColumnIndexOrThrow("code")), cursorA.getString(cursorA.getColumnIndexOrThrow("name")), cursorA.getString(cursorA.getColumnIndexOrThrow("cityCode")), cursorA.getString(cursorA.getColumnIndexOrThrow("cityName")), cursorA.getString(cursorA.getColumnIndexOrThrow("provinceCode")), cursorA.getString(cursorA.getColumnIndexOrThrow("provinceName")), cursorA.getString(cursorA.getColumnIndexOrThrow("postalCode"))) : null;
        } finally {
            cursorA.close();
            iVarA.a();
        }
    }
}
