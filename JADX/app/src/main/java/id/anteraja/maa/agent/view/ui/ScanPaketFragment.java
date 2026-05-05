package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.media.Image;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.c;
import androidx.camera.a.am;
import androidx.camera.a.aw;
import androidx.camera.a.m;
import androidx.camera.a.v;
import androidx.camera.view.PreviewView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.ky;
import id.anteraja.maa.agent.view.ui.delivery.DetailDeliveryActivity;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0013H\u0003J\b\u0010\u001e\u001a\u00020\u001cH\u0002J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u0006H\u0002J$\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020\u001cH\u0016J-\u0010*\u001a\u00020\u001c2\u0006\u0010+\u001a\u00020\u00042\u000e\u0010,\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060-2\u0006\u0010.\u001a\u00020/H\u0016¢\u0006\u0002\u00100J\b\u00101\u001a\u00020\u001cH\u0016J\u001a\u00102\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u00104\u001a\u00020\u001cH\u0002J\u0018\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209H\u0003J\b\u0010:\u001a\u00020\u001cH\u0002J\b\u0010;\u001a\u00020\u001cH\u0002J\b\u0010<\u001a\u00020\u001cH\u0002J\b\u0010=\u001a\u00020\u001cH\u0002J\u0010\u0010>\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u0015H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00158B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006@"}, d2 = {"Lid/anteraja/maa/agent/view/ui/ScanPaketFragment;", "Landroidx/fragment/app/Fragment;", "()V", "CAMERA_PERMISSION_REQUEST_CODE", BuildConfig.FLAVOR, "KEY_HAS_REQUESTED_PERMISSION", BuildConfig.FLAVOR, "PREFS_NAME", "_binding", "Lid/anteraja/maa/agent/databinding/FragmentScanPaketBinding;", "binding", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentScanPaketBinding;", "camera", "Landroidx/camera/core/Camera;", "cameraExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "cameraProvider", "Landroidx/camera/lifecycle/ProcessCameraProvider;", "value", BuildConfig.FLAVOR, "hasRequestedPermission", "getHasRequestedPermission", "()Z", "setHasRequestedPermission", "(Z)V", "bindPreview", BuildConfig.FLAVOR, "camProvider", "checkAndRequestPermission", "navigateToDetailDelivery", "waybill", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onRequestPermissionsResult", "requestCode", "permissions", BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onResume", "onViewCreated", "view", "openAppSettings", "processImageProxy", "barcodeScanner", "Lcom/google/mlkit/vision/barcode/BarcodeScanner;", "imageProxy", "Landroidx/camera/core/ImageProxy;", "requestCameraPermission", "showPermissionPermanentlyDeniedDialog", "showPermissionRationaleDialog", "startCamera", "startSound", "isSuccess", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class ScanPaketFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ky f14540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private androidx.camera.a.g f14541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.camera.lifecycle.b f14542c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ExecutorService f14543d = Executors.newSingleThreadExecutor();
    private final int e = 1001;
    private final String f = "scan_paket_prefs";
    private final String g = "has_requested_permission";
    private HashMap h;

    public void a() {
        HashMap map = this.h;
        if (map != null) {
            map.clear();
        }
    }

    public static final /* synthetic */ androidx.camera.lifecycle.b d(ScanPaketFragment scanPaketFragment) {
        androidx.camera.lifecycle.b bVar = scanPaketFragment.f14542c;
        if (bVar == null) {
            kotlin.jvm.internal.j.b("cameraProvider");
        }
        return bVar;
    }

    private final ky b() {
        ky kyVar = this.f14540a;
        if (kyVar == null) {
            kotlin.jvm.internal.j.a();
        }
        return kyVar;
    }

    private final boolean c() {
        return requireContext().getSharedPreferences(this.f, 0).getBoolean(this.g, false);
    }

    private final void a(boolean z) {
        requireContext().getSharedPreferences(this.f, 0).edit().putBoolean(this.g, z).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d() {
        boolean z = androidx.core.content.a.b(requireContext(), "android.permission.CAMERA") == 0;
        boolean zShouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.CAMERA");
        Log.d("ScanPaket", "checkAndRequestPermission: isGranted=" + z + ", shouldShowRationale=" + zShouldShowRequestPermissionRationale + ", hasRequestedPermission=" + c());
        if (z) {
            Log.d("ScanPaket", "Permission granted, starting camera");
            i();
        } else if (zShouldShowRequestPermissionRationale) {
            Log.d("ScanPaket", "Should show rationale dialog");
            f();
        } else if (c()) {
            Log.d("ScanPaket", "Should show permanently denied dialog");
            g();
        } else {
            Log.d("ScanPaket", "First time requesting permission");
            e();
        }
    }

    private final void e() {
        Log.d("ScanPaket", "requestCameraPermission called, setting hasRequestedPermission=true and requesting permission");
        a(true);
        requestPermissions(new String[]{"android.permission.CAMERA"}, this.e);
    }

    private final void f() {
        Log.d("ScanPaket", "Showing permission rationale dialog");
        new c.a(requireContext()).a("Permission Needed").b("This app needs camera access to scan QR codes.").a("OK", new j()).b("Cancel", new k()).c();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$j */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class j implements DialogInterface.OnClickListener {
        j() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Log.d("ScanPaket", "User clicked OK on rationale dialog, requesting permission again");
            ScanPaketFragment scanPaketFragment = ScanPaketFragment.this;
            scanPaketFragment.requestPermissions(new String[]{"android.permission.CAMERA"}, scanPaketFragment.e);
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$k */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "dialog", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "which", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class k implements DialogInterface.OnClickListener {
        k() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Log.d("ScanPaket", "User clicked Cancel on rationale dialog, showing permanently denied dialog");
            ScanPaketFragment.this.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Log.d("ScanPaket", "Showing permanently denied dialog");
        new c.a(requireContext()).a("Akses Kamera Dibutuhkan").b("Anda menolak akses kamera permanen, aktifkan ijin kamera manual di pengaturan").a("Ok", new h()).b("Batal", new i()).a(false).c();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements DialogInterface.OnClickListener {
        h() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Log.d("ScanPaket", "User clicked Ok on permanently denied dialog, opening app settings");
            ScanPaketFragment.this.h();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$i */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/content/DialogInterface;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", BuildConfig.FLAVOR, "onClick"}, k = 3, mv = {1, 1, 15})
    static final class i implements DialogInterface.OnClickListener {
        i() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Log.d("ScanPaket", "User clicked Batal on permanently denied dialog, going back");
            ScanPaketFragment.this.getParentFragmentManager().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        intent.setData(Uri.fromParts("package", contextRequireContext.getPackageName(), null));
        startActivity(intent);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.f14540a = ky.a(inflater, container, false);
        View viewD = b().d();
        kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
        return viewD;
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Log.d("ScanPaket", "onViewCreated called");
        b().f11813c.setOnClickListener(new c());
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        fVarRequireActivity.getOnBackPressedDispatcher().a(getViewLifecycleOwner(), new d(true));
        Log.d("ScanPaket", "calling checkAndRequestPermission");
        d();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ScanPaketFragment.this.getParentFragmentManager().c();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016¨\u0006\u0004"}, d2 = {"id/anteraja/maa/agent/view/ui/ScanPaketFragment$onViewCreated$2", "Landroidx/activity/OnBackPressedCallback;", "handleOnBackPressed", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d extends androidx.activity.c {
        d(boolean z) {
            super(z);
        }

        @Override // androidx.activity.c
        public void c() {
            ScanPaketFragment.this.getParentFragmentManager().c();
        }
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        Log.d("ScanPaket", "onResume called");
        if (androidx.core.content.a.b(requireContext(), "android.permission.CAMERA") == 0) {
            if (this.f14542c == null) {
                Log.d("ScanPaket", "onResume: Permission granted and camera not initialized, starting camera");
                i();
                return;
            } else {
                Log.d("ScanPaket", "onResume: Permission granted but camera already initialized");
                return;
            }
        }
        Log.d("ScanPaket", "onResume: Permission not granted");
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        View view;
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        Log.d("ScanPaket", "onRequestPermissionsResult: requestCode=" + requestCode + ", grantResults=" + kotlin.collections.d.a(grantResults));
        if (requestCode == this.e) {
            boolean z = ((grantResults.length == 0) ^ true) && grantResults[0] == 0;
            Log.d("ScanPaket", "Permission result: isGranted=" + z);
            if (z) {
                Log.d("ScanPaket", "Permission granted in result, starting camera");
                i();
                return;
            }
            Log.d("ScanPaket", "Permission denied in result, calling checkAndRequestPermission");
            if (!isAdded() || getF14172a() == null || (view = getF14172a()) == null) {
                return;
            }
            view.post(new b());
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ScanPaketFragment.this.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(requireActivity());
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.ge…stance(requireActivity())");
        aVarA.a(new l(aVarA), androidx.core.content.a.d(requireActivity()));
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$l */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class l implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f14565b;

        l(com.google.a.a.a.a aVar) {
            this.f14565b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            try {
                androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f14565b.get();
                ScanPaketFragment scanPaketFragment = ScanPaketFragment.this;
                kotlin.jvm.internal.j.a((Object) bVar, "cameraProvider");
                scanPaketFragment.a(bVar);
            } catch (RuntimeException e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(androidx.camera.lifecycle.b bVar) {
        this.f14542c = bVar;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        PreviewView previewView = b().f;
        kotlin.jvm.internal.j.a((Object) previewView, "binding.previewView");
        previewView.getDisplay().getRealMetrics(displayMetrics);
        int iA = id.anteraja.maa.common.utils.b.a.a(displayMetrics);
        am.a aVar = new am.a();
        PreviewView previewView2 = b().f;
        kotlin.jvm.internal.j.a((Object) previewView2, "binding.previewView");
        Display display = previewView2.getDisplay();
        kotlin.jvm.internal.j.a((Object) display, "binding.previewView.display");
        androidx.camera.a.am amVarC = aVar.d(display.getRotation()).a(iA).c();
        PreviewView previewView3 = b().f;
        kotlin.jvm.internal.j.a((Object) previewView3, "binding.previewView");
        amVarC.a(previewView3.getSurfaceProvider());
        kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ceProvider)\n            }");
        com.google.mlkit.vision.barcode.b bVarA = com.google.mlkit.vision.barcode.d.a();
        kotlin.jvm.internal.j.a((Object) bVarA, "BarcodeScanning.getClient()");
        v.c cVar = new v.c();
        PreviewView previewView4 = b().f;
        kotlin.jvm.internal.j.a((Object) previewView4, "binding.previewView");
        Display display2 = previewView4.getDisplay();
        kotlin.jvm.internal.j.a((Object) display2, "binding.previewView.display");
        androidx.camera.a.v vVarC = cVar.d(display2.getRotation()).a(iA).c();
        vVarC.a(this.f14543d, new a(bVarA));
        kotlin.jvm.internal.j.a((Object) vVarC, "ImageAnalysis.Builder()\n…         })\n            }");
        androidx.camera.a.aw awVarA = new aw.a().a(amVarC).a(vVarC).a();
        kotlin.jvm.internal.j.a((Object) awVarA, "UseCaseGroup.Builder().a…UseCase\n        ).build()");
        try {
            androidx.camera.lifecycle.b bVar2 = this.f14542c;
            if (bVar2 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            bVar2.a();
            androidx.camera.lifecycle.b bVar3 = this.f14542c;
            if (bVar3 == null) {
                kotlin.jvm.internal.j.b("cameraProvider");
            }
            androidx.camera.a.g gVarA = bVar3.a(getViewLifecycleOwner(), new m.a().a(1).a(), awVarA);
            kotlin.jvm.internal.j.a((Object) gVarA, "cameraProvider.bindToLif…seCaseGroup\n            )");
            this.f14541b = gVarA;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "imageProxy", "Landroidx/camera/core/ImageProxy;", "analyze", "id/anteraja/maa/agent/view/ui/ScanPaketFragment$bindPreview$analysisUseCase$1$1"}, k = 3, mv = {1, 1, 15})
    static final class a implements v.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14545b;

        a(com.google.mlkit.vision.barcode.b bVar) {
            this.f14545b = bVar;
        }

        @Override // androidx.camera.a.v.a
        public final void analyze(androidx.camera.a.ac acVar) {
            kotlin.jvm.internal.j.c(acVar, "imageProxy");
            ScanPaketFragment.this.a(this.f14545b, acVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(com.google.mlkit.vision.barcode.b bVar, androidx.camera.a.ac acVar) {
        Image imageG = acVar.g();
        if (imageG != null) {
            androidx.camera.a.ab abVarF = acVar.f();
            kotlin.jvm.internal.j.a((Object) abVarF, "imageProxy.imageInfo");
            com.google.mlkit.vision.common.a aVarA = com.google.mlkit.vision.common.a.a(imageG, abVarF.c());
            kotlin.jvm.internal.j.a((Object) aVarA, "InputImage.fromMediaImag…mageInfo.rotationDegrees)");
            bVar.a(aVarA).a(new e(acVar, bVar)).a(new f(imageG, this, acVar, bVar)).a(new g(imageG, this, acVar, bVar));
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a&\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0012\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00060\u0003H\n¢\u0006\u0002\b\u0007¨\u0006\b"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "barcodes", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onSuccess", "id/anteraja/maa/agent/view/ui/ScanPaketFragment$processImageProxy$1$1"}, k = 3, mv = {1, 1, 15})
    static final class e<TResult> implements com.google.android.gms.j.h<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f14550b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14551c;

        e(androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14550b = acVar;
            this.f14551c = bVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0060  */
        @Override // com.google.android.gms.j.h
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void onSuccess(java.util.List<com.google.mlkit.vision.barcode.a> r5) {
            /*
                r4 = this;
                r0 = r5
                java.util.Collection r0 = (java.util.Collection) r0
                r1 = 0
                r2 = 1
                if (r0 == 0) goto L10
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto Le
                goto L10
            Le:
                r0 = 0
                goto L11
            L10:
                r0 = 1
            L11:
                if (r0 != 0) goto L80
                java.lang.Object r0 = r5.get(r1)
                java.lang.String r3 = "barcodes[0]"
                kotlin.jvm.internal.j.a(r0, r3)
                com.google.mlkit.vision.barcode.a r0 = (com.google.mlkit.vision.barcode.a) r0
                java.lang.String r0 = r0.a()
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0
                if (r0 == 0) goto L2f
                int r0 = r0.length()
                if (r0 != 0) goto L2d
                goto L2f
            L2d:
                r0 = 0
                goto L30
            L2f:
                r0 = 1
            L30:
                if (r0 != 0) goto L80
                id.anteraja.maa.agent.view.ui.bf r0 = id.anteraja.maa.agent.view.ui.ScanPaketFragment.this
                androidx.camera.lifecycle.b r0 = id.anteraja.maa.agent.view.ui.ScanPaketFragment.d(r0)
                r0.a()
                java.lang.Object r5 = r5.get(r1)     // Catch: java.lang.Exception -> L77
                com.google.mlkit.vision.barcode.a r5 = (com.google.mlkit.vision.barcode.a) r5     // Catch: java.lang.Exception -> L77
                if (r5 == 0) goto L60
                java.lang.String r5 = r5.a()     // Catch: java.lang.Exception -> L77
                if (r5 == 0) goto L60
                if (r5 == 0) goto L58
                java.lang.CharSequence r5 = (java.lang.CharSequence) r5     // Catch: java.lang.Exception -> L77
                java.lang.CharSequence r5 = kotlin.text.n.b(r5)     // Catch: java.lang.Exception -> L77
                java.lang.String r5 = r5.toString()     // Catch: java.lang.Exception -> L77
                if (r5 == 0) goto L60
                goto L62
            L58:
                java.lang.NullPointerException r5 = new java.lang.NullPointerException     // Catch: java.lang.Exception -> L77
                java.lang.String r0 = "null cannot be cast to non-null type kotlin.CharSequence"
                r5.<init>(r0)     // Catch: java.lang.Exception -> L77
                throw r5     // Catch: java.lang.Exception -> L77
            L60:
                java.lang.String r5 = ""
            L62:
                r0 = r5
                java.lang.CharSequence r0 = (java.lang.CharSequence) r0     // Catch: java.lang.Exception -> L77
                boolean r0 = kotlin.text.n.a(r0)     // Catch: java.lang.Exception -> L77
                r0 = r0 ^ r2
                if (r0 == 0) goto L80
                id.anteraja.maa.agent.view.ui.bf r0 = id.anteraja.maa.agent.view.ui.ScanPaketFragment.this     // Catch: java.lang.Exception -> L77
                id.anteraja.maa.agent.view.ui.ScanPaketFragment.a(r0, r2)     // Catch: java.lang.Exception -> L77
                id.anteraja.maa.agent.view.ui.bf r0 = id.anteraja.maa.agent.view.ui.ScanPaketFragment.this     // Catch: java.lang.Exception -> L77
                id.anteraja.maa.agent.view.ui.ScanPaketFragment.a(r0, r5)     // Catch: java.lang.Exception -> L77
                goto L80
            L77:
                r5 = move-exception
                r5.printStackTrace()
                id.anteraja.maa.agent.view.ui.bf r5 = id.anteraja.maa.agent.view.ui.ScanPaketFragment.this
                id.anteraja.maa.agent.view.ui.ScanPaketFragment.f(r5)
            L80:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.ScanPaketFragment.e.onSuccess(java.util.List):void");
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/lang/Exception;", "onFailure", "id/anteraja/maa/agent/view/ui/ScanPaketFragment$processImageProxy$1$2"}, k = 3, mv = {1, 1, 15})
    static final class f implements com.google.android.gms.j.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f14552a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ScanPaketFragment f14553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f14554c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14555d;

        f(Image image, ScanPaketFragment scanPaketFragment, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14552a = image;
            this.f14553b = scanPaketFragment;
            this.f14554c = acVar;
            this.f14555d = bVar;
        }

        @Override // com.google.android.gms.j.g
        public final void onFailure(Exception exc) {
            kotlin.jvm.internal.j.c(exc, "it");
            this.f14552a.close();
            this.f14554c.close();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.bf$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012(\u0012&\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005 \u0006*\u0012\u0012\f\u0012\n \u0006*\u0004\u0018\u00010\u00050\u0005\u0018\u00010\u00070\u00040\u0003H\n¢\u0006\u0002\b\b¨\u0006\t"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/google/android/gms/tasks/Task;", BuildConfig.FLAVOR, "Lcom/google/mlkit/vision/barcode/Barcode;", "kotlin.jvm.PlatformType", BuildConfig.FLAVOR, "onComplete", "id/anteraja/maa/agent/view/ui/ScanPaketFragment$processImageProxy$1$3"}, k = 3, mv = {1, 1, 15})
    static final class g<TResult> implements com.google.android.gms.j.f<List<com.google.mlkit.vision.barcode.a>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Image f14556a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ScanPaketFragment f14557b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.camera.a.ac f14558c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ com.google.mlkit.vision.barcode.b f14559d;

        g(Image image, ScanPaketFragment scanPaketFragment, androidx.camera.a.ac acVar, com.google.mlkit.vision.barcode.b bVar) {
            this.f14556a = image;
            this.f14557b = scanPaketFragment;
            this.f14558c = acVar;
            this.f14559d = bVar;
        }

        @Override // com.google.android.gms.j.f
        public final void onComplete(com.google.android.gms.j.l<List<com.google.mlkit.vision.barcode.a>> lVar) {
            kotlin.jvm.internal.j.c(lVar, "it");
            this.f14556a.close();
            this.f14558c.close();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Intent intent = new Intent(requireContext(), (Class<?>) DetailDeliveryActivity.class);
        intent.putExtra("dlvInfoWaybill", str);
        startActivity(intent);
        getParentFragmentManager().c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(boolean z) {
        Context context = getContext();
        Object systemService = context != null ? context.getSystemService("audio") : null;
        if (systemService == null) {
            throw new TypeCastException("null cannot be cast to non-null type android.media.AudioManager");
        }
        ((AudioManager) systemService).adjustVolume(1, 4);
        MediaPlayer.create(requireContext(), b.k.f11214a).start();
    }

    @Override // androidx.fragment.app.e
    public void onDestroyView() {
        super.onDestroyView();
        this.f14543d.shutdown();
        this.f14540a = (ky) null;
        a();
    }
}
