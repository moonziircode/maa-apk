package id.anteraja.maa.di;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.di.MaaAgentModule;
import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaSummaryApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.agent.network.ServiceGenerator;
import id.anteraja.maa.app.App;
import id.anteraja.maa.common.utils.MockApiUtils;
import id.anteraja.maa.network.MaaMainApi;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.c.c, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\b\u0010\u0007\u001a\u00020\bH\u0007J\b\u0010\t\u001a\u00020\nH\u0007J\b\u0010\u000b\u001a\u00020\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u0010H\u0007J\b\u0010\u0011\u001a\u00020\u0006H\u0007J\b\u0010\u0012\u001a\u00020\u0013H\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\b\u0010\u0016\u001a\u00020\u0017H\u0007¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/di/MaaMainModule;", BuildConfig.FLAVOR, "()V", "provideBackendService", "Lid/anteraja/maa/agent/network/BackendService;", "url", BuildConfig.FLAVOR, "provideCasApi", "Lid/anteraja/maa/agent/network/MaaCasApi;", "provideCommissionApi", "Lid/anteraja/maa/agent/network/CommissionApi;", "provideCustomerApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "provideDropoffApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "provideGatewayApi", "Lid/anteraja/maa/agent/network/MaaGatewayApi;", "provideServiceUrl", "provideSummaryApi", "Lid/anteraja/maa/agent/network/MaaSummaryApi;", "provideTaskApi", "Lid/anteraja/maa/agent/network/MaaTaskApi;", "providesMainApi", "Lid/anteraja/maa/network/MaaMainApi;", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaMainModule {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final MaaMainModule f16448a = new MaaMainModule();

    private MaaMainModule() {
    }

    public final MaaMainApi a() {
        Object objA = new ServiceGenerator(App.f16397c.a()).a(MaaAgentModule.f12052a.p()).a((Class<Object>) MaaMainApi.class);
        j.a(objA, "retrofit.create(MaaMainApi::class.java)");
        return (MaaMainApi) objA;
    }

    public final MaaAgentApi b() {
        Object objA = new ServiceGenerator(App.f16397c.a()).a(MockApiUtils.f16625a.b(new MaaAgentLib().a(), MaaAgentModule.f12052a.m(), "/maa-agent/")).a((Class<Object>) MaaAgentApi.class);
        j.a(objA, "retrofit.create(MaaAgentApi::class.java)");
        return (MaaAgentApi) objA;
    }

    public final MaaSummaryApi c() {
        Object objA = new ServiceGenerator(App.f16397c.a()).a(MockApiUtils.f16625a.c(new MaaAgentLib().a(), MaaAgentModule.f12052a.m(), "/maa-task/")).a((Class<Object>) MaaSummaryApi.class);
        j.a(objA, "retrofit.create(MaaSummaryApi::class.java)");
        return (MaaSummaryApi) objA;
    }

    public final MaaDropoffApi d() {
        Object objA = new ServiceGenerator(App.f16397c.a()).a(MockApiUtils.f16625a.c(new MaaAgentLib().a(), MaaAgentModule.f12052a.m(), "/maa-task/")).a((Class<Object>) MaaDropoffApi.class);
        j.a(objA, "retrofit.create(MaaDropoffApi::class.java)");
        return (MaaDropoffApi) objA;
    }

    public final MaaTaskApi e() {
        Object objA = new ServiceGenerator(App.f16397c.a()).a(MockApiUtils.f16625a.c(new MaaAgentLib().a(), MaaAgentModule.f12052a.m(), "/maa-task/")).a((Class<Object>) MaaTaskApi.class);
        j.a(objA, "retrofit.create(MaaTaskApi::class.java)");
        return (MaaTaskApi) objA;
    }

    public final CommissionApi f() {
        Object objA = new ServiceGenerator(MaaAgentLib.f11181c.a()).a(MockApiUtils.f16625a.a(new MaaAgentLib().a(), MaaAgentModule.f12052a.m(), "/commission-api/")).a((Class<Object>) CommissionApi.class);
        j.a(objA, "retrofit.create(CommissionApi::class.java)");
        return (CommissionApi) objA;
    }
}
