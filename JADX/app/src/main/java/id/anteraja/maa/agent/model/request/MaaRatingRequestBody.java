package id.anteraja.maa.agent.model.request;

import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0002\u0010\tR.\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/model/request/MaaRatingRequestBody;", BuildConfig.FLAVOR, "rating", BuildConfig.FLAVOR, "aspects", "Ljava/util/ArrayList;", BuildConfig.FLAVOR, "Lkotlin/collections/ArrayList;", "transaction_no", "(ILjava/util/ArrayList;Ljava/lang/String;)V", "getAspects", "()Ljava/util/ArrayList;", "setAspects", "(Ljava/util/ArrayList;)V", "getRating", "()I", "setRating", "(I)V", "getTransaction_no", "()Ljava/lang/String;", "setTransaction_no", "(Ljava/lang/String;)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRatingRequestBody {
    private ArrayList<String> aspects;
    private int rating;
    private String transaction_no;

    public MaaRatingRequestBody(int i, ArrayList<String> arrayList, String str) {
        j.c(str, "transaction_no");
        this.rating = i;
        this.aspects = arrayList;
        this.transaction_no = str;
    }

    public final int getRating() {
        return this.rating;
    }

    public final void setRating(int i) {
        this.rating = i;
    }

    public /* synthetic */ MaaRatingRequestBody(int i, ArrayList arrayList, String str, int i2, g gVar) {
        this(i, (i2 & 2) != 0 ? new ArrayList() : arrayList, str);
    }

    public final ArrayList<String> getAspects() {
        return this.aspects;
    }

    public final void setAspects(ArrayList<String> arrayList) {
        this.aspects = arrayList;
    }

    public final String getTransaction_no() {
        return this.transaction_no;
    }

    public final void setTransaction_no(String str) {
        j.c(str, "<set-?>");
        this.transaction_no = str;
    }
}
