package id.anteraja.maa.db.service.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.app.DbLib;
import id.anteraja.maa.db.service.model.MaaNotificationDb;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.b.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u000b0\u0004J\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0004J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\r¨\u0006\u0014"}, d2 = {"Lid/anteraja/maa/db/service/repository/MaaNotificationRepository;", BuildConfig.FLAVOR, "()V", "getNotification", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaNotificationDb;", "timestamp", BuildConfig.FLAVOR, "code", BuildConfig.FLAVOR, "getNotifications", BuildConfig.FLAVOR, "getUnreadNotificationCount", BuildConfig.FLAVOR, "insertNotification", BuildConfig.FLAVOR, "notification", "setNotificationRead", "id", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class MaaNotificationRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16685a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static MaaNotificationRepository f16686b;

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.b.c$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/db/service/repository/MaaNotificationRepository$Companion;", BuildConfig.FLAVOR, "()V", "notificationRepository", "Lid/anteraja/maa/db/service/repository/MaaNotificationRepository;", "getInstance", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final synchronized MaaNotificationRepository a() {
            MaaNotificationRepository maaNotificationRepository;
            maaNotificationRepository = MaaNotificationRepository.f16686b;
            if (maaNotificationRepository == null) {
                maaNotificationRepository = new MaaNotificationRepository();
            }
            return maaNotificationRepository;
        }
    }

    public final void a(MaaNotificationDb maaNotificationDb) {
        j.c(maaNotificationDb, "notification");
        DbLib.f16661c.a().p().a(maaNotificationDb);
    }

    public final LiveData<MaaNotificationDb> a(long j, String str) {
        j.c(str, "code");
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().p().a(j, str));
        return wVar;
    }

    public final LiveData<List<MaaNotificationDb>> a() {
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().p().a());
        return wVar;
    }

    public final LiveData<Integer> b() {
        w wVar = new w();
        wVar.b(Integer.valueOf(DbLib.f16661c.a().p().b()));
        return wVar;
    }

    public final void a(int i) {
        DbLib.f16661c.a().p().a(i);
    }
}
