package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import com.d.a.a.a;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.ci, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u000eJ\u000e\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/MaaSettingViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "mUserPreferenceRepository", "Lid/anteraja/maa/db/service/repository/UserPreferenceRepository;", "updateUrl", "Landroidx/lifecycle/MutableLiveData;", BuildConfig.FLAVOR, "getUpdateUrl", "()Landroidx/lifecycle/MutableLiveData;", "updateVisibility", BuildConfig.FLAVOR, "getUpdateVisibility", "setUpdateUrl", BuildConfig.FLAVOR, "setUpdateVisibility", "setUserPreferenceRepository", "userPreferenceRepository", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSettingViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final w<String> f12372a = new w<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<Integer> f12373b = new w<>(8);

    public final void b() {
        if (a.a("IS_UPDATE_AVAILABLE", true)) {
            this.f12373b.b(0);
        } else {
            this.f12373b.b(8);
        }
    }
}
