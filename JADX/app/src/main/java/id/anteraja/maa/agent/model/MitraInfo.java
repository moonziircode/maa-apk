package id.anteraja.maa.agent.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/agent/model/MitraInfo;", BuildConfig.FLAVOR, "nik", BuildConfig.FLAVOR, "partnerCode", "createTm", "expiryTm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCreateTm", "()Ljava/lang/String;", "getExpiryTm", "getNik", "getPartnerCode", "component1", "component2", "component3", "component4", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MitraInfo {
    private final String createTm;
    private final String expiryTm;
    private final String nik;
    private final String partnerCode;

    public static /* synthetic */ MitraInfo copy$default(MitraInfo mitraInfo, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mitraInfo.nik;
        }
        if ((i & 2) != 0) {
            str2 = mitraInfo.partnerCode;
        }
        if ((i & 4) != 0) {
            str3 = mitraInfo.createTm;
        }
        if ((i & 8) != 0) {
            str4 = mitraInfo.expiryTm;
        }
        return mitraInfo.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNik() {
        return this.nik;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPartnerCode() {
        return this.partnerCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCreateTm() {
        return this.createTm;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getExpiryTm() {
        return this.expiryTm;
    }

    public final MitraInfo copy(String nik, String partnerCode, String createTm, String expiryTm) {
        j.c(nik, "nik");
        j.c(partnerCode, "partnerCode");
        j.c(createTm, "createTm");
        j.c(expiryTm, "expiryTm");
        return new MitraInfo(nik, partnerCode, createTm, expiryTm);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MitraInfo)) {
            return false;
        }
        MitraInfo mitraInfo = (MitraInfo) other;
        return j.a((Object) this.nik, (Object) mitraInfo.nik) && j.a((Object) this.partnerCode, (Object) mitraInfo.partnerCode) && j.a((Object) this.createTm, (Object) mitraInfo.createTm) && j.a((Object) this.expiryTm, (Object) mitraInfo.expiryTm);
    }

    public int hashCode() {
        String str = this.nik;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.partnerCode;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.createTm;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.expiryTm;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "MitraInfo(nik=" + this.nik + ", partnerCode=" + this.partnerCode + ", createTm=" + this.createTm + ", expiryTm=" + this.expiryTm + ")";
    }

    public MitraInfo(String str, String str2, String str3, String str4) {
        j.c(str, "nik");
        j.c(str2, "partnerCode");
        j.c(str3, "createTm");
        j.c(str4, "expiryTm");
        this.nik = str;
        this.partnerCode = str2;
        this.createTm = str3;
        this.expiryTm = str4;
    }

    public final String getNik() {
        return this.nik;
    }

    public final String getPartnerCode() {
        return this.partnerCode;
    }

    public final String getCreateTm() {
        return this.createTm;
    }

    public final String getExpiryTm() {
        return this.expiryTm;
    }
}
