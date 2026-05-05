package id.anteraja.maa.db.service.room;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.District;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.room.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0003H'J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH'J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH'J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\u0006\u0010\r\u001a\u00020\tH'J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bH'J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/db/service/room/MaaDistrictDao;", BuildConfig.FLAVOR, "deleteDistrict", BuildConfig.FLAVOR, "district", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "deleteDistricts", "getDistrictByCode", "code", BuildConfig.FLAVOR, "getDistricts", BuildConfig.FLAVOR, "getDistrictsByName", "name", "insertDistrict", "insertDistricts", "districts", "updateDistrict", "db_release"}, k = 1, mv = {1, 1, 15})
public interface MaaDistrictDao {
    List<District> a();

    List<District> a(String str);

    void a(List<District> list);

    District b(String str);

    void b();
}
