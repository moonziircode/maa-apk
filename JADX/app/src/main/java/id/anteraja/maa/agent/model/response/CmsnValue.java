package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lid/anteraja/maa/agent/model/response/CmsnValue;", BuildConfig.FLAVOR, "cmsnValue", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/CmsnValueDetails;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getCmsnValue", "()Ljava/util/ArrayList;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CmsnValue {

    @c(a = "Value")
    private final ArrayList<CmsnValueDetails> cmsnValue;

    public CmsnValue(ArrayList<CmsnValueDetails> arrayList) {
        j.c(arrayList, "cmsnValue");
        this.cmsnValue = arrayList;
    }

    public final ArrayList<CmsnValueDetails> getCmsnValue() {
        return this.cmsnValue;
    }
}
