package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\nHÆ\u0003J\t\u0010&\u001a\u00020\fHÆ\u0003J\t\u0010'\u001a\u00020\u000eHÆ\u0003Jc\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010)\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020\fHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0016\u0010\r\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006-"}, d2 = {"Lid/anteraja/maa/agent/model/PaymentMethod;", BuildConfig.FLAVOR, "paymentMethod", BuildConfig.FLAVOR, "paymentCode", "pmGroup", "pmSort", "pmPathImage", "requiredPhone", "editablePhone", BuildConfig.FLAVOR, "saldo", BuildConfig.FLAVOR, "transLimit", BuildConfig.FLAVOR, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZIJ)V", "getEditablePhone", "()Z", "getPaymentCode", "()Ljava/lang/String;", "getPaymentMethod", "getPmGroup", "getPmPathImage", "getPmSort", "getRequiredPhone", "getSaldo", "()I", "setSaldo", "(I)V", "getTransLimit", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class PaymentMethod {

    @c(a = "editable_phone")
    private final boolean editablePhone;

    @c(a = "pm_code")
    private final String paymentCode;

    @c(a = "pm_desc")
    private final String paymentMethod;

    @c(a = "pm_group")
    private final String pmGroup;

    @c(a = "pm_path_img")
    private final String pmPathImage;

    @c(a = "pm_sort")
    private final String pmSort;

    @c(a = "required_phone")
    private final String requiredPhone;
    private int saldo;

    @c(a = "transaction_limit")
    private final long transLimit;

    public PaymentMethod() {
        this(null, null, null, null, null, null, false, 0, 0L, 511, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPaymentCode() {
        return this.paymentCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getPmGroup() {
        return this.pmGroup;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPmSort() {
        return this.pmSort;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPmPathImage() {
        return this.pmPathImage;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequiredPhone() {
        return this.requiredPhone;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final boolean getEditablePhone() {
        return this.editablePhone;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSaldo() {
        return this.saldo;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getTransLimit() {
        return this.transLimit;
    }

    public final PaymentMethod copy(String paymentMethod, String paymentCode, String pmGroup, String pmSort, String pmPathImage, String requiredPhone, boolean editablePhone, int saldo, long transLimit) {
        j.c(paymentMethod, "paymentMethod");
        j.c(paymentCode, "paymentCode");
        j.c(pmGroup, "pmGroup");
        j.c(pmSort, "pmSort");
        j.c(pmPathImage, "pmPathImage");
        j.c(requiredPhone, "requiredPhone");
        return new PaymentMethod(paymentMethod, paymentCode, pmGroup, pmSort, pmPathImage, requiredPhone, editablePhone, saldo, transLimit);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof PaymentMethod) {
                PaymentMethod paymentMethod = (PaymentMethod) other;
                if (j.a((Object) this.paymentMethod, (Object) paymentMethod.paymentMethod) && j.a((Object) this.paymentCode, (Object) paymentMethod.paymentCode) && j.a((Object) this.pmGroup, (Object) paymentMethod.pmGroup) && j.a((Object) this.pmSort, (Object) paymentMethod.pmSort) && j.a((Object) this.pmPathImage, (Object) paymentMethod.pmPathImage) && j.a((Object) this.requiredPhone, (Object) paymentMethod.requiredPhone)) {
                    if (this.editablePhone == paymentMethod.editablePhone) {
                        if (this.saldo == paymentMethod.saldo) {
                            if (this.transLimit == paymentMethod.transLimit) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        String str = this.paymentMethod;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.paymentCode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.pmGroup;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.pmSort;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.pmPathImage;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.requiredPhone;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z = this.editablePhone;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((((iHashCode6 + r1) * 31) + this.saldo) * 31) + PaymentMethod$$ExternalSynthetic0.m0(this.transLimit);
    }

    public String toString() {
        return "PaymentMethod(paymentMethod=" + this.paymentMethod + ", paymentCode=" + this.paymentCode + ", pmGroup=" + this.pmGroup + ", pmSort=" + this.pmSort + ", pmPathImage=" + this.pmPathImage + ", requiredPhone=" + this.requiredPhone + ", editablePhone=" + this.editablePhone + ", saldo=" + this.saldo + ", transLimit=" + this.transLimit + ")";
    }

    public PaymentMethod(String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, long j) {
        j.c(str, "paymentMethod");
        j.c(str2, "paymentCode");
        j.c(str3, "pmGroup");
        j.c(str4, "pmSort");
        j.c(str5, "pmPathImage");
        j.c(str6, "requiredPhone");
        this.paymentMethod = str;
        this.paymentCode = str2;
        this.pmGroup = str3;
        this.pmSort = str4;
        this.pmPathImage = str5;
        this.requiredPhone = str6;
        this.editablePhone = z;
        this.saldo = i;
        this.transLimit = j;
    }

    public final String getPaymentMethod() {
        return this.paymentMethod;
    }

    public final String getPaymentCode() {
        return this.paymentCode;
    }

    public final String getPmGroup() {
        return this.pmGroup;
    }

    public final String getPmSort() {
        return this.pmSort;
    }

    public final String getPmPathImage() {
        return this.pmPathImage;
    }

    public final String getRequiredPhone() {
        return this.requiredPhone;
    }

    public final boolean getEditablePhone() {
        return this.editablePhone;
    }

    public final int getSaldo() {
        return this.saldo;
    }

    public final void setSaldo(int i) {
        this.saldo = i;
    }

    public /* synthetic */ PaymentMethod(String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i, long j, int i2, g gVar) {
        this((i2 & 1) != 0 ? BuildConfig.FLAVOR : str, (i2 & 2) != 0 ? BuildConfig.FLAVOR : str2, (i2 & 4) != 0 ? BuildConfig.FLAVOR : str3, (i2 & 8) != 0 ? BuildConfig.FLAVOR : str4, (i2 & 16) != 0 ? BuildConfig.FLAVOR : str5, (i2 & 32) == 0 ? str6 : BuildConfig.FLAVOR, (i2 & 64) != 0 ? false : z, (i2 & 128) == 0 ? i : 0, (i2 & 256) != 0 ? 0L : j);
    }

    public final long getTransLimit() {
        return this.transLimit;
    }
}
