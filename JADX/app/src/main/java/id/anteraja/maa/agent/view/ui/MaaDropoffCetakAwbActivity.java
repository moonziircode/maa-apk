package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.printer.BluetoothPrinterExecuteActivity;
import id.anteraja.printer.MaaPrintState;
import id.anteraja.printer.OnPrintingListener;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002\u0010\u0019\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010!\u001a\u00020\"H\u0002J\b\u0010#\u001a\u00020\"H\u0002J\b\u0010$\u001a\u00020\"H\u0002J\b\u0010%\u001a\u00020\"H\u0002J\u0010\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020(H\u0016J\"\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020+2\b\u0010-\u001a\u0004\u0018\u00010.H\u0014J\u0012\u0010/\u001a\u00020\"2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\b\u00102\u001a\u00020\"H\u0014J\b\u00103\u001a\u00020\"H\u0014R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0019\u0010\n\u001a\n \f*\u0004\u0018\u00010\u000b0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u001cX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u00064"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbActivity;", "Lid/anteraja/printer/BluetoothPrinterExecuteActivity;", "Lid/anteraja/printer/OnPrintingListener;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCetakAwbBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCetakAwbBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDropoffCetakAwbBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "dialodListener", "id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbActivity$dialodListener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbActivity$dialodListener$1;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "listener", "id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbActivity$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbActivity$listener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createCustomDialog", "initView", "isPrinting", "state", "Lid/anteraja/printer/MaaPrintState;", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDropoffCetakAwbActivity extends BluetoothPrinterExecuteActivity implements OnPrintingListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.ay f13503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDropoffViewAndEditViewModel f13504b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.c f13505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BluetoothAdapter f13506d = BluetoothAdapter.getDefaultAdapter();
    private final g e = new g();
    private final f g = new f();

    public final id.anteraja.maa.agent.b.ay a() {
        id.anteraja.maa.agent.b.ay ayVar = this.f13503a;
        if (ayVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ayVar;
    }

    public final MaaDropoffViewAndEditViewModel b() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13504b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffViewAndEditViewModel;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final BluetoothAdapter getF13506d() {
        return this.f13506d;
    }

    public final androidx.appcompat.app.c d() {
        androidx.appcompat.app.c cVar = this.f13505c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Override // id.anteraja.printer.OnPrintingListener
    public void a(MaaPrintState maaPrintState) {
        kotlin.jvm.internal.j.c(maaPrintState, "state");
        if (maaPrintState == MaaPrintState.PRINTING) {
            d.a.a.a(">> PRINTING").a("Print state TRUE", new Object[0]);
            return;
        }
        d.a.a.a(">> PRINTING").a("Print state FALSE", new Object[0]);
        androidx.appcompat.app.c cVar = this.f13505c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        cVar.dismiss();
        if (maaPrintState == MaaPrintState.FAILED) {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print Gagal", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.g);
        } else {
            id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : 0, "Print AWB Berhasil", (32 & 16) != 0 ? "Yes" : "Scan Sekarang", (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.g);
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        MaaDropoffCetakAwbActivity maaDropoffCetakAwbActivity = this;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(maaDropoffCetakAwbActivity, b.g.E);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ty_maa_dropoff_cetak_awb)");
        this.f13503a = (id.anteraja.maa.agent.b.ay) viewDataBindingA;
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDropoffViewAndEditViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ditViewModel::class.java)");
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = (MaaDropoffViewAndEditViewModel) aeVarA;
        this.f13504b = maaDropoffViewAndEditViewModel;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        Serializable serializableExtra = getIntent().getSerializableExtra("task");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        maaDropoffViewAndEditViewModel.a((MaaTask) serializableExtra);
        id.anteraja.maa.agent.b.ay ayVar = this.f13503a;
        if (ayVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f13504b;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ayVar.a(maaDropoffViewAndEditViewModel2);
        id.anteraja.maa.agent.b.ay ayVar2 = this.f13503a;
        if (ayVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ayVar2.a((androidx.lifecycle.p) this);
        this.f13505c = UiHelper.f16652a.b(maaDropoffCetakAwbActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        e();
        g();
        h();
    }

    private final void e() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13504b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.aA();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDropoffCetakAwbActivity.this.onBackPressed();
        }
    }

    private final void g() {
        id.anteraja.maa.agent.b.ay ayVar = this.f13503a;
        if (ayVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ayVar.f11255c.setOnClickListener(new a());
        id.anteraja.maa.agent.b.ay ayVar2 = this.f13503a;
        if (ayVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ayVar2.e.setOnClickListener(new b());
        id.anteraja.maa.agent.b.ay ayVar3 = this.f13503a;
        if (ayVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ayVar3.f11256d.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper.f16652a.a((Activity) MaaDropoffCetakAwbActivity.this);
            Intent intentC = id.anteraja.maa.common.utils.w.c(MaaDropoffCetakAwbActivity.this, MaaRemarksActivity.class);
            intentC.putExtra("taskCode", MaaDropoffCetakAwbActivity.this.b().an().getTaskCode());
            MaaDropoffCetakAwbActivity.this.startActivityForResult(intentC, 1011);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaDropoffCetakAwbActivity.this.getF13506d() == null || MaaDropoffCetakAwbActivity.this.getF13506d().isEnabled()) {
                if (MaaDropoffCetakAwbActivity.this.f()) {
                    if (!MaaDropoffCetakAwbActivity.this.d().isShowing()) {
                        MaaDropoffCetakAwbActivity.this.d().show();
                    }
                    MaaDropoffCetakAwbActivity.this.b().au();
                    return;
                }
                return;
            }
            MaaDropoffCetakAwbActivity.this.startActivityForResult(new Intent("android.bluetooth.adapter.action.REQUEST_ENABLE"), 1010);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<String> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaDropoffCetakAwbActivity.this.d().dismiss();
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaDropoffCetakAwbActivity.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    private final void h() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13504b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDropoffCetakAwbActivity maaDropoffCetakAwbActivity = this;
        maaDropoffViewAndEditViewModel.ag().a(maaDropoffCetakAwbActivity, new d());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f13504b;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.ae().a(maaDropoffCetakAwbActivity, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) throws UnsupportedEncodingException {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaDropoffCetakAwbActivity.this.b().aj();
            }
        }
    }

    private final void i() {
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bD);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_dropoff_success)");
        String string2 = getString(b.l.D);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_button_close)");
        id.anteraja.maa.common.utils.m.b(this, false, (32 & 4) != 0 ? (Integer) null : numValueOf, string, (32 & 16) != 0 ? "Yes" : string2, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbActivity$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements CustomDialogListener {
        g() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaDropoffCetakAwbActivity.this.finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDropoffCetakAwbActivity$dialodListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements CustomDialogListener {
        f() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                Intent intentC = id.anteraja.maa.common.utils.w.c(MaaDropoffCetakAwbActivity.this, MaaDropoffScanActivity.class);
                intentC.putExtra("label", MaaDropoffCetakAwbActivity.this.b().am());
                intentC.putExtra("task", MaaDropoffCetakAwbActivity.this.b().an());
                MaaDropoffCetakAwbActivity.this.startActivityForResult(intentC, 1007);
            }
        }
    }

    @Override // androidx.fragment.app.f, androidx.activity.b, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1007) {
            i();
        } else if (resultCode == -1 && requestCode == 1011) {
            finish();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13504b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.a((OnPrintingListener) this);
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onPause() {
        super.onPause();
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f13504b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.az();
    }
}
