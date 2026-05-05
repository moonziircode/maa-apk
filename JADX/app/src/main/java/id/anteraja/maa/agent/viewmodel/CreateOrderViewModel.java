package id.anteraja.maa.agent.viewmodel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import c.h;
import com.google.gson.f;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTariff;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.model.PaymentMethod;
import id.anteraja.maa.agent.model.RecipientOrderDetail;
import id.anteraja.maa.agent.model.SenderRecipient;
import id.anteraja.maa.agent.model.response.MaaItemCategoriesResponseBody;
import id.anteraja.maa.agent.model.response.MaaItemCategory;
import id.anteraja.maa.agent.model.response.MaaRedeemPromoDetail;
import id.anteraja.maa.agent.model.response.MaaSearchTaskResponseBody;
import id.anteraja.maa.agent.model.response.PlatformInfo;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.j;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.i, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u0013J\u0006\u0010M\u001a\u00020KJ\u0006\u0010N\u001a\u00020KJ\u0006\u0010O\u001a\u00020KJ\u0006\u0010P\u001a\u00020\u0019J\u0016\u0010Q\u001a\u00020\u00192\f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002J\u0010\u0010R\u001a\u00020K2\u0006\u0010S\u001a\u00020TH\u0002J\u0010\u0010U\u001a\u00020K2\u0006\u0010V\u001a\u00020WH\u0002J\u0010\u0010X\u001a\u00020K2\u0006\u0010S\u001a\u00020TH\u0002J\u0010\u0010Y\u001a\u00020K2\u0006\u0010V\u001a\u00020ZH\u0002J\u000e\u0010[\u001a\u00020K2\u0006\u0010\\\u001a\u00020]J\u0018\u0010^\u001a\u00020K2\b\u0010_\u001a\u0004\u0018\u00010\t2\u0006\u0010\\\u001a\u00020]J\u0018\u0010`\u001a\u00020K2\b\u0010_\u001a\u0004\u0018\u00010\t2\u0006\u0010\\\u001a\u00020]J\u0018\u0010a\u001a\u00020K2\b\u0010_\u001a\u0004\u0018\u00010\t2\u0006\u0010\\\u001a\u00020]J\u0016\u0010b\u001a\u00020K2\u0006\u0010c\u001a\u00020\u00192\u0006\u0010\\\u001a\u00020]J\u0016\u0010d\u001a\u00020K2\u0006\u0010e\u001a\u00020f2\u0006\u0010\\\u001a\u00020]J\u0016\u0010g\u001a\u00020K2\u0006\u0010h\u001a\u00020\t2\u0006\u0010\\\u001a\u00020]J\u000e\u0010i\u001a\u00020K2\u0006\u00107\u001a\u00020\u0005J\u0010\u0010j\u001a\u00020K2\b\u0010k\u001a\u0004\u0018\u00010\fJ\u000e\u0010l\u001a\u00020K2\u0006\u0010?\u001a\u00020\u000fJ\u0016\u0010m\u001a\u00020K2\u0006\u0010L\u001a\u00020\u00162\u0006\u0010\\\u001a\u00020]J\u000e\u0010n\u001a\u00020K2\u0006\u0010C\u001a\u00020\u0016J\u0016\u0010o\u001a\u00020K2\u0006\u0010p\u001a\u00020q2\u0006\u0010\\\u001a\u00020]J\u0006\u0010r\u001a\u00020KR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007R\u0019\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0007R\u001f\u0010\u0011\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0019\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0007R\u001a\u0010#\u001a\u00020$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00190\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0007R0\u0010*\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-0\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0007\"\u0004\b/\u00100R\u001e\u00101\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020\u000508¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u0019\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t08¢\u0006\b\n\u0000\u001a\u0004\b<\u0010:R\u0019\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f08¢\u0006\b\n\u0000\u001a\u0004\b>\u0010:R\u0017\u0010?\u001a\b\u0012\u0004\u0012\u00020\u000f08¢\u0006\b\n\u0000\u001a\u0004\b@\u0010:R\u001f\u0010A\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u001208¢\u0006\b\n\u0000\u001a\u0004\bB\u0010:R\u0019\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001608¢\u0006\b\n\u0000\u001a\u0004\bD\u0010:R\u0010\u0010E\u001a\u0004\u0018\u00010FX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010G\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020H0\u00120\u0004¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0007¨\u0006s"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "_payment", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/PaymentMethod;", "get_payment", "()Landroidx/lifecycle/MutableLiveData;", "_platform", BuildConfig.FLAVOR, "get_platform", "_platformInfo", "Lid/anteraja/maa/agent/model/response/PlatformInfo;", "get_platformInfo", "_promo", "Lid/anteraja/maa/agent/model/response/MaaRedeemPromoDetail;", "get_promo", "_recipient", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/RecipientOrderDetail;", "get_recipient", "_sender", "Lid/anteraja/maa/agent/model/SenderRecipient;", "get_sender", "addressBookEnabled", BuildConfig.FLAVOR, "getAddressBookEnabled", "()Z", "setAddressBookEnabled", "(Z)V", "agentStaffId", "getAgentStaffId", "()Ljava/lang/String;", "errorMessage", "getErrorMessage", "grandTotal", BuildConfig.FLAVOR, "getGrandTotal", "()D", "setGrandTotal", "(D)V", "isProgressRunning", "itemCategories", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/response/MaaItemCategory;", "Lkotlin/collections/ArrayList;", "getItemCategories", "setItemCategories", "(Landroidx/lifecycle/MutableLiveData;)V", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "payment", "Landroidx/lifecycle/LiveData;", "getPayment", "()Landroidx/lifecycle/LiveData;", "platform", "getPlatform", "platformInfo", "getPlatformInfo", "promo", "getPromo", "recipient", "getRecipient", "sender", "getSender", "subscription", "Lio/reactivex/disposables/CompositeDisposable;", "taskList", "Lid/anteraja/maa/agent/model/MaaTask;", "getTaskList", "addRecipient", BuildConfig.FLAVOR, "rec", "clearPromo", "createOrder", "getCategoryList", "isOrderValid", "isRecipientValid", "onCreateTaskFailed", "e", BuildConfig.FLAVOR, "onCreateTaskSuccess", "response", "Lid/anteraja/maa/agent/model/response/MaaSearchTaskResponseBody;", "onGetCategoryFailed", "onGetCategorySuccess", "Lid/anteraja/maa/agent/model/response/MaaItemCategoriesResponseBody;", "removeRecipient", "position", BuildConfig.FLAVOR, "setErrItem", "errMsg", "setErrRecipient", "setErrService", "setInsurance", "useInsurance", "setItem", "item", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "setNote", "note", "setPayment", "setPlatformInfo", "info", "setPromo", "setRecipient", "setSender", "setService", "product", "Lid/anteraja/maa/agent/model/MaaTariff;", "setTotalBill", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class CreateOrderViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final io.b.b.a f12581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private w<ArrayList<MaaItemCategory>> f12582c = new w<>(new ArrayList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final w<Boolean> f12583d = new w<>(false);
    private final w<String> e = new w<>();
    private final w<String> f;
    private final LiveData<String> g;
    private final w<PlatformInfo> h;
    private final LiveData<PlatformInfo> i;
    private final w<SenderRecipient> j;
    private final LiveData<SenderRecipient> k;
    private final w<List<RecipientOrderDetail>> l;
    private final LiveData<List<RecipientOrderDetail>> m;
    private final w<PaymentMethod> n;
    private final LiveData<PaymentMethod> o;
    private final w<MaaRedeemPromoDetail> p;
    private final LiveData<MaaRedeemPromoDetail> q;
    private double r;
    private final String s;
    private final w<List<MaaTask>> t;
    private boolean u;

    public CreateOrderViewModel() {
        w<String> wVar = new w<>();
        this.f = wVar;
        this.g = wVar;
        w<PlatformInfo> wVar2 = new w<>();
        this.h = wVar2;
        this.i = wVar2;
        w<SenderRecipient> wVar3 = new w<>(null);
        this.j = wVar3;
        this.k = wVar3;
        w<List<RecipientOrderDetail>> wVar4 = new w<>(j.d(new RecipientOrderDetail(new SenderRecipient(BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, null), new MaaDropoffItem(BuildConfig.FLAVOR, null, null, null, 0.0d, null, null, null, false), new MaaTariff(BuildConfig.FLAVOR, BuildConfig.FLAVOR, BuildConfig.FLAVOR, 0.0d, 0.0d, null, null, null, BuildConfig.FLAVOR), null, false, null, null, null, null, null, null)));
        this.l = wVar4;
        this.m = wVar4;
        w<PaymentMethod> wVar5 = new w<>();
        this.n = wVar5;
        this.o = wVar5;
        w<MaaRedeemPromoDetail> wVar6 = new w<>();
        this.p = wVar6;
        this.q = wVar6;
        MaaUser maaUserA = MaaUserRepository.f16690a.a().a().a();
        this.s = maaUserA != null ? maaUserA.getAgentStaffId() : null;
        this.t = new w<>();
    }

    public final w<ArrayList<MaaItemCategory>> b() {
        return this.f12582c;
    }

    public final w<String> c() {
        return this.f;
    }

    public final LiveData<String> e() {
        return this.g;
    }

    public final LiveData<PlatformInfo> f() {
        return this.i;
    }

    public final LiveData<SenderRecipient> g() {
        return this.k;
    }

    public final LiveData<List<RecipientOrderDetail>> h() {
        return this.m;
    }

    public final LiveData<PaymentMethod> i() {
        return this.o;
    }

    public final LiveData<MaaRedeemPromoDetail> j() {
        return this.q;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final double getR() {
        return this.r;
    }

    public final w<List<MaaTask>> l() {
        return this.t;
    }

    public final void a(boolean z) {
        this.u = z;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final boolean getU() {
        return this.u;
    }

    public final void a(PlatformInfo platformInfo) {
        this.h.b(platformInfo);
    }

    public final void a(SenderRecipient senderRecipient) {
        kotlin.jvm.internal.j.c(senderRecipient, "sender");
        this.j.b(senderRecipient);
    }

    public final void a(String str, int i) {
        RecipientOrderDetail recipientOrderDetailCopy;
        List<RecipientOrderDetail> listA = this.l.a();
        if (listA != null) {
            kotlin.jvm.internal.j.a((Object) listA, "data");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            for (RecipientOrderDetail recipientOrderDetail : list) {
                if (recipientOrderDetail != null) {
                    recipientOrderDetailCopy = recipientOrderDetail.copy((2047 & 1) != 0 ? recipientOrderDetail.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail.item : null, (2047 & 4) != 0 ? recipientOrderDetail.service : null, (2047 & 8) != 0 ? recipientOrderDetail.note : null, (2047 & 16) != 0 ? recipientOrderDetail.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail.errMsgService : null);
                } else {
                    recipientOrderDetailCopy = null;
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            List<RecipientOrderDetail> listB = j.b((Collection) arrayList);
            RecipientOrderDetail recipientOrderDetail2 = listB.get(i);
            if (recipientOrderDetail2 != null) {
                recipientOrderDetail2.setErrMsgRec(str);
            }
            this.l.b(listB);
        }
    }

    public final void b(String str, int i) {
        RecipientOrderDetail recipientOrderDetailCopy;
        List<RecipientOrderDetail> listA = this.l.a();
        if (listA != null) {
            kotlin.jvm.internal.j.a((Object) listA, "data");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            for (RecipientOrderDetail recipientOrderDetail : list) {
                if (recipientOrderDetail != null) {
                    recipientOrderDetailCopy = recipientOrderDetail.copy((2047 & 1) != 0 ? recipientOrderDetail.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail.item : null, (2047 & 4) != 0 ? recipientOrderDetail.service : null, (2047 & 8) != 0 ? recipientOrderDetail.note : null, (2047 & 16) != 0 ? recipientOrderDetail.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail.errMsgService : null);
                } else {
                    recipientOrderDetailCopy = null;
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            List<RecipientOrderDetail> listB = j.b((Collection) arrayList);
            RecipientOrderDetail recipientOrderDetail2 = listB.get(i);
            if (recipientOrderDetail2 != null) {
                recipientOrderDetail2.setErrMsgItem(str);
            }
            this.l.b(listB);
        }
    }

    public final void c(String str, int i) {
        RecipientOrderDetail recipientOrderDetailCopy;
        List<RecipientOrderDetail> listA = this.l.a();
        if (listA != null) {
            kotlin.jvm.internal.j.a((Object) listA, "data");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            for (RecipientOrderDetail recipientOrderDetail : list) {
                if (recipientOrderDetail != null) {
                    recipientOrderDetailCopy = recipientOrderDetail.copy((2047 & 1) != 0 ? recipientOrderDetail.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail.item : null, (2047 & 4) != 0 ? recipientOrderDetail.service : null, (2047 & 8) != 0 ? recipientOrderDetail.note : null, (2047 & 16) != 0 ? recipientOrderDetail.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail.errMsgService : null);
                } else {
                    recipientOrderDetailCopy = null;
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            List<RecipientOrderDetail> listB = j.b((Collection) arrayList);
            RecipientOrderDetail recipientOrderDetail2 = listB.get(i);
            if (recipientOrderDetail2 != null) {
                recipientOrderDetail2.setErrMsgService(str);
            }
            this.l.b(listB);
        }
    }

    public final void a(SenderRecipient senderRecipient, int i) {
        kotlin.jvm.internal.j.c(senderRecipient, "rec");
        List<RecipientOrderDetail> listA = this.l.a();
        if (listA != null) {
            kotlin.jvm.internal.j.a((Object) listA, "data");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                RecipientOrderDetail recipientOrderDetailCopy = null;
                if (!it.hasNext()) {
                    break;
                }
                RecipientOrderDetail recipientOrderDetail = (RecipientOrderDetail) it.next();
                if (recipientOrderDetail != null) {
                    recipientOrderDetailCopy = recipientOrderDetail.copy((2047 & 1) != 0 ? recipientOrderDetail.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail.item : null, (2047 & 4) != 0 ? recipientOrderDetail.service : null, (2047 & 8) != 0 ? recipientOrderDetail.note : null, (2047 & 16) != 0 ? recipientOrderDetail.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail.errMsgService : null);
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            List<RecipientOrderDetail> listB = j.b((Collection) arrayList);
            RecipientOrderDetail recipientOrderDetail2 = listB.get(i);
            if (recipientOrderDetail2 != null) {
                recipientOrderDetail2.setRecipient(senderRecipient);
            }
            RecipientOrderDetail recipientOrderDetail3 = listB.get(i);
            if (recipientOrderDetail3 != null) {
                recipientOrderDetail3.setErrMsgRec((String) null);
            }
            this.l.b(listB);
        }
    }

    public final void a(MaaDropoffItem maaDropoffItem, int i) {
        kotlin.jvm.internal.j.c(maaDropoffItem, "item");
        List<RecipientOrderDetail> listA = this.l.a();
        if (listA != null) {
            kotlin.jvm.internal.j.a((Object) listA, "data");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                RecipientOrderDetail recipientOrderDetailCopy = null;
                if (!it.hasNext()) {
                    break;
                }
                RecipientOrderDetail recipientOrderDetail = (RecipientOrderDetail) it.next();
                if (recipientOrderDetail != null) {
                    recipientOrderDetailCopy = recipientOrderDetail.copy((2047 & 1) != 0 ? recipientOrderDetail.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail.item : null, (2047 & 4) != 0 ? recipientOrderDetail.service : null, (2047 & 8) != 0 ? recipientOrderDetail.note : null, (2047 & 16) != 0 ? recipientOrderDetail.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail.errMsgService : null);
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            ArrayList arrayList2 = arrayList;
            RecipientOrderDetail recipientOrderDetail2 = (RecipientOrderDetail) arrayList2.get(i);
            if (recipientOrderDetail2 != null) {
                recipientOrderDetail2.setItem(maaDropoffItem);
            }
            RecipientOrderDetail recipientOrderDetail3 = (RecipientOrderDetail) arrayList2.get(i);
            if (recipientOrderDetail3 != null) {
                recipientOrderDetail3.setErrMsgItem((String) null);
            }
            this.l.b(arrayList2);
        }
    }

    public final void d(String str, int i) {
        RecipientOrderDetail recipientOrderDetailCopy;
        kotlin.jvm.internal.j.c(str, "note");
        List<RecipientOrderDetail> listA = this.l.a();
        if (listA != null) {
            kotlin.jvm.internal.j.a((Object) listA, "data");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            for (RecipientOrderDetail recipientOrderDetail : list) {
                if (recipientOrderDetail != null) {
                    recipientOrderDetailCopy = recipientOrderDetail.copy((2047 & 1) != 0 ? recipientOrderDetail.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail.item : null, (2047 & 4) != 0 ? recipientOrderDetail.service : null, (2047 & 8) != 0 ? recipientOrderDetail.note : null, (2047 & 16) != 0 ? recipientOrderDetail.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail.errMsgService : null);
                } else {
                    recipientOrderDetailCopy = null;
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            ArrayList arrayList2 = arrayList;
            RecipientOrderDetail recipientOrderDetail2 = (RecipientOrderDetail) arrayList2.get(i);
            if (recipientOrderDetail2 != null) {
                recipientOrderDetail2.setNote(str);
            }
            this.l.b(arrayList2);
        }
    }

    public final void a(MaaTariff maaTariff, int i) {
        kotlin.jvm.internal.j.c(maaTariff, "product");
        List<RecipientOrderDetail> listA = this.l.a();
        if (listA != null) {
            kotlin.jvm.internal.j.a((Object) listA, "data");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            Iterator<T> it = list.iterator();
            while (true) {
                RecipientOrderDetail recipientOrderDetailCopy = null;
                if (!it.hasNext()) {
                    break;
                }
                RecipientOrderDetail recipientOrderDetail = (RecipientOrderDetail) it.next();
                if (recipientOrderDetail != null) {
                    recipientOrderDetailCopy = recipientOrderDetail.copy((2047 & 1) != 0 ? recipientOrderDetail.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail.item : null, (2047 & 4) != 0 ? recipientOrderDetail.service : null, (2047 & 8) != 0 ? recipientOrderDetail.note : null, (2047 & 16) != 0 ? recipientOrderDetail.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail.errMsgService : null);
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            ArrayList arrayList2 = arrayList;
            RecipientOrderDetail recipientOrderDetail2 = (RecipientOrderDetail) arrayList2.get(i);
            if (recipientOrderDetail2 != null) {
                recipientOrderDetail2.setService(maaTariff);
            }
            RecipientOrderDetail recipientOrderDetail3 = (RecipientOrderDetail) arrayList2.get(i);
            if (recipientOrderDetail3 != null) {
                recipientOrderDetail3.setErrMsgService((String) null);
            }
            this.l.b(arrayList2);
        }
        o();
    }

    public final void a(PaymentMethod paymentMethod) {
        kotlin.jvm.internal.j.c(paymentMethod, "payment");
        this.n.b(paymentMethod);
    }

    public final void a(MaaRedeemPromoDetail maaRedeemPromoDetail) {
        kotlin.jvm.internal.j.c(maaRedeemPromoDetail, "promo");
        this.p.b(maaRedeemPromoDetail);
    }

    public final void n() {
        this.p.b((MaaRedeemPromoDetail) null);
    }

    public final void a(RecipientOrderDetail recipientOrderDetail) {
        RecipientOrderDetail recipientOrderDetailCopy;
        kotlin.jvm.internal.j.c(recipientOrderDetail, "rec");
        List<RecipientOrderDetail> listA = this.l.a();
        if (listA != null) {
            kotlin.jvm.internal.j.a((Object) listA, "data");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            for (RecipientOrderDetail recipientOrderDetail2 : list) {
                if (recipientOrderDetail2 != null) {
                    recipientOrderDetailCopy = recipientOrderDetail2.copy((2047 & 1) != 0 ? recipientOrderDetail2.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail2.item : null, (2047 & 4) != 0 ? recipientOrderDetail2.service : null, (2047 & 8) != 0 ? recipientOrderDetail2.note : null, (2047 & 16) != 0 ? recipientOrderDetail2.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail2.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail2.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail2.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail2.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail2.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail2.errMsgService : null);
                } else {
                    recipientOrderDetailCopy = null;
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            List<RecipientOrderDetail> listB = j.b((Collection) arrayList);
            listB.add(recipientOrderDetail);
            this.l.b(listB);
        }
    }

    public final void a(int i) {
        RecipientOrderDetail recipientOrderDetailCopy;
        if (this.l.a() != null) {
            List<RecipientOrderDetail> listA = this.l.a();
            if (listA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) listA, "_recipient.value!!");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            for (RecipientOrderDetail recipientOrderDetail : list) {
                if (recipientOrderDetail != null) {
                    recipientOrderDetailCopy = recipientOrderDetail.copy((2047 & 1) != 0 ? recipientOrderDetail.recipient : null, (2047 & 2) != 0 ? recipientOrderDetail.item : null, (2047 & 4) != 0 ? recipientOrderDetail.service : null, (2047 & 8) != 0 ? recipientOrderDetail.note : null, (2047 & 16) != 0 ? recipientOrderDetail.useInsurance : null, (2047 & 32) != 0 ? recipientOrderDetail.insuranceItemCategory : null, (2047 & 64) != 0 ? recipientOrderDetail.itemValue : null, (2047 & 128) != 0 ? recipientOrderDetail.insurancePrice : null, (2047 & 256) != 0 ? recipientOrderDetail.errMsgRec : null, (2047 & 512) != 0 ? recipientOrderDetail.errMsgItem : null, (2047 & 1024) != 0 ? recipientOrderDetail.errMsgService : null);
                } else {
                    recipientOrderDetailCopy = null;
                }
                arrayList.add(recipientOrderDetailCopy);
            }
            List<RecipientOrderDetail> listB = j.b((Collection) arrayList);
            if (!listB.isEmpty()) {
                listB.remove(i);
                this.l.b(listB);
            }
        }
        o();
    }

    public final void o() {
        MaaTariff service;
        List<RecipientOrderDetail> listA = this.m.a();
        double d2 = 0.0d;
        if (listA != null) {
            double deliveryPrice = 0.0d;
            for (RecipientOrderDetail recipientOrderDetail : listA) {
                deliveryPrice += (recipientOrderDetail == null || (service = recipientOrderDetail.getService()) == null) ? 0.0d : service.getDeliveryPrice();
            }
            d2 = deliveryPrice;
        }
        this.r = d2;
    }

    public final void p() {
        Boolean boolA = this.f12583d.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        HashMap map = new HashMap();
        MaaDropoffApi maaDropoffApi = this.f12580a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        io.b.b.b bVarA = maaDropoffApi.a(map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new c(), new d());
        kotlin.jvm.internal.j.a((Object) bVarA, "getCategories\n          …d(it) }\n                )");
        io.b.b.a aVar = this.f12581b;
        if (aVar != null) {
            aVar.a(bVarA);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.i$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaItemCategoriesResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<MaaItemCategoriesResponseBody> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(MaaItemCategoriesResponseBody maaItemCategoriesResponseBody) {
            CreateOrderViewModel createOrderViewModel = CreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaItemCategoriesResponseBody, "it");
            createOrderViewModel.a(maaItemCategoriesResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.i$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<Throwable> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            CreateOrderViewModel createOrderViewModel = CreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            createOrderViewModel.a(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaItemCategoriesResponseBody maaItemCategoriesResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaItemCategoriesResponseBody.getInfo(), (Object) "OK")) {
            MaaItemCategory maaItemCategory = new MaaItemCategory(BuildConfig.FLAVOR, "KATEGORI", BuildConfig.FLAVOR);
            ArrayList<MaaItemCategory> arrayListA = this.f12582c.a();
            if (arrayListA != null) {
                arrayListA.add(maaItemCategory);
            }
            ArrayList<MaaItemCategory> arrayListA2 = this.f12582c.a();
            if (arrayListA2 != null) {
                arrayListA2.addAll(maaItemCategoriesResponseBody.getContent());
            }
        }
        this.f12583d.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.e;
        if (strA == null) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.f12583d.b(false);
    }

    public final boolean q() {
        String strA = this.g.a();
        if ((strA == null || kotlin.text.n.a((CharSequence) strA)) || this.k.a() == null) {
            return false;
        }
        List<RecipientOrderDetail> listA = this.m.a();
        if (listA != null) {
            return a(listA);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<id.anteraja.maa.agent.model.RecipientOrderDetail>");
    }

    private final boolean a(List<RecipientOrderDetail> list) {
        boolean z;
        Iterator<T> it = list.iterator();
        do {
            z = true;
            if (!it.hasNext()) {
                return true;
            }
            RecipientOrderDetail recipientOrderDetail = (RecipientOrderDetail) it.next();
            String name = recipientOrderDetail.getRecipient().getName();
            if (name == null || kotlin.text.n.a((CharSequence) name)) {
                return false;
            }
            String itemCategory = recipientOrderDetail.getItem().getItemCategory();
            if (itemCategory == null || kotlin.text.n.a((CharSequence) itemCategory)) {
                return false;
            }
            String productCode = recipientOrderDetail.getService().getProductCode();
            if (productCode != null && !kotlin.text.n.a((CharSequence) productCode)) {
                z = false;
            }
        } while (!z);
        return false;
    }

    public final void r() {
        Boolean boolA = this.f12583d.a();
        if (boolA == null) {
            kotlin.jvm.internal.j.a();
        }
        if (boolA.booleanValue()) {
            return;
        }
        this.f12583d.b(true);
        HashMap map = new HashMap();
        SenderRecipient senderRecipientA = this.j.a();
        if (senderRecipientA != null) {
            List<RecipientOrderDetail> listA = this.l.a();
            if (listA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) listA, "_recipient.value!!");
            List<RecipientOrderDetail> list = listA;
            ArrayList arrayList = new ArrayList(j.a((Iterable) list, 10));
            for (RecipientOrderDetail recipientOrderDetail : list) {
                if (recipientOrderDetail == null) {
                    kotlin.jvm.internal.j.a();
                }
                String str = this.s;
                if (str == null) {
                    str = BuildConfig.FLAVOR;
                }
                kotlin.jvm.internal.j.a((Object) senderRecipientA, "sender");
                arrayList.add(id.anteraja.maa.agent.utils.a.a(recipientOrderDetail, str, senderRecipientA));
            }
            ArrayList arrayList2 = arrayList;
            MaaDropoffApi maaDropoffApi = this.f12580a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("orderApi");
            }
            io.b.b.b bVarA = maaDropoffApi.b(new ArrayList<>(arrayList2), map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new a(map), new b(map));
            kotlin.jvm.internal.j.a((Object) bVarA, "createTask\n             …onCreateTaskFailed(it) })");
            io.b.b.a aVar = this.f12581b;
            if (aVar != null) {
                aVar.a(bVarA);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.i$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaSearchTaskResponseBody;", "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/CreateOrderViewModel$createOrder$1$addressDisposable$1"}, k = 3, mv = {1, 1, 15})
    static final class a<T> implements io.b.d.d<MaaSearchTaskResponseBody> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f12585b;

        a(HashMap map) {
            this.f12585b = map;
        }

        @Override // io.b.d.d
        public final void a(MaaSearchTaskResponseBody maaSearchTaskResponseBody) {
            CreateOrderViewModel createOrderViewModel = CreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaSearchTaskResponseBody, "it");
            createOrderViewModel.a(maaSearchTaskResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.i$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept", "id/anteraja/maa/agent/viewmodel/CreateOrderViewModel$createOrder$1$addressDisposable$2"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<Throwable> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HashMap f12587b;

        b(HashMap map) {
            this.f12587b = map;
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            CreateOrderViewModel createOrderViewModel = CreateOrderViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            createOrderViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaSearchTaskResponseBody maaSearchTaskResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaSearchTaskResponseBody.getInfo(), (Object) "OK")) {
            this.t.b(maaSearchTaskResponseBody.getContent());
        }
        this.f12583d.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = n.a(th);
        if (th instanceof h) {
            try {
                ResponseBody responseBodyF = ((h) th).c().f();
                if (responseBodyF == null) {
                    kotlin.jvm.internal.j.a();
                }
                Object objA = new f().a(responseBodyF.f(), (Class<Object>) CommonResponse.class);
                if (objA == null) {
                    throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.CommonResponse");
                }
                CommonResponse commonResponse = (CommonResponse) objA;
                if (commonResponse.getStatus() == -1) {
                    w<String> wVar = this.e;
                    StringBuilder sb = new StringBuilder();
                    sb.append(commonResponse.getInfo());
                    sb.append("\n");
                    sb.append(commonResponse.getContent() != null ? commonResponse.getContent().toString() : null);
                    wVar.b(sb.toString());
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            w<String> wVar2 = this.e;
            if (strA == null) {
                strA = th.getMessage();
            }
            wVar2.b(strA);
        }
        this.f12583d.b(false);
    }
}
