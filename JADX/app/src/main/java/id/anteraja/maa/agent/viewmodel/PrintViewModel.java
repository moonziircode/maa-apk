package id.anteraja.maa.agent.viewmodel;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import androidx.core.app.k;
import androidx.core.content.FileProvider;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.w;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.base.MaaAgentViewModel;
import id.anteraja.maa.agent.model.CommonResponse;
import id.anteraja.maa.agent.model.DropoffTask;
import id.anteraja.maa.agent.model.LabelResponse;
import id.anteraja.maa.agent.model.PodEmailReqBody;
import id.anteraja.maa.agent.model.request.RemoveTaskReqBody;
import id.anteraja.maa.agent.model.response.DeliverySummaryRespBody;
import id.anteraja.maa.agent.model.response.MaaGetLabelResponseBody;
import id.anteraja.maa.agent.model.response.PaymentTaskDetailResponse;
import id.anteraja.maa.agent.model.response.SummaryDlv;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.printer.utils.MaaTemplateManager;
import id.anteraja.maa.common.a;
import id.anteraja.maa.common.utils.n;
import id.anteraja.maa.db.service.model.MaaUser;
import id.anteraja.maa.db.service.repository.MaaUserRepository;
import id.anteraja.printer.MaaPrinterManager;
import id.anteraja.printer.OnPrintingListener;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.s;
import okhttp3.ResponseBody;

/* JADX INFO: renamed from: id.anteraja.maa.agent.f.da, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 o2\u00020\u0001:\u0001oB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u00102\u001a\u0002032\u0006\u00104\u001a\u000205J0\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000bH\u0002J0\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020@2\u0006\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000bH\u0002J\u0010\u0010A\u001a\u0002032\u0006\u0010=\u001a\u00020>H\u0002J\u000e\u0010B\u001a\u0002032\u0006\u0010=\u001a\u00020>J\u000e\u0010C\u001a\u0002032\u0006\u0010D\u001a\u00020\u000bJ\u000e\u0010E\u001a\u0002032\u0006\u0010F\u001a\u00020\u000bJ\u0016\u0010G\u001a\u0002032\u0006\u0010D\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u000bJ\u0010\u0010I\u001a\u0002032\u0006\u0010J\u001a\u00020KH\u0002J\u0018\u0010L\u001a\u0002032\u0006\u0010M\u001a\u00020N2\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010O\u001a\u0002032\u0006\u0010P\u001a\u00020KH\u0002J\u0010\u0010Q\u001a\u0002032\u0006\u0010M\u001a\u00020RH\u0002J\u0010\u0010S\u001a\u0002032\u0006\u0010P\u001a\u00020KH\u0002J\u0010\u0010T\u001a\u0002032\u0006\u0010M\u001a\u00020UH\u0002J\u0010\u0010V\u001a\u0002032\u0006\u0010P\u001a\u00020KH\u0002J\u0010\u0010W\u001a\u0002032\u0006\u0010M\u001a\u00020'H\u0002J\u000e\u0010X\u001a\u0002032\u0006\u0010P\u001a\u00020KJ\u000e\u0010Y\u001a\u0002032\u0006\u0010M\u001a\u00020ZJ\u0010\u0010[\u001a\u0002032\u0006\u0010P\u001a\u00020KH\u0002J\u0010\u0010\\\u001a\u0002032\u0006\u0010M\u001a\u00020NH\u0002J\u0016\u0010]\u001a\u0002032\u0006\u0010^\u001a\u00020\u00102\u0006\u0010_\u001a\u00020\u0010J\u0006\u0010`\u001a\u000203J\u0006\u0010a\u001a\u000203J\u0016\u0010b\u001a\u0002032\u0006\u0010F\u001a\u00020\u000b2\u0006\u0010c\u001a\u00020\u000bJ\u000e\u0010d\u001a\u0002032\u0006\u0010e\u001a\u00020\u001bJ \u0010f\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020hH\u0002J \u0010f\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020jH\u0002J*\u0010k\u001a\u0002032\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u000b2\u0006\u0010l\u001a\u00020m2\b\b\u0002\u0010n\u001a\u00020\u0010H\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0007R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0007R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0007R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0007R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0007R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0007R\u001e\u0010)\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020100X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006p"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "()V", "deliverySummary", "Landroidx/lifecycle/MutableLiveData;", "Lid/anteraja/maa/agent/model/response/SummaryDlv;", "getDeliverySummary", "()Landroidx/lifecycle/MutableLiveData;", "disposable", "Lio/reactivex/disposables/Disposable;", "downloadSuccessMessage", BuildConfig.FLAVOR, "getDownloadSuccessMessage", "errorMessage", "getErrorMessage", "isDownloadingPdf", BuildConfig.FLAVOR, "isEmailSent", "isPdfDownloaded", "isProgressRunning", "isRemoveSuccess", "isRemoving", "isSendingEmail", "labelResponse", "Lid/anteraja/maa/agent/model/LabelResponse;", "getLabelResponse", "mTask", "Lid/anteraja/maa/agent/model/DropoffTask;", "getMTask", "()Lid/anteraja/maa/agent/model/DropoffTask;", "setMTask", "(Lid/anteraja/maa/agent/model/DropoffTask;)V", "orderApi", "Lid/anteraja/maa/agent/network/MaaDropoffApi;", "getOrderApi", "()Lid/anteraja/maa/agent/network/MaaDropoffApi;", "setOrderApi", "(Lid/anteraja/maa/agent/network/MaaDropoffApi;)V", "paymentTask", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailResponse;", "getPaymentTask", "printerManager", "Lid/anteraja/printer/MaaPrinterManager;", "getPrinterManager", "()Lid/anteraja/printer/MaaPrinterManager;", "setPrinterManager", "(Lid/anteraja/printer/MaaPrinterManager;)V", "userRepo", "Landroidx/lifecycle/LiveData;", "Lid/anteraja/maa/db/service/model/MaaUser;", "addOnPrintingListener", BuildConfig.FLAVOR, "listener", "Lid/anteraja/printer/OnPrintingListener;", "copyWithProgress", BuildConfig.FLAVOR, "inputStream", "Ljava/io/InputStream;", "outputStream", "Ljava/io/FileOutputStream;", "totalBytes", "context", "Landroid/content/Context;", "fileName", "Ljava/io/OutputStream;", "createNotificationChannel", "downloadPdf", "getLabel", "taskCode", "getSummary", "waybill", "getTaskDetails", "bookingId", "onDownloadPdfFailed", "t", BuildConfig.FLAVOR, "onDownloadPdfSuccess", "response", "Lokhttp3/ResponseBody;", "onGetLabelFailed", "e", "onGetLabelSuccess", "Lid/anteraja/maa/agent/model/response/MaaGetLabelResponseBody;", "onGetSummaryFailed", "onGetSummarySuccess", "Lid/anteraja/maa/agent/model/response/DeliverySummaryRespBody;", "onGetTaskDetailsFailed", "onGetTaskDetailsSuccess", "onRemoveReqFailed", "onRemoveReqSuccess", "Lid/anteraja/maa/agent/model/CommonResponse;", "onSendEmailFailed", "onSendEmailSuccess", "print", "printAwb", "printResi", "removeOnPrintingListener", "requestRemove", "sendEmail", "email", "setTask", "task", "showDownloadNotification", "uri", "Landroid/net/Uri;", "file", "Ljava/io/File;", "showProgressNotification", "progress", BuildConfig.FLAVOR, "indeterminate", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PrintViewModel extends MaaAgentViewModel {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f12466c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MaaDropoffApi f12467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaPrinterManager f12468b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private io.b.b.b f12469d;
    private DropoffTask f;
    private final LiveData<MaaUser> e = MaaUserRepository.f16690a.a().a();
    private final w<PaymentTaskDetailResponse> g = new w<>();
    private final w<LabelResponse> h = new w<>();
    private final w<Boolean> i = new w<>(false);
    private final w<Boolean> j = new w<>(false);
    private final w<Boolean> k = new w<>(false);
    private final w<Boolean> l = new w<>(false);
    private final w<Boolean> m = new w<>(false);
    private final w<Boolean> n = new w<>(false);
    private final w<Boolean> o = new w<>(false);
    private final w<String> p = new w<>();
    private final w<String> q = new w<>();
    private final w<SummaryDlv> r = new w<>();

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/viewmodel/PrintViewModel$Companion;", BuildConfig.FLAVOR, "()V", "CHANNEL_ID", BuildConfig.FLAVOR, "CHANNEL_NAME", "NOTIFICATION_ID", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    public final void a(DropoffTask dropoffTask) {
        this.f = dropoffTask;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final DropoffTask getF() {
        return this.f;
    }

    public final w<PaymentTaskDetailResponse> c() {
        return this.g;
    }

    public final w<LabelResponse> e() {
        return this.h;
    }

    public final w<Boolean> f() {
        return this.i;
    }

    public final w<Boolean> g() {
        return this.j;
    }

    public final w<Boolean> h() {
        return this.k;
    }

    public final w<Boolean> i() {
        return this.l;
    }

    public final w<Boolean> j() {
        return this.m;
    }

    public final w<Boolean> k() {
        return this.n;
    }

    public final w<Boolean> l() {
        return this.o;
    }

    public final w<String> m() {
        return this.p;
    }

    public final w<String> n() {
        return this.q;
    }

    public final w<SummaryDlv> o() {
        return this.r;
    }

    public final void b(DropoffTask dropoffTask) {
        kotlin.jvm.internal.j.c(dropoffTask, "task");
        this.f = dropoffTask;
    }

    public final void p() {
        if (kotlin.jvm.internal.j.a((Object) this.j.a(), (Object) false)) {
            this.j.b(true);
            HashMap map = new HashMap();
            DropoffTask dropoffTask = this.f;
            RemoveTaskReqBody removeTaskReqBody = new RemoveTaskReqBody(String.valueOf(dropoffTask != null ? dropoffTask.getTaskCode() : null));
            MaaDropoffApi maaDropoffApi = this.f12467a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("orderApi");
            }
            this.f12469d = maaDropoffApi.a(removeTaskReqBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new j(), new k());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/CommonResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements io.b.d.d<CommonResponse> {
        j() {
        }

        @Override // io.b.d.d
        public final void a(CommonResponse commonResponse) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) commonResponse, "it");
            printViewModel.a(commonResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements io.b.d.d<Throwable> {
        k() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            printViewModel.a(th);
        }
    }

    public final void a(CommonResponse commonResponse) {
        kotlin.jvm.internal.j.c(commonResponse, "response");
        if (kotlin.jvm.internal.j.a((Object) commonResponse.getInfo(), (Object) "OK")) {
            this.k.b(true);
        }
        this.j.b(false);
    }

    public final void a(Throwable th) {
        kotlin.jvm.internal.j.c(th, "e");
        String strA = n.a(th);
        w<String> wVar = this.q;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.j.b(false);
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.j.c(str, "taskCode");
        kotlin.jvm.internal.j.c(str2, "bookingId");
        if (kotlin.jvm.internal.j.a((Object) this.i.a(), (Object) false)) {
            this.i.b(true);
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12467a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("orderApi");
            }
            this.f12469d = maaDropoffApi.a(str, str2, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new h(), new i());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/PaymentTaskDetailResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements io.b.d.d<PaymentTaskDetailResponse> {
        h() {
        }

        @Override // io.b.d.d
        public final void a(PaymentTaskDetailResponse paymentTaskDetailResponse) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) paymentTaskDetailResponse, "it");
            printViewModel.a(paymentTaskDetailResponse);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements io.b.d.d<Throwable> {
        i() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            printViewModel.b(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(PaymentTaskDetailResponse paymentTaskDetailResponse) {
        if (kotlin.jvm.internal.j.a((Object) paymentTaskDetailResponse.getInfo(), (Object) "OK")) {
            this.g.b(paymentTaskDetailResponse);
        }
        this.i.b(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.q;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    public final void a(String str) {
        kotlin.jvm.internal.j.c(str, "taskCode");
        if (kotlin.jvm.internal.j.a((Object) this.i.a(), (Object) false)) {
            this.i.b(true);
            HashMap map = new HashMap();
            MaaDropoffApi maaDropoffApi = this.f12467a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("orderApi");
            }
            this.f12469d = maaDropoffApi.b(str, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new d(), new e());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaGetLabelResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements io.b.d.d<MaaGetLabelResponseBody> {
        d() {
        }

        @Override // io.b.d.d
        public final void a(MaaGetLabelResponseBody maaGetLabelResponseBody) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) maaGetLabelResponseBody, "it");
            printViewModel.a(maaGetLabelResponseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements io.b.d.d<Throwable> {
        e() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            printViewModel.c(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaGetLabelResponseBody maaGetLabelResponseBody) {
        if (kotlin.jvm.internal.j.a((Object) maaGetLabelResponseBody.getInfo(), (Object) "OK")) {
            this.h.b(maaGetLabelResponseBody.getContent());
            this.i.b(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.q;
        String str = strA;
        if (str == null || str.length() == 0) {
            strA = th.getMessage();
        }
        wVar.b(strA);
        this.i.b(false);
    }

    public final void a(boolean z, boolean z2) throws UnsupportedEncodingException {
        String taskCode;
        String taskCode2;
        if (id.anteraja.printer.b.a.b().length() == 0) {
            this.q.b("Anda belum memilih default printer");
            return;
        }
        MaaPrinterManager maaPrinterManager = this.f12468b;
        if (maaPrinterManager == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager.a(id.anteraja.printer.b.a.b());
        ArrayList<String> arrayList = new ArrayList<>();
        LabelResponse labelResponseA = this.h.a();
        if (labelResponseA != null) {
            String clientName = kotlin.jvm.internal.j.a((Object) labelResponseA.getOrderSource(), (Object) "CORE") ? labelResponseA.getClientName() : labelResponseA.getOrderSource();
            String str = BuildConfig.FLAVOR;
            if (z) {
                kotlin.jvm.internal.j.a((Object) labelResponseA, "dataLabel");
                DropoffTask dropoffTask = this.f;
                arrayList.addAll(new MaaTemplateManager(labelResponseA, (dropoffTask == null || (taskCode2 = dropoffTask.getTaskCode()) == null) ? BuildConfig.FLAVOR : taskCode2, clientName, null, 8, null).a());
            }
            if (z2) {
                Double dValueOf = labelResponseA.getPackingPrice() == null ? Double.valueOf(0.0d) : labelResponseA.getPackingPrice();
                Double dValueOf2 = labelResponseA.getInsurancePrice() == null ? Double.valueOf(0.0d) : labelResponseA.getInsurancePrice();
                double deliveryPrice = labelResponseA.getDeliveryPrice();
                if (dValueOf == null) {
                    kotlin.jvm.internal.j.a();
                }
                double dDoubleValue = deliveryPrice + dValueOf.doubleValue();
                if (dValueOf2 == null) {
                    kotlin.jvm.internal.j.a();
                }
                double dDoubleValue2 = dDoubleValue + dValueOf2.doubleValue();
                kotlin.jvm.internal.j.a((Object) labelResponseA, "dataLabel");
                DropoffTask dropoffTask2 = this.f;
                if (dropoffTask2 != null && (taskCode = dropoffTask2.getTaskCode()) != null) {
                    str = taskCode;
                }
                arrayList.addAll(new MaaTemplateManager(labelResponseA, str, clientName, Integer.valueOf((int) dDoubleValue2)).b());
            }
        }
        MaaPrinterManager maaPrinterManager2 = this.f12468b;
        if (maaPrinterManager2 == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager2.a(arrayList);
    }

    public final void a(OnPrintingListener onPrintingListener) {
        kotlin.jvm.internal.j.c(onPrintingListener, "listener");
        MaaPrinterManager maaPrinterManager = this.f12468b;
        if (maaPrinterManager == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager.a(onPrintingListener);
    }

    public final void q() {
        MaaPrinterManager maaPrinterManager = this.f12468b;
        if (maaPrinterManager == null) {
            kotlin.jvm.internal.j.b("printerManager");
        }
        maaPrinterManager.a();
    }

    public final void c(String str) {
        String agentStaffId;
        kotlin.jvm.internal.j.c(str, "waybill");
        HashMap map = new HashMap();
        MaaUser maaUserA = this.e.a();
        if (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) {
            agentStaffId = BuildConfig.FLAVOR;
        }
        map.put("maa-agentstaffid", agentStaffId);
        MaaDropoffApi maaDropoffApi = this.f12467a;
        if (maaDropoffApi == null) {
            kotlin.jvm.internal.j.b("orderApi");
        }
        this.f12469d = maaDropoffApi.c(str, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new f(), new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/DeliverySummaryRespBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements io.b.d.d<DeliverySummaryRespBody> {
        f() {
        }

        @Override // io.b.d.d
        public final void a(DeliverySummaryRespBody deliverySummaryRespBody) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) deliverySummaryRespBody, "it");
            printViewModel.a(deliverySummaryRespBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements io.b.d.d<Throwable> {
        g() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            printViewModel.d(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(DeliverySummaryRespBody deliverySummaryRespBody) {
        if (kotlin.jvm.internal.j.a((Object) deliverySummaryRespBody.getInfo(), (Object) "OK")) {
            this.r.b(deliverySummaryRespBody.getContent());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.q;
        String str = strA;
        if ((str == null || str.length() == 0) && (strA = th.getMessage()) == null) {
            strA = "Gagal mengambil data summary";
        }
        wVar.b(strA);
    }

    public final void b(String str, String str2) {
        kotlin.jvm.internal.j.c(str, "waybill");
        kotlin.jvm.internal.j.c(str2, "email");
        if (kotlin.jvm.internal.j.a((Object) this.l.a(), (Object) false)) {
            this.l.b(true);
            HashMap map = new HashMap();
            PodEmailReqBody podEmailReqBody = new PodEmailReqBody(str2, str);
            MaaDropoffApi maaDropoffApi = this.f12467a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("orderApi");
            }
            this.f12469d = maaDropoffApi.a(podEmailReqBody, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new l(), new m());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lokhttp3/ResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements io.b.d.d<ResponseBody> {
        l() {
        }

        @Override // io.b.d.d
        public final void a(ResponseBody responseBody) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) responseBody, "it");
            printViewModel.a(responseBody);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$m */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements io.b.d.d<Throwable> {
        m() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "it");
            printViewModel.e(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(ResponseBody responseBody) {
        this.l.b(false);
        this.m.b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e(Throwable th) {
        String strA = n.a(th);
        w<String> wVar = this.q;
        String str = strA;
        if ((str == null || str.length() == 0) && (strA = th.getMessage()) == null) {
            strA = "Gagal mengirim email";
        }
        wVar.b(strA);
        this.l.b(false);
    }

    public final void a(Context context) {
        String agentStaffId;
        kotlin.jvm.internal.j.c(context, "context");
        if (kotlin.jvm.internal.j.a((Object) this.n.a(), (Object) false)) {
            this.n.b(true);
            DropoffTask dropoffTask = this.f;
            String waybillNo = dropoffTask != null ? dropoffTask.getWaybillNo() : null;
            Log.d("PrintViewModel", "Starting download for waybill: " + waybillNo);
            String str = waybillNo;
            if (str == null || str.length() == 0) {
                Log.e("PrintViewModel", "Waybill number is null or empty");
                this.q.b("Waybill number tidak tersedia");
                this.n.b(false);
                return;
            }
            HashMap map = new HashMap();
            MaaUser maaUserA = this.e.a();
            if (maaUserA == null || (agentStaffId = maaUserA.getAgentStaffId()) == null) {
                agentStaffId = BuildConfig.FLAVOR;
            }
            map.put("maa-agentstaffid", agentStaffId);
            Log.d("PrintViewModel", "Calling API with waybill: " + waybillNo);
            MaaDropoffApi maaDropoffApi = this.f12467a;
            if (maaDropoffApi == null) {
                kotlin.jvm.internal.j.b("orderApi");
            }
            this.f12469d = maaDropoffApi.d(waybillNo, map).a(io.b.a.b.a.a()).b(io.b.h.a.a()).a(new b(context), new c());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "response", "Lokhttp3/ResponseBody;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements io.b.d.d<ResponseBody> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f12471b;

        b(Context context) {
            this.f12471b = context;
        }

        @Override // io.b.d.d
        public final void a(ResponseBody responseBody) {
            Log.d("PrintViewModel", "API response received, content length: " + responseBody.getF17911c());
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) responseBody, "response");
            printViewModel.a(responseBody, this.f12471b);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.f.da$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "throwable", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements io.b.d.d<Throwable> {
        c() {
        }

        @Override // io.b.d.d
        public final void a(Throwable th) {
            Log.e("PrintViewModel", "API call failed", th);
            PrintViewModel printViewModel = PrintViewModel.this;
            kotlin.jvm.internal.j.a((Object) th, "throwable");
            printViewModel.f(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r15v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r18v0, types: [id.anteraja.maa.agent.f.da] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v30, types: [android.content.ContentResolver] */
    /* JADX WARN: Type inference failed for: r1v40, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v26, types: [java.lang.StringBuilder] */
    public final void a(ResponseBody responseBody, Context context) {
        ?? externalStoragePublicDirectory;
        String waybillNo;
        Throwable th;
        FileOutputStream fileOutputStream;
        ?? r17;
        InputStream inputStream;
        InputStream inputStream2;
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("POD_");
            DropoffTask dropoffTask = this.f;
            if (dropoffTask == null || (waybillNo = dropoffTask.getWaybillNo()) == null) {
                waybillNo = "report";
            }
            sb.append(waybillNo);
            sb.append('_');
            sb.append(System.currentTimeMillis());
            sb.append(".pdf");
            String string = sb.toString();
            long f17911c = responseBody.getF17911c();
            Log.d("PrintViewModel", "Saving PDF to: " + string + ", size: " + f17911c + " bytes");
            a(context, string, 0, true);
            if (Build.VERSION.SDK_INT >= 29) {
                ?? contentResolver = context.getContentResolver();
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", string);
                contentValues.put("mime_type", "application/pdf");
                contentValues.put("relative_path", Environment.DIRECTORY_DOWNLOADS);
                ?? Insert = contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                Log.d("PrintViewModel", "MediaStore URI: " + Insert);
                if (Insert != 0) {
                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(Insert);
                    if (outputStreamOpenOutputStream != null) {
                        OutputStream outputStream = outputStreamOpenOutputStream;
                        Throwable th2 = (Throwable) null;
                        try {
                            try {
                                OutputStream outputStream2 = outputStream;
                                InputStream inputStreamE = responseBody.e();
                                Throwable th3 = (Throwable) null;
                                try {
                                    inputStream2 = inputStreamE;
                                    kotlin.jvm.internal.j.a((Object) outputStream2, "outputStream");
                                    inputStream = inputStreamE;
                                    r17 = Insert;
                                    Insert = outputStream;
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream = inputStreamE;
                                    Insert = outputStream;
                                }
                                try {
                                    long jA = a(inputStream2, outputStream2, f17911c, context, string);
                                    kotlin.io.b.a(inputStream, th3);
                                    Long.valueOf(jA);
                                    kotlin.io.b.a(Insert, th2);
                                } catch (Throwable th5) {
                                    th = th5;
                                    try {
                                        throw th;
                                    } finally {
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                Insert = outputStream;
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            throw th;
                        }
                    } else {
                        r17 = Insert;
                    }
                    this.n.b(false);
                    this.o.b(true);
                    this.p.b("PDF berhasil diunduh: " + string);
                    Log.d("PrintViewModel", "Download completed successfully");
                    a(context, string, r17);
                    return;
                }
                PrintViewModel printViewModel = (PrintViewModel) this;
                Log.e("PrintViewModel", "Failed to insert into MediaStore");
                printViewModel.n.b(false);
                printViewModel.q.b("Gagal membuat file PDF");
                return;
            }
            externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
            if (!externalStoragePublicDirectory.exists()) {
                externalStoragePublicDirectory.mkdirs();
            }
            try {
                File file = new File((File) externalStoragePublicDirectory, string);
                Log.d("PrintViewModel", "Saving to file: " + file.getAbsolutePath());
                InputStream inputStreamE2 = responseBody.e();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                InputStream inputStream3 = inputStreamE2;
                Throwable th8 = (Throwable) null;
                try {
                    FileOutputStream fileOutputStream3 = fileOutputStream2;
                    Throwable th9 = (Throwable) null;
                    try {
                        fileOutputStream = fileOutputStream3;
                    } catch (Throwable th10) {
                        th = th10;
                        externalStoragePublicDirectory = "PrintViewModel";
                        fileOutputStream = fileOutputStream3;
                    }
                    try {
                        a(inputStream3, fileOutputStream2, f17911c, context, string);
                        try {
                            kotlin.io.b.a(fileOutputStream, th9);
                            try {
                                kotlin.io.b.a(inputStream3, th8);
                                this.n.b(false);
                                this.o.b(true);
                                this.p.b("PDF berhasil diunduh: " + file.getAbsolutePath());
                                Log.d("PrintViewModel", "Download completed successfully");
                                a(context, string, file);
                                return;
                            } catch (Exception e2) {
                                e = e2;
                                externalStoragePublicDirectory = "PrintViewModel";
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            externalStoragePublicDirectory = "PrintViewModel";
                            th = th;
                            try {
                                throw th;
                            } catch (Throwable th12) {
                                kotlin.io.b.a(inputStream3, th);
                                throw th12;
                            }
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        externalStoragePublicDirectory = "PrintViewModel";
                        Throwable th14 = th;
                        try {
                            throw th14;
                        } catch (Throwable th15) {
                            try {
                                kotlin.io.b.a(fileOutputStream, th14);
                                throw th15;
                            } catch (Throwable th16) {
                                th = th16;
                                th = th;
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th17) {
                    th = th17;
                    externalStoragePublicDirectory = "PrintViewModel";
                }
            } catch (Exception e3) {
                e = e3;
            }
        } catch (Exception e4) {
            e = e4;
            externalStoragePublicDirectory = "PrintViewModel";
        }
        Log.e(externalStoragePublicDirectory, "Failed to save PDF", e);
        this.n.b(false);
        this.q.b("Gagal menyimpan PDF: " + e.getMessage());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(Throwable th) {
        Log.e("PrintViewModel", "Download failed: " + th.getMessage(), th);
        String strA = n.a(th);
        w<String> wVar = this.q;
        String str = strA;
        if ((str == null || str.length() == 0) && (strA = th.getMessage()) == null) {
            strA = "Gagal mengunduh PDF";
        }
        wVar.b(strA);
        this.n.b(false);
    }

    private final void b(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("pdf_download_channel", "PDF Download", 3);
            notificationChannel.setDescription("Notifications for PDF downloads");
            Object systemService = context.getSystemService("notification");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
            }
            ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
        }
    }

    private final void a(Context context, String str, File file) {
        b(context);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(FileProvider.a(context, context.getPackageName() + ".provider", file), "application/pdf");
        intent.setFlags(1);
        Notification notificationB = new k.e(context, "pdf_download_channel").a(a.C0247a.f16452c).a((CharSequence) "PDF Berhasil Diunduh").b("Klik untuk membuka " + str).d(0).a(PendingIntent.getActivity(context, 0, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728)).c(true).b();
        Object systemService = context.getSystemService("notification");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        ((NotificationManager) systemService).notify(1001, notificationB);
    }

    private final void a(Context context, String str, Uri uri) {
        b(context);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setDataAndType(uri, "application/pdf");
        intent.setFlags(1);
        Notification notificationB = new k.e(context, "pdf_download_channel").a(a.C0247a.f16452c).a((CharSequence) "PDF Berhasil Diunduh").b("Klik untuk membuka " + str).d(0).a(PendingIntent.getActivity(context, 0, intent, Build.VERSION.SDK_INT >= 23 ? 201326592 : 134217728)).c(true).b();
        Object systemService = context.getSystemService("notification");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        ((NotificationManager) systemService).notify(1001, notificationB);
    }

    static /* synthetic */ void a(PrintViewModel printViewModel, Context context, String str, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = false;
        }
        printViewModel.a(context, str, i2, z);
    }

    private final void a(Context context, String str, int i2, boolean z) {
        b(context);
        Notification notificationB = new k.e(context, "pdf_download_channel").a(a.C0247a.f16452c).a((CharSequence) "Mengunduh PDF").b(str + " - " + i2 + '%').d(-1).b(true).a(100, i2, z).b();
        Object systemService = context.getSystemService("notification");
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
        }
        ((NotificationManager) systemService).notify(1001, notificationB);
    }

    private final long a(InputStream inputStream, FileOutputStream fileOutputStream, long j2, Context context, String str) throws IOException {
        byte[] bArr = new byte[8192];
        s.b bVar = new s.b();
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            bVar.f17399a = i2;
            if (i2 == -1) {
                return j4;
            }
            fileOutputStream.write(bArr, 0, bVar.f17399a);
            j4 += (long) bVar.f17399a;
            int i3 = j2 > j3 ? (int) ((((long) 100) * j4) / j2) : 0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j6 = i3;
            if (j6 > j5 && (j6 - j5 >= 5 || jCurrentTimeMillis - j5 >= com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS)) {
                a(this, context, str, i3, false, 8, null);
                j5 = j6;
            }
            j3 = 0;
        }
    }

    private final long a(InputStream inputStream, OutputStream outputStream, long j2, Context context, String str) throws IOException {
        byte[] bArr = new byte[8192];
        s.b bVar = new s.b();
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            int i2 = inputStream.read(bArr);
            bVar.f17399a = i2;
            if (i2 == -1) {
                return j4;
            }
            outputStream.write(bArr, 0, bVar.f17399a);
            j4 += (long) bVar.f17399a;
            int i3 = j2 > j3 ? (int) ((((long) 100) * j4) / j2) : 0;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j6 = i3;
            if (j6 > j5 && (j6 - j5 >= 5 || jCurrentTimeMillis - j5 >= com.a.a.a.k.DEFAULT_IMAGE_TIMEOUT_MS)) {
                a(this, context, str, i3, false, 8, null);
                j5 = j6;
            }
            j3 = 0;
        }
    }
}
