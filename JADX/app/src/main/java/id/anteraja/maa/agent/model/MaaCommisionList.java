package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u001a\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\f\u0012\u001a\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\f¢\u0006\u0002\u0010\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R.\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000b\u0018\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010\r\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\nj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lid/anteraja/maa/agent/model/MaaCommisionList;", "Ljava/io/Serializable;", "totalComission", BuildConfig.FLAVOR, "totalParcel", BuildConfig.FLAVOR, "total", "currentDate", BuildConfig.FLAVOR, "order", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaCommision;", "Lkotlin/collections/ArrayList;", "orderRentPlace", "Lid/anteraja/maa/agent/model/MaaRentPlaceCommision;", "(DIDLjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getCurrentDate", "()Ljava/lang/String;", "setCurrentDate", "(Ljava/lang/String;)V", "getOrder", "()Ljava/util/ArrayList;", "setOrder", "(Ljava/util/ArrayList;)V", "getOrderRentPlace", "setOrderRentPlace", "getTotal", "()D", "setTotal", "(D)V", "getTotalComission", "setTotalComission", "getTotalParcel", "()I", "setTotalParcel", "(I)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaCommisionList implements Serializable {
    private String currentDate;
    private ArrayList<MaaCommision> order;
    private ArrayList<MaaRentPlaceCommision> orderRentPlace;
    private double total;
    private double totalComission;
    private int totalParcel;

    public MaaCommisionList(double d2, int i, double d3, String str, ArrayList<MaaCommision> arrayList, ArrayList<MaaRentPlaceCommision> arrayList2) {
        this.totalComission = d2;
        this.totalParcel = i;
        this.total = d3;
        this.currentDate = str;
        this.order = arrayList;
        this.orderRentPlace = arrayList2;
    }

    public final double getTotalComission() {
        return this.totalComission;
    }

    public final void setTotalComission(double d2) {
        this.totalComission = d2;
    }

    public final int getTotalParcel() {
        return this.totalParcel;
    }

    public final void setTotalParcel(int i) {
        this.totalParcel = i;
    }

    public final double getTotal() {
        return this.total;
    }

    public final void setTotal(double d2) {
        this.total = d2;
    }

    public final String getCurrentDate() {
        return this.currentDate;
    }

    public final void setCurrentDate(String str) {
        this.currentDate = str;
    }

    public final ArrayList<MaaCommision> getOrder() {
        return this.order;
    }

    public final void setOrder(ArrayList<MaaCommision> arrayList) {
        this.order = arrayList;
    }

    public final ArrayList<MaaRentPlaceCommision> getOrderRentPlace() {
        return this.orderRentPlace;
    }

    public final void setOrderRentPlace(ArrayList<MaaRentPlaceCommision> arrayList) {
        this.orderRentPlace = arrayList;
    }
}
