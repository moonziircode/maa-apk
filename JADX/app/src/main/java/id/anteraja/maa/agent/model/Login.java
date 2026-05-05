package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.model.Profile;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0010HÆ\u0003J\t\u0010+\u001a\u00020\u0012HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\u008b\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u001e\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017¨\u0006<"}, d2 = {"Lid/anteraja/maa/agent/model/Login;", "Ljava/io/Serializable;", "openid", BuildConfig.FLAVOR, "agentStaffId", "nir", "partnerType", "Lid/anteraja/maa/agent/model/PartnerInfo;", "hasChangePassword", "authToken", "appkey", "appversion", "deviceid", "phone", "userId", "agent", "Lid/anteraja/maa/db/service/model/MaaUser;", "individu", "Lid/anteraja/maa/db/service/model/Profile;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/agent/model/PartnerInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/db/service/model/MaaUser;Lid/anteraja/maa/db/service/model/Profile;)V", "getAgent", "()Lid/anteraja/maa/db/service/model/MaaUser;", "getAgentStaffId", "()Ljava/lang/String;", "getAppkey", "getAppversion", "getAuthToken", "setAuthToken", "(Ljava/lang/String;)V", "getDeviceid", "getHasChangePassword", "getIndividu", "()Lid/anteraja/maa/db/service/model/Profile;", "getNir", "getOpenid", "getPartnerType", "()Lid/anteraja/maa/agent/model/PartnerInfo;", "getPhone", "getUserId", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", BuildConfig.FLAVOR, "toString", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class Login implements Serializable {
    private final MaaUser agent;

    @c(a = "agent_staff_id")
    private final String agentStaffId;
    private final String appkey;
    private final String appversion;

    @c(a = "token")
    private String authToken;
    private final String deviceid;

    @c(a = "has_change_password")
    private final String hasChangePassword;
    private final Profile individu;
    private final String nir;
    private final String openid;

    @c(a = "partner_type")
    private final PartnerInfo partnerType;
    private final String phone;

    @c(a = "user_id")
    private final String userId;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOpenid() {
        return this.openid;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final MaaUser getAgent() {
        return this.agent;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Profile getIndividu() {
        return this.individu;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getNir() {
        return this.nir;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PartnerInfo getPartnerType() {
        return this.partnerType;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getHasChangePassword() {
        return this.hasChangePassword;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAppkey() {
        return this.appkey;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAppversion() {
        return this.appversion;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDeviceid() {
        return this.deviceid;
    }

    public final Login copy(String openid, String agentStaffId, String nir, PartnerInfo partnerType, String hasChangePassword, String authToken, String appkey, String appversion, String deviceid, String phone, String userId, MaaUser agent, Profile individu) {
        j.c(openid, "openid");
        j.c(agentStaffId, "agentStaffId");
        j.c(nir, "nir");
        j.c(partnerType, "partnerType");
        j.c(hasChangePassword, "hasChangePassword");
        j.c(authToken, "authToken");
        j.c(appkey, "appkey");
        j.c(appversion, "appversion");
        j.c(deviceid, "deviceid");
        j.c(phone, "phone");
        j.c(userId, "userId");
        j.c(agent, "agent");
        j.c(individu, "individu");
        return new Login(openid, agentStaffId, nir, partnerType, hasChangePassword, authToken, appkey, appversion, deviceid, phone, userId, agent, individu);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Login)) {
            return false;
        }
        Login login = (Login) other;
        return j.a((Object) this.openid, (Object) login.openid) && j.a((Object) this.agentStaffId, (Object) login.agentStaffId) && j.a((Object) this.nir, (Object) login.nir) && j.a(this.partnerType, login.partnerType) && j.a((Object) this.hasChangePassword, (Object) login.hasChangePassword) && j.a((Object) this.authToken, (Object) login.authToken) && j.a((Object) this.appkey, (Object) login.appkey) && j.a((Object) this.appversion, (Object) login.appversion) && j.a((Object) this.deviceid, (Object) login.deviceid) && j.a((Object) this.phone, (Object) login.phone) && j.a((Object) this.userId, (Object) login.userId) && j.a(this.agent, login.agent) && j.a(this.individu, login.individu);
    }

    public int hashCode() {
        String str = this.openid;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.agentStaffId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.nir;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        PartnerInfo partnerInfo = this.partnerType;
        int iHashCode4 = (iHashCode3 + (partnerInfo != null ? partnerInfo.hashCode() : 0)) * 31;
        String str4 = this.hasChangePassword;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.authToken;
        int iHashCode6 = (iHashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.appkey;
        int iHashCode7 = (iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.appversion;
        int iHashCode8 = (iHashCode7 + (str7 != null ? str7.hashCode() : 0)) * 31;
        String str8 = this.deviceid;
        int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
        String str9 = this.phone;
        int iHashCode10 = (iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
        String str10 = this.userId;
        int iHashCode11 = (iHashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
        MaaUser maaUser = this.agent;
        int iHashCode12 = (iHashCode11 + (maaUser != null ? maaUser.hashCode() : 0)) * 31;
        Profile profile = this.individu;
        return iHashCode12 + (profile != null ? profile.hashCode() : 0);
    }

    public String toString() {
        return "Login(openid=" + this.openid + ", agentStaffId=" + this.agentStaffId + ", nir=" + this.nir + ", partnerType=" + this.partnerType + ", hasChangePassword=" + this.hasChangePassword + ", authToken=" + this.authToken + ", appkey=" + this.appkey + ", appversion=" + this.appversion + ", deviceid=" + this.deviceid + ", phone=" + this.phone + ", userId=" + this.userId + ", agent=" + this.agent + ", individu=" + this.individu + ")";
    }

    public Login(String str, String str2, String str3, PartnerInfo partnerInfo, String str4, String str5, String str6, String str7, String str8, String str9, String str10, MaaUser maaUser, Profile profile) {
        j.c(str, "openid");
        j.c(str2, "agentStaffId");
        j.c(str3, "nir");
        j.c(partnerInfo, "partnerType");
        j.c(str4, "hasChangePassword");
        j.c(str5, "authToken");
        j.c(str6, "appkey");
        j.c(str7, "appversion");
        j.c(str8, "deviceid");
        j.c(str9, "phone");
        j.c(str10, "userId");
        j.c(maaUser, "agent");
        j.c(profile, "individu");
        this.openid = str;
        this.agentStaffId = str2;
        this.nir = str3;
        this.partnerType = partnerInfo;
        this.hasChangePassword = str4;
        this.authToken = str5;
        this.appkey = str6;
        this.appversion = str7;
        this.deviceid = str8;
        this.phone = str9;
        this.userId = str10;
        this.agent = maaUser;
        this.individu = profile;
    }

    public final String getOpenid() {
        return this.openid;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final String getNir() {
        return this.nir;
    }

    public final PartnerInfo getPartnerType() {
        return this.partnerType;
    }

    public final String getHasChangePassword() {
        return this.hasChangePassword;
    }

    public /* synthetic */ Login(String str, String str2, String str3, PartnerInfo partnerInfo, String str4, String str5, String str6, String str7, String str8, String str9, String str10, MaaUser maaUser, Profile profile, int i, g gVar) {
        this(str, str2, str3, partnerInfo, (i & 16) != 0 ? BuildConfig.FLAVOR : str4, (i & 32) != 0 ? BuildConfig.FLAVOR : str5, str6, str7, str8, str9, str10, maaUser, profile);
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final void setAuthToken(String str) {
        j.c(str, "<set-?>");
        this.authToken = str;
    }

    public final String getAppkey() {
        return this.appkey;
    }

    public final String getAppversion() {
        return this.appversion;
    }

    public final String getDeviceid() {
        return this.deviceid;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final MaaUser getAgent() {
        return this.agent;
    }

    public final Profile getIndividu() {
        return this.individu;
    }
}
