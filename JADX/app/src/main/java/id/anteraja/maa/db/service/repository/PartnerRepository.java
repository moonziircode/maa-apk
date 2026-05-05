package id.anteraja.maa.db.service.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.app.DbLib;
import id.anteraja.maa.db.service.model.Partner;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.db.service.b.g, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\u0005¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/db/service/repository/PartnerRepository;", BuildConfig.FLAVOR, "()V", "getPartner", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/Partner;", "getPartnerTh", "logout", BuildConfig.FLAVOR, "register", "partner", "updateHasChangedPass", "status", BuildConfig.FLAVOR, "updatePartner", "Companion", "db_release"}, k = 1, mv = {1, 1, 15})
public final class PartnerRepository {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16694a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static PartnerRepository f16695b;

    /* JADX INFO: renamed from: id.anteraja.maa.db.service.b.g$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0007R\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/db/service/repository/PartnerRepository$Companion;", BuildConfig.FLAVOR, "()V", "userRepository", "Lid/anteraja/maa/db/service/repository/PartnerRepository;", "getInstance", "db_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final synchronized PartnerRepository a() {
            PartnerRepository partnerRepository;
            partnerRepository = PartnerRepository.f16695b;
            if (partnerRepository == null) {
                partnerRepository = new PartnerRepository();
            }
            return partnerRepository;
        }
    }

    public final LiveData<Partner> a() {
        w wVar = new w();
        wVar.b(DbLib.f16661c.a().n().a());
        return wVar;
    }

    public final LiveData<Partner> a(Partner partner) {
        j.c(partner, "partner");
        w wVar = new w();
        DbLib.f16661c.a().n().a(partner);
        wVar.a(partner);
        return wVar;
    }
}
