package id.anteraja.maa.agent.di;

import a.b.d;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.di.MaaAgentComponent;
import id.anteraja.maa.agent.network.BackendService;
import id.anteraja.maa.agent.network.BusinessApi;
import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.network.DeliveryApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaCasApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaFileGwApi;
import id.anteraja.maa.agent.network.MaaGatewayApi;
import id.anteraja.maa.agent.network.MaaHistoryApi;
import id.anteraja.maa.agent.network.MaaPaymentApi;
import id.anteraja.maa.agent.network.MaaRemarksApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.agent.viewmodel.BizaScanViewModel;
import id.anteraja.maa.agent.viewmodel.CashOpnameViewModel;
import id.anteraja.maa.agent.viewmodel.ClaimBulkyViewModel;
import id.anteraja.maa.agent.viewmodel.CommissionViewModel;
import id.anteraja.maa.agent.viewmodel.CreateOrderViewModel;
import id.anteraja.maa.agent.viewmodel.DeliveryClaimViewModel;
import id.anteraja.maa.agent.viewmodel.DeliveryMonitorViewModel;
import id.anteraja.maa.agent.viewmodel.DeliveryViewModel;
import id.anteraja.maa.agent.viewmodel.DetailsOutletViewModel;
import id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel;
import id.anteraja.maa.agent.viewmodel.ItemDetailViewModel;
import id.anteraja.maa.agent.viewmodel.MaaAddAddressBookViewModel;
import id.anteraja.maa.agent.viewmodel.MaaAddressBookViewModel;
import id.anteraja.maa.agent.viewmodel.MaaBuktiSetorCashViewModel;
import id.anteraja.maa.agent.viewmodel.MaaChangePasswordViewModel;
import id.anteraja.maa.agent.viewmodel.MaaCommisionViewModel;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.agent.viewmodel.MaaDocumentListViewModel;
import id.anteraja.maa.agent.viewmodel.MaaDropoffActivityViewModel;
import id.anteraja.maa.agent.viewmodel.MaaDropoffCariViewModel;
import id.anteraja.maa.agent.viewmodel.MaaDropoffInformasiOrderViewModel;
import id.anteraja.maa.agent.viewmodel.MaaDropoffScanViewModel;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.agent.viewmodel.MaaEditOrderViewModel;
import id.anteraja.maa.agent.viewmodel.MaaHistoryViewModel;
import id.anteraja.maa.agent.viewmodel.MaaLoginViewModel;
import id.anteraja.maa.agent.viewmodel.MaaMultiScanViewModel;
import id.anteraja.maa.agent.viewmodel.MaaOtpViewModel;
import id.anteraja.maa.agent.viewmodel.MaaPartnerViewModel;
import id.anteraja.maa.agent.viewmodel.MaaPaymentRevampViewModel;
import id.anteraja.maa.agent.viewmodel.MaaPaymentWebViewModel;
import id.anteraja.maa.agent.viewmodel.MaaPrinterScanViewModel;
import id.anteraja.maa.agent.viewmodel.MaaPrinterSettingViewModel;
import id.anteraja.maa.agent.viewmodel.MaaProfileRsaViewModel;
import id.anteraja.maa.agent.viewmodel.MaaPromoCodeListViewModel;
import id.anteraja.maa.agent.viewmodel.MaaRatingViewModel;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import id.anteraja.maa.agent.viewmodel.MaaRequestOtpViewModel;
import id.anteraja.maa.agent.viewmodel.MaaResetPasswordViewModel;
import id.anteraja.maa.agent.viewmodel.MaaSakuajaCashflowViewModel;
import id.anteraja.maa.agent.viewmodel.MaaSerahInfoViewModel;
import id.anteraja.maa.agent.viewmodel.MaaSerahViewModel;
import id.anteraja.maa.agent.viewmodel.MaaSetorCashViewModel;
import id.anteraja.maa.agent.viewmodel.MaaSubmissionListViewModel;
import id.anteraja.maa.agent.viewmodel.MaaTambahPengajuanViewModel;
import id.anteraja.maa.agent.viewmodel.MaaTaskListViewModel;
import id.anteraja.maa.agent.viewmodel.MaaTrackingViewModel;
import id.anteraja.maa.agent.viewmodel.MaaTutupTokoFormViewModel;
import id.anteraja.maa.agent.viewmodel.PaymentClaimViewModel;
import id.anteraja.maa.agent.viewmodel.PaymentMethodViewModel;
import id.anteraja.maa.agent.viewmodel.PaymentSetupViewModel;
import id.anteraja.maa.agent.viewmodel.PaymentViewModel;
import id.anteraja.maa.agent.viewmodel.PrintViewModel;
import id.anteraja.maa.agent.viewmodel.ScanClaimBulkyViewModel;
import id.anteraja.maa.agent.viewmodel.SenderRecipientViewModel;
import id.anteraja.maa.agent.viewmodel.SerahPickupViewModel;
import id.anteraja.maa.agent.viewmodel.ServiceTypeViewModel;
import id.anteraja.maa.agent.viewmodel.SudahSerahViewModel;
import id.anteraja.maa.agent.viewmodel.TasklistPaymentViewModel;
import id.anteraja.maa.agent.viewmodel.TasklistViewModel;
import id.anteraja.maa.agent.viewmodel.TitipPickupViewModel;
import id.anteraja.maa.agent.viewmodel.TransactionReportViewModel;
import id.anteraja.maa.agent.viewmodel.ab;
import id.anteraja.maa.agent.viewmodel.ad;
import id.anteraja.maa.agent.viewmodel.af;
import id.anteraja.maa.agent.viewmodel.ah;
import id.anteraja.maa.agent.viewmodel.ak;
import id.anteraja.maa.agent.viewmodel.am;
import id.anteraja.maa.agent.viewmodel.ao;
import id.anteraja.maa.agent.viewmodel.aq;
import id.anteraja.maa.agent.viewmodel.at;
import id.anteraja.maa.agent.viewmodel.av;
import id.anteraja.maa.agent.viewmodel.ax;
import id.anteraja.maa.agent.viewmodel.b;
import id.anteraja.maa.agent.viewmodel.ba;
import id.anteraja.maa.agent.viewmodel.bc;
import id.anteraja.maa.agent.viewmodel.be;
import id.anteraja.maa.agent.viewmodel.bg;
import id.anteraja.maa.agent.viewmodel.bi;
import id.anteraja.maa.agent.viewmodel.bk;
import id.anteraja.maa.agent.viewmodel.bp;
import id.anteraja.maa.agent.viewmodel.br;
import id.anteraja.maa.agent.viewmodel.bt;
import id.anteraja.maa.agent.viewmodel.bv;
import id.anteraja.maa.agent.viewmodel.bx;
import id.anteraja.maa.agent.viewmodel.bz;
import id.anteraja.maa.agent.viewmodel.cb;
import id.anteraja.maa.agent.viewmodel.cd;
import id.anteraja.maa.agent.viewmodel.cf;
import id.anteraja.maa.agent.viewmodel.ch;
import id.anteraja.maa.agent.viewmodel.ck;
import id.anteraja.maa.agent.viewmodel.cm;
import id.anteraja.maa.agent.viewmodel.co;
import id.anteraja.maa.agent.viewmodel.cq;
import id.anteraja.maa.agent.viewmodel.cs;
import id.anteraja.maa.agent.viewmodel.cu;
import id.anteraja.maa.agent.viewmodel.cw;
import id.anteraja.maa.agent.viewmodel.cz;
import id.anteraja.maa.agent.viewmodel.db;
import id.anteraja.maa.agent.viewmodel.dd;
import id.anteraja.maa.agent.viewmodel.df;
import id.anteraja.maa.agent.viewmodel.dh;
import id.anteraja.maa.agent.viewmodel.dj;
import id.anteraja.maa.agent.viewmodel.dl;
import id.anteraja.maa.agent.viewmodel.dn;
import id.anteraja.maa.agent.viewmodel.dp;
import id.anteraja.maa.agent.viewmodel.dr;
import id.anteraja.maa.agent.viewmodel.dt;
import id.anteraja.maa.agent.viewmodel.f;
import id.anteraja.maa.agent.viewmodel.h;
import id.anteraja.maa.agent.viewmodel.j;
import id.anteraja.maa.agent.viewmodel.l;
import id.anteraja.maa.agent.viewmodel.n;
import id.anteraja.maa.agent.viewmodel.q;
import id.anteraja.maa.agent.viewmodel.s;
import id.anteraja.maa.agent.viewmodel.u;
import id.anteraja.maa.agent.viewmodel.x;
import id.anteraja.maa.agent.viewmodel.z;
import id.anteraja.printer.MaaPrinterManager;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements MaaAgentComponent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private javax.a.a<String> f12046a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private javax.a.a<BackendService> f12047b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaAgentModule f12048c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private javax.a.a<MaaPrinterManager> f12049d;

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaPaymentWebViewModel maaPaymentWebViewModel) {
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaPrinterScanViewModel maaPrinterScanViewModel) {
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaPrinterSettingViewModel maaPrinterSettingViewModel) {
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(PaymentSetupViewModel paymentSetupViewModel) {
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(ItemDetailViewModel itemDetailViewModel) {
    }

    private a(C0238a c0238a) {
        a(c0238a);
    }

    public static MaaAgentComponent.a a() {
        return new C0238a();
    }

    private void a(C0238a c0238a) {
        this.f12046a = f.a(c0238a.f12050a);
        this.f12047b = a.b.a.a(d.a(c0238a.f12050a, this.f12046a));
        this.f12048c = c0238a.f12050a;
        this.f12049d = a.b.a.a(e.a(c0238a.f12050a));
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaLoginViewModel maaLoginViewModel) {
        b(maaLoginViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaRequestOtpViewModel maaRequestOtpViewModel) {
        b(maaRequestOtpViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaOtpViewModel maaOtpViewModel) {
        b(maaOtpViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaResetPasswordViewModel maaResetPasswordViewModel) {
        b(maaResetPasswordViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaChangePasswordViewModel maaChangePasswordViewModel) {
        b(maaChangePasswordViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        b(maaCreateOrderViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(CreateOrderViewModel createOrderViewModel) {
        b(createOrderViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(SenderRecipientViewModel senderRecipientViewModel) {
        b(senderRecipientViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaEditOrderViewModel maaEditOrderViewModel) {
        b(maaEditOrderViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaDropoffCariViewModel maaDropoffCariViewModel) {
        b(maaDropoffCariViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(DropoffClaimViewModel dropoffClaimViewModel) {
        b(dropoffClaimViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaDropoffInformasiOrderViewModel maaDropoffInformasiOrderViewModel) {
        b(maaDropoffInformasiOrderViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaTaskListViewModel maaTaskListViewModel) {
        b(maaTaskListViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel) {
        b(maaDropoffViewAndEditViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaDropoffScanViewModel maaDropoffScanViewModel) {
        b(maaDropoffScanViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(BizaScanViewModel bizaScanViewModel) {
        b(bizaScanViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaHistoryViewModel maaHistoryViewModel) {
        b(maaHistoryViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaSerahViewModel maaSerahViewModel) {
        b(maaSerahViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaRemarksViewModel maaRemarksViewModel) {
        b(maaRemarksViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaSerahInfoViewModel maaSerahInfoViewModel) {
        b(maaSerahInfoViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaMultiScanViewModel maaMultiScanViewModel) {
        b(maaMultiScanViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaCommisionViewModel maaCommisionViewModel) {
        b(maaCommisionViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaPartnerViewModel maaPartnerViewModel) {
        b(maaPartnerViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaSubmissionListViewModel maaSubmissionListViewModel) {
        b(maaSubmissionListViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaTutupTokoFormViewModel maaTutupTokoFormViewModel) {
        b(maaTutupTokoFormViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaPromoCodeListViewModel maaPromoCodeListViewModel) {
        b(maaPromoCodeListViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaDropoffActivityViewModel maaDropoffActivityViewModel) {
        b(maaDropoffActivityViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaTrackingViewModel maaTrackingViewModel) {
        b(maaTrackingViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel) {
        b(maaSakuajaCashflowViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaSetorCashViewModel maaSetorCashViewModel) {
        b(maaSetorCashViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel) {
        b(maaBuktiSetorCashViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaRatingViewModel maaRatingViewModel) {
        b(maaRatingViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaPaymentRevampViewModel maaPaymentRevampViewModel) {
        b(maaPaymentRevampViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaTambahPengajuanViewModel maaTambahPengajuanViewModel) {
        b(maaTambahPengajuanViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaDocumentListViewModel maaDocumentListViewModel) {
        b(maaDocumentListViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaAddAddressBookViewModel maaAddAddressBookViewModel) {
        b(maaAddAddressBookViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaAddressBookViewModel maaAddressBookViewModel) {
        b(maaAddressBookViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(MaaProfileRsaViewModel maaProfileRsaViewModel) {
        b(maaProfileRsaViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(CashOpnameViewModel cashOpnameViewModel) {
        b(cashOpnameViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(ClaimBulkyViewModel claimBulkyViewModel) {
        b(claimBulkyViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(ScanClaimBulkyViewModel scanClaimBulkyViewModel) {
        b(scanClaimBulkyViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(TitipPickupViewModel titipPickupViewModel) {
        b(titipPickupViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(SerahPickupViewModel serahPickupViewModel) {
        b(serahPickupViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(TasklistViewModel tasklistViewModel) {
        b(tasklistViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(SudahSerahViewModel sudahSerahViewModel) {
        b(sudahSerahViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(ServiceTypeViewModel serviceTypeViewModel) {
        b(serviceTypeViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(PaymentMethodViewModel paymentMethodViewModel) {
        b(paymentMethodViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(PaymentViewModel paymentViewModel) {
        b(paymentViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(PaymentClaimViewModel paymentClaimViewModel) {
        b(paymentClaimViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(DetailsOutletViewModel detailsOutletViewModel) {
        b(detailsOutletViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(CommissionViewModel commissionViewModel) {
        b(commissionViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(PrintViewModel printViewModel) {
        b(printViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(TasklistPaymentViewModel tasklistPaymentViewModel) {
        b(tasklistPaymentViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(TransactionReportViewModel transactionReportViewModel) {
        b(transactionReportViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(DeliveryClaimViewModel deliveryClaimViewModel) {
        b(deliveryClaimViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(DeliveryMonitorViewModel deliveryMonitorViewModel) {
        b(deliveryMonitorViewModel);
    }

    @Override // id.anteraja.maa.agent.di.MaaAgentComponent
    public void a(DeliveryViewModel deliveryViewModel) {
        b(deliveryViewModel);
    }

    private MaaLoginViewModel b(MaaLoginViewModel maaLoginViewModel) {
        bc.a(maaLoginViewModel, this.f12047b.d());
        bc.a(maaLoginViewModel, (MaaCasApi) d.a(this.f12048c.j(), "Cannot return null from a non-@Nullable @Provides method"));
        bc.a(maaLoginViewModel, (MaaGatewayApi) d.a(this.f12048c.k(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaLoginViewModel;
    }

    private MaaRequestOtpViewModel b(MaaRequestOtpViewModel maaRequestOtpViewModel) {
        bx.a(maaRequestOtpViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaRequestOtpViewModel;
    }

    private MaaOtpViewModel b(MaaOtpViewModel maaOtpViewModel) {
        bg.a(maaOtpViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaOtpViewModel;
    }

    private MaaResetPasswordViewModel b(MaaResetPasswordViewModel maaResetPasswordViewModel) {
        bz.a(maaResetPasswordViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaResetPasswordViewModel;
    }

    private MaaChangePasswordViewModel b(MaaChangePasswordViewModel maaChangePasswordViewModel) {
        ad.a(maaChangePasswordViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaChangePasswordViewModel;
    }

    private MaaCreateOrderViewModel b(MaaCreateOrderViewModel maaCreateOrderViewModel) {
        ah.a(maaCreateOrderViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        ah.a(maaCreateOrderViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaCreateOrderViewModel;
    }

    private CreateOrderViewModel b(CreateOrderViewModel createOrderViewModel) {
        j.a(createOrderViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return createOrderViewModel;
    }

    private SenderRecipientViewModel b(SenderRecipientViewModel senderRecipientViewModel) {
        df.a(senderRecipientViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return senderRecipientViewModel;
    }

    private MaaEditOrderViewModel b(MaaEditOrderViewModel maaEditOrderViewModel) {
        ax.a(maaEditOrderViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        ax.a(maaEditOrderViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaEditOrderViewModel;
    }

    private MaaDropoffCariViewModel b(MaaDropoffCariViewModel maaDropoffCariViewModel) {
        ao.a(maaDropoffCariViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaDropoffCariViewModel;
    }

    private DropoffClaimViewModel b(DropoffClaimViewModel dropoffClaimViewModel) {
        u.a(dropoffClaimViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        u.a(dropoffClaimViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return dropoffClaimViewModel;
    }

    private MaaDropoffInformasiOrderViewModel b(MaaDropoffInformasiOrderViewModel maaDropoffInformasiOrderViewModel) {
        aq.a(maaDropoffInformasiOrderViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        aq.a(maaDropoffInformasiOrderViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaDropoffInformasiOrderViewModel;
    }

    private MaaTaskListViewModel b(MaaTaskListViewModel maaTaskListViewModel) {
        co.a(maaTaskListViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        co.a(maaTaskListViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaTaskListViewModel;
    }

    private MaaDropoffViewAndEditViewModel b(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel) {
        av.a(maaDropoffViewAndEditViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        av.a(maaDropoffViewAndEditViewModel, this.f12049d.d());
        return maaDropoffViewAndEditViewModel;
    }

    private MaaDropoffScanViewModel b(MaaDropoffScanViewModel maaDropoffScanViewModel) {
        at.a(maaDropoffScanViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        at.a(maaDropoffScanViewModel, this.f12049d.d());
        return maaDropoffScanViewModel;
    }

    private BizaScanViewModel b(BizaScanViewModel bizaScanViewModel) {
        b.a(bizaScanViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return bizaScanViewModel;
    }

    private MaaHistoryViewModel b(MaaHistoryViewModel maaHistoryViewModel) {
        ba.a(maaHistoryViewModel, (MaaHistoryApi) d.a(this.f12048c.d(), "Cannot return null from a non-@Nullable @Provides method"));
        ba.a(maaHistoryViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaHistoryViewModel;
    }

    private MaaSerahViewModel b(MaaSerahViewModel maaSerahViewModel) {
        cf.a(maaSerahViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaSerahViewModel;
    }

    private MaaRemarksViewModel b(MaaRemarksViewModel maaRemarksViewModel) {
        bv.a(maaRemarksViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        bv.a(maaRemarksViewModel, (MaaRemarksApi) d.a(this.f12048c.e(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaRemarksViewModel;
    }

    private MaaSerahInfoViewModel b(MaaSerahInfoViewModel maaSerahInfoViewModel) {
        cd.a(maaSerahInfoViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        cd.a(maaSerahInfoViewModel, this.f12049d.d());
        return maaSerahInfoViewModel;
    }

    private MaaMultiScanViewModel b(MaaMultiScanViewModel maaMultiScanViewModel) {
        be.a(maaMultiScanViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaMultiScanViewModel;
    }

    private MaaCommisionViewModel b(MaaCommisionViewModel maaCommisionViewModel) {
        af.a(maaCommisionViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        af.a(maaCommisionViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaCommisionViewModel;
    }

    private MaaPartnerViewModel b(MaaPartnerViewModel maaPartnerViewModel) {
        bi.a(maaPartnerViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        bi.a(maaPartnerViewModel, (CommissionApi) d.a(this.f12048c.i(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaPartnerViewModel;
    }

    private MaaSubmissionListViewModel b(MaaSubmissionListViewModel maaSubmissionListViewModel) {
        ck.a(maaSubmissionListViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaSubmissionListViewModel;
    }

    private MaaTutupTokoFormViewModel b(MaaTutupTokoFormViewModel maaTutupTokoFormViewModel) {
        cs.a(maaTutupTokoFormViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaTutupTokoFormViewModel;
    }

    private MaaPromoCodeListViewModel b(MaaPromoCodeListViewModel maaPromoCodeListViewModel) {
        br.a(maaPromoCodeListViewModel, (MaaPaymentApi) d.a(this.f12048c.f(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaPromoCodeListViewModel;
    }

    private MaaDropoffActivityViewModel b(MaaDropoffActivityViewModel maaDropoffActivityViewModel) {
        am.a(maaDropoffActivityViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaDropoffActivityViewModel;
    }

    private MaaTrackingViewModel b(MaaTrackingViewModel maaTrackingViewModel) {
        cq.a(maaTrackingViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaTrackingViewModel;
    }

    private MaaSakuajaCashflowViewModel b(MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel) {
        cb.a(maaSakuajaCashflowViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaSakuajaCashflowViewModel;
    }

    private MaaSetorCashViewModel b(MaaSetorCashViewModel maaSetorCashViewModel) {
        ch.a(maaSetorCashViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaSetorCashViewModel;
    }

    private MaaBuktiSetorCashViewModel b(MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel) {
        ab.a(maaBuktiSetorCashViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaBuktiSetorCashViewModel;
    }

    private MaaRatingViewModel b(MaaRatingViewModel maaRatingViewModel) {
        bt.a(maaRatingViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaRatingViewModel;
    }

    private MaaPaymentRevampViewModel b(MaaPaymentRevampViewModel maaPaymentRevampViewModel) {
        bk.a(maaPaymentRevampViewModel, (MaaPaymentApi) d.a(this.f12048c.f(), "Cannot return null from a non-@Nullable @Provides method"));
        bk.a(maaPaymentRevampViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaPaymentRevampViewModel;
    }

    private MaaTambahPengajuanViewModel b(MaaTambahPengajuanViewModel maaTambahPengajuanViewModel) {
        cm.a(maaTambahPengajuanViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaTambahPengajuanViewModel;
    }

    private MaaDocumentListViewModel b(MaaDocumentListViewModel maaDocumentListViewModel) {
        ak.a(maaDocumentListViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaDocumentListViewModel;
    }

    private MaaAddAddressBookViewModel b(MaaAddAddressBookViewModel maaAddAddressBookViewModel) {
        x.a(maaAddAddressBookViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        x.a(maaAddAddressBookViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaAddAddressBookViewModel;
    }

    private MaaAddressBookViewModel b(MaaAddressBookViewModel maaAddressBookViewModel) {
        z.a(maaAddressBookViewModel, (MaaHistoryApi) d.a(this.f12048c.d(), "Cannot return null from a non-@Nullable @Provides method"));
        z.a(maaAddressBookViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaAddressBookViewModel;
    }

    private MaaProfileRsaViewModel b(MaaProfileRsaViewModel maaProfileRsaViewModel) {
        bp.a(maaProfileRsaViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaProfileRsaViewModel;
    }

    private CashOpnameViewModel b(CashOpnameViewModel cashOpnameViewModel) {
        id.anteraja.maa.agent.viewmodel.d.a(cashOpnameViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return cashOpnameViewModel;
    }

    private ClaimBulkyViewModel b(ClaimBulkyViewModel claimBulkyViewModel) {
        f.a(claimBulkyViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return claimBulkyViewModel;
    }

    private ScanClaimBulkyViewModel b(ScanClaimBulkyViewModel scanClaimBulkyViewModel) {
        dd.a(scanClaimBulkyViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return scanClaimBulkyViewModel;
    }

    private TitipPickupViewModel b(TitipPickupViewModel titipPickupViewModel) {
        dr.a(titipPickupViewModel, (BusinessApi) d.a(this.f12048c.h(), "Cannot return null from a non-@Nullable @Provides method"));
        return titipPickupViewModel;
    }

    private SerahPickupViewModel b(SerahPickupViewModel serahPickupViewModel) {
        dh.a(serahPickupViewModel, (BusinessApi) d.a(this.f12048c.h(), "Cannot return null from a non-@Nullable @Provides method"));
        return serahPickupViewModel;
    }

    private TasklistViewModel b(TasklistViewModel tasklistViewModel) {
        dp.a(tasklistViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        dp.a(tasklistViewModel, (BusinessApi) d.a(this.f12048c.h(), "Cannot return null from a non-@Nullable @Provides method"));
        dp.a(tasklistViewModel, (DeliveryApi) d.a(this.f12048c.b(), "Cannot return null from a non-@Nullable @Provides method"));
        return tasklistViewModel;
    }

    private SudahSerahViewModel b(SudahSerahViewModel sudahSerahViewModel) {
        dl.a(sudahSerahViewModel, (MaaHistoryApi) d.a(this.f12048c.d(), "Cannot return null from a non-@Nullable @Provides method"));
        dl.a(sudahSerahViewModel, (MaaTaskApi) d.a(this.f12048c.g(), "Cannot return null from a non-@Nullable @Provides method"));
        return sudahSerahViewModel;
    }

    private ServiceTypeViewModel b(ServiceTypeViewModel serviceTypeViewModel) {
        dj.a(serviceTypeViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return serviceTypeViewModel;
    }

    private PaymentMethodViewModel b(PaymentMethodViewModel paymentMethodViewModel) {
        cw.a(paymentMethodViewModel, (MaaPaymentApi) d.a(this.f12048c.f(), "Cannot return null from a non-@Nullable @Provides method"));
        cw.a(paymentMethodViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return paymentMethodViewModel;
    }

    private PaymentViewModel b(PaymentViewModel paymentViewModel) {
        cz.a(paymentViewModel, (MaaPaymentApi) d.a(this.f12048c.f(), "Cannot return null from a non-@Nullable @Provides method"));
        return paymentViewModel;
    }

    private PaymentClaimViewModel b(PaymentClaimViewModel paymentClaimViewModel) {
        cu.a(paymentClaimViewModel, (MaaPaymentApi) d.a(this.f12048c.f(), "Cannot return null from a non-@Nullable @Provides method"));
        cu.a(paymentClaimViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        cu.a(paymentClaimViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return paymentClaimViewModel;
    }

    private DetailsOutletViewModel b(DetailsOutletViewModel detailsOutletViewModel) {
        s.a(detailsOutletViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return detailsOutletViewModel;
    }

    private CommissionViewModel b(CommissionViewModel commissionViewModel) {
        h.a(commissionViewModel, (CommissionApi) d.a(this.f12048c.i(), "Cannot return null from a non-@Nullable @Provides method"));
        return commissionViewModel;
    }

    private PrintViewModel b(PrintViewModel printViewModel) {
        db.a(printViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        db.a(printViewModel, this.f12049d.d());
        return printViewModel;
    }

    private TasklistPaymentViewModel b(TasklistPaymentViewModel tasklistPaymentViewModel) {
        dn.a(tasklistPaymentViewModel, (MaaPaymentApi) d.a(this.f12048c.f(), "Cannot return null from a non-@Nullable @Provides method"));
        return tasklistPaymentViewModel;
    }

    private TransactionReportViewModel b(TransactionReportViewModel transactionReportViewModel) {
        dt.a(transactionReportViewModel, (CommissionApi) d.a(this.f12048c.i(), "Cannot return null from a non-@Nullable @Provides method"));
        return transactionReportViewModel;
    }

    private DeliveryClaimViewModel b(DeliveryClaimViewModel deliveryClaimViewModel) {
        l.a(deliveryClaimViewModel, (BusinessApi) d.a(this.f12048c.h(), "Cannot return null from a non-@Nullable @Provides method"));
        return deliveryClaimViewModel;
    }

    private DeliveryMonitorViewModel b(DeliveryMonitorViewModel deliveryMonitorViewModel) {
        n.a(deliveryMonitorViewModel, (BusinessApi) d.a(this.f12048c.h(), "Cannot return null from a non-@Nullable @Provides method"));
        n.a(deliveryMonitorViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return deliveryMonitorViewModel;
    }

    private DeliveryViewModel b(DeliveryViewModel deliveryViewModel) {
        q.a(deliveryViewModel, (MaaAgentApi) d.a(this.f12048c.a(), "Cannot return null from a non-@Nullable @Provides method"));
        q.a(deliveryViewModel, (BusinessApi) d.a(this.f12048c.h(), "Cannot return null from a non-@Nullable @Provides method"));
        q.a(deliveryViewModel, (MaaFileGwApi) d.a(this.f12048c.l(), "Cannot return null from a non-@Nullable @Provides method"));
        q.a(deliveryViewModel, (MaaDropoffApi) d.a(this.f12048c.c(), "Cannot return null from a non-@Nullable @Provides method"));
        return deliveryViewModel;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.c.a$a, reason: collision with other inner class name */
    private static final class C0238a implements MaaAgentComponent.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MaaAgentModule f12050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MaaAgentLib f12051b;

        private C0238a() {
        }

        @Override // id.anteraja.maa.agent.di.MaaAgentComponent.a
        public MaaAgentComponent a() {
            if (this.f12050a == null) {
                throw new IllegalStateException(MaaAgentModule.class.getCanonicalName() + " must be set");
            }
            if (this.f12051b == null) {
                throw new IllegalStateException(MaaAgentLib.class.getCanonicalName() + " must be set");
            }
            return new a(this);
        }

        @Override // id.anteraja.maa.agent.di.MaaAgentComponent.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0238a b(MaaAgentLib maaAgentLib) {
            this.f12051b = (MaaAgentLib) d.a(maaAgentLib);
            return this;
        }

        @Override // id.anteraja.maa.agent.di.MaaAgentComponent.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0238a b(MaaAgentModule maaAgentModule) {
            this.f12050a = (MaaAgentModule) d.a(maaAgentModule);
            return this;
        }
    }
}
