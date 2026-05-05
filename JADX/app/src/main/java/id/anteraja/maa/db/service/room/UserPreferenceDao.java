package id.anteraja.maa.db.service.room;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.UserPreference;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.room.q, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H'J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0007H'¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/db/service/room/UserPreferenceDao;", BuildConfig.FLAVOR, "deletePreferenceForKey", BuildConfig.FLAVOR, "preferenceKey", BuildConfig.FLAVOR, "getPreferenceForKey", "Lid/anteraja/maa/db/service/model/UserPreference;", "insertUserPreference", "userPreference", "updateUserPreference", "db_release"}, k = 1, mv = {1, 1, 15})
public interface UserPreferenceDao {
    UserPreference a(String str);

    void a(UserPreference userPreference);

    void b(String str);
}
