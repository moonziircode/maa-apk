package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J;\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, d2 = {"Lid/anteraja/maa/agent/model/MaaAddress;", "Ljava/io/Serializable;", "id", BuildConfig.FLAVOR, "phone", BuildConfig.FLAVOR, "name", "type", "addressInfo", "Lid/anteraja/maa/agent/model/AddressInfo;", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/AddressInfo;)V", "getAddressInfo", "()Lid/anteraja/maa/agent/model/AddressInfo;", "getId", "()I", "getName", "()Ljava/lang/String;", "getPhone", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaAddress implements Serializable {

    @c(a = "customer_address_information")
    private final AddressInfo addressInfo;

    @c(a = "address_book_id")
    private final int id;

    @c(a = "customer_fullname")
    private final String name;

    @c(a = "customer_phone_number")
    private final String phone;

    @c(a = "customer_type")
    private final String type;

    public static /* synthetic */ MaaAddress copy$default(MaaAddress maaAddress, int i, String str, String str2, String str3, AddressInfo addressInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = maaAddress.id;
        }
        if ((i2 & 2) != 0) {
            str = maaAddress.phone;
        }
        String str4 = str;
        if ((i2 & 4) != 0) {
            str2 = maaAddress.name;
        }
        String str5 = str2;
        if ((i2 & 8) != 0) {
            str3 = maaAddress.type;
        }
        String str6 = str3;
        if ((i2 & 16) != 0) {
            addressInfo = maaAddress.addressInfo;
        }
        return maaAddress.copy(i, str4, str5, str6, addressInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final AddressInfo getAddressInfo() {
        return this.addressInfo;
    }

    public final MaaAddress copy(int id2, String phone, String name, String type, AddressInfo addressInfo) {
        j.c(phone, "phone");
        j.c(name, "name");
        j.c(type, "type");
        j.c(addressInfo, "addressInfo");
        return new MaaAddress(id2, phone, name, type, addressInfo);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof MaaAddress) {
                MaaAddress maaAddress = (MaaAddress) other;
                if (!(this.id == maaAddress.id) || !j.a((Object) this.phone, (Object) maaAddress.phone) || !j.a((Object) this.name, (Object) maaAddress.name) || !j.a((Object) this.type, (Object) maaAddress.type) || !j.a(this.addressInfo, maaAddress.addressInfo)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.id * 31;
        String str = this.phone;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.type;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        AddressInfo addressInfo = this.addressInfo;
        return iHashCode3 + (addressInfo != null ? addressInfo.hashCode() : 0);
    }

    public String toString() {
        return "MaaAddress(id=" + this.id + ", phone=" + this.phone + ", name=" + this.name + ", type=" + this.type + ", addressInfo=" + this.addressInfo + ")";
    }

    public MaaAddress(int i, String str, String str2, String str3, AddressInfo addressInfo) {
        j.c(str, "phone");
        j.c(str2, "name");
        j.c(str3, "type");
        j.c(addressInfo, "addressInfo");
        this.id = i;
        this.phone = str;
        this.name = str2;
        this.type = str3;
        this.addressInfo = addressInfo;
    }

    public /* synthetic */ MaaAddress(int i, String str, String str2, String str3, AddressInfo addressInfo, int i2, g gVar) {
        this((i2 & 1) != 0 ? -1 : i, str, str2, str3, addressInfo);
    }

    public final int getId() {
        return this.id;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public final AddressInfo getAddressInfo() {
        return this.addressInfo;
    }
}
