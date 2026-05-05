package id.anteraja.maa.agent.base;

import androidx.lifecycle.ae;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.app.MaaAgentLib;
import id.anteraja.maa.agent.di.MaaAgentComponent;
import id.anteraja.maa.agent.di.MaaAgentModule;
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

/* JADX INFO: renamed from: id.anteraja.maa.agent.base.a, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0005\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lid/anteraja/maa/agent/base/MaaAgentViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "component", "Lid/anteraja/maa/agent/di/MaaAgentComponent;", "inject", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
public abstract class MaaAgentViewModel extends ae {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MaaAgentComponent f12045a = id.anteraja.maa.agent.di.a.a().b(new MaaAgentLib()).b(MaaAgentModule.f12052a).a();

    public MaaAgentViewModel() {
        b();
    }

    private final void b() {
        if (this instanceof MaaLoginViewModel) {
            this.f12045a.a((MaaLoginViewModel) this);
            return;
        }
        if (this instanceof MaaRequestOtpViewModel) {
            this.f12045a.a((MaaRequestOtpViewModel) this);
            return;
        }
        if (this instanceof MaaOtpViewModel) {
            this.f12045a.a((MaaOtpViewModel) this);
            return;
        }
        if (this instanceof MaaResetPasswordViewModel) {
            this.f12045a.a((MaaResetPasswordViewModel) this);
            return;
        }
        if (this instanceof MaaChangePasswordViewModel) {
            this.f12045a.a((MaaChangePasswordViewModel) this);
            return;
        }
        if (this instanceof MaaCreateOrderViewModel) {
            this.f12045a.a((MaaCreateOrderViewModel) this);
            return;
        }
        if (this instanceof CreateOrderViewModel) {
            this.f12045a.a((CreateOrderViewModel) this);
            return;
        }
        if (this instanceof SenderRecipientViewModel) {
            this.f12045a.a((SenderRecipientViewModel) this);
            return;
        }
        if (this instanceof MaaEditOrderViewModel) {
            this.f12045a.a((MaaEditOrderViewModel) this);
            return;
        }
        if (this instanceof MaaDropoffCariViewModel) {
            this.f12045a.a((MaaDropoffCariViewModel) this);
            return;
        }
        if (this instanceof DropoffClaimViewModel) {
            this.f12045a.a((DropoffClaimViewModel) this);
            return;
        }
        if (this instanceof MaaDropoffInformasiOrderViewModel) {
            this.f12045a.a((MaaDropoffInformasiOrderViewModel) this);
            return;
        }
        if (this instanceof MaaTaskListViewModel) {
            this.f12045a.a((MaaTaskListViewModel) this);
            return;
        }
        if (this instanceof MaaDropoffViewAndEditViewModel) {
            this.f12045a.a((MaaDropoffViewAndEditViewModel) this);
            return;
        }
        if (this instanceof MaaDropoffScanViewModel) {
            this.f12045a.a((MaaDropoffScanViewModel) this);
            return;
        }
        if (this instanceof BizaScanViewModel) {
            this.f12045a.a((BizaScanViewModel) this);
            return;
        }
        if (this instanceof MaaHistoryViewModel) {
            this.f12045a.a((MaaHistoryViewModel) this);
            return;
        }
        if (this instanceof MaaSerahViewModel) {
            this.f12045a.a((MaaSerahViewModel) this);
            return;
        }
        if (this instanceof MaaPaymentWebViewModel) {
            this.f12045a.a((MaaPaymentWebViewModel) this);
            return;
        }
        if (this instanceof MaaPrinterSettingViewModel) {
            this.f12045a.a((MaaPrinterSettingViewModel) this);
            return;
        }
        if (this instanceof MaaPrinterScanViewModel) {
            this.f12045a.a((MaaPrinterScanViewModel) this);
            return;
        }
        if (this instanceof MaaRemarksViewModel) {
            this.f12045a.a((MaaRemarksViewModel) this);
            return;
        }
        if (this instanceof MaaSerahInfoViewModel) {
            this.f12045a.a((MaaSerahInfoViewModel) this);
            return;
        }
        if (this instanceof MaaMultiScanViewModel) {
            this.f12045a.a((MaaMultiScanViewModel) this);
            return;
        }
        if (this instanceof MaaCommisionViewModel) {
            this.f12045a.a((MaaCommisionViewModel) this);
            return;
        }
        if (this instanceof MaaPartnerViewModel) {
            this.f12045a.a((MaaPartnerViewModel) this);
            return;
        }
        if (this instanceof MaaSubmissionListViewModel) {
            this.f12045a.a((MaaSubmissionListViewModel) this);
            return;
        }
        if (this instanceof MaaTutupTokoFormViewModel) {
            this.f12045a.a((MaaTutupTokoFormViewModel) this);
            return;
        }
        if (this instanceof MaaPromoCodeListViewModel) {
            this.f12045a.a((MaaPromoCodeListViewModel) this);
            return;
        }
        if (this instanceof MaaDropoffActivityViewModel) {
            this.f12045a.a((MaaDropoffActivityViewModel) this);
            return;
        }
        if (this instanceof MaaTrackingViewModel) {
            this.f12045a.a((MaaTrackingViewModel) this);
            return;
        }
        if (this instanceof MaaSakuajaCashflowViewModel) {
            this.f12045a.a((MaaSakuajaCashflowViewModel) this);
            return;
        }
        if (this instanceof MaaSetorCashViewModel) {
            this.f12045a.a((MaaSetorCashViewModel) this);
            return;
        }
        if (this instanceof MaaBuktiSetorCashViewModel) {
            this.f12045a.a((MaaBuktiSetorCashViewModel) this);
            return;
        }
        if (this instanceof MaaRatingViewModel) {
            this.f12045a.a((MaaRatingViewModel) this);
            return;
        }
        if (this instanceof MaaPaymentRevampViewModel) {
            this.f12045a.a((MaaPaymentRevampViewModel) this);
            return;
        }
        if (this instanceof MaaTambahPengajuanViewModel) {
            this.f12045a.a((MaaTambahPengajuanViewModel) this);
            return;
        }
        if (this instanceof MaaDocumentListViewModel) {
            this.f12045a.a((MaaDocumentListViewModel) this);
            return;
        }
        if (this instanceof MaaAddAddressBookViewModel) {
            this.f12045a.a((MaaAddAddressBookViewModel) this);
            return;
        }
        if (this instanceof MaaAddressBookViewModel) {
            this.f12045a.a((MaaAddressBookViewModel) this);
            return;
        }
        if (this instanceof MaaProfileRsaViewModel) {
            this.f12045a.a((MaaProfileRsaViewModel) this);
            return;
        }
        if (this instanceof CashOpnameViewModel) {
            this.f12045a.a((CashOpnameViewModel) this);
            return;
        }
        if (this instanceof ClaimBulkyViewModel) {
            this.f12045a.a((ClaimBulkyViewModel) this);
            return;
        }
        if (this instanceof ScanClaimBulkyViewModel) {
            this.f12045a.a((ScanClaimBulkyViewModel) this);
            return;
        }
        if (this instanceof TasklistViewModel) {
            this.f12045a.a((TasklistViewModel) this);
            return;
        }
        if (this instanceof SudahSerahViewModel) {
            this.f12045a.a((SudahSerahViewModel) this);
            return;
        }
        if (this instanceof ItemDetailViewModel) {
            this.f12045a.a((ItemDetailViewModel) this);
            return;
        }
        if (this instanceof ServiceTypeViewModel) {
            this.f12045a.a((ServiceTypeViewModel) this);
            return;
        }
        if (this instanceof PaymentMethodViewModel) {
            this.f12045a.a((PaymentMethodViewModel) this);
            return;
        }
        if (this instanceof PaymentSetupViewModel) {
            this.f12045a.a((PaymentSetupViewModel) this);
            return;
        }
        if (this instanceof PaymentViewModel) {
            this.f12045a.a((PaymentViewModel) this);
            return;
        }
        if (this instanceof PaymentClaimViewModel) {
            this.f12045a.a((PaymentClaimViewModel) this);
            return;
        }
        if (this instanceof TitipPickupViewModel) {
            this.f12045a.a((TitipPickupViewModel) this);
            return;
        }
        if (this instanceof SerahPickupViewModel) {
            this.f12045a.a((SerahPickupViewModel) this);
            return;
        }
        if (this instanceof DetailsOutletViewModel) {
            this.f12045a.a((DetailsOutletViewModel) this);
            return;
        }
        if (this instanceof PrintViewModel) {
            this.f12045a.a((PrintViewModel) this);
            return;
        }
        if (this instanceof TasklistPaymentViewModel) {
            this.f12045a.a((TasklistPaymentViewModel) this);
            return;
        }
        if (this instanceof CommissionViewModel) {
            this.f12045a.a((CommissionViewModel) this);
            return;
        }
        if (this instanceof TransactionReportViewModel) {
            this.f12045a.a((TransactionReportViewModel) this);
            return;
        }
        if (this instanceof DeliveryClaimViewModel) {
            this.f12045a.a((DeliveryClaimViewModel) this);
        } else if (this instanceof DeliveryMonitorViewModel) {
            this.f12045a.a((DeliveryMonitorViewModel) this);
        } else if (this instanceof DeliveryViewModel) {
            this.f12045a.a((DeliveryViewModel) this);
        }
    }
}
