package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u001a\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0002\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J1\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R*\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lid/anteraja/maa/agent/model/AddressContent;", "Ljava/io/Serializable;", "totElement", BuildConfig.FLAVOR, "addressBook", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaAddress;", "Lkotlin/collections/ArrayList;", "(ILjava/util/ArrayList;)V", "getAddressBook", "()Ljava/util/ArrayList;", "getTotElement", "()I", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class AddressContent implements Serializable {

    @c(a = "address_book")
    private final ArrayList<MaaAddress> addressBook;

    @c(a = "total_elements")
    private final int totElement;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AddressContent copy$default(AddressContent addressContent, int i, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = addressContent.totElement;
        }
        if ((i2 & 2) != 0) {
            arrayList = addressContent.addressBook;
        }
        return addressContent.copy(i, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotElement() {
        return this.totElement;
    }

    public final ArrayList<MaaAddress> component2() {
        return this.addressBook;
    }

    public final AddressContent copy(int totElement, ArrayList<MaaAddress> addressBook) {
        return new AddressContent(totElement, addressBook);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof AddressContent) {
                AddressContent addressContent = (AddressContent) other;
                if (!(this.totElement == addressContent.totElement) || !j.a(this.addressBook, addressContent.addressBook)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.totElement * 31;
        ArrayList<MaaAddress> arrayList = this.addressBook;
        return i + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public String toString() {
        return "AddressContent(totElement=" + this.totElement + ", addressBook=" + this.addressBook + ")";
    }

    public AddressContent(int i, ArrayList<MaaAddress> arrayList) {
        this.totElement = i;
        this.addressBook = arrayList;
    }

    public final int getTotElement() {
        return this.totElement;
    }

    public final ArrayList<MaaAddress> getAddressBook() {
        return this.addressBook;
    }
}
