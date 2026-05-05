package id.anteraja.maa.db.service.room;

import androidx.k.b.a;
import androidx.k.f;
import androidx.k.h;
import androidx.m.a.c;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public final class MitraAjaDb_Impl extends MitraAjaDb {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile UserPreferenceDao f16707d;
    private volatile MaaUserDao e;
    private volatile ProfileDao f;
    private volatile PartnerDao g;
    private volatile MaaDistrictDao h;
    private volatile MaaNotificationDao i;
    private volatile NonFirebaseNotifDao j;
    private volatile MaaPackagingDao k;
    private volatile MaaItemValueDao l;

    @Override // androidx.k.f
    protected androidx.m.a.c b(androidx.k.a aVar) {
        return aVar.f2542a.create(c.b.a(aVar.f2543b).a(aVar.f2544c).a(new androidx.k.h(aVar, new h.a(15) { // from class: id.anteraja.maa.db.service.room.MitraAjaDb_Impl.1
            @Override // androidx.k.h.a
            public void b(androidx.m.a.b bVar) {
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `userPreference` (`preferenceKey` TEXT NOT NULL, `preferenceValue` TEXT NOT NULL, PRIMARY KEY(`preferenceKey`))");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `user` (`id` INTEGER NOT NULL, `userId` TEXT NOT NULL, `phoneNo` TEXT NOT NULL, `isParent` TEXT NOT NULL, `agentShopName` TEXT NOT NULL, `email` TEXT NOT NULL, `agentNik` TEXT NOT NULL, `agentId` TEXT NOT NULL, `agentStaffId` TEXT NOT NULL, `agentShopAddress` TEXT NOT NULL, `agentShopDistrict` TEXT NOT NULL, `agentShopDistrictName` TEXT NOT NULL, `agentShopCity` TEXT NOT NULL, `agentShopPostcode` TEXT NOT NULL, `name` TEXT NOT NULL, `insurance` TEXT NOT NULL, `cashEnabled` TEXT NOT NULL, `packingServiceEnabled` TEXT NOT NULL, `mainBusiness` TEXT NOT NULL, `flightCodeEnabled` TEXT NOT NULL, `bizaOrderEnabled` TEXT NOT NULL, `ratingEnabled` TEXT NOT NULL, `hasChangedPassword` TEXT NOT NULL, `claimBulkyEnabled` TEXT NOT NULL, `createOrderEnabled` TEXT NOT NULL, `mitraTitipPickupEnabled` TEXT, `mitraDispatchDeliveryEnabled` TEXT, `jointPoint` TEXT, PRIMARY KEY(`id`))");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `district` (`id` INTEGER NOT NULL, `fullName` TEXT NOT NULL, `code` TEXT NOT NULL, `name` TEXT NOT NULL, `cityCode` TEXT NOT NULL, `cityName` TEXT NOT NULL, `provinceCode` TEXT NOT NULL, `provinceName` TEXT NOT NULL, `postalCode` TEXT NOT NULL, PRIMARY KEY(`id`))");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `notification` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT NOT NULL, `body` TEXT NOT NULL, `event` TEXT NOT NULL, `type` TEXT NOT NULL, `code` TEXT NOT NULL, `group` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, `unread` INTEGER NOT NULL)");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `nonfirebasenotif` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `notificationId` TEXT NOT NULL, `lastSyncTime` TEXT NOT NULL, `title` TEXT NOT NULL, `fileUrl` TEXT, `description` TEXT NOT NULL, `validFrom` TEXT NOT NULL, `read` INTEGER NOT NULL)");
                bVar.execSQL("CREATE UNIQUE INDEX `index_nonfirebasenotif_notificationId` ON `nonfirebasenotif` (`notificationId`)");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `packaging` (`label` TEXT NOT NULL, `price` TEXT NOT NULL, `description` TEXT NOT NULL, PRIMARY KEY(`label`))");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `itemValue` (`itemPrice` INTEGER NOT NULL, PRIMARY KEY(`itemPrice`))");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `profile` (`id` INTEGER NOT NULL, `refId` TEXT NOT NULL, `phoneNo` TEXT NOT NULL, `birthday` TEXT NOT NULL, `birthPlace` TEXT NOT NULL, `email` TEXT NOT NULL, `startWork` TEXT NOT NULL, `endWork` TEXT, `status` TEXT NOT NULL, `npwp` TEXT NOT NULL, `branchName` TEXT NOT NULL, `bankName` TEXT NOT NULL, `bankAcct` TEXT NOT NULL, `bankAcctNo` TEXT NOT NULL, `marital` TEXT NOT NULL, PRIMARY KEY(`id`))");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS `partner` (`id` INTEGER NOT NULL, `nir` TEXT NOT NULL, `agentStaffId` TEXT NOT NULL, `authToken` TEXT NOT NULL, `code` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT NOT NULL, PRIMARY KEY(`id`))");
                bVar.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                bVar.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"a24b1b697da79cb7cffdc5031b9674ad\")");
            }

            @Override // androidx.k.h.a
            public void a(androidx.m.a.b bVar) {
                bVar.execSQL("DROP TABLE IF EXISTS `userPreference`");
                bVar.execSQL("DROP TABLE IF EXISTS `user`");
                bVar.execSQL("DROP TABLE IF EXISTS `district`");
                bVar.execSQL("DROP TABLE IF EXISTS `notification`");
                bVar.execSQL("DROP TABLE IF EXISTS `nonfirebasenotif`");
                bVar.execSQL("DROP TABLE IF EXISTS `packaging`");
                bVar.execSQL("DROP TABLE IF EXISTS `itemValue`");
                bVar.execSQL("DROP TABLE IF EXISTS `profile`");
                bVar.execSQL("DROP TABLE IF EXISTS `partner`");
            }

            @Override // androidx.k.h.a
            protected void d(androidx.m.a.b bVar) {
                if (MitraAjaDb_Impl.this.f2582c != null) {
                    int size = MitraAjaDb_Impl.this.f2582c.size();
                    for (int i = 0; i < size; i++) {
                        ((f.b) MitraAjaDb_Impl.this.f2582c.get(i)).a(bVar);
                    }
                }
            }

            @Override // androidx.k.h.a
            public void c(androidx.m.a.b bVar) {
                MitraAjaDb_Impl.this.f2580a = bVar;
                MitraAjaDb_Impl.this.a(bVar);
                if (MitraAjaDb_Impl.this.f2582c != null) {
                    int size = MitraAjaDb_Impl.this.f2582c.size();
                    for (int i = 0; i < size; i++) {
                        ((f.b) MitraAjaDb_Impl.this.f2582c.get(i)).b(bVar);
                    }
                }
            }

            @Override // androidx.k.h.a
            protected void e(androidx.m.a.b bVar) {
                HashMap map = new HashMap(2);
                map.put("preferenceKey", new a.C0063a("preferenceKey", "TEXT", true, 1));
                map.put("preferenceValue", new a.C0063a("preferenceValue", "TEXT", true, 0));
                androidx.k.b.a aVar2 = new androidx.k.b.a("userPreference", map, new HashSet(0), new HashSet(0));
                androidx.k.b.a aVarA = androidx.k.b.a.a(bVar, "userPreference");
                if (!aVar2.equals(aVarA)) {
                    throw new IllegalStateException("Migration didn't properly handle userPreference(id.anteraja.maa.db.service.model.UserPreference).\n Expected:\n" + aVar2 + "\n Found:\n" + aVarA);
                }
                HashMap map2 = new HashMap(28);
                map2.put("id", new a.C0063a("id", "INTEGER", true, 1));
                map2.put("userId", new a.C0063a("userId", "TEXT", true, 0));
                map2.put("phoneNo", new a.C0063a("phoneNo", "TEXT", true, 0));
                map2.put("isParent", new a.C0063a("isParent", "TEXT", true, 0));
                map2.put("agentShopName", new a.C0063a("agentShopName", "TEXT", true, 0));
                map2.put("email", new a.C0063a("email", "TEXT", true, 0));
                map2.put("agentNik", new a.C0063a("agentNik", "TEXT", true, 0));
                map2.put("agentId", new a.C0063a("agentId", "TEXT", true, 0));
                map2.put("agentStaffId", new a.C0063a("agentStaffId", "TEXT", true, 0));
                map2.put("agentShopAddress", new a.C0063a("agentShopAddress", "TEXT", true, 0));
                map2.put("agentShopDistrict", new a.C0063a("agentShopDistrict", "TEXT", true, 0));
                map2.put("agentShopDistrictName", new a.C0063a("agentShopDistrictName", "TEXT", true, 0));
                map2.put("agentShopCity", new a.C0063a("agentShopCity", "TEXT", true, 0));
                map2.put("agentShopPostcode", new a.C0063a("agentShopPostcode", "TEXT", true, 0));
                map2.put("name", new a.C0063a("name", "TEXT", true, 0));
                map2.put("insurance", new a.C0063a("insurance", "TEXT", true, 0));
                map2.put("cashEnabled", new a.C0063a("cashEnabled", "TEXT", true, 0));
                map2.put("packingServiceEnabled", new a.C0063a("packingServiceEnabled", "TEXT", true, 0));
                map2.put("mainBusiness", new a.C0063a("mainBusiness", "TEXT", true, 0));
                map2.put("flightCodeEnabled", new a.C0063a("flightCodeEnabled", "TEXT", true, 0));
                map2.put("bizaOrderEnabled", new a.C0063a("bizaOrderEnabled", "TEXT", true, 0));
                map2.put("ratingEnabled", new a.C0063a("ratingEnabled", "TEXT", true, 0));
                map2.put("hasChangedPassword", new a.C0063a("hasChangedPassword", "TEXT", true, 0));
                map2.put("claimBulkyEnabled", new a.C0063a("claimBulkyEnabled", "TEXT", true, 0));
                map2.put("createOrderEnabled", new a.C0063a("createOrderEnabled", "TEXT", true, 0));
                map2.put("mitraTitipPickupEnabled", new a.C0063a("mitraTitipPickupEnabled", "TEXT", false, 0));
                map2.put("mitraDispatchDeliveryEnabled", new a.C0063a("mitraDispatchDeliveryEnabled", "TEXT", false, 0));
                map2.put("jointPoint", new a.C0063a("jointPoint", "TEXT", false, 0));
                androidx.k.b.a aVar3 = new androidx.k.b.a("user", map2, new HashSet(0), new HashSet(0));
                androidx.k.b.a aVarA2 = androidx.k.b.a.a(bVar, "user");
                if (!aVar3.equals(aVarA2)) {
                    throw new IllegalStateException("Migration didn't properly handle user(id.anteraja.maa.db.service.model.MaaUser).\n Expected:\n" + aVar3 + "\n Found:\n" + aVarA2);
                }
                HashMap map3 = new HashMap(9);
                map3.put("id", new a.C0063a("id", "INTEGER", true, 1));
                map3.put("fullName", new a.C0063a("fullName", "TEXT", true, 0));
                map3.put("code", new a.C0063a("code", "TEXT", true, 0));
                map3.put("name", new a.C0063a("name", "TEXT", true, 0));
                map3.put("cityCode", new a.C0063a("cityCode", "TEXT", true, 0));
                map3.put("cityName", new a.C0063a("cityName", "TEXT", true, 0));
                map3.put("provinceCode", new a.C0063a("provinceCode", "TEXT", true, 0));
                map3.put("provinceName", new a.C0063a("provinceName", "TEXT", true, 0));
                map3.put("postalCode", new a.C0063a("postalCode", "TEXT", true, 0));
                androidx.k.b.a aVar4 = new androidx.k.b.a("district", map3, new HashSet(0), new HashSet(0));
                androidx.k.b.a aVarA3 = androidx.k.b.a.a(bVar, "district");
                if (!aVar4.equals(aVarA3)) {
                    throw new IllegalStateException("Migration didn't properly handle district(id.anteraja.maa.db.service.model.MaaDistrict).\n Expected:\n" + aVar4 + "\n Found:\n" + aVarA3);
                }
                HashMap map4 = new HashMap(9);
                map4.put("id", new a.C0063a("id", "INTEGER", true, 1));
                map4.put("title", new a.C0063a("title", "TEXT", true, 0));
                map4.put("body", new a.C0063a("body", "TEXT", true, 0));
                map4.put("event", new a.C0063a("event", "TEXT", true, 0));
                map4.put("type", new a.C0063a("type", "TEXT", true, 0));
                map4.put("code", new a.C0063a("code", "TEXT", true, 0));
                map4.put("group", new a.C0063a("group", "TEXT", true, 0));
                map4.put("timestamp", new a.C0063a("timestamp", "INTEGER", true, 0));
                map4.put("unread", new a.C0063a("unread", "INTEGER", true, 0));
                androidx.k.b.a aVar5 = new androidx.k.b.a("notification", map4, new HashSet(0), new HashSet(0));
                androidx.k.b.a aVarA4 = androidx.k.b.a.a(bVar, "notification");
                if (!aVar5.equals(aVarA4)) {
                    throw new IllegalStateException("Migration didn't properly handle notification(id.anteraja.maa.db.service.model.MaaNotificationDb).\n Expected:\n" + aVar5 + "\n Found:\n" + aVarA4);
                }
                HashMap map5 = new HashMap(8);
                map5.put("id", new a.C0063a("id", "INTEGER", true, 1));
                map5.put("notificationId", new a.C0063a("notificationId", "TEXT", true, 0));
                map5.put("lastSyncTime", new a.C0063a("lastSyncTime", "TEXT", true, 0));
                map5.put("title", new a.C0063a("title", "TEXT", true, 0));
                map5.put("fileUrl", new a.C0063a("fileUrl", "TEXT", false, 0));
                map5.put("description", new a.C0063a("description", "TEXT", true, 0));
                map5.put("validFrom", new a.C0063a("validFrom", "TEXT", true, 0));
                map5.put("read", new a.C0063a("read", "INTEGER", true, 0));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new a.d("index_nonfirebasenotif_notificationId", true, Arrays.asList("notificationId")));
                androidx.k.b.a aVar6 = new androidx.k.b.a("nonfirebasenotif", map5, hashSet, hashSet2);
                androidx.k.b.a aVarA5 = androidx.k.b.a.a(bVar, "nonfirebasenotif");
                if (!aVar6.equals(aVarA5)) {
                    throw new IllegalStateException("Migration didn't properly handle nonfirebasenotif(id.anteraja.maa.db.service.model.NonFirebaseNotifDb).\n Expected:\n" + aVar6 + "\n Found:\n" + aVarA5);
                }
                HashMap map6 = new HashMap(3);
                map6.put("label", new a.C0063a("label", "TEXT", true, 1));
                map6.put("price", new a.C0063a("price", "TEXT", true, 0));
                map6.put("description", new a.C0063a("description", "TEXT", true, 0));
                androidx.k.b.a aVar7 = new androidx.k.b.a("packaging", map6, new HashSet(0), new HashSet(0));
                androidx.k.b.a aVarA6 = androidx.k.b.a.a(bVar, "packaging");
                if (!aVar7.equals(aVarA6)) {
                    throw new IllegalStateException("Migration didn't properly handle packaging(id.anteraja.maa.db.service.model.MaaPackaging).\n Expected:\n" + aVar7 + "\n Found:\n" + aVarA6);
                }
                HashMap map7 = new HashMap(1);
                map7.put("itemPrice", new a.C0063a("itemPrice", "INTEGER", true, 1));
                androidx.k.b.a aVar8 = new androidx.k.b.a("itemValue", map7, new HashSet(0), new HashSet(0));
                androidx.k.b.a aVarA7 = androidx.k.b.a.a(bVar, "itemValue");
                if (!aVar8.equals(aVarA7)) {
                    throw new IllegalStateException("Migration didn't properly handle itemValue(id.anteraja.maa.db.service.model.MaaItemValue).\n Expected:\n" + aVar8 + "\n Found:\n" + aVarA7);
                }
                HashMap map8 = new HashMap(15);
                map8.put("id", new a.C0063a("id", "INTEGER", true, 1));
                map8.put("refId", new a.C0063a("refId", "TEXT", true, 0));
                map8.put("phoneNo", new a.C0063a("phoneNo", "TEXT", true, 0));
                map8.put("birthday", new a.C0063a("birthday", "TEXT", true, 0));
                map8.put("birthPlace", new a.C0063a("birthPlace", "TEXT", true, 0));
                map8.put("email", new a.C0063a("email", "TEXT", true, 0));
                map8.put("startWork", new a.C0063a("startWork", "TEXT", true, 0));
                map8.put("endWork", new a.C0063a("endWork", "TEXT", false, 0));
                map8.put("status", new a.C0063a("status", "TEXT", true, 0));
                map8.put("npwp", new a.C0063a("npwp", "TEXT", true, 0));
                map8.put("branchName", new a.C0063a("branchName", "TEXT", true, 0));
                map8.put("bankName", new a.C0063a("bankName", "TEXT", true, 0));
                map8.put("bankAcct", new a.C0063a("bankAcct", "TEXT", true, 0));
                map8.put("bankAcctNo", new a.C0063a("bankAcctNo", "TEXT", true, 0));
                map8.put("marital", new a.C0063a("marital", "TEXT", true, 0));
                androidx.k.b.a aVar9 = new androidx.k.b.a("profile", map8, new HashSet(0), new HashSet(0));
                androidx.k.b.a aVarA8 = androidx.k.b.a.a(bVar, "profile");
                if (!aVar9.equals(aVarA8)) {
                    throw new IllegalStateException("Migration didn't properly handle profile(id.anteraja.maa.db.service.model.Profile).\n Expected:\n" + aVar9 + "\n Found:\n" + aVarA8);
                }
                HashMap map9 = new HashMap(7);
                map9.put("id", new a.C0063a("id", "INTEGER", true, 1));
                map9.put("nir", new a.C0063a("nir", "TEXT", true, 0));
                map9.put("agentStaffId", new a.C0063a("agentStaffId", "TEXT", true, 0));
                map9.put("authToken", new a.C0063a("authToken", "TEXT", true, 0));
                map9.put("code", new a.C0063a("code", "TEXT", true, 0));
                map9.put("name", new a.C0063a("name", "TEXT", true, 0));
                map9.put("description", new a.C0063a("description", "TEXT", true, 0));
                androidx.k.b.a aVar10 = new androidx.k.b.a("partner", map9, new HashSet(0), new HashSet(0));
                androidx.k.b.a aVarA9 = androidx.k.b.a.a(bVar, "partner");
                if (aVar10.equals(aVarA9)) {
                    return;
                }
                throw new IllegalStateException("Migration didn't properly handle partner(id.anteraja.maa.db.service.model.Partner).\n Expected:\n" + aVar10 + "\n Found:\n" + aVarA9);
            }
        }, "a24b1b697da79cb7cffdc5031b9674ad", "b8fee1898e3b507f72b21f4695bcdaf9")).a());
    }

    @Override // androidx.k.f
    protected androidx.k.d c() {
        return new androidx.k.d(this, "userPreference", "user", "district", "notification", "nonfirebasenotif", "packaging", "itemValue", "profile", "partner");
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public UserPreferenceDao k() {
        UserPreferenceDao userPreferenceDao;
        if (this.f16707d != null) {
            return this.f16707d;
        }
        synchronized (this) {
            if (this.f16707d == null) {
                this.f16707d = new r(this);
            }
            userPreferenceDao = this.f16707d;
        }
        return userPreferenceDao;
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public MaaUserDao l() {
        MaaUserDao maaUserDao;
        if (this.e != null) {
            return this.e;
        }
        synchronized (this) {
            if (this.e == null) {
                this.e = new j(this);
            }
            maaUserDao = this.e;
        }
        return maaUserDao;
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public ProfileDao m() {
        ProfileDao profileDao;
        if (this.f != null) {
            return this.f;
        }
        synchronized (this) {
            if (this.f == null) {
                this.f = new p(this);
            }
            profileDao = this.f;
        }
        return profileDao;
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public PartnerDao n() {
        PartnerDao partnerDao;
        if (this.g != null) {
            return this.g;
        }
        synchronized (this) {
            if (this.g == null) {
                this.g = new n(this);
            }
            partnerDao = this.g;
        }
        return partnerDao;
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public MaaDistrictDao o() {
        MaaDistrictDao maaDistrictDao;
        if (this.h != null) {
            return this.h;
        }
        synchronized (this) {
            if (this.h == null) {
                this.h = new b(this);
            }
            maaDistrictDao = this.h;
        }
        return maaDistrictDao;
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public MaaNotificationDao p() {
        MaaNotificationDao maaNotificationDao;
        if (this.i != null) {
            return this.i;
        }
        synchronized (this) {
            if (this.i == null) {
                this.i = new f(this);
            }
            maaNotificationDao = this.i;
        }
        return maaNotificationDao;
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public NonFirebaseNotifDao q() {
        NonFirebaseNotifDao nonFirebaseNotifDao;
        if (this.j != null) {
            return this.j;
        }
        synchronized (this) {
            if (this.j == null) {
                this.j = new l(this);
            }
            nonFirebaseNotifDao = this.j;
        }
        return nonFirebaseNotifDao;
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public MaaPackagingDao r() {
        MaaPackagingDao maaPackagingDao;
        if (this.k != null) {
            return this.k;
        }
        synchronized (this) {
            if (this.k == null) {
                this.k = new h(this);
            }
            maaPackagingDao = this.k;
        }
        return maaPackagingDao;
    }

    @Override // id.anteraja.maa.db.service.room.MitraAjaDb
    public MaaItemValueDao s() {
        MaaItemValueDao maaItemValueDao;
        if (this.l != null) {
            return this.l;
        }
        synchronized (this) {
            if (this.l == null) {
                this.l = new d(this);
            }
            maaItemValueDao = this.l;
        }
        return maaItemValueDao;
    }
}
