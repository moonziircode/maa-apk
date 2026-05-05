package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.PopupWindow;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ih;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ah, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000{\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0003\u000f\u0018#\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010+\u001a\u00020,H\u0002J\b\u0010-\u001a\u00020,H\u0002J\b\u0010.\u001a\u00020,H\u0002J\"\u0010/\u001a\u00020,2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u000104H\u0016J&\u00105\u001a\u0004\u0018\u0001062\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010=\u001a\u00020,H\u0016J\u001a\u0010>\u001a\u00020,2\u0006\u0010?\u001a\u0002062\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u0010\u0010@\u001a\u00020,2\u0006\u0010A\u001a\u000206H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0019\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0010\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0004\n\u0002\u0010$R\u001a\u0010%\u001a\u00020&X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006B"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffCetakAwbTopedBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffCetakAwbTopedBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffCetakAwbTopedBinding;)V", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "kotlin.jvm.PlatformType", "getBluetoothAdapter", "()Landroid/bluetooth/BluetoothAdapter;", "dialodListener", "id/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$dialodListener$1", "Lid/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$dialodListener$1;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "listener", "id/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$listener$1;", "popupTotalWeight", "Landroid/widget/PopupWindow;", "task", "Lid/anteraja/maa/agent/model/MaaTask;", "getTask", "()Lid/anteraja/maa/agent/model/MaaTask;", "setTask", "(Lid/anteraja/maa/agent/model/MaaTask;)V", "updateRatesTextWatcher", "id/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$updateRatesTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$updateRatesTextWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createCustomDialog", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "showTotalWeightInfoDialog", "anchorView", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRecipientDropoffCetakAwbTopedFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ih f14334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDropoffViewAndEditViewModel f14335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.c f14336c;
    private PopupWindow e;
    private HashMap i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BluetoothAdapter f14337d = BluetoothAdapter.getDefaultAdapter();
    private final e f = new e();
    private final d g = new d();
    private final g h = new g();

    public void d() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        d();
    }

    public final ih a() {
        ih ihVar = this.f14334a;
        if (ihVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ihVar;
    }

    public final MaaDropoffViewAndEditViewModel b() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14335b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffViewAndEditViewModel;
    }

    public final androidx.appcompat.app.c c() {
        androidx.appcompat.app.c cVar = this.f14336c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(requireActivity()).a(MaaDropoffViewAndEditViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…ditViewModel::class.java)");
        this.f14335b = (MaaDropoffViewAndEditViewModel) aeVarA;
        ih ihVarA = ih.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) ihVarA, "FragmentMaaDropoffCetakA…flater, container, false)");
        this.f14334a = ihVarA;
        if (ihVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ihVarA.a((androidx.lifecycle.p) this);
        ih ihVar = this.f14334a;
        if (ihVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14335b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ihVar.a(maaDropoffViewAndEditViewModel);
        ih ihVar2 = this.f14334a;
        if (ihVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ihVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f14336c = uiHelper.b(fVarRequireActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        e();
        f();
    }

    private final void e() {
        ih ihVar = this.f14334a;
        if (ihVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ihVar.h.addTextChangedListener(this.h);
        ih ihVar2 = this.f14334a;
        if (ihVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ihVar2.k.addTextChangedListener(this.h);
        ih ihVar3 = this.f14334a;
        if (ihVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ihVar3.e.addTextChangedListener(this.h);
        ih ihVar4 = this.f14334a;
        if (ihVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ihVar4.f.addTextChangedListener(this.h);
        ih ihVar5 = this.f14334a;
        if (ihVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ihVar5.p.setOnClickListener(new a());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ah$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRecipientDropoffCetakAwbTopedFragment maaRecipientDropoffCetakAwbTopedFragment = MaaRecipientDropoffCetakAwbTopedFragment.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            maaRecipientDropoffCetakAwbTopedFragment.a(view);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ah$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements androidx.lifecycle.x<String> {
        b() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaRecipientDropoffCetakAwbTopedFragment.this.c().dismiss();
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaRecipientDropoffCetakAwbTopedFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    private final void f() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14335b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.ag().a(getViewLifecycleOwner(), new b());
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel2 = this.f14335b;
        if (maaDropoffViewAndEditViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel2.E().a(getViewLifecycleOwner(), new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ah$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<String> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            MaaRecipientDropoffCetakAwbTopedFragment.this.a().h.setText(str2);
            MaaRecipientDropoffCetakAwbTopedFragment.this.b().E().b((String) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view) {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a((Activity) fVarRequireActivity);
        View viewInflate = getLayoutInflater().inflate(b.g.bb, (ViewGroup) null);
        this.e = new PopupWindow(viewInflate, -2, -2, true);
        viewInflate.setOnTouchListener(new f());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            Window window = fVarRequireActivity2.getWindow();
            kotlin.jvm.internal.j.a((Object) window, "requireActivity().window");
            popupWindow.showAtLocation(window.getDecorView(), 8388659, view.getWidth(), iArr[1] + view.getHeight());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ah$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnTouchListener {
        f() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow = MaaRecipientDropoffCetakAwbTopedFragment.this.e;
            if (popupWindow == null) {
                return true;
            }
            popupWindow.dismiss();
            return true;
        }
    }

    private final void g() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        Integer numValueOf = Integer.valueOf(b.e.v);
        String string = getString(b.l.bD);
        kotlin.jvm.internal.j.a((Object) string, "getString(R.string.maa_msg_dropoff_success)");
        String string2 = getString(b.l.D);
        kotlin.jvm.internal.j.a((Object) string2, "getString(R.string.maa_button_close)");
        id.anteraja.maa.common.utils.m.b(fVar, false, (32 & 4) != 0 ? (Integer) null : numValueOf, string, (32 & 16) != 0 ? "Yes" : string2, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.f);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ah$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements CustomDialogListener {
        e() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaRecipientDropoffCetakAwbTopedFragment.this.requireActivity().finish();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ah$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$dialodListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements CustomDialogListener {
        d() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                androidx.fragment.app.f fVarRequireActivity = MaaRecipientDropoffCetakAwbTopedFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                Intent intentC = id.anteraja.maa.common.utils.w.c(fVarRequireActivity, MaaDropoffScanActivity.class);
                intentC.putExtra("label", MaaRecipientDropoffCetakAwbTopedFragment.this.b().am());
                intentC.putExtra("task", MaaRecipientDropoffCetakAwbTopedFragment.this.b().ao());
                MaaRecipientDropoffCetakAwbTopedFragment.this.startActivityForResult(intentC, 1007);
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 1007) {
            g();
            return;
        }
        if (resultCode == -1 && requestCode == 1011) {
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
            requireActivity().finish();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.ah$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaRecipientDropoffCetakAwbTopedFragment$updateRatesTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        g() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r19, int r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 365
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.MaaRecipientDropoffCetakAwbTopedFragment.g.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
    }
}
