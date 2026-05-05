package id.anteraja.maa.db.service.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.app.DbLib;
import id.anteraja.maa.db.service.model.Profile;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.b.h, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u0005J\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u0005¨\u0006\r"}, d2 = {"Lid/anteraja/maa/db/service/repository/ProfileRepository;", BuildConfig.FLAVOR, "()V", "getProfile", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/Profile;", "getProfileTh", "logout", BuildConfig.FLAVOR, "register", "profile", "updateProfile", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class ProfileRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16696a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ProfileRepository f16697b;

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.b.h$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/db/service/repository/ProfileRepository$Companion;", BuildConfig.FLAVOR, "()V", "profileRepository", "Lid/anteraja/maa/db/service/repository/ProfileRepository;", "getInstance", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final synchronized ProfileRepository a() {
            ProfileRepository profileRepository;
            profileRepository = ProfileRepository.f16697b;
            if (profileRepository == null) {
                profileRepository = new ProfileRepository();
            }
            return profileRepository;
        }
    }

    public final LiveData<Profile> a() {
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().m().a());
        return wVar;
    }

    public final LiveData<Profile> a(Profile profile) {
        j.c(profile, "profile");
        w wVar = new w();
        DbLib.f16661c.a().m().a(profile);
        wVar.a(profile);
        return wVar;
    }
}
