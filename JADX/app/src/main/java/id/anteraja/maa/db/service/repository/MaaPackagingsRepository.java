package id.anteraja.maa.db.service.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.app.DbLib;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.b.d, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006J \u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¨\u0006\f"}, d2 = {"Lid/anteraja/maa/db/service/repository/MaaPackagingsRepository;", BuildConfig.FLAVOR, "()V", "deleteAllPackaging", BuildConfig.FLAVOR, "getPackagings", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/MaaPackaging;", "insertPackaging", "packagings", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPackagingsRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16687a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static MaaPackagingsRepository f16688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f16689c;

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.b.d$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lid/anteraja/maa/db/service/repository/MaaPackagingsRepository$Companion;", BuildConfig.FLAVOR, "()V", "context", "Landroid/content/Context;", "districtRepository", "Lid/anteraja/maa/db/service/repository/MaaPackagingsRepository;", "getInstance", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final synchronized MaaPackagingsRepository a() {
            MaaPackagingsRepository maaPackagingsRepository;
            MaaPackagingsRepository.f16689c = MaaPackagingsRepository.f16689c;
            if (MaaPackagingsRepository.f16688b == null) {
                MaaPackagingsRepository.f16688b = new MaaPackagingsRepository();
            }
            maaPackagingsRepository = MaaPackagingsRepository.f16688b;
            if (maaPackagingsRepository == null) {
                j.a();
            }
            return maaPackagingsRepository;
        }
    }

    public final LiveData<List<MaaPackaging>> a() {
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().r().a());
        return wVar;
    }

    public final LiveData<List<MaaPackaging>> a(List<MaaPackaging> list) {
        j.c(list, "packagings");
        w wVar = new w();
        DbLib.f16661c.a().r().a(list);
        wVar.b(list);
        return wVar;
    }

    public final void b() {
        DbLib.f16661c.a().r().b();
    }
}
