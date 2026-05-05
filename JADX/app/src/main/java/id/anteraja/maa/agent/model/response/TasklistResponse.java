package id.anteraja.maa.agent.model.response;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.model.DropoffTasklist;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lid/anteraja/maa/agent/model/response/TasklistResponse;", "Ljava/io/Serializable;", "status", BuildConfig.FLAVOR, "info", BuildConfig.FLAVOR, "content", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/DropoffTasklist;", "(ILjava/lang/String;Ljava/util/List;)V", "getContent", "()Ljava/util/List;", "getInfo", "()Ljava/lang/String;", "getStatus", "()I", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TasklistResponse implements Serializable {
    private final List<DropoffTasklist> content;
    private final String info;
    private final int status;

    public TasklistResponse(int i, String str, List<DropoffTasklist> list) {
        j.c(str, "info");
        j.c(list, "content");
        this.status = i;
        this.info = str;
        this.content = list;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getInfo() {
        return this.info;
    }

    public final List<DropoffTasklist> getContent() {
        return this.content;
    }
}
