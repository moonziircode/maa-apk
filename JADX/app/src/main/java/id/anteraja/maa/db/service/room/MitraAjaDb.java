package id.anteraja.maa.db.service.room;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&J\b\u0010\u000f\u001a\u00020\u0010H&J\b\u0010\u0011\u001a\u00020\u0012H&J\b\u0010\u0013\u001a\u00020\u0014H&¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/db/service/room/MitraAjaDb;", "Landroidx/room/RoomDatabase;", "()V", "districtDao", "Lid/anteraja/maa/db/service/room/MaaDistrictDao;", "itemValueDao", "Lid/anteraja/maa/db/service/room/MaaItemValueDao;", "nonFirebaseNotifDao", "Lid/anteraja/maa/db/service/room/NonFirebaseNotifDao;", "notificationDao", "Lid/anteraja/maa/db/service/room/MaaNotificationDao;", "packagingsDao", "Lid/anteraja/maa/db/service/room/MaaPackagingDao;", "partnerDao", "Lid/anteraja/maa/db/service/room/PartnerDao;", "profileDao", "Lid/anteraja/maa/db/service/room/ProfileDao;", "userDao", "Lid/anteraja/maa/db/service/room/MaaUserDao;", "userPreferenceDao", "Lid/anteraja/maa/db/service/room/UserPreferenceDao;", "db_release"}, k = 1, mv = {1, 1, 15})
public abstract class MitraAjaDb extends androidx.k.f {
    public abstract UserPreferenceDao k();

    public abstract MaaUserDao l();

    public abstract ProfileDao m();

    public abstract PartnerDao n();

    public abstract MaaDistrictDao o();

    public abstract MaaNotificationDao p();

    public abstract NonFirebaseNotifDao q();

    public abstract MaaPackagingDao r();

    public abstract MaaItemValueDao s();
}
