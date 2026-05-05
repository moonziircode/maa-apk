package id.anteraja.maa.db.service.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003J\t\u0010%\u001a\u00020\u000eHÆ\u0003Jc\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010'\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\u0003HÖ\u0001J\t\u0010*\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006+"}, d2 = {"Lid/anteraja/maa/db/service/model/MaaNotificationDb;", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "title", BuildConfig.FLAVOR, "body", "event", "type", "code", "group", "timestamp", BuildConfig.FLAVOR, "unread", BuildConfig.FLAVOR, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "getBody", "()Ljava/lang/String;", "getCode", "getEvent", "getGroup", "getId", "()I", "getTimestamp", "()J", "getTitle", "getType", "getUnread", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "db_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaNotificationDb {
    private final String body;
    private final String code;
    private final String event;
    private final String group;
    private final int id;
    private final long timestamp;
    private final String title;
    private final String type;
    private final boolean unread;

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getUnread() {
        return this.unread;
    }

    public final MaaNotificationDb copy(int id2, String title, String body, String event, String type, String code, String group, long timestamp, boolean unread) {
        j.c(title, "title");
        j.c(body, "body");
        j.c(event, "event");
        j.c(type, "type");
        j.c(code, "code");
        j.c(group, "group");
        return new MaaNotificationDb(id2, title, body, event, type, code, group, timestamp, unread);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof MaaNotificationDb) {
                MaaNotificationDb maaNotificationDb = (MaaNotificationDb) other;
                if ((this.id == maaNotificationDb.id) && j.a((Object) this.title, (Object) maaNotificationDb.title) && j.a((Object) this.body, (Object) maaNotificationDb.body) && j.a((Object) this.event, (Object) maaNotificationDb.event) && j.a((Object) this.type, (Object) maaNotificationDb.type) && j.a((Object) this.code, (Object) maaNotificationDb.code) && j.a((Object) this.group, (Object) maaNotificationDb.group)) {
                    if (this.timestamp == maaNotificationDb.timestamp) {
                        if (this.unread == maaNotificationDb.unread) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v19, types: [int] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v26 */
    public int hashCode() {
        int i = this.id * 31;
        String str = this.title;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.body;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.event;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.type;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.code;
        int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
        String str6 = this.group;
        int iHashCode6 = str6 != null ? str6.hashCode() : 0;
        long j = this.timestamp;
        int i2 = (((iHashCode5 + iHashCode6) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        boolean z = this.unread;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return i2 + r1;
    }

    public String toString() {
        return "MaaNotificationDb(id=" + this.id + ", title=" + this.title + ", body=" + this.body + ", event=" + this.event + ", type=" + this.type + ", code=" + this.code + ", group=" + this.group + ", timestamp=" + this.timestamp + ", unread=" + this.unread + ")";
    }

    public MaaNotificationDb(int i, String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z) {
        j.c(str, "title");
        j.c(str2, "body");
        j.c(str3, "event");
        j.c(str4, "type");
        j.c(str5, "code");
        j.c(str6, "group");
        this.id = i;
        this.title = str;
        this.body = str2;
        this.event = str3;
        this.type = str4;
        this.code = str5;
        this.group = str6;
        this.timestamp = j;
        this.unread = z;
    }

    public /* synthetic */ MaaNotificationDb(int i, String str, String str2, String str3, String str4, String str5, String str6, long j, boolean z, int i2, g gVar) {
        this((i2 & 1) != 0 ? 0 : i, str, str2, str3, str4, str5, str6, j, z);
    }

    public final int getId() {
        return this.id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getBody() {
        return this.body;
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getType() {
        return this.type;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getGroup() {
        return this.group;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final boolean getUnread() {
        return this.unread;
    }
}
