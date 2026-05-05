package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B=\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0003j\b\u0012\u0004\u0012\u00020\t`\u0005¢\u0006\u0002\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR&\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0003j\b\u0012\u0004\u0012\u00020\t`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/model/MaaSettingsResp;", "Ljava/io/Serializable;", "packingSize", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "Lkotlin/collections/ArrayList;", "flightCodeFieldEnabled", BuildConfig.FLAVOR, "insuranceItemValue", BuildConfig.FLAVOR, "(Ljava/util/ArrayList;ZLjava/util/ArrayList;)V", "getFlightCodeFieldEnabled", "()Z", "getInsuranceItemValue", "()Ljava/util/ArrayList;", "getPackingSize", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaSettingsResp implements Serializable {

    @c(a = "flight_code_field_enabled")
    private final boolean flightCodeFieldEnabled;

    @c(a = "insurance_item_values")
    private final ArrayList<Integer> insuranceItemValue;

    @c(a = "packing_sizes")
    private final ArrayList<MaaPackaging> packingSize;

    public MaaSettingsResp(ArrayList<MaaPackaging> arrayList, boolean z, ArrayList<Integer> arrayList2) {
        j.c(arrayList, "packingSize");
        j.c(arrayList2, "insuranceItemValue");
        this.packingSize = arrayList;
        this.flightCodeFieldEnabled = z;
        this.insuranceItemValue = arrayList2;
    }

    public final ArrayList<MaaPackaging> getPackingSize() {
        return this.packingSize;
    }

    public final boolean getFlightCodeFieldEnabled() {
        return this.flightCodeFieldEnabled;
    }

    public final ArrayList<Integer> getInsuranceItemValue() {
        return this.insuranceItemValue;
    }
}
