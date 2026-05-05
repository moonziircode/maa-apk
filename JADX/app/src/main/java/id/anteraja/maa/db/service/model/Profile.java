package id.anteraja.maa.db.service.model;

import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005¢\u0006\u0002\u0010\u0013R\u0016\u0010\u0010\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0011\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u000f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0016\u0010\b\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0016\u0010\u000e\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0015R\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0016\u0010\r\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0015R\u0016\u0010\n\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015R\u0016\u0010\f\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0015¨\u0006%"}, d2 = {"Lid/anteraja/maa/db/service/model/Profile;", "Ljava/io/Serializable;", "id", BuildConfig.FLAVOR, "refId", BuildConfig.FLAVOR, "phoneNo", "birthday", "birthPlace", "email", "startWork", "endWork", "status", "npwp", "branchName", "bankName", "bankAcct", "bankAcctNo", "marital", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBankAcct", "()Ljava/lang/String;", "getBankAcctNo", "getBankName", "getBirthPlace", "getBirthday", "getBranchName", "getEmail", "getEndWork", "getId", "()I", "getMarital", "getNpwp", "getPhoneNo", "getRefId", "getStartWork", "getStatus", "db_release"}, k = 1, mv = {1, 1, 15})
public final class Profile implements Serializable {

    @c(a = "bank_account_name")
    private final String bankAcct;

    @c(a = "bank_account_no")
    private final String bankAcctNo;

    @c(a = "bank_name")
    private final String bankName;

    @c(a = "place_of_birth")
    private final String birthPlace;

    @c(a = "date_of_birth")
    private final String birthday;

    @c(a = "branch_name")
    private final String branchName;

    @c(a = "email")
    private final String email;

    @c(a = "employment_end_date")
    private final String endWork;
    private final int id;

    @c(a = "marital_status")
    private final String marital;

    @c(a = "npwp")
    private final String npwp;

    @c(a = "phone")
    private final String phoneNo;

    @c(a = "ref_id")
    private final String refId;

    @c(a = "employment_start_date")
    private final String startWork;

    @c(a = "employment_status")
    private final String status;

    public Profile(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14) {
        j.c(str, "refId");
        j.c(str2, "phoneNo");
        j.c(str3, "birthday");
        j.c(str4, "birthPlace");
        j.c(str5, "email");
        j.c(str6, "startWork");
        j.c(str8, "status");
        j.c(str9, "npwp");
        j.c(str10, "branchName");
        j.c(str11, "bankName");
        j.c(str12, "bankAcct");
        j.c(str13, "bankAcctNo");
        j.c(str14, "marital");
        this.id = i;
        this.refId = str;
        this.phoneNo = str2;
        this.birthday = str3;
        this.birthPlace = str4;
        this.email = str5;
        this.startWork = str6;
        this.endWork = str7;
        this.status = str8;
        this.npwp = str9;
        this.branchName = str10;
        this.bankName = str11;
        this.bankAcct = str12;
        this.bankAcctNo = str13;
        this.marital = str14;
    }

    public final int getId() {
        return this.id;
    }

    public final String getRefId() {
        return this.refId;
    }

    public final String getPhoneNo() {
        return this.phoneNo;
    }

    public final String getBirthday() {
        return this.birthday;
    }

    public final String getBirthPlace() {
        return this.birthPlace;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getStartWork() {
        return this.startWork;
    }

    public final String getEndWork() {
        return this.endWork;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getNpwp() {
        return this.npwp;
    }

    public final String getBranchName() {
        return this.branchName;
    }

    public final String getBankName() {
        return this.bankName;
    }

    public final String getBankAcct() {
        return this.bankAcct;
    }

    public final String getBankAcctNo() {
        return this.bankAcctNo;
    }

    public /* synthetic */ Profile(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, int i2, g gVar) {
        this(i, (i2 & 2) != 0 ? BuildConfig.FLAVOR : str, (i2 & 4) != 0 ? BuildConfig.FLAVOR : str2, (i2 & 8) != 0 ? BuildConfig.FLAVOR : str3, (i2 & 16) != 0 ? BuildConfig.FLAVOR : str4, (i2 & 32) != 0 ? BuildConfig.FLAVOR : str5, (i2 & 64) != 0 ? BuildConfig.FLAVOR : str6, (i2 & 128) != 0 ? BuildConfig.FLAVOR : str7, (i2 & 256) != 0 ? BuildConfig.FLAVOR : str8, (i2 & 512) != 0 ? BuildConfig.FLAVOR : str9, (i2 & 1024) != 0 ? BuildConfig.FLAVOR : str10, (i2 & RecyclerView.f.FLAG_MOVED) != 0 ? BuildConfig.FLAVOR : str11, (i2 & 4096) != 0 ? BuildConfig.FLAVOR : str12, (i2 & 8192) != 0 ? BuildConfig.FLAVOR : str13, (i2 & 16384) == 0 ? str14 : BuildConfig.FLAVOR);
    }

    public final String getMarital() {
        return this.marital;
    }
}
