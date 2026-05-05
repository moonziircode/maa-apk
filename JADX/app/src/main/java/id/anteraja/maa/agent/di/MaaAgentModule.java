package id.anteraja.maa.agent.di;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.network.BackendService;
import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.network.DeliveryApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaCasApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaFileGwApi;
import id.anteraja.maa.agent.network.MaaGatewayApi;
import id.anteraja.maa.agent.network.MaaHistoryApi;
import id.anteraja.maa.agent.network.MaaPaymentApi;
import id.anteraja.maa.agent.network.MaaRemarksApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.agent.network.ServiceGenerator;
import id.anteraja.maa.common.utils.MockApiUtils;
import id.anteraja.maa.common.utils.p;
import id.anteraja.printer.MaaPrinterManager;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.c.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\u0012\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\bH\u0007J\b\u0010\u000e\u001a\u00020\u000fH\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0007J\b\u0010\u0018\u001a\u00020\bH\u0007J\b\u0010\u0019\u001a\u00020\u001aH\u0007J\b\u0010\u001b\u001a\u00020\u001cH\u0007J\b\u0010\u001d\u001a\u00020\u001eH\u0007J\b\u0010\u001f\u001a\u00020 H\u0007J\b\u0010!\u001a\u00020\bH\u0007J\b\u0010\"\u001a\u00020\bH\u0007J\b\u0010#\u001a\u00020$H\u0007J\b\u0010%\u001a\u00020&H\u0007¨\u0006'"}, d2 = {"Lid/anteraja/maa/agent/di/MaaAgentModule;", BuildConfig.FLAVOR, "()V", "provideAgentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "provideBackendService", "Lid/anteraja/maa/agent/network/BackendService;", "url", BuildConfig.FLAVOR, "provideBusinessApi", "Lid/anteraja/maa/agent/network/BusinessApi;", "provideCasApi", "Lid/anteraja/maa/agent/network/MaaCasApi;", "provideCasUrl", "provideCommissionApi", "Lid/anteraja/maa/agent/network/CommissionApi;", "provideDeliveryApi", "Lid/anteraja/maa/agent/network/DeliveryApi;", "provideDropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "provideFileApi", "Lid/anteraja/maa/agent/network/MaaFileGwApi;", "provideGatewayApi", "Lid/anteraja/maa/agent/network/MaaGatewayApi;", "provideGatewayUrl", "provideHistoryApi", "Lid/anteraja/maa/agent/network/MaaHistoryApi;", "providePaymentApi", "Lid/anteraja/maa/agent/network/MaaPaymentApi;", "providePrinterManager", "Lid/anteraja/printer/MaaPrinterManager;", "provideRemarksApi", "Lid/anteraja/maa/agent/network/MaaRemarksApi;", "provideServiceFileUrl", "provideServiceUrl", "provideSummaryApi", "Lid/anteraja/maa/agent/network/MaaSummaryApi;", "provideTaskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaAgentModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MaaAgentModule f12052a = new MaaAgentModule();

    private MaaAgentModule() {
    }

    public final MaaAgentApi a() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.b(new MaaAgentLib().a(), m(), "/maa-agent/")).a((Class<Object>) MaaAgentApi.class);
        j.a(objA, "retrofit.create(MaaAgentApi::class.java)");
        return (MaaAgentApi) objA;
    }

    public final DeliveryApi b() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.d(new MaaAgentLib().a(), m(), "/mitra-business/")).a((Class<Object>) DeliveryApi.class);
        j.a(objA, "retrofit.create(DeliveryApi::class.java)");
        return (DeliveryApi) objA;
    }

    public final MaaDropoffApi c() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.c(new MaaAgentLib().a(), m(), "/maa-task/")).a((Class<Object>) MaaDropoffApi.class);
        j.a(objA, "retrofit.create(MaaDropoffApi::class.java)");
        return (MaaDropoffApi) objA;
    }

    public final MaaHistoryApi d() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.c(new MaaAgentLib().a(), m(), "/maa-task/")).a((Class<Object>) MaaHistoryApi.class);
        j.a(objA, "retrofit.create(MaaHistoryApi::class.java)");
        return (MaaHistoryApi) objA;
    }

    public final MaaRemarksApi e() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.c(new MaaAgentLib().a(), m(), "/maa-task/")).a((Class<Object>) MaaRemarksApi.class);
        j.a(objA, "retrofit.create(MaaRemarksApi::class.java)");
        return (MaaRemarksApi) objA;
    }

    public final MaaPaymentApi f() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.c(new MaaAgentLib().a(), m(), "/maa-task/")).a((Class<Object>) MaaPaymentApi.class);
        j.a(objA, "retrofit.create(MaaPaymentApi::class.java)");
        return (MaaPaymentApi) objA;
    }

    public final MaaTaskApi g() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.c(new MaaAgentLib().a(), m(), "/maa-task/")).a((Class<Object>) MaaTaskApi.class);
        j.a(objA, "retrofit.create(MaaTaskApi::class.java)");
        return (MaaTaskApi) objA;
    }

    public final BusinessApi h() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.d(new MaaAgentLib().a(), m(), "/mitra-business/")).a((Class<Object>) BusinessApi.class);
        j.a(objA, "retrofit.create(BusinessApi::class.java)");
        return (BusinessApi) objA;
    }

    public final CommissionApi i() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.a(new MaaAgentLib().a(), m(), "/commission-api/")).a((Class<Object>) CommissionApi.class);
        j.a(objA, "retrofit.create(CommissionApi::class.java)");
        return (CommissionApi) objA;
    }

    public final MaaCasApi j() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(o()).a((Class<Object>) MaaCasApi.class);
        j.a(objA, "retrofit.create(MaaCasApi::class.java)");
        return (MaaCasApi) objA;
    }

    public final MaaGatewayApi k() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(p()).a((Class<Object>) MaaGatewayApi.class);
        j.a(objA, "retrofit.create(MaaGatewayApi::class.java)");
        return (MaaGatewayApi) objA;
    }

    public final MaaFileGwApi l() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(n()).a((Class<Object>) MaaFileGwApi.class);
        j.a(objA, "retrofit.create(MaaFileGwApi::class.java)");
        return (MaaFileGwApi) objA;
    }

    public final BackendService a(String str) {
        j.c(str, "url");
        return new BackendService(str);
    }

    public final String m() {
        String strA = p.a(new MaaAgentLib().a(), "SERVICE_URL");
        if (strA == null) {
            j.a();
        }
        return strA;
    }

    public final String n() {
        String strA = p.a(new MaaAgentLib().a(), "SERVICE_FILE_URL");
        if (strA == null) {
            j.a();
        }
        return strA;
    }

    public final String o() {
        String strA = p.a(new MaaAgentLib().a(), "CAS_LOGIN_URL");
        if (strA == null) {
            j.a();
        }
        return strA;
    }

    public final String p() {
        String strA = p.a(new MaaAgentLib().a(), "SERVICE_LOGIN_URL");
        if (strA == null) {
            j.a();
        }
        return strA;
    }

    public final MaaPrinterManager q() {
        MaaPrinterManager maaPrinterManagerA = MaaPrinterManager.f11162a.a();
        maaPrinterManagerA.a(new MaaAgentLib().a());
        return maaPrinterManagerA;
    }
}
