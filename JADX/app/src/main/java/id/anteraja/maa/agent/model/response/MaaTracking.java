package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.MaaHistoryTracking;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010\u0012\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u000ej\b\u0012\u0004\u0012\u00020\u0012`\u0010¢\u0006\u0002\u0010\u0013R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u000f0\u000ej\b\u0012\u0004\u0012\u00020\u000f`\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR*\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00120\u000ej\b\u0012\u0004\u0012\u00020\u0012`\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u001bR\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaTracking;", "Ljava/io/Serializable;", "bookingId", BuildConfig.FLAVOR, "waybill", "shipperName", "shipperAddress", "recName", "recAddress", "serviceCode", "weight", BuildConfig.FLAVOR, "status", "history", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaHistoryTracking;", "Lkotlin/collections/ArrayList;", "items", "Lid/anteraja/maa/agent/model/response/MaaItemDetails;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getBookingId", "()Ljava/lang/String;", "setBookingId", "(Ljava/lang/String;)V", "getHistory", "()Ljava/util/ArrayList;", "setHistory", "(Ljava/util/ArrayList;)V", "getItems", "setItems", "getRecAddress", "setRecAddress", "getRecName", "setRecName", "getServiceCode", "setServiceCode", "getShipperAddress", "setShipperAddress", "getShipperName", "setShipperName", "getStatus", "setStatus", "getWaybill", "setWaybill", "getWeight", "()I", "setWeight", "(I)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaTracking implements Serializable {

    @c(a = "booking_id")
    private String bookingId;
    private ArrayList<MaaHistoryTracking> history;
    private ArrayList<MaaItemDetails> items;

    @c(a = "receiver_address")
    private String recAddress;

    @c(a = "receiver_name")
    private String recName;

    @c(a = "service_code")
    private String serviceCode;

    @c(a = "shipper_address")
    private String shipperAddress;

    @c(a = "shipper_name")
    private String shipperName;
    private String status;
    private String waybill;
    private int weight;

    public MaaTracking(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, ArrayList<MaaHistoryTracking> arrayList, ArrayList<MaaItemDetails> arrayList2) {
        j.c(str, "bookingId");
        j.c(str2, "waybill");
        j.c(str3, "shipperName");
        j.c(str4, "shipperAddress");
        j.c(str5, "recName");
        j.c(str6, "recAddress");
        j.c(str7, "serviceCode");
        j.c(str8, "status");
        j.c(arrayList, "history");
        j.c(arrayList2, "items");
        this.bookingId = str;
        this.waybill = str2;
        this.shipperName = str3;
        this.shipperAddress = str4;
        this.recName = str5;
        this.recAddress = str6;
        this.serviceCode = str7;
        this.weight = i;
        this.status = str8;
        this.history = arrayList;
        this.items = arrayList2;
    }

    public final String getBookingId() {
        return this.bookingId;
    }

    public final void setBookingId(String str) {
        j.c(str, "<set-?>");
        this.bookingId = str;
    }

    public final String getWaybill() {
        return this.waybill;
    }

    public final void setWaybill(String str) {
        j.c(str, "<set-?>");
        this.waybill = str;
    }

    public final String getShipperName() {
        return this.shipperName;
    }

    public final void setShipperName(String str) {
        j.c(str, "<set-?>");
        this.shipperName = str;
    }

    public final String getShipperAddress() {
        return this.shipperAddress;
    }

    public final void setShipperAddress(String str) {
        j.c(str, "<set-?>");
        this.shipperAddress = str;
    }

    public final String getRecName() {
        return this.recName;
    }

    public final void setRecName(String str) {
        j.c(str, "<set-?>");
        this.recName = str;
    }

    public final String getRecAddress() {
        return this.recAddress;
    }

    public final void setRecAddress(String str) {
        j.c(str, "<set-?>");
        this.recAddress = str;
    }

    public final String getServiceCode() {
        return this.serviceCode;
    }

    public final void setServiceCode(String str) {
        j.c(str, "<set-?>");
        this.serviceCode = str;
    }

    public final int getWeight() {
        return this.weight;
    }

    public final void setWeight(int i) {
        this.weight = i;
    }

    public final String getStatus() {
        return this.status;
    }

    public final void setStatus(String str) {
        j.c(str, "<set-?>");
        this.status = str;
    }

    public final ArrayList<MaaHistoryTracking> getHistory() {
        return this.history;
    }

    public final void setHistory(ArrayList<MaaHistoryTracking> arrayList) {
        j.c(arrayList, "<set-?>");
        this.history = arrayList;
    }

    public final ArrayList<MaaItemDetails> getItems() {
        return this.items;
    }

    public final void setItems(ArrayList<MaaItemDetails> arrayList) {
        j.c(arrayList, "<set-?>");
        this.items = arrayList;
    }
}
