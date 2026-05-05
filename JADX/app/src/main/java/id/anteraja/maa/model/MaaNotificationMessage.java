package id.anteraja.maa.model;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0013\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\t\u0010(\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a¨\u0006)"}, d2 = {"Lid/anteraja/maa/model/MaaNotificationMessage;", BuildConfig.FLAVOR, "id", BuildConfig.FLAVOR, "title", BuildConfig.FLAVOR, "body", "event", "type", "code", "group", "time", "unread", BuildConfig.FLAVOR, "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getBody", "()Ljava/lang/String;", "getCode", "getEvent", "getGroup", "getId", "()I", "getTime", "getTitle", "getType", "getUnread", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaNotificationMessage {
    private final String body;
    private final String code;
    private final String event;
    private final String group;
    private final int id;
    private final String time;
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
    public final String getTime() {
        return this.time;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final boolean getUnread() {
        return this.unread;
    }

    public final MaaNotificationMessage copy(int id2, String title, String body, String event, String type, String code, String group, String time, boolean unread) {
        j.c(title, "title");
        j.c(body, "body");
        j.c(event, "event");
        j.c(type, "type");
        j.c(code, "code");
        j.c(group, "group");
        j.c(time, "time");
        return new MaaNotificationMessage(id2, title, body, event, type, code, group, time, unread);
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof MaaNotificationMessage) {
                MaaNotificationMessage maaNotificationMessage = (MaaNotificationMessage) other;
                if ((this.id == maaNotificationMessage.id) && j.a((Object) this.title, (Object) maaNotificationMessage.title) && j.a((Object) this.body, (Object) maaNotificationMessage.body) && j.a((Object) this.event, (Object) maaNotificationMessage.event) && j.a((Object) this.type, (Object) maaNotificationMessage.type) && j.a((Object) this.code, (Object) maaNotificationMessage.code) && j.a((Object) this.group, (Object) maaNotificationMessage.group) && j.a((Object) this.time, (Object) maaNotificationMessage.time)) {
                    if (this.unread == maaNotificationMessage.unread) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v28 */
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
        int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
        String str7 = this.time;
        int iHashCode7 = (iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31;
        boolean z = this.unread;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode7 + r1;
    }

    public String toString() {
        return "MaaNotificationMessage(id=" + this.id + ", title=" + this.title + ", body=" + this.body + ", event=" + this.event + ", type=" + this.type + ", code=" + this.code + ", group=" + this.group + ", time=" + this.time + ", unread=" + this.unread + ")";
    }

    public MaaNotificationMessage(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z) {
        j.c(str, "title");
        j.c(str2, "body");
        j.c(str3, "event");
        j.c(str4, "type");
        j.c(str5, "code");
        j.c(str6, "group");
        j.c(str7, "time");
        this.id = i;
        this.title = str;
        this.body = str2;
        this.event = str3;
        this.type = str4;
        this.code = str5;
        this.group = str6;
        this.time = str7;
        this.unread = z;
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

    public final String getTime() {
        return this.time;
    }

    public final boolean getUnread() {
        return this.unread;
    }
}
