package id.anteraja.maa.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lid/anteraja/maa/model/VersionResponse;", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "status", "content", "Lid/anteraja/maa/model/VersionResponse$ContentVersion;", "(Ljava/lang/String;Ljava/lang/String;Lid/anteraja/maa/model/VersionResponse$ContentVersion;)V", "getContent", "()Lid/anteraja/maa/model/VersionResponse$ContentVersion;", "getInfo", "()Ljava/lang/String;", "getStatus", "component1", "component2", "component3", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "ContentVersion", "app_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class VersionResponse {
    private final ContentVersion content;
    private final String info;
    private final String status;

    public static /* synthetic */ VersionResponse copy$default(VersionResponse versionResponse, String str, String str2, ContentVersion contentVersion, int i, Object obj) {
        if ((i & 1) != 0) {
            str = versionResponse.info;
        }
        if ((i & 2) != 0) {
            str2 = versionResponse.status;
        }
        if ((i & 4) != 0) {
            contentVersion = versionResponse.content;
        }
        return versionResponse.copy(str, str2, contentVersion);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ContentVersion getContent() {
        return this.content;
    }

    public final VersionResponse copy(String info, String status, ContentVersion content) {
        j.c(info, "info");
        j.c(status, "status");
        j.c(content, "content");
        return new VersionResponse(info, status, content);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VersionResponse)) {
            return false;
        }
        VersionResponse versionResponse = (VersionResponse) other;
        return j.a((Object) this.info, (Object) versionResponse.info) && j.a((Object) this.status, (Object) versionResponse.status) && j.a(this.content, versionResponse.content);
    }

    public int hashCode() {
        String str = this.info;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.status;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        ContentVersion contentVersion = this.content;
        return iHashCode2 + (contentVersion != null ? contentVersion.hashCode() : 0);
    }

    public String toString() {
        return "VersionResponse(info=" + this.info + ", status=" + this.status + ", content=" + this.content + ")";
    }

    public VersionResponse(String str, String str2, ContentVersion contentVersion) {
        j.c(str, "info");
        j.c(str2, "status");
        j.c(contentVersion, "content");
        this.info = str;
        this.status = str2;
        this.content = contentVersion;
    }

    public final String getInfo() {
        return this.info;
    }

    public final String getStatus() {
        return this.status;
    }

    public final ContentVersion getContent() {
        return this.content;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/model/VersionResponse$ContentVersion;", BuildConfig.FLAVOR, "obj", "Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj;", "(Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj;)V", "getObj", "()Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "Obj", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final /* data */ class ContentVersion {
        private final Obj obj;

        public static /* synthetic */ ContentVersion copy$default(ContentVersion contentVersion, Obj obj, int i, Object obj2) {
            if ((i & 1) != 0) {
                obj = contentVersion.obj;
            }
            return contentVersion.copy(obj);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Obj getObj() {
            return this.obj;
        }

        public final ContentVersion copy(Obj obj) {
            j.c(obj, "obj");
            return new ContentVersion(obj);
        }

        public boolean equals(Object other) {
            if (this != other) {
                return (other instanceof ContentVersion) && j.a(this.obj, ((ContentVersion) other).obj);
            }
            return true;
        }

        public int hashCode() {
            Obj obj = this.obj;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            return "ContentVersion(obj=" + this.obj + ")";
        }

        public ContentVersion(Obj obj) {
            j.c(obj, "obj");
            this.obj = obj;
        }

        public final Obj getObj() {
            return this.obj;
        }

        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0010B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj;", BuildConfig.FLAVOR, "config", "Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj$Config;", "(Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj$Config;)V", "getConfig", "()Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj$Config;", "component1", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "Config", "app_release"}, k = 1, mv = {1, 1, 15})
        public static final /* data */ class Obj {
            private final Config config;

            public static /* synthetic */ Obj copy$default(Obj obj, Config config, int i, Object obj2) {
                if ((i & 1) != 0) {
                    config = obj.config;
                }
                return obj.copy(config);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Config getConfig() {
                return this.config;
            }

            public final Obj copy(Config config) {
                j.c(config, "config");
                return new Obj(config);
            }

            public boolean equals(Object other) {
                if (this != other) {
                    return (other instanceof Obj) && j.a(this.config, ((Obj) other).config);
                }
                return true;
            }

            public int hashCode() {
                Config config = this.config;
                if (config != null) {
                    return config.hashCode();
                }
                return 0;
            }

            public String toString() {
                return "Obj(config=" + this.config + ")";
            }

            public Obj(Config config) {
                j.c(config, "config");
                this.config = config;
            }

            public final Config getConfig() {
                return this.config;
            }

            @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u008d\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u001bJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\t\u00100\u001a\u00020\u0003HÆ\u0003J\t\u00101\u001a\u00020\u000bHÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J´\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00104J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u000bHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\r\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006:"}, d2 = {"Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj$Config;", BuildConfig.FLAVOR, "apk_url", BuildConfig.FLAVOR, "min_version", "current_version", "block_version", "maaOrderSettingVersion", "acaDbVersion", "acaDbHostUrl", "is_pickup_enabled", BuildConfig.FLAVOR, "is_delivery_enabled", "is_awb_roll_enabled", "cs_number", "mouurl", "sopurl", "tnc_contract_termination", "tnc_tutup_toko", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAcaDbHostUrl", "()Ljava/lang/String;", "getAcaDbVersion", "getApk_url", "getBlock_version", "getCs_number", "getCurrent_version", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "()I", "getMaaOrderSettingVersion", "getMin_version", "getMouurl", "getSopurl", "getTnc_contract_termination", "getTnc_tutup_toko", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lid/anteraja/maa/model/VersionResponse$ContentVersion$Obj$Config;", "equals", BuildConfig.FLAVOR, "other", "hashCode", "toString", "app_release"}, k = 1, mv = {1, 1, 15})
            public static final /* data */ class Config {
                private final String acaDbHostUrl;
                private final String acaDbVersion;
                private final String apk_url;
                private final String block_version;
                private final String cs_number;
                private final String current_version;
                private final Integer is_awb_roll_enabled;
                private final int is_delivery_enabled;
                private final int is_pickup_enabled;
                private final String maaOrderSettingVersion;
                private final String min_version;
                private final String mouurl;
                private final String sopurl;
                private final String tnc_contract_termination;
                private final String tnc_tutup_toko;

                /* JADX INFO: renamed from: component1, reason: from getter */
                public final String getApk_url() {
                    return this.apk_url;
                }

                /* JADX INFO: renamed from: component10, reason: from getter */
                public final Integer getIs_awb_roll_enabled() {
                    return this.is_awb_roll_enabled;
                }

                /* JADX INFO: renamed from: component11, reason: from getter */
                public final String getCs_number() {
                    return this.cs_number;
                }

                /* JADX INFO: renamed from: component12, reason: from getter */
                public final String getMouurl() {
                    return this.mouurl;
                }

                /* JADX INFO: renamed from: component13, reason: from getter */
                public final String getSopurl() {
                    return this.sopurl;
                }

                /* JADX INFO: renamed from: component14, reason: from getter */
                public final String getTnc_contract_termination() {
                    return this.tnc_contract_termination;
                }

                /* JADX INFO: renamed from: component15, reason: from getter */
                public final String getTnc_tutup_toko() {
                    return this.tnc_tutup_toko;
                }

                /* JADX INFO: renamed from: component2, reason: from getter */
                public final String getMin_version() {
                    return this.min_version;
                }

                /* JADX INFO: renamed from: component3, reason: from getter */
                public final String getCurrent_version() {
                    return this.current_version;
                }

                /* JADX INFO: renamed from: component4, reason: from getter */
                public final String getBlock_version() {
                    return this.block_version;
                }

                /* JADX INFO: renamed from: component5, reason: from getter */
                public final String getMaaOrderSettingVersion() {
                    return this.maaOrderSettingVersion;
                }

                /* JADX INFO: renamed from: component6, reason: from getter */
                public final String getAcaDbVersion() {
                    return this.acaDbVersion;
                }

                /* JADX INFO: renamed from: component7, reason: from getter */
                public final String getAcaDbHostUrl() {
                    return this.acaDbHostUrl;
                }

                /* JADX INFO: renamed from: component8, reason: from getter */
                public final int getIs_pickup_enabled() {
                    return this.is_pickup_enabled;
                }

                /* JADX INFO: renamed from: component9, reason: from getter */
                public final int getIs_delivery_enabled() {
                    return this.is_delivery_enabled;
                }

                public final Config copy(String apk_url, String min_version, String current_version, String block_version, String maaOrderSettingVersion, String acaDbVersion, String acaDbHostUrl, int is_pickup_enabled, int is_delivery_enabled, Integer is_awb_roll_enabled, String cs_number, String mouurl, String sopurl, String tnc_contract_termination, String tnc_tutup_toko) {
                    j.c(min_version, "min_version");
                    j.c(current_version, "current_version");
                    j.c(block_version, "block_version");
                    j.c(acaDbVersion, "acaDbVersion");
                    j.c(acaDbHostUrl, "acaDbHostUrl");
                    return new Config(apk_url, min_version, current_version, block_version, maaOrderSettingVersion, acaDbVersion, acaDbHostUrl, is_pickup_enabled, is_delivery_enabled, is_awb_roll_enabled, cs_number, mouurl, sopurl, tnc_contract_termination, tnc_tutup_toko);
                }

                public boolean equals(Object other) {
                    if (this != other) {
                        if (other instanceof Config) {
                            Config config = (Config) other;
                            if (j.a((Object) this.apk_url, (Object) config.apk_url) && j.a((Object) this.min_version, (Object) config.min_version) && j.a((Object) this.current_version, (Object) config.current_version) && j.a((Object) this.block_version, (Object) config.block_version) && j.a((Object) this.maaOrderSettingVersion, (Object) config.maaOrderSettingVersion) && j.a((Object) this.acaDbVersion, (Object) config.acaDbVersion) && j.a((Object) this.acaDbHostUrl, (Object) config.acaDbHostUrl)) {
                                if (this.is_pickup_enabled == config.is_pickup_enabled) {
                                    if (!(this.is_delivery_enabled == config.is_delivery_enabled) || !j.a(this.is_awb_roll_enabled, config.is_awb_roll_enabled) || !j.a((Object) this.cs_number, (Object) config.cs_number) || !j.a((Object) this.mouurl, (Object) config.mouurl) || !j.a((Object) this.sopurl, (Object) config.sopurl) || !j.a((Object) this.tnc_contract_termination, (Object) config.tnc_contract_termination) || !j.a((Object) this.tnc_tutup_toko, (Object) config.tnc_tutup_toko)) {
                                    }
                                }
                            }
                        }
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    String str = this.apk_url;
                    int iHashCode = (str != null ? str.hashCode() : 0) * 31;
                    String str2 = this.min_version;
                    int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
                    String str3 = this.current_version;
                    int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
                    String str4 = this.block_version;
                    int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
                    String str5 = this.maaOrderSettingVersion;
                    int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
                    String str6 = this.acaDbVersion;
                    int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
                    String str7 = this.acaDbHostUrl;
                    int iHashCode7 = (((((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.is_pickup_enabled) * 31) + this.is_delivery_enabled) * 31;
                    Integer num = this.is_awb_roll_enabled;
                    int iHashCode8 = (iHashCode7 + (num != null ? num.hashCode() : 0)) * 31;
                    String str8 = this.cs_number;
                    int iHashCode9 = (iHashCode8 + (str8 != null ? str8.hashCode() : 0)) * 31;
                    String str9 = this.mouurl;
                    int iHashCode10 = (iHashCode9 + (str9 != null ? str9.hashCode() : 0)) * 31;
                    String str10 = this.sopurl;
                    int iHashCode11 = (iHashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31;
                    String str11 = this.tnc_contract_termination;
                    int iHashCode12 = (iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31;
                    String str12 = this.tnc_tutup_toko;
                    return iHashCode12 + (str12 != null ? str12.hashCode() : 0);
                }

                public String toString() {
                    return "Config(apk_url=" + this.apk_url + ", min_version=" + this.min_version + ", current_version=" + this.current_version + ", block_version=" + this.block_version + ", maaOrderSettingVersion=" + this.maaOrderSettingVersion + ", acaDbVersion=" + this.acaDbVersion + ", acaDbHostUrl=" + this.acaDbHostUrl + ", is_pickup_enabled=" + this.is_pickup_enabled + ", is_delivery_enabled=" + this.is_delivery_enabled + ", is_awb_roll_enabled=" + this.is_awb_roll_enabled + ", cs_number=" + this.cs_number + ", mouurl=" + this.mouurl + ", sopurl=" + this.sopurl + ", tnc_contract_termination=" + this.tnc_contract_termination + ", tnc_tutup_toko=" + this.tnc_tutup_toko + ")";
                }

                public Config(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, int i2, Integer num, String str8, String str9, String str10, String str11, String str12) {
                    j.c(str2, "min_version");
                    j.c(str3, "current_version");
                    j.c(str4, "block_version");
                    j.c(str6, "acaDbVersion");
                    j.c(str7, "acaDbHostUrl");
                    this.apk_url = str;
                    this.min_version = str2;
                    this.current_version = str3;
                    this.block_version = str4;
                    this.maaOrderSettingVersion = str5;
                    this.acaDbVersion = str6;
                    this.acaDbHostUrl = str7;
                    this.is_pickup_enabled = i;
                    this.is_delivery_enabled = i2;
                    this.is_awb_roll_enabled = num;
                    this.cs_number = str8;
                    this.mouurl = str9;
                    this.sopurl = str10;
                    this.tnc_contract_termination = str11;
                    this.tnc_tutup_toko = str12;
                }

                public final String getApk_url() {
                    return this.apk_url;
                }

                public final String getMin_version() {
                    return this.min_version;
                }

                public final String getCurrent_version() {
                    return this.current_version;
                }

                public final String getBlock_version() {
                    return this.block_version;
                }

                public final String getMaaOrderSettingVersion() {
                    return this.maaOrderSettingVersion;
                }

                public final String getAcaDbVersion() {
                    return this.acaDbVersion;
                }

                public final String getAcaDbHostUrl() {
                    return this.acaDbHostUrl;
                }

                public final int is_pickup_enabled() {
                    return this.is_pickup_enabled;
                }

                public final int is_delivery_enabled() {
                    return this.is_delivery_enabled;
                }

                public final Integer is_awb_roll_enabled() {
                    return this.is_awb_roll_enabled;
                }

                public final String getCs_number() {
                    return this.cs_number;
                }

                public final String getMouurl() {
                    return this.mouurl;
                }

                public final String getSopurl() {
                    return this.sopurl;
                }

                public final String getTnc_contract_termination() {
                    return this.tnc_contract_termination;
                }

                public final String getTnc_tutup_toko() {
                    return this.tnc_tutup_toko;
                }
            }
        }
    }
}
