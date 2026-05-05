package id.anteraja.maa.agent.view.ui.delivery;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.camera.a.aa;
import androidx.camera.a.am;
import androidx.camera.a.m;
import androidx.camera.a.z;
import androidx.camera.view.PreviewView;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import androidx.lifecycle.x;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.R;
import id.anteraja.maa.agent.b.kg;
import id.anteraja.maa.agent.viewmodel.DeliveryViewModel;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0002J\b\u0010\u0018\u001a\u00020\u0017H\u0002J\b\u0010\u0019\u001a\u00020\u0017H\u0002J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u0010H\u0002J\"\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J&\u0010!\u001a\u0004\u0018\u00010\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J-\u0010)\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\f2\u000e\u0010*\u001a\n\u0012\u0006\b\u0001\u0012\u00020,0+2\u0006\u0010-\u001a\u00020.H\u0016¢\u0006\u0002\u0010/J\u001a\u00100\u001a\u00020\u00172\u0006\u00101\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u00102\u001a\u00020\u0017H\u0002J\b\u00103\u001a\u00020\u0017H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0013\u0010\u0014¨\u00065"}, d2 = {"Lid/anteraja/maa/agent/view/ui/delivery/PicDeliveryFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPicDeliveryBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPicDeliveryBinding;", "binding$delegate", "Lkotlin/Lazy;", "imageCapture", "Landroidx/camera/core/ImageCapture;", "imgType", BuildConfig.FLAVOR, "photoFile", "Ljava/io/File;", "photoUri", "Landroid/net/Uri;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;", "viewModel$delegate", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "checkCameraPermissionAndStart", "copyUriToFile", "uri", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onRequestPermissionsResult", "permissions", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "grantResults", BuildConfig.FLAVOR, "(I[Ljava/lang/String;[I)V", "onViewCreated", "view", "startCamera", "takePhoto", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PicDeliveryFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15597a = {t.a(new r(t.b(PicDeliveryFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentPicDeliveryBinding;")), t.a(new r(t.b(PicDeliveryFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DeliveryViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f15598b = new c(null);
    private static final int h = 1001;
    private File e;
    private z f;
    private HashMap i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15599c = kotlin.i.a(new j());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Lazy f15600d = ae.a(this, t.b(DeliveryViewModel.class), new a(this), new b(this));
    private int g = R.styleable.AppCompatTheme_textAppearanceListItemSmall;

    /* JADX INFO: Access modifiers changed from: private */
    public final kg c() {
        Lazy lazy = this.f15599c;
        KProperty kProperty = f15597a[0];
        return (kg) lazy.b();
    }

    public final DeliveryViewModel a() {
        Lazy lazy = this.f15600d;
        KProperty kProperty = f15597a[1];
        return (DeliveryViewModel) lazy.b();
    }

    public void b() {
        HashMap map = this.i;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentPicDeliveryBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class j extends Lambda implements Function0<kg> {
        j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final kg a() {
            return kg.a(PicDeliveryFragment.this.getLayoutInflater());
        }
    }

    public PicDeliveryFragment() {
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lid/anteraja/maa/agent/view/ui/delivery/PicDeliveryFragment$Companion;", BuildConfig.FLAVOR, "()V", "CAMERA_PERMISSION_REQUEST_CODE", BuildConfig.FLAVOR, "REQUEST_CODE_PICK_IMAGE", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        kg kgVarC = c();
        kotlin.jvm.internal.j.a((Object) kgVarC, "binding");
        return kgVarC.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        int i2 = R.styleable.AppCompatTheme_textAppearanceListItemSmall;
        if (arguments != null) {
            i2 = arguments.getInt("imgType", R.styleable.AppCompatTheme_textAppearanceListItemSmall);
        }
        this.g = i2;
        h();
        d();
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.fragment.b.a(PicDeliveryFragment.this).d();
        }
    }

    private final void d() {
        c().f11728a.setOnClickListener(new d());
        c().f11731d.setOnClickListener(new e());
        c().e.setOnClickListener(new f());
        c().k.setOnClickListener(new g());
        c().f11729b.setOnClickListener(new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intent intent = new Intent("android.intent.action.PICK");
            intent.setType("image/*");
            PicDeliveryFragment.this.startActivityForResult(intent, 1002);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15601a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15601a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15601a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15602a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f15602a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f15602a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PicDeliveryFragment.this.g();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PicDeliveryFragment.this.c().i.setImageURI(null);
            ImageView imageView = PicDeliveryFragment.this.c().i;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.previewView");
            imageView.setVisibility(8);
            LinearLayout linearLayout = PicDeliveryFragment.this.c().h;
            kotlin.jvm.internal.j.a((Object) linearLayout, "binding.llSubmit");
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = PicDeliveryFragment.this.c().g;
            kotlin.jvm.internal.j.a((Object) linearLayout2, "binding.llFooterMenu");
            linearLayout2.setVisibility(0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            File file = PicDeliveryFragment.this.e;
            if (file != null) {
                DeliveryViewModel deliveryViewModelA = PicDeliveryFragment.this.a();
                int i = PicDeliveryFragment.this.g;
                androidx.fragment.app.f fVarRequireActivity = PicDeliveryFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                deliveryViewModelA.a(file, i, fVarRequireActivity);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                int i = PicDeliveryFragment.this.g;
                if (i == 101) {
                    androidx.navigation.fragment.b.a(PicDeliveryFragment.this).c();
                } else {
                    if (i != 103) {
                        return;
                    }
                    androidx.navigation.fragment.b.a(PicDeliveryFragment.this).d();
                }
            }
        }
    }

    private final void e() {
        a().l().a(getViewLifecycleOwner(), new i());
    }

    private final void f() {
        com.google.a.a.a.a<androidx.camera.lifecycle.b> aVarA = androidx.camera.lifecycle.b.a(requireActivity());
        kotlin.jvm.internal.j.a((Object) aVarA, "ProcessCameraProvider.ge…stance(requireActivity())");
        aVarA.a(new k(aVarA), androidx.core.content.a.d(requireActivity()));
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "run"}, k = 3, mv = {1, 1, 15})
    static final class k implements Runnable {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.google.a.a.a.a f15611b;

        k(com.google.a.a.a.a aVar) {
            this.f15611b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            androidx.camera.lifecycle.b bVar = (androidx.camera.lifecycle.b) this.f15611b.get();
            am amVarC = new am.a().c();
            PreviewView previewView = PicDeliveryFragment.this.c().l;
            kotlin.jvm.internal.j.a((Object) previewView, "binding.viewFinder");
            amVarC.a(previewView.getSurfaceProvider());
            kotlin.jvm.internal.j.a((Object) amVarC, "Preview.Builder()\n      …ovider)\n                }");
            PicDeliveryFragment.this.f = new z.a().a(1).c();
            m mVar = m.f1227b;
            kotlin.jvm.internal.j.a((Object) mVar, "CameraSelector.DEFAULT_BACK_CAMERA");
            try {
                bVar.a();
                bVar.a(PicDeliveryFragment.this.getViewLifecycleOwner(), mVar, amVarC, PicDeliveryFragment.this.f);
            } catch (Exception e) {
                Log.e("CameraX", "Use case binding failed", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        z zVar = this.f;
        if (zVar != null) {
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
            File file = new File(contextRequireContext.getCacheDir(), "captured_" + System.currentTimeMillis() + ".jpg");
            this.e = file;
            try {
                if (file == null) {
                    kotlin.jvm.internal.j.a();
                }
                z.j jVarA = new z.j.a(file).a();
                kotlin.jvm.internal.j.a((Object) jVarA, "ImageCapture.OutputFileO…lder(photoFile!!).build()");
                zVar.b(jVarA, androidx.core.content.a.d(requireContext()), new l());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"id/anteraja/maa/agent/view/ui/delivery/PicDeliveryFragment$takePhoto$1", "Landroidx/camera/core/ImageCapture$OnImageSavedCallback;", "onError", BuildConfig.FLAVOR, "exception", "Landroidx/camera/core/ImageCaptureException;", "onImageSaved", "outputFileResults", "Landroidx/camera/core/ImageCapture$OutputFileResults;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements z.i {
        l() {
        }

        @Override // androidx.camera.a.z.i
        public void a(z.k kVar) {
            kotlin.jvm.internal.j.c(kVar, "outputFileResults");
            Uri uriFromFile = Uri.fromFile(PicDeliveryFragment.this.e);
            ImageView imageView = PicDeliveryFragment.this.c().i;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.previewView");
            imageView.setVisibility(0);
            com.bumptech.glide.b.a(PicDeliveryFragment.this.requireActivity()).a(uriFromFile).f().a(PicDeliveryFragment.this.c().i);
            LinearLayout linearLayout = PicDeliveryFragment.this.c().g;
            kotlin.jvm.internal.j.a((Object) linearLayout, "binding.llFooterMenu");
            linearLayout.setVisibility(8);
            LinearLayout linearLayout2 = PicDeliveryFragment.this.c().h;
            kotlin.jvm.internal.j.a((Object) linearLayout2, "binding.llSubmit");
            linearLayout2.setVisibility(0);
        }

        @Override // androidx.camera.a.z.i
        public void a(aa aaVar) {
            kotlin.jvm.internal.j.c(aaVar, "exception");
            Log.e("CameraX", "Photo capture failed: " + aaVar.getMessage(), aaVar);
        }
    }

    private final void h() {
        if (androidx.core.content.a.b(requireContext(), "android.permission.CAMERA") == 0) {
            f();
        } else {
            requestPermissions(new String[]{"android.permission.CAMERA"}, h);
        }
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1002 && resultCode == -1) {
            Uri data2 = data != null ? data.getData() : null;
            if (data2 != null) {
                ImageView imageView = c().i;
                kotlin.jvm.internal.j.a((Object) imageView, "binding.previewView");
                imageView.setVisibility(0);
                c().i.setImageURI(data2);
                LinearLayout linearLayout = c().g;
                kotlin.jvm.internal.j.a((Object) linearLayout, "binding.llFooterMenu");
                linearLayout.setVisibility(8);
                LinearLayout linearLayout2 = c().h;
                kotlin.jvm.internal.j.a((Object) linearLayout2, "binding.llSubmit");
                linearLayout2.setVisibility(0);
                this.e = a(data2);
                StringBuilder sb = new StringBuilder();
                sb.append("Saved file: ");
                File file = this.e;
                sb.append(file != null ? file.getAbsolutePath() : null);
                Log.d("ImagePicker", sb.toString());
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.j.c(permissions, "permissions");
        kotlin.jvm.internal.j.c(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == h) {
            if ((!(grantResults.length == 0)) && grantResults[0] == 0) {
                f();
            } else {
                Toast.makeText(getContext(), "Camera permission denied", 0).show();
            }
        }
    }

    private final File a(Uri uri) throws IOException {
        Context contextRequireContext = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
        InputStream inputStreamOpenInputStream = contextRequireContext.getContentResolver().openInputStream(uri);
        if (inputStreamOpenInputStream == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) inputStreamOpenInputStream, "requireContext().content…er.openInputStream(uri)!!");
        Context contextRequireContext2 = requireContext();
        kotlin.jvm.internal.j.a((Object) contextRequireContext2, "requireContext()");
        File fileCreateTempFile = File.createTempFile("picked_image", ".jpg", contextRequireContext2.getCacheDir());
        kotlin.jvm.internal.j.a((Object) fileCreateTempFile, "tempFile");
        FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
        Throwable th = (Throwable) null;
        try {
            kotlin.io.a.a(inputStreamOpenInputStream, fileOutputStream, 0, 2, null);
            kotlin.io.b.a(fileOutputStream, th);
            return fileCreateTempFile;
        } finally {
        }
    }
}
