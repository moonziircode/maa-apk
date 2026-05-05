package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b,\u0018\u00002\u00020\u0001Bå\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u0007\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001fR\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001fR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001fR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001fR\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001fR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001fR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001fR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b6\u0010,R\u0011\u0010\u0013\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b7\u0010,R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001f¨\u00069"}, d2 = {"Lid/anteraja/maa/agent/model/response/UpdateInfo;", BuildConfig.FLAVOR, "appCode", BuildConfig.FLAVOR, "appName", "versionName", "versionCode", BuildConfig.FLAVOR, "appDescription", "appDownloadUrl", "appSavePath", "updateDescription", "forceUpdate", BuildConfig.FLAVOR, "downloadUrl", "apkFileName", "apkSaveName", "apkSaveDir", "downloadFileFlag", "versionId", "operator", "creator", "disVersion", "username", "netcode", "citycode", "newDisVersion", "businessType", "upgradeTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getApkFileName", "()Ljava/lang/String;", "getApkSaveDir", "getApkSaveName", "getAppCode", "getAppDescription", "getAppDownloadUrl", "getAppName", "getAppSavePath", "getBusinessType", "getCitycode", "getCreator", "getDisVersion", "getDownloadFileFlag", "()I", "getDownloadUrl", "getForceUpdate", "()Z", "getNetcode", "getNewDisVersion", "getOperator", "getUpdateDescription", "getUpgradeTime", "getUsername", "getVersionCode", "getVersionId", "getVersionName", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class UpdateInfo {
    private final String apkFileName;
    private final String apkSaveDir;
    private final String apkSaveName;
    private final String appCode;
    private final String appDescription;
    private final String appDownloadUrl;
    private final String appName;
    private final String appSavePath;
    private final String businessType;
    private final String citycode;
    private final String creator;
    private final String disVersion;
    private final int downloadFileFlag;
    private final String downloadUrl;
    private final boolean forceUpdate;
    private final String netcode;
    private final String newDisVersion;
    private final String operator;
    private final String updateDescription;
    private final String upgradeTime;
    private final String username;
    private final int versionCode;
    private final int versionId;
    private final String versionName;

    public UpdateInfo(String str, String str2, String str3, int i, String str4, String str5, String str6, String str7, boolean z, String str8, String str9, String str10, String str11, int i2, int i3, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20) {
        j.c(str8, "downloadUrl");
        j.c(str9, "apkFileName");
        j.c(str10, "apkSaveName");
        j.c(str11, "apkSaveDir");
        this.appCode = str;
        this.appName = str2;
        this.versionName = str3;
        this.versionCode = i;
        this.appDescription = str4;
        this.appDownloadUrl = str5;
        this.appSavePath = str6;
        this.updateDescription = str7;
        this.forceUpdate = z;
        this.downloadUrl = str8;
        this.apkFileName = str9;
        this.apkSaveName = str10;
        this.apkSaveDir = str11;
        this.downloadFileFlag = i2;
        this.versionId = i3;
        this.operator = str12;
        this.creator = str13;
        this.disVersion = str14;
        this.username = str15;
        this.netcode = str16;
        this.citycode = str17;
        this.newDisVersion = str18;
        this.businessType = str19;
        this.upgradeTime = str20;
    }

    public final String getAppCode() {
        return this.appCode;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    public final String getAppDescription() {
        return this.appDescription;
    }

    public final String getAppDownloadUrl() {
        return this.appDownloadUrl;
    }

    public final String getAppSavePath() {
        return this.appSavePath;
    }

    public final String getUpdateDescription() {
        return this.updateDescription;
    }

    public final boolean getForceUpdate() {
        return this.forceUpdate;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final String getApkFileName() {
        return this.apkFileName;
    }

    public final String getApkSaveName() {
        return this.apkSaveName;
    }

    public final String getApkSaveDir() {
        return this.apkSaveDir;
    }

    public final int getDownloadFileFlag() {
        return this.downloadFileFlag;
    }

    public final int getVersionId() {
        return this.versionId;
    }

    public final String getOperator() {
        return this.operator;
    }

    public final String getCreator() {
        return this.creator;
    }

    public final String getDisVersion() {
        return this.disVersion;
    }

    public final String getUsername() {
        return this.username;
    }

    public final String getNetcode() {
        return this.netcode;
    }

    public final String getCitycode() {
        return this.citycode;
    }

    public final String getNewDisVersion() {
        return this.newDisVersion;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final String getUpgradeTime() {
        return this.upgradeTime;
    }
}
