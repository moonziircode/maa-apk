package id.anteraja.maa.agent.view.ui.createorder;

import android.app.Activity;
import android.media.Image;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.a.ab;
import androidx.camera.a.ac;
import androidx.camera.a.am;
import androidx.camera.a.aw;
import androidx.camera.a.m;
import androidx.camera.a.v;
import androidx.camera.view.PreviewView;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.navigation.v;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b.la;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomNoIconDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.b.internal.DebugMetadata;
import kotlin.coroutines.b.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.aj;
import kotlinx.coroutines.at;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0095\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0003\u0017\u001a\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u000fH\u0003J\b\u0010$\u001a\u00020\"H\u0002J\u0006\u0010%\u001a\u00020\"J\b\u0010&\u001a\u00020\"H\u0002J\b\u0010'\u001a\u00020(H\u0002J&\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020\"H\u0016J-\u00102\u001a\u00020\"2\u0006\u00103\u001a\u0002042\u000e\u00105\u001a\n\u0012\u0006\b\u0001\u0012\u000207062\u0006\u00108\u001a\u000209H\u0016¢\u0006\u0002\u0010:J\b\u0010;\u001a\u00020\"H\u0016J\u001a\u0010<\u001a\u00020\"2\u0006\u0010=\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\u0018\u0010>\u001a\u00020\"2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020BH\u0003J\u0010\u0010C\u001a\u00020\"2\u0006\u0010D\u001a\u000207H\u0002J\b\u0010E\u001a\u00020\"H\u0002J\b\u0010F\u001a\u00020\"H\u0002J\u0010\u0010G\u001a\u00020\"2\u0006\u0010D\u001a\u000207H\u0002J\b\u0010H\u001a\u00020\"H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \r*\u0004\u0018\u00010\f0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u0010\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001bR\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082.¢\u0006\u0002\n\u0000¨\u0006I"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentScanPlatformOrderBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentScanPlatformOrderBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentScanPlatformOrderBinding;)V", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "failedListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$failedListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$failedListener$1;", "rescanListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$rescanListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$rescanListener$1;", "successListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$successListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$successListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "bindPreview", BuildConfig.FLAVOR, "camProvider", "bindViewEvent", "bindViewModel", "initView", "isCameraPermissionGranted", BuildConfig.FLAVOR, "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onRequestPermissionsResult", "requestCode", BuildConfig.FLAVOR, "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "rescanDialog", "message", "showDialogFailed", "startCamera", "successDialog", "unknownCode", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PlatformOrderScanFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public la f15190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public androidx.appcompat.app.c f15191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaCreateOrderViewModel f15192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private androidx.camera.a.g f15193d;
    private androidx.camera.lifecycle.b e;
    private final ExecutorService f = Executors.newSingleThreadExecutor();
    private final f g = new f();
    private final m h = new m();
    private final k i = new k();
    private HashMap j;

    public void c() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    public static final /* synthetic */ MaaCreateOrderViewModel a(PlatformOrderScanFragment platformOrderScanFragment) {
        MaaCreateOrderViewModel maaCreateOrderViewModel = platformOrderScanFragment.f15192c;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaCreateOrderViewModel;
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b c(PlatformOrderScanFragment platformOrderScanFragment) {
        androidx.camera.lifecycle.b bVar = platformOrderScanFragment.e;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    public final la a() {
        la laVar = this.f15190a;
        if (laVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return laVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        la laVarA = la.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) laVarA, "FragmentScanPlatformOrde…flater, container, false)");
        this.f15190a = laVarA;
        ae aeVarA = new ah(requireActivity()).a(MaaCreateOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f15192c = (MaaCreateOrderViewModel) aeVarA;
        la laVar = this.f15190a;
        if (laVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15192c;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        laVar.a(maaCreateOrderViewModel);
        la laVar2 = this.f15190a;
        if (laVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        laVar2.a((p) this);
        la laVar3 = this.f15190a;
        if (laVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return laVar3.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) throws InterruptedException {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
        b();
        Thread.sleep(100L);
    }

    private final void d() {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        this.f15191b = uiHelper.b(fVarRequireActivity, "Mohon Tunggu,", "Request Anda sedang diproses");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformOrderScanFragment.this.requireActivity().onBackPressed();
        }
    }

    private final void e() {
        la laVar = this.f15190a;
        if (laVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        laVar.f11817c.setOnClickListener(new b());
        la laVar2 = this.f15190a;
        if (laVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        laVar2.f11818d.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            String strA = PlatformOrderScanFragment.a(PlatformOrderScanFragment.this).r().a();
            String strA2 = PlatformOrderScanFragment.a(PlatformOrderScanFragment.this).s().a();
            String str = strA;
            if (str == null || str.length() == 0) {
                PlatformOrderScanFragment.a(PlatformOrderScanFragment.this).aL().b("Nama Client masih kosong");
                return;
            }
            String str2 = strA2;
            if (str2 == null || str2.length() == 0) {
                PlatformOrderScanFragment.a(PlatformOrderScanFragment.this).aL().b("Nama Group masih kosong");
                return;
            }
            androidx.navigation.o oVarA = o.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "PlatformOrderScanFragmen…oPlatformSenderFragment()");
            v.a(view).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<String> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = PlatformOrderScanFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            uiHelper.a(viewD, str);
        }
    }

    public final void b() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15192c;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        PlatformOrderScanFragment platformOrderScanFragment = this;
        maaCreateOrderViewModel.g().a(platformOrderScanFragment, new d());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15192c;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.h().a(platformOrderScanFragment, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<String> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            PlatformOrderScanFragment.this.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        androidx.fragment.app.f fVar = fVarRequireActivity;
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15192c;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        String strA = maaCreateOrderViewModel.h().a();
        if (strA == null) {
            strA = "Request Failed";
        }
        id.anteraja.maa.common.utils.m.a((Activity) fVar, false, (CharSequence) str, (CharSequence) strA, "Tutup", BuildConfig.FLAVOR, true, (CustomNoIconDialogListener) this.g);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$failedListener$1", "Lid/anteraja/maa/common/utils/CustomNoIconDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements CustomNoIconDialogListener {
        f() {
        }

        @Override // id.anteraja.maa.common.utils.CustomNoIconDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                PlatformOrderScanFragment.a(PlatformOrderScanFragment.this).h().b((String) null);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$successListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements CustomDialogListener {
        m() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (button == Button.YES) {
                PlatformOrderScanFragment.this.requireActivity().finish();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$rescanListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (n.$EnumSwitchMapping$0[button.ordinal()] != 1) {
                return;
            }
            PlatformOrderScanFragment.this.h();
        }
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 1011) {
            boolean z = true;
            if (!(grantResults.length == 0)) {
                int length = grantResults.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z = false;
                        break;
                    } else {
                        if (grantResults[i2] == -1) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                if (!z) {
                    return;
                }
            }
            requireActivity().finish();
        }
    }

    private final boolean g() {
        return androidx.core.content.a.b(requireActivity(), "android.permission.CAMERA") == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(requireActivity());
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.ge…stance(requireActivity())");
        aVarA.a(new l(aVarA), androidx.core.content.a.d(requireActivity()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class l implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f15221b;

        l(com.google.a.a.a.a aVar) {
            this.f15221b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f15221b.get();
                PlatformOrderScanFragment platformOrderScanFragment = PlatformOrderScanFragment.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                platformOrderScanFragment.a(bVar);
            } catch (RuntimeException unused) {
                UiHelper uiHelper = UiHelper.f16652a;
                View viewD = PlatformOrderScanFragment.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper.a(viewD, "Scanner tidak didukung, mohon input manual");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.e = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        la laVar = this.f15190a;
        if (laVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView = laVar.j;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        la laVar2 = this.f15190a;
        if (laVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView2 = laVar2.j;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        am amVarC = aVar.d(display.getRotation()).a(iA).c();
        la laVar3 = this.f15190a;
        if (laVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView3 = laVar3.j;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        la laVar4 = this.f15190a;
        if (laVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        PreviewView previewView4 = laVar4.j;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.f, new a(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        try {
            androidx.camera.lifecycle.b bVar2 = this.e;
            if (bVar2 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            bVar2.a();
            androidx.camera.lifecycle.b bVar3 = this.e;
            if (bVar3 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            androidx.camera.a.g gVarA = bVar3.a(this, new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.f15193d = gVarA;
        } catch (Exception unused) {
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f15195b;

        a(com.google.mlkit.vision.barcode.b bVar) {
            this.f15195b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            PlatformOrderScanFragment.this.a(this.f15195b, acVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.google.mlkit.vision.barcode.b bVar, ac acVar) {
        Image imageG = acVar.g();
        if (imageG != null) {
            ab abVarF = acVar.f();
            kotlin.jvm.internal.j.a((Object) abVarF, "imageProxy.imageInfo");
            com.google.mlkit.vision.common.a aVarA = com.google.mlkit.vision.common.a.a(imageG, abVarF.c());
            kotlin.jvm.internal.j.a((Object) aVarA, "InputImage.fromMediaImag…mageInfo.rotationDegrees)");
            bVar.a(aVarA).a(new h(acVar, bVar)).a(new i(imageG, this, acVar, bVar)).a(new j(imageG, this, acVar, bVar));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodeList", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class h<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ac f15205b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f15206c;

        h(ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f15205b = acVar;
            this.f15206c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSuccess(java.util.List<com.google.mlkit.vision.barcode.a> r11) {
            /*
                Method dump skipped, instruction units count: 223
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.createorder.PlatformOrderScanFragment.h.onSuccess(java.util.List):void");
        }

        /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.createorder.PlatformOrderScanFragment$h$1, reason: invalid class name */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$processImageProxy$1$1$1"}, k = 3, mv = {1, 1, 15})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            Object f15207a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f15208b;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private CoroutineScope f15210d;

            AnonymousClass1(Continuation continuation) {
                super(2, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
                return ((AnonymousClass1) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
                kotlin.jvm.internal.j.c(continuation, "completion");
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.f15210d = (CoroutineScope) obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
            public final Object a(Object obj) {
                Object objA = kotlin.coroutines.intrinsics.b.a();
                int i = this.f15208b;
                if (i == 0) {
                    kotlin.p.a(obj);
                    this.f15207a = this.f15210d;
                    this.f15208b = 1;
                    if (at.a(1000L, this) == objA) {
                        return objA;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.p.a(obj);
                }
                PlatformOrderScanFragment.this.h();
                return kotlin.v.f17480a;
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class i implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f15211a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PlatformOrderScanFragment f15212b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f15213c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f15214d;

        i(Image image, PlatformOrderScanFragment platformOrderScanFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f15211a = image;
            this.f15212b = platformOrderScanFragment;
            this.f15213c = acVar;
            this.f15214d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f15211a.close();
            this.f15213c.close();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/createorder/PlatformOrderScanFragment$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class j<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f15215a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PlatformOrderScanFragment f15216b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ ac f15217c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f15218d;

        j(Image image, PlatformOrderScanFragment platformOrderScanFragment, ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f15215a = image;
            this.f15216b = platformOrderScanFragment;
            this.f15217c = acVar;
            this.f15218d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f15215a.close();
            this.f15217c.close();
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        if (g()) {
            kotlinx.coroutines.f.a(aj.a(Dispatchers.b()), null, null, new g(null), 3, null);
        } else {
            androidx.core.app.a.a(requireActivity(), new String[]{"android.permission.CAMERA"}, 1011);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "Lkotlinx/coroutines/CoroutineScope;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 15})
    @DebugMetadata(b = "PlatformOrderScanFragment.kt", c = {}, d = "invokeSuspend", e = "id.anteraja.maa.agent.view.ui.createorder.PlatformOrderScanFragment$onResume$1")
    static final class g extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super kotlin.v>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f15201a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CoroutineScope f15203c;

        g(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object a(CoroutineScope coroutineScope, Continuation<? super kotlin.v> continuation) {
            return ((g) a((Object) coroutineScope, (Continuation<?>) continuation)).a(kotlin.v.f17480a);
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Continuation<kotlin.v> a(Object obj, Continuation<?> continuation) {
            kotlin.jvm.internal.j.c(continuation, "completion");
            g gVar = PlatformOrderScanFragment.this.new g(continuation);
            gVar.f15203c = (CoroutineScope) obj;
            return gVar;
        }

        @Override // kotlin.coroutines.b.internal.BaseContinuationImpl
        public final Object a(Object obj) {
            kotlin.coroutines.intrinsics.b.a();
            if (this.f15201a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.p.a(obj);
            PlatformOrderScanFragment.this.h();
            return kotlin.v.f17480a;
        }
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        this.f.shutdown();
        super.onDestroy();
    }
}
