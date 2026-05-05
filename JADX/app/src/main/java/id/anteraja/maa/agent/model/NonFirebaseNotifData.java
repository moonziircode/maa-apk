package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B)\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\bR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/NonFirebaseNotifData;", BuildConfig.FLAVOR, "detail", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/NonFirebaseNotifDetail;", "lastUpdate", BuildConfig.FLAVOR, "priorityNotification", "(Ljava/util/List;Ljava/lang/String;Lid/anteraja/maa/agent/model/NonFirebaseNotifDetail;)V", "getDetail", "()Ljava/util/List;", "getLastUpdate", "()Ljava/lang/String;", "getPriorityNotification", "()Lid/anteraja/maa/agent/model/NonFirebaseNotifDetail;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class NonFirebaseNotifData {
    private final List<NonFirebaseNotifDetail> detail;

    @c(a = "last_update")
    private final String lastUpdate;

    @c(a = "priority_notification")
    private final NonFirebaseNotifDetail priorityNotification;

    public NonFirebaseNotifData(List<NonFirebaseNotifDetail> list, String str, NonFirebaseNotifDetail nonFirebaseNotifDetail) {
        this.detail = list;
        this.lastUpdate = str;
        this.priorityNotification = nonFirebaseNotifDetail;
    }

    public final List<NonFirebaseNotifDetail> getDetail() {
        return this.detail;
    }

    public final String getLastUpdate() {
        return this.lastUpdate;
    }

    public final NonFirebaseNotifDetail getPriorityNotification() {
        return this.priorityNotification;
    }
}
