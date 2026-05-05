package id.anteraja.maa.db.service.room;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.MaaNotificationDb;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.room.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH'J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH'J\b\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0005H'J\u0010\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\rH'¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/db/service/room/MaaNotificationDao;", BuildConfig.FLAVOR, "deleteNotification", BuildConfig.FLAVOR, "getNotification", "Lid/anteraja/maa/db/service/model/MaaNotificationDb;", "timestamp", BuildConfig.FLAVOR, "code", BuildConfig.FLAVOR, "getNotifications", BuildConfig.FLAVOR, "getUnreadCount", BuildConfig.FLAVOR, "insertNotification", "notification", "setNotificationRead", "id", "db_release"}, k = 1, mv = {1, 1, 15})
public interface MaaNotificationDao {
    MaaNotificationDb a(long j, String str);

    List<MaaNotificationDb> a();

    void a(int i);

    void a(MaaNotificationDb maaNotificationDb);

    int b();

    void c();
}
