package id.anteraja.maa.db.service.room;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.room.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H'J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0006H'¨\u0006\u000b"}, d2 = {"Lid/anteraja/maa/db/service/room/MaaPackagingDao;", BuildConfig.FLAVOR, "deletePackaging", BuildConfig.FLAVOR, "getPackagings", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/MaaPackaging;", "insertPackagings", "Packagings", "updatePackaging", "packaging", "db_release"}, k = 1, mv = {1, 1, 15})
public interface MaaPackagingDao {
    List<MaaPackaging> a();

    void a(List<MaaPackaging> list);

    void b();
}
