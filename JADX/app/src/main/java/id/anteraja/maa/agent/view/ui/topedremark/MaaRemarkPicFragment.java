package id.anteraja.maa.agent.view.ui.topedremark;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import com.esafirm.imagepicker.model.Image;
import com.karumi.dexter.BuildConfig;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.jp;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0012H\u0002J\"\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J&\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016J\u001a\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020\u001f2\b\u0010$\u001a\u0004\u0018\u00010%H\u0016R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006)"}, d2 = {"Lid/anteraja/maa/agent/view/ui/topedremark/MaaRemarkPicFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaRemarkPicBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaRemarkPicBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaRemarkPicBinding;)V", "taskCode", BuildConfig.FLAVOR, "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "getFileSize", BuildConfig.FLAVOR, "initCamera", "initView", "onActivityResult", "requestCode", BuildConfig.FLAVOR, "resultCode", "data", "Landroid/content/Intent;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRemarkPicFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16340c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jp f16341a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaRemarksViewModel f16342b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f16343d;

    public void c() {
        HashMap map = this.f16343d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    public final jp a() {
        jp jpVar = this.f16341a;
        if (jpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return jpVar;
    }

    public final MaaRemarksViewModel b() {
        MaaRemarksViewModel maaRemarksViewModel = this.f16342b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaRemarksViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/topedremark/MaaRemarkPicFragment$Companion;", BuildConfig.FLAVOR, "()V", "REMARK_REQUEST_CODE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaRemarksViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…rksViewModel::class.java)");
        this.f16342b = (MaaRemarksViewModel) aeVarA;
        jp jpVarA = jp.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) jpVarA, "FragmentMaaRemarkPicBind…flater, container, false)");
        this.f16341a = jpVarA;
        if (jpVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        jpVarA.a((p) this);
        jp jpVar = this.f16341a;
        if (jpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaRemarksViewModel maaRemarksViewModel = this.f16342b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        jpVar.a(maaRemarksViewModel);
        jp jpVar2 = this.f16341a;
        if (jpVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return jpVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
        f();
    }

    private final void d() {
        g();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRemarkPicFragment.this.requireActivity().onBackPressed();
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaRemarkPicFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    private final void e() {
        jp jpVar = this.f16341a;
        if (jpVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        jpVar.f11682c.setOnClickListener(new b());
        jp jpVar2 = this.f16341a;
        if (jpVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        jpVar2.i.setOnClickListener(new c());
        jp jpVar3 = this.f16341a;
        if (jpVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        jpVar3.f11683d.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRemarkPicFragment.this.g();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRemarkPicFragment.this.b().r();
        }
    }

    private final void f() {
        MaaRemarksViewModel maaRemarksViewModel = this.f16342b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaRemarkPicFragment maaRemarkPicFragment = this;
        maaRemarksViewModel.h().a(maaRemarkPicFragment, new e());
        MaaRemarksViewModel maaRemarksViewModel2 = this.f16342b;
        if (maaRemarksViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel2.g().a(maaRemarkPicFragment, new f());
        MaaRemarksViewModel maaRemarksViewModel3 = this.f16342b;
        if (maaRemarksViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel3.i().a(maaRemarkPicFragment, new g());
        MaaRemarksViewModel maaRemarksViewModel4 = this.f16342b;
        if (maaRemarksViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel4.n().a(maaRemarkPicFragment, new h());
        MaaRemarksViewModel maaRemarksViewModel5 = this.f16342b;
        if (maaRemarksViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel5.b().a(maaRemarkPicFragment, new i());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/io/File;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<File> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(File file) {
            if (file != null) {
                MaaRemarkPicFragment.this.b().l().b(true);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lcom/esafirm/imagepicker/model/Image;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Image> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Image image) {
            if (image != null) {
                MaaRemarksViewModel maaRemarksViewModelB = MaaRemarkPicFragment.this.b();
                androidx.fragment.app.f fVarRequireActivity = MaaRemarkPicFragment.this.requireActivity();
                kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
                maaRemarksViewModelB.a((Context) fVarRequireActivity);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<String> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            ImageView imageView = MaaRemarkPicFragment.this.a().j;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.imgKtp");
            imageView.setVisibility(0);
            com.bumptech.glide.b.a(MaaRemarkPicFragment.this).a(str).a(MaaRemarkPicFragment.this.a().j);
            MaaRemarkPicFragment.this.b().m().b(true);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<String> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaRemarkPicFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaRemarkPicFragment.this.b().n().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<Boolean> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = MaaRemarkPicFragment.this.a().k;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.progressBar");
                progressBar.setVisibility(0);
            } else {
                ProgressBar progressBar2 = MaaRemarkPicFragment.this.a().k;
                kotlin.jvm.internal.j.a((Object) progressBar2, "binding.progressBar");
                progressBar2.setVisibility(8);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        Dexter.withContext(requireActivity()).withPermissions("android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE").withListener(new j()).check();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\nH\u0016¨\u0006\u000b"}, d2 = {"id/anteraja/maa/agent/view/ui/topedremark/MaaRemarkPicFragment$initCamera$1", "Lcom/karumi/dexter/listener/multi/MultiplePermissionsListener;", "onPermissionRationaleShouldBeShown", BuildConfig.FLAVOR, "p0", BuildConfig.FLAVOR, "Lcom/karumi/dexter/listener/PermissionRequest;", "p1", "Lcom/karumi/dexter/PermissionToken;", "onPermissionsChecked", "Lcom/karumi/dexter/MultiplePermissionsReport;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class j implements MultiplePermissionsListener {
        j() {
        }

        @Override // com.karumi.dexter.listener.multi.MultiplePermissionsListener
        public void onPermissionsChecked(MultiplePermissionsReport p0) {
            if (p0 == null || !p0.areAllPermissionsGranted()) {
                return;
            }
            com.esafirm.imagepicker.features.a.a(MaaRemarkPicFragment.this).a().b(b.m.f).a(20005);
        }

        @Override // com.karumi.dexter.listener.multi.MultiplePermissionsListener
        public void onPermissionRationaleShouldBeShown(List<PermissionRequest> p0, PermissionToken p1) {
            if (p1 != null) {
                p1.continuePermissionRequest();
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (resultCode == -1 && data != null) {
            Image imageB = com.esafirm.imagepicker.features.a.b(data);
            kotlin.jvm.internal.j.a((Object) imageB, "ImagePicker.getFirstImageOrNull(data)");
            if (requestCode == 20005) {
                MaaRemarksViewModel maaRemarksViewModel = this.f16342b;
                if (maaRemarksViewModel == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaRemarksViewModel.c(imageB.getF4495d());
                MaaRemarksViewModel maaRemarksViewModel2 = this.f16342b;
                if (maaRemarksViewModel2 == null) {
                    kotlin.jvm.internal.j.b("viewModel");
                }
                maaRemarksViewModel2.g().b(imageB);
            }
        }
        super.onActivityResult(requestCode, resultCode, data);
    }
}
