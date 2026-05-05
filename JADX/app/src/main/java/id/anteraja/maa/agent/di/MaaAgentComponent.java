package id.anteraja.maa.agent.di;

import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.app.MaaAgentLib;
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
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.c.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0084\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u007fJ\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0011H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0012\u001a\u00020\u0013H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0015H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u001bH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001c\u001a\u00020\u001dH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001fH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010 \u001a\u00020!H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\"\u001a\u00020#H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010$\u001a\u00020%H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010*\u001a\u00020+H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010,\u001a\u00020-H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00100\u001a\u000201H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00102\u001a\u000203H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00104\u001a\u000205H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00106\u001a\u000207H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u00108\u001a\u000209H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010:\u001a\u00020;H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010<\u001a\u00020=H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010>\u001a\u00020?H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010@\u001a\u00020AH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010B\u001a\u00020CH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010D\u001a\u00020EH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010F\u001a\u00020GH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010H\u001a\u00020IH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010J\u001a\u00020KH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010L\u001a\u00020MH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010N\u001a\u00020OH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010P\u001a\u00020QH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010R\u001a\u00020SH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010T\u001a\u00020UH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010V\u001a\u00020WH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010X\u001a\u00020YH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010Z\u001a\u00020[H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020]H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010^\u001a\u00020_H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010`\u001a\u00020aH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010b\u001a\u00020cH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010d\u001a\u00020eH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010f\u001a\u00020gH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010h\u001a\u00020iH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010j\u001a\u00020kH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010l\u001a\u00020mH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010n\u001a\u00020oH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010p\u001a\u00020qH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010r\u001a\u00020sH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010t\u001a\u00020uH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010v\u001a\u00020wH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010l\u001a\u00020xH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010y\u001a\u00020zH&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010{\u001a\u00020|H&J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010}\u001a\u00020~H&¨\u0006\u0080\u0001"}, d2 = {"Lid/anteraja/maa/agent/di/MaaAgentComponent;", BuildConfig.FLAVOR, "inject", BuildConfig.FLAVOR, "bizaScanViewModel", "Lid/anteraja/maa/agent/viewmodel/BizaScanViewModel;", "cashOpnameViewModel", "Lid/anteraja/maa/agent/viewmodel/CashOpnameViewModel;", "claimBulkyViewModel", "Lid/anteraja/maa/agent/viewmodel/ClaimBulkyViewModel;", "commissionViewModel", "Lid/anteraja/maa/agent/viewmodel/CommissionViewModel;", "createOrderViewModel", "Lid/anteraja/maa/agent/viewmodel/CreateOrderViewModel;", "deliveryClaimViewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryClaimViewModel;", "deliveryMonitorViewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryMonitorViewModel;", "deliveryViewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "detailsOutletViewModel", "Lid/anteraja/maa/agent/viewmodel/DetailsOutletViewModel;", "dropoffClaimViewModel", "Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "itemDetailViewModel", "Lid/anteraja/maa/agent/viewmodel/ItemDetailViewModel;", "maaAddAddressBookViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaAddAddressBookViewModel;", "maaAddressBookViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaAddressBookViewModel;", "buktiSetorCashViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaBuktiSetorCashViewModel;", "changePasswordViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaChangePasswordViewModel;", "commisionViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCommisionViewModel;", "maaCreateOrderViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "maaDocumentListViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDocumentListViewModel;", "dropoffActivity", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffActivityViewModel;", "dropoffCariViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffCariViewModel;", "dropoffInformasiOrderViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffInformasiOrderViewModel;", "dropoffScanViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffScanViewModel;", "dropoffViewAndEditViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "editOrderViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaEditOrderViewModel;", "historyViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaHistoryViewModel;", "loginViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaLoginViewModel;", "multiScanViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaMultiScanViewModel;", "otpViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaOtpViewModel;", "partnerViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPartnerViewModel;", "maaPaymentRevampViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPaymentRevampViewModel;", "paymentWebViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPaymentWebViewModel;", "printerScanViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPrinterScanViewModel;", "printerSettingViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPrinterSettingViewModel;", "profileRsaViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaProfileRsaViewModel;", "promoCodeListViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaPromoCodeListViewModel;", "ratingViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRatingViewModel;", "remarksViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "requestOtpViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRequestOtpViewModel;", "resetPasswordViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaResetPasswordViewModel;", "sakuajaCashflowViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSakuajaCashflowViewModel;", "serahInfoViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSerahInfoViewModel;", "serahViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSerahViewModel;", "setorCashViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSetorCashViewModel;", "submissionListViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSubmissionListViewModel;", "maaTambahPengajuanViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTambahPengajuanViewModel;", "dropoffTaskListViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTaskListViewModel;", "trackingViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTrackingViewModel;", "tutupTokoSubmissionViewModel", "Lid/anteraja/maa/agent/viewmodel/MaaTutupTokoFormViewModel;", "paymentClaimViewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentClaimViewModel;", "paymentMethodViewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentMethodViewModel;", "paymentSetupViewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentSetupViewModel;", "paymentViewModel", "Lid/anteraja/maa/agent/viewmodel/PaymentViewModel;", "printViewModel", "Lid/anteraja/maa/agent/viewmodel/PrintViewModel;", "scanClaimBulkyViewModel", "Lid/anteraja/maa/agent/viewmodel/ScanClaimBulkyViewModel;", "senderRecipientViewModel", "Lid/anteraja/maa/agent/viewmodel/SenderRecipientViewModel;", "serahPickupViewModel", "Lid/anteraja/maa/agent/viewmodel/SerahPickupViewModel;", "serviceTypeViewModel", "Lid/anteraja/maa/agent/viewmodel/ServiceTypeViewModel;", "sudahSerahlistViewModel", "Lid/anteraja/maa/agent/viewmodel/SudahSerahViewModel;", "Lid/anteraja/maa/agent/viewmodel/TasklistPaymentViewModel;", "tasklistViewModel", "Lid/anteraja/maa/agent/viewmodel/TasklistViewModel;", "titipPickupViewModel", "Lid/anteraja/maa/agent/viewmodel/TitipPickupViewModel;", "transactionReportViewModel", "Lid/anteraja/maa/agent/viewmodel/TransactionReportViewModel;", "Builder", "agent_release"}, k = 1, mv = {1, 1, 15})
public interface MaaAgentComponent {

    /* JADX INFO: renamed from: id.anteraja.maa.agent.c.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H'J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lid/anteraja/maa/agent/di/MaaAgentComponent$Builder;", BuildConfig.FLAVOR, "agentLib", "Lid/anteraja/maa/agent/app/MaaAgentLib;", "agentModule", "Lid/anteraja/maa/agent/di/MaaAgentModule;", "build", "Lid/anteraja/maa/agent/di/MaaAgentComponent;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        MaaAgentComponent a();

        a b(MaaAgentLib maaAgentLib);

        a b(MaaAgentModule maaAgentModule);
    }

    void a(BizaScanViewModel bizaScanViewModel);

    void a(MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel);

    void a(MaaChangePasswordViewModel maaChangePasswordViewModel);

    void a(MaaCommisionViewModel maaCommisionViewModel);

    void a(MaaCreateOrderViewModel maaCreateOrderViewModel);

    void a(MaaDocumentListViewModel maaDocumentListViewModel);

    void a(MaaDropoffActivityViewModel maaDropoffActivityViewModel);

    void a(MaaDropoffCariViewModel maaDropoffCariViewModel);

    void a(MaaDropoffInformasiOrderViewModel maaDropoffInformasiOrderViewModel);

    void a(MaaDropoffScanViewModel maaDropoffScanViewModel);

    void a(MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel);

    void a(MaaEditOrderViewModel maaEditOrderViewModel);

    void a(MaaHistoryViewModel maaHistoryViewModel);

    void a(MaaLoginViewModel maaLoginViewModel);

    void a(MaaMultiScanViewModel maaMultiScanViewModel);

    void a(MaaOtpViewModel maaOtpViewModel);

    void a(MaaPartnerViewModel maaPartnerViewModel);

    void a(MaaPaymentRevampViewModel maaPaymentRevampViewModel);

    void a(MaaPaymentWebViewModel maaPaymentWebViewModel);

    void a(MaaPrinterScanViewModel maaPrinterScanViewModel);

    void a(MaaPrinterSettingViewModel maaPrinterSettingViewModel);

    void a(MaaProfileRsaViewModel maaProfileRsaViewModel);

    void a(MaaPromoCodeListViewModel maaPromoCodeListViewModel);

    void a(MaaRatingViewModel maaRatingViewModel);

    void a(MaaRemarksViewModel maaRemarksViewModel);

    void a(MaaRequestOtpViewModel maaRequestOtpViewModel);

    void a(MaaResetPasswordViewModel maaResetPasswordViewModel);

    void a(CashOpnameViewModel cashOpnameViewModel);

    void a(MaaSakuajaCashflowViewModel maaSakuajaCashflowViewModel);

    void a(MaaSerahInfoViewModel maaSerahInfoViewModel);

    void a(MaaSerahViewModel maaSerahViewModel);

    void a(MaaSetorCashViewModel maaSetorCashViewModel);

    void a(MaaSubmissionListViewModel maaSubmissionListViewModel);

    void a(MaaTambahPengajuanViewModel maaTambahPengajuanViewModel);

    void a(MaaTaskListViewModel maaTaskListViewModel);

    void a(MaaTrackingViewModel maaTrackingViewModel);

    void a(MaaTutupTokoFormViewModel maaTutupTokoFormViewModel);

    void a(PaymentClaimViewModel paymentClaimViewModel);

    void a(PaymentMethodViewModel paymentMethodViewModel);

    void a(PaymentSetupViewModel paymentSetupViewModel);

    void a(PaymentViewModel paymentViewModel);

    void a(PrintViewModel printViewModel);

    void a(ScanClaimBulkyViewModel scanClaimBulkyViewModel);

    void a(SenderRecipientViewModel senderRecipientViewModel);

    void a(SerahPickupViewModel serahPickupViewModel);

    void a(ServiceTypeViewModel serviceTypeViewModel);

    void a(SudahSerahViewModel sudahSerahViewModel);

    void a(TasklistPaymentViewModel tasklistPaymentViewModel);

    void a(TasklistViewModel tasklistViewModel);

    void a(TitipPickupViewModel titipPickupViewModel);

    void a(TransactionReportViewModel transactionReportViewModel);

    void a(ClaimBulkyViewModel claimBulkyViewModel);

    void a(CommissionViewModel commissionViewModel);

    void a(CreateOrderViewModel createOrderViewModel);

    void a(DeliveryClaimViewModel deliveryClaimViewModel);

    void a(DeliveryMonitorViewModel deliveryMonitorViewModel);

    void a(DeliveryViewModel deliveryViewModel);

    void a(DetailsOutletViewModel detailsOutletViewModel);

    void a(DropoffClaimViewModel dropoffClaimViewModel);

    void a(ItemDetailViewModel itemDetailViewModel);

    void a(MaaAddAddressBookViewModel maaAddAddressBookViewModel);

    void a(MaaAddressBookViewModel maaAddressBookViewModel);
}
