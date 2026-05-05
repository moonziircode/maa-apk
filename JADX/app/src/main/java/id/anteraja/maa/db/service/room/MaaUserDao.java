package id.anteraja.maa.db.service.room;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.MaaUser;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.room.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\b\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H'J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0007H'J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H'¨\u0006\r"}, d2 = {"Lid/anteraja/maa/db/service/room/MaaUserDao;", BuildConfig.FLAVOR, "deleteUser", BuildConfig.FLAVOR, "getUser", "Lid/anteraja/maa/db/service/model/MaaUser;", "userId", BuildConfig.FLAVOR, "insertUser", "user", "updateHasChangedPasswordStatus", "status", "updateUser", "db_release"}, k = 1, mv = {1, 1, 15})
public interface MaaUserDao {
    MaaUser a();

    void a(MaaUser maaUser);

    void a(String str);

    void b();
}
