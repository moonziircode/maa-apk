package id.anteraja.maa.agent.di;

import a.b.b;
import id.anteraja.maa.agent.network.BackendService;
import javax.a.a;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements b<BackendService> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaaAgentModule f12053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a<String> f12054b;

    public d(MaaAgentModule maaAgentModule, a<String> aVar) {
        this.f12053a = maaAgentModule;
        this.f12054b = aVar;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public BackendService d() {
        return (BackendService) a.b.d.a(this.f12053a.a(this.f12054b.d()), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static b<BackendService> a(MaaAgentModule maaAgentModule, a<String> aVar) {
        return new d(maaAgentModule, aVar);
    }
}
