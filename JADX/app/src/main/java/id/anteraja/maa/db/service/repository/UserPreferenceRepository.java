package id.anteraja.maa.db.service.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.app.DbLib;
import id.anteraja.maa.db.service.model.UserPreference;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.b.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u0006J\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\tJ\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\t¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/db/service/repository/UserPreferenceRepository;", BuildConfig.FLAVOR, "()V", "deletePreferenceForKey", BuildConfig.FLAVOR, "preferenceKey", BuildConfig.FLAVOR, "getUserPreference", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/UserPreference;", "insertUserPreference", "userPreference", "updateUserPreference", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class UserPreferenceRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16698a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static UserPreferenceRepository f16699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f16700c;

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.b.i$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0004H\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lid/anteraja/maa/db/service/repository/UserPreferenceRepository$Companion;", BuildConfig.FLAVOR, "()V", "context", "Landroid/content/Context;", "userPreferenceRepository", "Lid/anteraja/maa/db/service/repository/UserPreferenceRepository;", "getInstance", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final synchronized UserPreferenceRepository a(Context context) {
            UserPreferenceRepository userPreferenceRepository;
            j.c(context, "context");
            UserPreferenceRepository.f16700c = context;
            if (UserPreferenceRepository.f16699b == null) {
                UserPreferenceRepository.f16699b = new UserPreferenceRepository();
            }
            userPreferenceRepository = UserPreferenceRepository.f16699b;
            if (userPreferenceRepository == null) {
                j.a();
            }
            return userPreferenceRepository;
        }
    }

    public final LiveData<UserPreference> a(UserPreference userPreference) {
        j.c(userPreference, "userPreference");
        w wVar = new w();
        DbLib.f16661c.a().k().a(userPreference);
        wVar.a(userPreference);
        return wVar;
    }

    public final LiveData<UserPreference> a(String str) {
        j.c(str, "preferenceKey");
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().k().a(str));
        return wVar;
    }

    public final void b(String str) {
        j.c(str, "preferenceKey");
        DbLib.f16661c.a().k().b(str);
    }
}
