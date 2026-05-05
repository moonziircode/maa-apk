package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005¢\u0006\u0002\u0010\bJ\u0019\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0003J=\u0010\u000e\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR!\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/model/response/CmsnInfo;", BuildConfig.FLAVOR, "summary", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/CmsnSum;", "Lkotlin/collections/ArrayList;", "combine", "Lid/anteraja/maa/agent/model/response/DailyCmsn;", "(Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getCombine", "()Ljava/util/ArrayList;", "getSummary", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class CmsnInfo {
    private final ArrayList<DailyCmsn> combine;
    private final ArrayList<CmsnSum> summary;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsnInfo copy$default(CmsnInfo cmsnInfo, ArrayList arrayList, ArrayList arrayList2, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = cmsnInfo.summary;
        }
        if ((i & 2) != 0) {
            arrayList2 = cmsnInfo.combine;
        }
        return cmsnInfo.copy(arrayList, arrayList2);
    }

    public final ArrayList<CmsnSum> component1() {
        return this.summary;
    }

    public final ArrayList<DailyCmsn> component2() {
        return this.combine;
    }

    public final CmsnInfo copy(ArrayList<CmsnSum> summary, ArrayList<DailyCmsn> combine) {
        j.c(summary, "summary");
        j.c(combine, "combine");
        return new CmsnInfo(summary, combine);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CmsnInfo)) {
            return false;
        }
        CmsnInfo cmsnInfo = (CmsnInfo) other;
        return j.a(this.summary, cmsnInfo.summary) && j.a(this.combine, cmsnInfo.combine);
    }

    public int hashCode() {
        ArrayList<CmsnSum> arrayList = this.summary;
        int iHashCode = (arrayList != null ? arrayList.hashCode() : 0) * 31;
        ArrayList<DailyCmsn> arrayList2 = this.combine;
        return iHashCode + (arrayList2 != null ? arrayList2.hashCode() : 0);
    }

    public String toString() {
        return "CmsnInfo(summary=" + this.summary + ", combine=" + this.combine + ")";
    }

    public CmsnInfo(ArrayList<CmsnSum> arrayList, ArrayList<DailyCmsn> arrayList2) {
        j.c(arrayList, "summary");
        j.c(arrayList2, "combine");
        this.summary = arrayList;
        this.combine = arrayList2;
    }

    public final ArrayList<CmsnSum> getSummary() {
        return this.summary;
    }

    public final ArrayList<DailyCmsn> getCombine() {
        return this.combine;
    }
}
