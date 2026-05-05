package id.anteraja.maa.model;

import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/model/MaaNotification;", BuildConfig.FLAVOR, "date", BuildConfig.FLAVOR, "listMessage", BuildConfig.FLAVOR, "Lid/anteraja/maa/model/MaaNotificationMessage;", "(Ljava/lang/String;Ljava/util/List;)V", "getDate", "()Ljava/lang/String;", "getListMessage", "()Ljava/util/List;", "component1", "component2", "copy", "equals", BuildConfig.FLAVOR, "other", "hashCode", BuildConfig.FLAVOR, "toString", "app_release"}, k = 1, mv = {1, 1, 15})
public final /* data */ class MaaNotification {
    private final String date;
    private final List<MaaNotificationMessage> listMessage;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MaaNotification copy$default(MaaNotification maaNotification, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = maaNotification.date;
        }
        if ((i & 2) != 0) {
            list = maaNotification.listMessage;
        }
        return maaNotification.copy(str, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    public final List<MaaNotificationMessage> component2() {
        return this.listMessage;
    }

    public final MaaNotification copy(String date, List<MaaNotificationMessage> listMessage) {
        j.c(date, "date");
        j.c(listMessage, "listMessage");
        return new MaaNotification(date, listMessage);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MaaNotification)) {
            return false;
        }
        MaaNotification maaNotification = (MaaNotification) other;
        return j.a((Object) this.date, (Object) maaNotification.date) && j.a(this.listMessage, maaNotification.listMessage);
    }

    public int hashCode() {
        String str = this.date;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        List<MaaNotificationMessage> list = this.listMessage;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MaaNotification(date=" + this.date + ", listMessage=" + this.listMessage + ")";
    }

    public MaaNotification(String str, List<MaaNotificationMessage> list) {
        j.c(str, "date");
        j.c(list, "listMessage");
        this.date = str;
        this.listMessage = list;
    }

    public final String getDate() {
        return this.date;
    }

    public final List<MaaNotificationMessage> getListMessage() {
        return this.listMessage;
    }
}
