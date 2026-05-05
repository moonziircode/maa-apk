package id.anteraja.maa.db.service.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.app.DbLib;
import id.anteraja.maa.db.service.model.NonFirebaseNotifDb;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.b.f, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\bJ\u0014\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\n0\tJ\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\n¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/db/service/repository/NonFirebaseNotifRepository;", BuildConfig.FLAVOR, "()V", "clearNotifications", BuildConfig.FLAVOR, "getLastUpdate", BuildConfig.FLAVOR, "getNotifications", "Landroidx/lifecycle/LiveData;", BuildConfig.FLAVOR, "Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", "getUnreadNotificationCount", "insertNotifications", BuildConfig.FLAVOR, "notification", "setNotificationRead", "notif", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class NonFirebaseNotifRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16692a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static NonFirebaseNotifRepository f16693b;

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.b.f$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/db/service/repository/NonFirebaseNotifRepository$Companion;", BuildConfig.FLAVOR, "()V", "notificationRepository", "Lid/anteraja/maa/db/service/repository/NonFirebaseNotifRepository;", "getInstance", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final synchronized NonFirebaseNotifRepository a() {
            NonFirebaseNotifRepository nonFirebaseNotifRepository;
            nonFirebaseNotifRepository = NonFirebaseNotifRepository.f16693b;
            if (nonFirebaseNotifRepository == null) {
                nonFirebaseNotifRepository = new NonFirebaseNotifRepository();
            }
            return nonFirebaseNotifRepository;
        }
    }

    public final void a(List<NonFirebaseNotifDb> list) {
        j.c(list, "notification");
        DbLib.f16661c.a().q().b(list);
    }

    public final String a() {
        return DbLib.f16661c.a().q().a();
    }

    public final LiveData<List<NonFirebaseNotifDb>> b() {
        w wVar = new w();
        List<NonFirebaseNotifDb> listB = DbLib.f16661c.a().q().b();
        try {
            wVar.b(listB);
        } catch (Exception unused) {
            wVar.a(listB);
        }
        return wVar;
    }

    public final int a(NonFirebaseNotifDb nonFirebaseNotifDb) {
        j.c(nonFirebaseNotifDb, "notif");
        return DbLib.f16661c.a().q().b(nonFirebaseNotifDb);
    }

    public final int c() {
        return DbLib.f16661c.a().q().c();
    }
}
