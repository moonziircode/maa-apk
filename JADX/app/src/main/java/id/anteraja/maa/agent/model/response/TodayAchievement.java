package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J#\u0010\n\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lid/anteraja/maa/agent/model/response/TodayAchievement;", BuildConfig.FLAVOR, "value", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/Achievement;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getValue", "()Ljava/util/ArrayList;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class TodayAchievement {

    @c(a = "Value")
    private final ArrayList<Achievement> value;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TodayAchievement copy$default(TodayAchievement todayAchievement, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = todayAchievement.value;
        }
        return todayAchievement.copy(arrayList);
    }

    public final ArrayList<Achievement> component1() {
        return this.value;
    }

    public final TodayAchievement copy(ArrayList<Achievement> value) {
        j.c(value, "value");
        return new TodayAchievement(value);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof TodayAchievement) && j.a(this.value, ((TodayAchievement) other).value);
        }
        return true;
    }

    public int hashCode() {
        ArrayList<Achievement> arrayList = this.value;
        if (arrayList != null) {
            return arrayList.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "TodayAchievement(value=" + this.value + ")";
    }

    public TodayAchievement(ArrayList<Achievement> arrayList) {
        j.c(arrayList, "value");
        this.value = arrayList;
    }

    public final ArrayList<Achievement> getValue() {
        return this.value;
    }
}
