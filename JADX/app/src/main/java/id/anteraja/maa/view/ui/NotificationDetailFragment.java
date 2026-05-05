package id.anteraja.maa.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.ai;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.b.z;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.db.service.model.NonFirebaseNotifDb;
import id.anteraja.maa.viewmodel.NonFirebaseNotifViewModel;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.text.n;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0002J\b\u0010\u0010\u001a\u00020\u000fH\u0002J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000b\u0010\f¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/view/ui/NotificationDetailFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/databinding/FragmentNotificationDetailBinding;", "getBinding", "()Lid/anteraja/maa/databinding/FragmentNotificationDetailBinding;", "binding$delegate", "Lkotlin/Lazy;", "viewModel", "Lid/anteraja/maa/viewmodel/NonFirebaseNotifViewModel;", "getViewModel", "()Lid/anteraja/maa/viewmodel/NonFirebaseNotifViewModel;", "viewModel$delegate", "bindViewModel", BuildConfig.FLAVOR, "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "app_release"}, k = 1, mv = {1, 1, 15})
public final class NotificationDetailFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16936a = {t.a(new r(t.b(NotificationDetailFragment.class), "binding", "getBinding()Lid/anteraja/maa/databinding/FragmentNotificationDetailBinding;")), t.a(new r(t.b(NotificationDetailFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/viewmodel/NonFirebaseNotifViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f16937b = kotlin.i.a(new d());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f16938c = ae.a(this, t.b(NonFirebaseNotifViewModel.class), new a(this), new b(this));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashMap f16939d;

    private final z b() {
        Lazy lazy = this.f16937b;
        KProperty kProperty = f16936a[0];
        return (z) lazy.b();
    }

    private final NonFirebaseNotifViewModel c() {
        Lazy lazy = this.f16938c;
        KProperty kProperty = f16936a[1];
        return (NonFirebaseNotifViewModel) lazy.b();
    }

    public void a() {
        HashMap map = this.f16939d;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/databinding/FragmentNotificationDetailBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class d extends Lambda implements Function0<z> {
        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final z a() {
            return z.a(NotificationDetailFragment.this.getLayoutInflater());
        }
    }

    public NotificationDetailFragment() {
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        z zVarB = b();
        kotlin.jvm.internal.j.a((Object) zVarB, "binding");
        return zVarB.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            androidx.navigation.fragment.b.a(NotificationDetailFragment.this).c();
        }
    }

    private final void d() {
        b().f16442a.setOnClickListener(new c());
    }

    private final void e() {
        String validFrom;
        List<NonFirebaseNotifDb> listA = c().c().a();
        NonFirebaseNotifDb nonFirebaseNotifDb = listA != null ? listA.get(c().getL()) : null;
        String fileUrl = nonFirebaseNotifDb != null ? nonFirebaseNotifDb.getFileUrl() : null;
        if (!(fileUrl == null || n.a((CharSequence) fileUrl))) {
            ImageView imageView = b().f16443b;
            kotlin.jvm.internal.j.a((Object) imageView, "binding.ivHeader");
            imageView.setVisibility(0);
            kotlin.jvm.internal.j.a((Object) com.bumptech.glide.b.b(new CommonLib().a()).a(nonFirebaseNotifDb != null ? nonFirebaseNotifDb.getFileUrl() : null).j().a(b().f16443b), "Glide.with(CommonLib().g…  .into(binding.ivHeader)");
        } else {
            ImageView imageView2 = b().f16443b;
            kotlin.jvm.internal.j.a((Object) imageView2, "binding.ivHeader");
            imageView2.setVisibility(8);
        }
        TextView textView = b().e;
        kotlin.jvm.internal.j.a((Object) textView, "binding.tvTitle");
        textView.setText(nonFirebaseNotifDb != null ? nonFirebaseNotifDb.getTitle() : null);
        TextView textView2 = b().f16444c;
        kotlin.jvm.internal.j.a((Object) textView2, "binding.tvDate");
        StringUtils stringUtils = StringUtils.f16651a;
        if (nonFirebaseNotifDb == null || (validFrom = nonFirebaseNotifDb.getValidFrom()) == null) {
            validFrom = BuildConfig.FLAVOR;
        }
        textView2.setText(stringUtils.c(validFrom, "yyyy-MM-dd", "dd MMM yyyy"));
        TextView textView3 = b().f16445d;
        kotlin.jvm.internal.j.a((Object) textView3, "binding.tvDesc");
        textView3.setText(nonFirebaseNotifDb != null ? nonFirebaseNotifDb.getDescription() : null);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16940a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f16940a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16940a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ai viewModelStore = fVarRequireActivity.getViewModelStore();
            kotlin.jvm.internal.j.a((Object) viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelProvider$Factory;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$activityViewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ah.b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f16941a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.fragment.app.e eVar) {
            super(0);
            this.f16941a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ah.b a() {
            androidx.fragment.app.f fVarRequireActivity = this.f16941a.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            ah.b defaultViewModelProviderFactory = fVarRequireActivity.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.j.a((Object) defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }
}
