package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ih;
import id.anteraja.maa.agent.viewmodel.MaaDropoffViewAndEditViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.as, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0003\n\u0013\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020%H\u0002J\"\u0010(\u001a\u00020%2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J&\u0010.\u001a\u0004\u0018\u00010/2\u0006\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u0001032\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u00106\u001a\u00020%H\u0016J\u001a\u00107\u001a\u00020%2\u0006\u00108\u001a\u00020/2\b\u00104\u001a\u0004\u0018\u000105H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u001a\u0010\u0018\u001a\u00020\u0019X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u00069"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffCetakAwbTopedBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffCetakAwbTopedBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaDropoffCetakAwbTopedBinding;)V", "dialodListener", "id/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$dialodListener$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$dialodListener$1;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "dimensionTextWatcher", "id/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$dimensionTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$dimensionTextWatcher$1;", "listener", "id/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$listener$1", "Lid/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$listener$1;", "task", "Lid/anteraja/maa/agent/model/MaaTask;", "getTask", "()Lid/anteraja/maa/agent/model/MaaTask;", "setTask", "(Lid/anteraja/maa/agent/model/MaaTask;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDropoffViewAndEditViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "createCustomDialog", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaShipperDropoffCetakAwbTopedFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ih f14391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDropoffViewAndEditViewModel f14392b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.c f14393c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f14394d = new e();
    private final c e = new c();
    private final d f = new d();
    private HashMap g;

    public void d() {
        HashMap map = this.g;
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
        ih ihVar = this.f14391a;
        if (ihVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return ihVar;
    }

    public final MaaDropoffViewAndEditViewModel b() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14392b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDropoffViewAndEditViewModel;
    }

    public final androidx.appcompat.app.c c() {
        androidx.appcompat.app.c cVar = this.f14393c;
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
        this.f14392b = (MaaDropoffViewAndEditViewModel) aeVarA;
        ih ihVarA = ih.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) ihVarA, "FragmentMaaDropoffCetakA…flater, container, false)");
        this.f14391a = ihVarA;
        if (ihVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ihVarA.a((androidx.lifecycle.p) this);
        ih ihVar = this.f14391a;
        if (ihVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14392b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ihVar.a(maaDropoffViewAndEditViewModel);
        ih ihVar2 = this.f14391a;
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
        this.f14393c = uiHelper.b(fVarRequireActivity, "Mohon Tunggu,", "Sedang Proses Printing");
        e();
        f();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.as$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Object systemService = CommonLib.f16471b.a().getSystemService("clipboard");
            if (systemService == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.content.ClipboardManager");
            }
            FontTextView fontTextView = MaaShipperDropoffCetakAwbTopedFragment.this.a().y;
            kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvAwb");
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("awbCopied", fontTextView.getText()));
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaShipperDropoffCetakAwbTopedFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            Object parent = viewD.getParent();
            if (parent == null) {
                throw new TypeCastException("null cannot be cast to non-null type android.view.View");
            }
            String string = new CommonLib().a().getString(b.l.bU);
            kotlin.jvm.internal.j.a((Object) string, "CommonLib().getContext()…tring.maa_trc_awb_copied)");
            uiHelper.a((View) parent, string);
        }
    }

    private final void e() {
        ih ihVar = this.f14391a;
        if (ihVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        ihVar.o.setOnClickListener(new a());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.as$b */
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
            MaaShipperDropoffCetakAwbTopedFragment.this.c().dismiss();
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaShipperDropoffCetakAwbTopedFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    private final void f() {
        MaaDropoffViewAndEditViewModel maaDropoffViewAndEditViewModel = this.f14392b;
        if (maaDropoffViewAndEditViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDropoffViewAndEditViewModel.ag().a(this, new b());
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
        id.anteraja.maa.common.utils.m.b(fVar, false, (32 & 4) != 0 ? (Integer) null : numValueOf, string, (32 & 16) != 0 ? "Yes" : string2, (32 & 32) != 0 ? "No" : null, (32 & 64) != 0, this.f14394d);
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.as$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$listener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements CustomDialogListener {
        e() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                MaaShipperDropoffCetakAwbTopedFragment.this.requireActivity().finish();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.as$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$dialodListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c implements CustomDialogListener {
        c() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                androidx.fragment.app.f fVarRequireActivity = MaaShipperDropoffCetakAwbTopedFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                Intent intentC = id.anteraja.maa.common.utils.w.c(fVarRequireActivity, MaaDropoffScanActivity.class);
                intentC.putExtra("label", MaaShipperDropoffCetakAwbTopedFragment.this.b().am());
                intentC.putExtra("task", MaaShipperDropoffCetakAwbTopedFragment.this.b().ao());
                MaaShipperDropoffCetakAwbTopedFragment.this.startActivityForResult(intentC, 1007);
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

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.as$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaShipperDropoffCetakAwbTopedFragment$dimensionTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        d() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            TextInputEditText textInputEditText = MaaShipperDropoffCetakAwbTopedFragment.this.a().f;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etLength");
            Editable text = textInputEditText.getText();
            if (text == null || text.length() == 0) {
                return;
            }
            TextInputEditText textInputEditText2 = MaaShipperDropoffCetakAwbTopedFragment.this.a().k;
            kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etWidth");
            Editable text2 = textInputEditText2.getText();
            if (text2 == null || text2.length() == 0) {
                return;
            }
            TextInputEditText textInputEditText3 = MaaShipperDropoffCetakAwbTopedFragment.this.a().e;
            kotlin.jvm.internal.j.a((Object) textInputEditText3, "binding.etHeight");
            Editable text3 = textInputEditText3.getText();
            if (text3 == null || text3.length() == 0) {
                return;
            }
            TextInputEditText textInputEditText4 = MaaShipperDropoffCetakAwbTopedFragment.this.a().f;
            kotlin.jvm.internal.j.a((Object) textInputEditText4, "binding.etLength");
            double d2 = Double.parseDouble(String.valueOf(textInputEditText4.getText()));
            TextInputEditText textInputEditText5 = MaaShipperDropoffCetakAwbTopedFragment.this.a().k;
            kotlin.jvm.internal.j.a((Object) textInputEditText5, "binding.etWidth");
            double d3 = d2 * Double.parseDouble(String.valueOf(textInputEditText5.getText()));
            TextInputEditText textInputEditText6 = MaaShipperDropoffCetakAwbTopedFragment.this.a().e;
            kotlin.jvm.internal.j.a((Object) textInputEditText6, "binding.etHeight");
            double d4 = (d3 * Double.parseDouble(String.valueOf(textInputEditText6.getText()))) / ((double) 6000);
            TextInputEditText textInputEditText7 = MaaShipperDropoffCetakAwbTopedFragment.this.a().h;
            kotlin.jvm.internal.j.a((Object) textInputEditText7, "binding.etWeight");
            Editable text4 = textInputEditText7.getText();
            if (!(text4 == null || text4.length() == 0)) {
                TextInputEditText textInputEditText8 = MaaShipperDropoffCetakAwbTopedFragment.this.a().h;
                kotlin.jvm.internal.j.a((Object) textInputEditText8, "binding.etWeight");
                if (d4 > Double.parseDouble(String.valueOf(textInputEditText8.getText()))) {
                    MaaShipperDropoffCetakAwbTopedFragment.this.a().h.setText(String.valueOf(d4));
                    return;
                }
                return;
            }
            MaaShipperDropoffCetakAwbTopedFragment.this.a().h.setText(String.valueOf(d4));
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
    }
}
