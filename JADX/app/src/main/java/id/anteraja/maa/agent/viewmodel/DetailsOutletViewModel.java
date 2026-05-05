package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.w;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.r, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/DetailsOutletViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "agentApi", "Lid/anteraja/maa/agent/network/MaaAgentApi;", "getAgentApi", "()Lid/anteraja/maa/agent/network/MaaAgentApi;", "setAgentApi", "(Lid/anteraja/maa/agent/network/MaaAgentApi;)V", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "user", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "getUser", "()Landroidx/lifecycle/MutableLiveData;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DetailsOutletViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaAgentApi f12638a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w<MaaUser> f12639b;

    public DetailsOutletViewModel() {
        w<MaaUser> wVar = new w<>();
        this.f12639b = wVar;
        wVar.b(MaaUserRepository.f16690a.a().a().a());
    }

    public final w<MaaUser> b() {
        return this.f12639b;
    }
}
