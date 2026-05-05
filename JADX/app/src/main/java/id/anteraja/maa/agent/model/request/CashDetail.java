package id.anteraja.maa.agent.model.request;

import com.google.gson.a.c;
import com.karumi.dexter.BuildConfig;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0002\u0010\bR&\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lid/anteraja/maa/agent/model/request/CashDetail;", "Ljava/io/Serializable;", "value", BuildConfig.FLAVOR, "cashType", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/request/CashType;", "Lkotlin/collections/ArrayList;", "(ILjava/util/ArrayList;)V", "getCashType", "()Ljava/util/ArrayList;", "getValue", "()I", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CashDetail implements Serializable {

    @c(a = "cash_type")
    private final ArrayList<CashType> cashType;
    private final int value;

    public CashDetail(int i, ArrayList<CashType> arrayList) {
        j.c(arrayList, "cashType");
        this.value = i;
        this.cashType = arrayList;
    }

    public final int getValue() {
        return this.value;
    }

    public final ArrayList<CashType> getCashType() {
        return this.cashType;
    }
}
