package id.anteraja.maa.agent.model.response;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u000f"}, d2 = {"Lid/anteraja/maa/agent/model/response/MaaItemCategory;", "Ljava/io/Serializable;", "code", BuildConfig.FLAVOR, "descriptionId", "descriptionEn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "getDescriptionEn", "setDescriptionEn", "getDescriptionId", "setDescriptionId", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaItemCategory implements Serializable {
    private String code;

    @c(a = "description_in")
    private String descriptionEn;

    @c(a = "description_id")
    private String descriptionId;

    public MaaItemCategory(String str, String str2, String str3) {
        j.c(str, "code");
        j.c(str2, "descriptionId");
        j.c(str3, "descriptionEn");
        this.code = str;
        this.descriptionId = str2;
        this.descriptionEn = str3;
    }

    public final String getCode() {
        return this.code;
    }

    public final void setCode(String str) {
        j.c(str, "<set-?>");
        this.code = str;
    }

    public final String getDescriptionId() {
        return this.descriptionId;
    }

    public final void setDescriptionId(String str) {
        j.c(str, "<set-?>");
        this.descriptionId = str;
    }

    public final String getDescriptionEn() {
        return this.descriptionEn;
    }

    public final void setDescriptionEn(String str) {
        j.c(str, "<set-?>");
        this.descriptionEn = str;
    }
}
