package id.anteraja.maa.agent.view.ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hi;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.w, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J&\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0016"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDialogChangePasswordFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentDialogChangePassBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentDialogChangePassBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "bindViewEvent", BuildConfig.FLAVOR, "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDialogChangePasswordFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f16365a = {kotlin.jvm.internal.t.a(new kotlin.jvm.internal.r(kotlin.jvm.internal.t.b(MaaDialogChangePasswordFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentDialogChangePassBsdBinding;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f16366b = kotlin.i.a(new c());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f16367c;

    /* JADX INFO: Access modifiers changed from: private */
    public final hi h() {
        Lazy lazy = this.f16366b;
        KProperty kProperty = f16365a[0];
        return (hi) lazy.b();
    }

    private final void i() {
    }

    public void g() {
        HashMap map = this.f16367c;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        g();
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.w$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentDialogChangePassBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class c extends Lambda implements Function0<hi> {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final hi a() {
            return hi.a(MaaDialogChangePasswordFragment.this.getLayoutInflater());
        }
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        hi hiVarH = h();
        kotlin.jvm.internal.j.a((Object) hiVarH, "binding");
        return hiVarH.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        i();
        j();
    }

    private final void j() {
        h().f11534a.setOnClickListener(new a());
        h().f11535b.setOnClickListener(new b());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.w$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(MaaDialogChangePasswordFragment.this.requireContext(), b.e.W));
            ConstraintLayout constraintLayout = MaaDialogChangePasswordFragment.this.h().f11536c;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clDialogChangePassword");
            constraintLayout.setBackground(androidx.core.content.a.a(MaaDialogChangePasswordFragment.this.requireContext(), b.e.U));
            Context contextRequireContext = MaaDialogChangePasswordFragment.this.requireContext();
            kotlin.jvm.internal.j.a((Object) contextRequireContext, "requireContext()");
            MaaDialogChangePasswordFragment.this.requireActivity().startActivity(id.anteraja.maa.common.utils.w.b(contextRequireContext, MaaChangePasswordActivity.class));
            MaaDialogChangePasswordFragment.this.a();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.w$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setBackground(androidx.core.content.a.a(MaaDialogChangePasswordFragment.this.requireContext(), b.e.W));
            ConstraintLayout constraintLayout = MaaDialogChangePasswordFragment.this.h().f11536c;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clDialogChangePassword");
            constraintLayout.setBackground(androidx.core.content.a.a(MaaDialogChangePasswordFragment.this.requireContext(), b.e.U));
            MaaDialogChangePasswordFragment.this.a();
        }
    }
}
