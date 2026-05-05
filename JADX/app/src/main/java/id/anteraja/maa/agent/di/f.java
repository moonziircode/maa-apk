package id.anteraja.maa.agent.di;

import a.b.b;
import a.b.d;

/* JADX INFO: loaded from: classes2.dex */
public final class f implements b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaaAgentModule f12056a;

    public f(MaaAgentModule maaAgentModule) {
        this.f12056a = maaAgentModule;
    }

    @Override // javax.a.a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public String d() {
        return (String) d.a(this.f12056a.m(), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static b<String> a(MaaAgentModule maaAgentModule) {
        return new f(maaAgentModule);
    }
}
