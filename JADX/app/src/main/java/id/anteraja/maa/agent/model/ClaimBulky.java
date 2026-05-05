package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/agent/model/ClaimBulky;", "Ljava/io/Serializable;", "seller", BuildConfig.FLAVOR, "address", "itemType", "weight", BuildConfig.FLAVOR, "bookId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;)V", "getAddress", "()Ljava/lang/String;", "getBookId", "getItemType", "getSeller", "getWeight", "()D", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ClaimBulky implements Serializable {
    private final String address;
    private final String bookId;
    private final String itemType;
    private final String seller;
    private final double weight;

    public ClaimBulky(String str, String str2, String str3, double d2, String str4) {
        j.c(str, "seller");
        j.c(str2, "address");
        j.c(str3, "itemType");
        j.c(str4, "bookId");
        this.seller = str;
        this.address = str2;
        this.itemType = str3;
        this.weight = d2;
        this.bookId = str4;
    }

    public final String getSeller() {
        return this.seller;
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final double getWeight() {
        return this.weight;
    }

    public final String getBookId() {
        return this.bookId;
    }
}
