package id.anteraja.maa.db.service.model;

import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\r¨\u0006\u0015"}, d2 = {"Lid/anteraja/maa/db/service/model/Partner;", "Ljava/io/Serializable;", "id", BuildConfig.FLAVOR, "nir", BuildConfig.FLAVOR, "agentStaffId", "authToken", "code", "name", "description", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAgentStaffId", "()Ljava/lang/String;", "getAuthToken", "getCode", "getDescription", "getId", "()I", "getName", "getNir", "db_release"}, k = 1, mv = {1, 1, 15})
public final class Partner implements Serializable {
    private final String agentStaffId;
    private final String authToken;
    private final String code;
    private final String description;
    private final int id;
    private final String name;
    private final String nir;

    public Partner(int i, String str, String str2, String str3, String str4, String str5, String str6) {
        j.c(str, "nir");
        j.c(str2, "agentStaffId");
        j.c(str3, "authToken");
        j.c(str4, "code");
        j.c(str5, "name");
        j.c(str6, "description");
        this.id = i;
        this.nir = str;
        this.agentStaffId = str2;
        this.authToken = str3;
        this.code = str4;
        this.name = str5;
        this.description = str6;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNir() {
        return this.nir;
    }

    public final String getAgentStaffId() {
        return this.agentStaffId;
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public /* synthetic */ Partner(int i, String str, String str2, String str3, String str4, String str5, String str6, int i2, g gVar) {
        this(i, str, str2, str3, (i2 & 16) != 0 ? BuildConfig.FLAVOR : str4, (i2 & 32) != 0 ? BuildConfig.FLAVOR : str5, (i2 & 64) != 0 ? BuildConfig.FLAVOR : str6);
    }

    public final String getDescription() {
        return this.description;
    }
}
