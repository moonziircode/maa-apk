package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/model/BizaQrCode;", "Ljava/io/Serializable;", "qrcode", BuildConfig.FLAVOR, "(Ljava/lang/String;)V", "getQrcode", "()Ljava/lang/String;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class BizaQrCode implements Serializable {

    @c(a = "qr_code")
    private final String qrcode;

    public BizaQrCode() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ BizaQrCode copy$default(BizaQrCode bizaQrCode, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bizaQrCode.qrcode;
        }
        return bizaQrCode.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQrcode() {
        return this.qrcode;
    }

    public final BizaQrCode copy(String qrcode) {
        j.c(qrcode, "qrcode");
        return new BizaQrCode(qrcode);
    }

    public boolean equals(Object other) {
        if (this != other) {
            return (other instanceof BizaQrCode) && j.a((Object) this.qrcode, (Object) ((BizaQrCode) other).qrcode);
        }
        return true;
    }

    public int hashCode() {
        String str = this.qrcode;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "BizaQrCode(qrcode=" + this.qrcode + ")";
    }

    public BizaQrCode(String str) {
        j.c(str, "qrcode");
        this.qrcode = str;
    }

    public /* synthetic */ BizaQrCode(String str, int i, g gVar) {
        this((i & 1) != 0 ? BuildConfig.FLAVOR : str);
    }

    public final String getQrcode() {
        return this.qrcode;
    }
}
