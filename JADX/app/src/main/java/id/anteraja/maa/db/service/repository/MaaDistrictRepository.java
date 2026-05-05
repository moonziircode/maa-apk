package id.anteraja.maa.db.service.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.app.DbLib;
import id.anteraja.maa.db.service.model.District;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.b.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\u0006J\u001a\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\u00062\u0006\u0010\r\u001a\u00020\tJ \u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/db/service/repository/MaaDistrictRepository;", BuildConfig.FLAVOR, "()V", "deleteAllDistricts", BuildConfig.FLAVOR, "getDistrictByCode", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "code", BuildConfig.FLAVOR, "getDistricts", BuildConfig.FLAVOR, "getDistrictsByName", "name", "insertDistricts", "districts", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDistrictRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16679a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static MaaDistrictRepository f16680b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f16681c;

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.b.a$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lid/anteraja/maa/db/service/repository/MaaDistrictRepository$Companion;", BuildConfig.FLAVOR, "()V", "context", "Landroid/content/Context;", "districtRepository", "Lid/anteraja/maa/db/service/repository/MaaDistrictRepository;", "getInstance", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final synchronized MaaDistrictRepository a(Context context) {
            MaaDistrictRepository maaDistrictRepository;
            j.c(context, "context");
            MaaDistrictRepository.f16681c = context;
            if (MaaDistrictRepository.f16680b == null) {
                MaaDistrictRepository.f16680b = new MaaDistrictRepository();
            }
            maaDistrictRepository = MaaDistrictRepository.f16680b;
            if (maaDistrictRepository == null) {
                j.a();
            }
            return maaDistrictRepository;
        }
    }

    public final LiveData<List<District>> a() {
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().o().a());
        return wVar;
    }

    public final LiveData<List<District>> a(String str) {
        j.c(str, "name");
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().o().a(str));
        return wVar;
    }

    public final LiveData<District> b(String str) {
        j.c(str, "code");
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().o().b(str));
        return wVar;
    }

    public final LiveData<List<District>> a(List<District> list) {
        j.c(list, "districts");
        w wVar = new w();
        DbLib.f16661c.a().o().a(list);
        wVar.b(list);
        return wVar;
    }

    public final void b() {
        DbLib.f16661c.a().o().b();
    }
}
