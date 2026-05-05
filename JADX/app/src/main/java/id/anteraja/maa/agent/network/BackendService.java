package id.anteraja.maa.agent.network;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.d.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0003R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/network/BackendService;", BuildConfig.FLAVOR, "url", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getUrl", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class BackendService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12057a;

    public BackendService(String str) {
        this.f12057a = str;
    }

    public final String a() {
        String str = this.f12057a;
        if (str == null) {
            j.a();
        }
        return str;
    }
}
