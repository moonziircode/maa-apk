package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.utils.MaaLoginUserUtil;
import id.anteraja.maa.db.service.model.MaaUser;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.o, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/DeliveryQrCodeViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "nik", BuildConfig.FLAVOR, "getNik", "()Ljava/lang/String;", "partnerCode", "getPartnerCode", "user", "Lid/anteraja/maa/db/service/model/MaaUser;", "getUser", "()Lid/anteraja/maa/db/service/model/MaaUser;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryQrCodeViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaaUser f12608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f12609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f12610c;

    public DeliveryQrCodeViewModel() {
        StringBuilder sb;
        String agentNik;
        LiveData<MaaUser> liveDataD = MaaLoginUserUtil.f12718d.d();
        MaaUser maaUserA = liveDataD != null ? liveDataD.a() : null;
        if (maaUserA == null) {
            j.a();
        }
        j.a((Object) maaUserA, "getUserRepo()?.value!!");
        this.f12608a = maaUserA;
        this.f12609b = maaUserA.getUserId();
        if (n.b(maaUserA.getAgentNik(), "02", false, 2, (Object) null)) {
            sb = new StringBuilder();
            sb.append("MAA");
            agentNik = maaUserA.getUserId();
        } else {
            sb = new StringBuilder();
            sb.append("MAA");
            agentNik = maaUserA.getAgentNik();
        }
        sb.append(agentNik);
        this.f12610c = sb.toString();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF12609b() {
        return this.f12609b;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getF12610c() {
        return this.f12610c;
    }
}
