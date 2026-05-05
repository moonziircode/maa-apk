package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nR!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/model/MaaPromoCodeResponseBody;", BuildConfig.FLAVOR, "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaPromoCode;", "Lkotlin/collections/ArrayList;", "(ILjava/lang/String;Ljava/util/ArrayList;)V", "getContent", "()Ljava/util/ArrayList;", "getInfo", "()Ljava/lang/String;", "getStatus", "()I", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaPromoCodeResponseBody {
    private final ArrayList<MaaPromoCode> content;
    private final String info;
    private final int status;

    public MaaPromoCodeResponseBody(int i, String str, ArrayList<MaaPromoCode> arrayList) {
        j.c(str, "info");
        j.c(arrayList, "content");
        this.status = i;
        this.info = str;
        this.content = arrayList;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final ArrayList<MaaPromoCode> getContent() {
        return this.content;
    }
}
