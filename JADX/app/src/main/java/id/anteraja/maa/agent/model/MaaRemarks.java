package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001#B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001b\u001a\u00020\bHÆ\u0003J1\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006$"}, d2 = {"Lid/anteraja/maa/agent/model/MaaRemarks;", "Ljava/io/Serializable;", "id", BuildConfig.FLAVOR, "remarkCode", "remarkMessage", BuildConfig.FLAVOR, "config", "Lid/anteraja/maa/agent/model/MaaRemarks$MaaRemarksConfig;", "(IILjava/lang/String;Lid/anteraja/maa/agent/model/MaaRemarks$MaaRemarksConfig;)V", "getConfig", "()Lid/anteraja/maa/agent/model/MaaRemarks$MaaRemarksConfig;", "setConfig", "(Lid/anteraja/maa/agent/model/MaaRemarks$MaaRemarksConfig;)V", "getId", "()I", "setId", "(I)V", "getRemarkCode", "setRemarkCode", "getRemarkMessage", "()Ljava/lang/String;", "setRemarkMessage", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "copy", "equals", BuildConfig.FLAVOR, "other", BuildConfig.FLAVOR, "hashCode", "toString", "MaaRemarksConfig", "agent_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaRemarks implements Serializable {
    private MaaRemarksConfig config;
    private int id;

    @c(a = "remark_code")
    private int remarkCode;

    @c(a = "remark_message")
    private String remarkMessage;

    public static /* synthetic */ MaaRemarks copy$default(MaaRemarks maaRemarks, int i, int i2, String str, MaaRemarksConfig maaRemarksConfig, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = maaRemarks.id;
        }
        if ((i3 & 2) != 0) {
            i2 = maaRemarks.remarkCode;
        }
        if ((i3 & 4) != 0) {
            str = maaRemarks.remarkMessage;
        }
        if ((i3 & 8) != 0) {
            maaRemarksConfig = maaRemarks.config;
        }
        return maaRemarks.copy(i, i2, str, maaRemarksConfig);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRemarkCode() {
        return this.remarkCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRemarkMessage() {
        return this.remarkMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final MaaRemarksConfig getConfig() {
        return this.config;
    }

    public final MaaRemarks copy(int id2, int remarkCode, String remarkMessage, MaaRemarksConfig config) {
        j.c(remarkMessage, "remarkMessage");
        j.c(config, "config");
        return new MaaRemarks(id2, remarkCode, remarkMessage, config);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof MaaRemarks) {
                MaaRemarks maaRemarks = (MaaRemarks) other;
                if (this.id == maaRemarks.id) {
                    if (!(this.remarkCode == maaRemarks.remarkCode) || !j.a((Object) this.remarkMessage, (Object) maaRemarks.remarkMessage) || !j.a(this.config, maaRemarks.config)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((this.id * 31) + this.remarkCode) * 31;
        String str = this.remarkMessage;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        MaaRemarksConfig maaRemarksConfig = this.config;
        return iHashCode + (maaRemarksConfig != null ? maaRemarksConfig.hashCode() : 0);
    }

    public String toString() {
        return "MaaRemarks(id=" + this.id + ", remarkCode=" + this.remarkCode + ", remarkMessage=" + this.remarkMessage + ", config=" + this.config + ")";
    }

    public MaaRemarks(int i, int i2, String str, MaaRemarksConfig maaRemarksConfig) {
        j.c(str, "remarkMessage");
        j.c(maaRemarksConfig, "config");
        this.id = i;
        this.remarkCode = i2;
        this.remarkMessage = str;
        this.config = maaRemarksConfig;
    }

    public final int getId() {
        return this.id;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final int getRemarkCode() {
        return this.remarkCode;
    }

    public final void setRemarkCode(int i) {
        this.remarkCode = i;
    }

    public final String getRemarkMessage() {
        return this.remarkMessage;
    }

    public final void setRemarkMessage(String str) {
        j.c(str, "<set-?>");
        this.remarkMessage = str;
    }

    public final MaaRemarksConfig getConfig() {
        return this.config;
    }

    public final void setConfig(MaaRemarksConfig maaRemarksConfig) {
        j.c(maaRemarksConfig, "<set-?>");
        this.config = maaRemarksConfig;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006\u001d"}, d2 = {"Lid/anteraja/maa/agent/model/MaaRemarks$MaaRemarksConfig;", BuildConfig.FLAVOR, "photoAllowed", BuildConfig.FLAVOR, "photoRequired", "dateTimeAllowed", "dateTimeRequired", "(ZZZZ)V", "getDateTimeAllowed", "()Z", "setDateTimeAllowed", "(Z)V", "getDateTimeRequired", "setDateTimeRequired", "getPhotoAllowed", "setPhotoAllowed", "getPhotoRequired", "setPhotoRequired", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", BuildConfig.FLAVOR, "toString", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final /* data */ class MaaRemarksConfig {

        @c(a = "date_time_allowed")
        private boolean dateTimeAllowed;

        @c(a = "date_time_required")
        private boolean dateTimeRequired;

        @c(a = "photo_allowed")
        private boolean photoAllowed;

        @c(a = "photo_required")
        private boolean photoRequired;

        public static /* synthetic */ MaaRemarksConfig copy$default(MaaRemarksConfig maaRemarksConfig, boolean z, boolean z2, boolean z3, boolean z4, int i, Object obj) {
            if ((i & 1) != 0) {
                z = maaRemarksConfig.photoAllowed;
            }
            if ((i & 2) != 0) {
                z2 = maaRemarksConfig.photoRequired;
            }
            if ((i & 4) != 0) {
                z3 = maaRemarksConfig.dateTimeAllowed;
            }
            if ((i & 8) != 0) {
                z4 = maaRemarksConfig.dateTimeRequired;
            }
            return maaRemarksConfig.copy(z, z2, z3, z4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getPhotoAllowed() {
            return this.photoAllowed;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final boolean getPhotoRequired() {
            return this.photoRequired;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final boolean getDateTimeAllowed() {
            return this.dateTimeAllowed;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final boolean getDateTimeRequired() {
            return this.dateTimeRequired;
        }

        public final MaaRemarksConfig copy(boolean photoAllowed, boolean photoRequired, boolean dateTimeAllowed, boolean dateTimeRequired) {
            return new MaaRemarksConfig(photoAllowed, photoRequired, dateTimeAllowed, dateTimeRequired);
        }

        public boolean equals(Object other) {
            if (this != other) {
                if (other instanceof MaaRemarksConfig) {
                    MaaRemarksConfig maaRemarksConfig = (MaaRemarksConfig) other;
                    if (this.photoAllowed == maaRemarksConfig.photoAllowed) {
                        if (this.photoRequired == maaRemarksConfig.photoRequired) {
                            if (this.dateTimeAllowed == maaRemarksConfig.dateTimeAllowed) {
                                if (this.dateTimeRequired == maaRemarksConfig.dateTimeRequired) {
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
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v3, types: [int] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7 */
        /* JADX WARN: Type inference failed for: r2v8 */
        public int hashCode() {
            boolean z = this.photoAllowed;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            boolean z2 = this.photoRequired;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i2 = (i + r2) * 31;
            boolean z3 = this.dateTimeAllowed;
            ?? r22 = z3;
            if (z3) {
                r22 = 1;
            }
            int i3 = (i2 + r22) * 31;
            boolean z4 = this.dateTimeRequired;
            return i3 + (z4 ? 1 : z4);
        }

        public String toString() {
            return "MaaRemarksConfig(photoAllowed=" + this.photoAllowed + ", photoRequired=" + this.photoRequired + ", dateTimeAllowed=" + this.dateTimeAllowed + ", dateTimeRequired=" + this.dateTimeRequired + ")";
        }

        public MaaRemarksConfig(boolean z, boolean z2, boolean z3, boolean z4) {
            this.photoAllowed = z;
            this.photoRequired = z2;
            this.dateTimeAllowed = z3;
            this.dateTimeRequired = z4;
        }

        public final boolean getPhotoAllowed() {
            return this.photoAllowed;
        }

        public final void setPhotoAllowed(boolean z) {
            this.photoAllowed = z;
        }

        public final boolean getPhotoRequired() {
            return this.photoRequired;
        }

        public final void setPhotoRequired(boolean z) {
            this.photoRequired = z;
        }

        public final boolean getDateTimeAllowed() {
            return this.dateTimeAllowed;
        }

        public final void setDateTimeAllowed(boolean z) {
            this.dateTimeAllowed = z;
        }

        public final boolean getDateTimeRequired() {
            return this.dateTimeRequired;
        }

        public final void setDateTimeRequired(boolean z) {
            this.dateTimeRequired = z;
        }
    }
}
