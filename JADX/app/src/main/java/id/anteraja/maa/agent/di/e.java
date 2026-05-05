package id.anteraja.maa.agent.di;

import a.b.b;
import a.b.d;
import id.anteraja.printer.MaaPrinterManager;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements b<MaaPrinterManager> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaaAgentModule f12055a;

    public e(MaaAgentModule maaAgentModule) {
        this.f12055a = maaAgentModule;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public MaaPrinterManager d() {
        return (MaaPrinterManager) d.a(this.f12055a.q(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static b<MaaPrinterManager> a(MaaAgentModule maaAgentModule) {
        return new e(maaAgentModule);
    }
}
