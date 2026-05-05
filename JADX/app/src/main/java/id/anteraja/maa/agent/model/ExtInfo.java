package id.anteraja.maa.agent.model;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/agent/model/ExtInfo;", "Ljava/io/Serializable;", "isCod", BuildConfig.FLAVOR, "bizaGroup", BuildConfig.FLAVOR, "(ZLjava/lang/String;)V", "getBizaGroup", "()Ljava/lang/String;", "setBizaGroup", "(Ljava/lang/String;)V", "()Z", "setCod", "(Z)V", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ExtInfo implements Serializable {

    @c(a = "biza_group_code")
    private String bizaGroup;

    @c(a = "is_cod")
    private boolean isCod;

    public ExtInfo() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    public ExtInfo(boolean z, String str) {
        this.isCod = z;
        this.bizaGroup = str;
    }

    /* JADX INFO: renamed from: isCod, reason: from getter */
    public final boolean getIsCod() {
        return this.isCod;
    }

    public final void setCod(boolean z) {
        this.isCod = z;
    }

    public /* synthetic */ ExtInfo(boolean z, String str, int i, g gVar) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? BuildConfig.FLAVOR : str);
    }

    public final String getBizaGroup() {
        return this.bizaGroup;
    }

    public final void setBizaGroup(String str) {
        this.bizaGroup = str;
    }
}
