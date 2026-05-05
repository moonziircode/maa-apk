package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/model/request/DeliveryTasklistReqBody;", BuildConfig.FLAVOR, "page", BuildConfig.FLAVOR, "pageSize", "(II)V", "getPage", "()I", "getPageSize", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class DeliveryTasklistReqBody {
    private final int page;
    private final int pageSize;

    public DeliveryTasklistReqBody(int i, int i2) {
        this.page = i;
        this.pageSize = i2;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPageSize() {
        return this.pageSize;
    }
}
