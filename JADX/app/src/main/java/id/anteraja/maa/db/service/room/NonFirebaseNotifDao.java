package id.anteraja.maa.db.service.room;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.NonFirebaseNotifDb;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.room.k, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H'J\b\u0010\u0007\u001a\u00020\u0006H'J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH'J\b\u0010\u000b\u001a\u00020\u0003H'J\u0016\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tH'J\u0016\u0010\u000f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0017J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH'J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\nH\u0017¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/db/service/room/NonFirebaseNotifDao;", BuildConfig.FLAVOR, "clearNotification", BuildConfig.FLAVOR, "countByName", "notifId", BuildConfig.FLAVOR, "getLastSyncTime", "getNotifications", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", "getUnreadCount", "insertNotifications", BuildConfig.FLAVOR, "notification", "insertWithTransaction", "setNotificationRead", "updateWithTransaction", "db_release"}, k = 1, mv = {1, 1, 15})
public interface NonFirebaseNotifDao {
    int a(NonFirebaseNotifDb nonFirebaseNotifDb);

    String a();

    void a(List<NonFirebaseNotifDb> list);

    int b(NonFirebaseNotifDb nonFirebaseNotifDb);

    List<NonFirebaseNotifDb> b();

    void b(List<NonFirebaseNotifDb> list);

    int c();

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.room.k$a */
    @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
    public static final class a {
        public static void a(NonFirebaseNotifDao nonFirebaseNotifDao, List<NonFirebaseNotifDb> list) {
            kotlin.jvm.internal.j.c(list, "notification");
            nonFirebaseNotifDao.a(list);
        }

        public static int a(NonFirebaseNotifDao nonFirebaseNotifDao, NonFirebaseNotifDb nonFirebaseNotifDb) {
            kotlin.jvm.internal.j.c(nonFirebaseNotifDb, "notification");
            return nonFirebaseNotifDao.a(nonFirebaseNotifDb);
        }
    }
}
