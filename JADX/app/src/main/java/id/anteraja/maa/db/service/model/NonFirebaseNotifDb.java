package id.anteraja.maa.db.service.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\fHÆ\u0003J[\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010$\u001a\u00020\f2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010&\u001a\u00020\u0003HÖ\u0001J\t\u0010'\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u000fR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u000f¨\u0006("}, d2 = {"Lid/anteraja/maa/db/service/model/NonFirebaseNotifDb;", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "notificationId", BuildConfig.FLAVOR, "lastSyncTime", "title", "fileUrl", "description", "validFrom", "read", BuildConfig.FLAVOR, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDescription", "()Ljava/lang/String;", "getFileUrl", "getId", "()I", "getLastSyncTime", "getNotificationId", "getRead", "()Z", "setRead", "(Z)V", "getTitle", "getValidFrom", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "db_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class NonFirebaseNotifDb {
    private final String description;
    private final String fileUrl;
    private final int id;
    private final String lastSyncTime;
    private final String notificationId;
    private boolean read;
    private final String title;
    private final String validFrom;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getNotificationId() {
        return this.notificationId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLastSyncTime() {
        return this.lastSyncTime;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFileUrl() {
        return this.fileUrl;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getValidFrom() {
        return this.validFrom;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getRead() {
        return this.read;
    }

    public final NonFirebaseNotifDb copy(int id2, String notificationId, String lastSyncTime, String title, String fileUrl, String description, String validFrom, boolean read) {
        j.c(notificationId, "notificationId");
        j.c(lastSyncTime, "lastSyncTime");
        j.c(title, "title");
        j.c(description, "description");
        j.c(validFrom, "validFrom");
        return new NonFirebaseNotifDb(id2, notificationId, lastSyncTime, title, fileUrl, description, validFrom, read);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof NonFirebaseNotifDb) {
                NonFirebaseNotifDb nonFirebaseNotifDb = (NonFirebaseNotifDb) other;
                if ((this.id == nonFirebaseNotifDb.id) && j.a((Object) this.notificationId, (Object) nonFirebaseNotifDb.notificationId) && j.a((Object) this.lastSyncTime, (Object) nonFirebaseNotifDb.lastSyncTime) && j.a((Object) this.title, (Object) nonFirebaseNotifDb.title) && j.a((Object) this.fileUrl, (Object) nonFirebaseNotifDb.fileUrl) && j.a((Object) this.description, (Object) nonFirebaseNotifDb.description) && j.a((Object) this.validFrom, (Object) nonFirebaseNotifDb.validFrom)) {
                    if (this.read == nonFirebaseNotifDb.read) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v24 */
    public int hashCode() {
        int i = this.id * 31;
        String str = this.notificationId;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.lastSyncTime;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.fileUrl;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.description;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.validFrom;
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        boolean z = this.read;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode6 + r1;
    }

    public String toString() {
        return "NonFirebaseNotifDb(id=" + this.id + ", notificationId=" + this.notificationId + ", lastSyncTime=" + this.lastSyncTime + ", title=" + this.title + ", fileUrl=" + this.fileUrl + ", description=" + this.description + ", validFrom=" + this.validFrom + ", read=" + this.read + ")";
    }

    public NonFirebaseNotifDb(int i, String str, String str2, String str3, String str4, String str5, String str6, boolean z) {
        j.c(str, "notificationId");
        j.c(str2, "lastSyncTime");
        j.c(str3, "title");
        j.c(str5, "description");
        j.c(str6, "validFrom");
        this.id = i;
        this.notificationId = str;
        this.lastSyncTime = str2;
        this.title = str3;
        this.fileUrl = str4;
        this.description = str5;
        this.validFrom = str6;
        this.read = z;
    }

    public /* synthetic */ NonFirebaseNotifDb(int i, String str, String str2, String str3, String str4, String str5, String str6, boolean z, int i2, g gVar) {
        this((i2 & 1) != 0 ? 0 : i, str, str2, str3, str4, str5, str6, z);
    }

    public final int getId() {
        return this.id;
    }

    public final String getNotificationId() {
        return this.notificationId;
    }

    public final String getLastSyncTime() {
        return this.lastSyncTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getFileUrl() {
        return this.fileUrl;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getValidFrom() {
        return this.validFrom;
    }

    public final boolean getRead() {
        return this.read;
    }

    public final void setRead(boolean z) {
        this.read = z;
    }
}
