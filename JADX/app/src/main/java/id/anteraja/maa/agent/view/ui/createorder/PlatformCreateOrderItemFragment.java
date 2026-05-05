package id.anteraja.maa.agent.view.ui.createorder;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ArrayAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.app.c;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.w;
import androidx.lifecycle.x;
import androidx.navigation.v;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.kj;
import id.anteraja.maa.agent.model.response.MaaItemCategory;
import id.anteraja.maa.agent.viewmodel.MaaCreateOrderViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.CustomSpinnerDialogListener;
import id.anteraja.maa.common.utils.StringUtils;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontTextView;
import id.anteraja.maa.db.service.model.MaaPackaging;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n*\u0003\n\r\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020#H\u0002J\b\u0010%\u001a\u00020#H\u0002J&\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\u001a\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020'2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u00100\u001a\u00020#H\u0002J\b\u00101\u001a\u00020#H\u0002J\b\u00102\u001a\u00020#H\u0002J\u0010\u00103\u001a\u00020#2\u0006\u00104\u001a\u00020'H\u0002J\b\u00105\u001a\u00020#H\u0002J\u0010\u00106\u001a\u00020#2\u0006\u00104\u001a\u00020'H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082.¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentPlatformCreateOrderItemBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentPlatformCreateOrderItemBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentPlatformCreateOrderItemBinding;)V", "dialogListener", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$dialogListener$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$dialogListener$1;", "dimensionTextWatcher", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$dimensionTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$dimensionTextWatcher$1;", "itemValueTextWatcher", "id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$itemValueTextWatcher$1", "Lid/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$itemValueTextWatcher$1;", "lastValue", BuildConfig.FLAVOR, "mFirebaseAnalytics", "Lcom/google/firebase/analytics/FirebaseAnalytics;", "getMFirebaseAnalytics", "()Lcom/google/firebase/analytics/FirebaseAnalytics;", "setMFirebaseAnalytics", "(Lcom/google/firebase/analytics/FirebaseAnalytics;)V", "popupTotalWeight", "Landroid/widget/PopupWindow;", "spinnerCategoryAdapter", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "spinnerItemValueAdapter", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaCreateOrderViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populateCategoryList", "populateItemValueList", "sendEventLog", "showActualWeightDialog", "anchorView", "showPackingSpinnerDialog", "showTotalWeightInfoDialog", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class PlatformCreateOrderItemFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kj f15128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayAdapter<String> f15129b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayAdapter<String> f15130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaCreateOrderViewModel f15131d;
    private FirebaseAnalytics e;
    private PopupWindow f;
    private final k g = new k();
    private final m h = new m();
    private final l i = new l();
    private HashMap j;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f15140a = new h();

        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
        }
    }

    public void b() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        b();
    }

    public static final /* synthetic */ MaaCreateOrderViewModel a(PlatformCreateOrderItemFragment platformCreateOrderItemFragment) {
        MaaCreateOrderViewModel maaCreateOrderViewModel = platformCreateOrderItemFragment.f15131d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaCreateOrderViewModel;
    }

    public static final /* synthetic */ ArrayAdapter c(PlatformCreateOrderItemFragment platformCreateOrderItemFragment) {
        ArrayAdapter<String> arrayAdapter = platformCreateOrderItemFragment.f15129b;
        if (arrayAdapter == null) {
            kotlin.jvm.internal.j.b("spinnerCategoryAdapter");
        }
        return arrayAdapter;
    }

    public final kj a() {
        kj kjVar = this.f15128a;
        if (kjVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return kjVar;
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        ae aeVarA = new ah(requireActivity()).a(MaaCreateOrderViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(requir…derViewModel::class.java)");
        this.f15131d = (MaaCreateOrderViewModel) aeVarA;
        kj kjVarA = kj.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) kjVarA, "FragmentPlatformCreateOr…flater, container, false)");
        this.f15128a = kjVarA;
        if (kjVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVarA.a((androidx.lifecycle.p) this);
        kj kjVar = this.f15128a;
        if (kjVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15131d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        kjVar.a(maaCreateOrderViewModel);
        kj kjVar2 = this.f15128a;
        if (kjVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return kjVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.e = FirebaseAnalytics.getInstance(requireActivity());
        c();
        e();
        d();
    }

    private final void c() {
        g();
        h();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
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
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = PlatformCreateOrderItemFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).g().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void d() {
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15131d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        PlatformCreateOrderItemFragment platformCreateOrderItemFragment = this;
        maaCreateOrderViewModel.g().a(platformCreateOrderItemFragment, new g());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15131d;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel2.S().a(platformCreateOrderItemFragment, h.f15140a);
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f15131d;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel3.F().a(platformCreateOrderItemFragment, new i());
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f15131d;
        if (maaCreateOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel4.Q().a(platformCreateOrderItemFragment, new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<String> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).k(str);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                PlatformCreateOrderItemFragment.this.f();
                PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).br();
                PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).bK();
                PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).bx();
                androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.i.a();
                kotlin.jvm.internal.j.a((Object) oVarA, "PlatformCreateOrderItemF…gmentToDurationFragment()");
                v.a(PlatformCreateOrderItemFragment.this.a().d()).a(oVarA);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderItemFragment.this.requireActivity().onBackPressed();
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderItemFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    private final void e() {
        kj kjVar = this.f15128a;
        if (kjVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar.f11740c.setOnClickListener(new a());
        kj kjVar2 = this.f15128a;
        if (kjVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar2.j.setOnClickListener(new b());
        kj kjVar3 = this.f15128a;
        if (kjVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar3.o.setOnClickListener(new c());
        kj kjVar4 = this.f15128a;
        if (kjVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar4.f11741d.setOnClickListener(new d());
        kj kjVar5 = this.f15128a;
        if (kjVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar5.z.setOnClickListener(new e());
        kj kjVar6 = this.f15128a;
        if (kjVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar6.A.setOnClickListener(new f());
        kj kjVar7 = this.f15128a;
        if (kjVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar7.i.addTextChangedListener(this.i);
        kj kjVar8 = this.f15128a;
        if (kjVar8 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar8.l.addTextChangedListener(this.i);
        kj kjVar9 = this.f15128a;
        if (kjVar9 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar9.s.addTextChangedListener(this.i);
        kj kjVar10 = this.f15128a;
        if (kjVar10 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar10.k.addTextChangedListener(this.i);
        kj kjVar11 = this.f15128a;
        if (kjVar11 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        kjVar11.p.addTextChangedListener(this.h);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            new c.a(PlatformCreateOrderItemFragment.this.requireContext()).a(PlatformCreateOrderItemFragment.c(PlatformCreateOrderItemFragment.this), new DialogInterface.OnClickListener() { // from class: id.anteraja.maa.agent.view.ui.createorder.PlatformCreateOrderItemFragment.b.1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    MaaCreateOrderViewModel maaCreateOrderViewModelA = PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this);
                    ArrayList<MaaItemCategory> arrayListA = PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).Y().a();
                    if (arrayListA == null) {
                        kotlin.jvm.internal.j.a();
                    }
                    MaaItemCategory maaItemCategory = arrayListA.get(i);
                    kotlin.jvm.internal.j.a((Object) maaItemCategory, "viewModel.itemCategories.value!![which]");
                    maaCreateOrderViewModelA.a(maaItemCategory);
                }
            }).b().show();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderItemFragment.this.i();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).bd() && PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).bf()) {
                if (kotlin.jvm.internal.j.a((Object) PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).S().a(), (Object) true)) {
                    if (PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).bh()) {
                        PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).aX();
                    }
                } else {
                    PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).br();
                    PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).bx();
                    androidx.navigation.o oVarA = id.anteraja.maa.agent.view.ui.createorder.i.a();
                    kotlin.jvm.internal.j.a((Object) oVarA, "PlatformCreateOrderItemF…gmentToDurationFragment()");
                    v.a(PlatformCreateOrderItemFragment.this.a().d()).a(oVarA);
                }
            }
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = PlatformCreateOrderItemFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderItemFragment platformCreateOrderItemFragment = PlatformCreateOrderItemFragment.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            platformCreateOrderItemFragment.a(view);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            PlatformCreateOrderItemFragment platformCreateOrderItemFragment = PlatformCreateOrderItemFragment.this;
            kotlin.jvm.internal.j.a((Object) view, "it");
            platformCreateOrderItemFragment.b(view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f() {
        Bundle bundle = new Bundle();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15131d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("item_name", maaCreateOrderViewModel.D().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15131d;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("item_category", maaCreateOrderViewModel2.E().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f15131d;
        if (maaCreateOrderViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("item_weight", maaCreateOrderViewModel3.J().a());
        MaaCreateOrderViewModel maaCreateOrderViewModel4 = this.f15131d;
        if (maaCreateOrderViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("is_fragile", String.valueOf(maaCreateOrderViewModel4.P().a()));
        StringBuilder sb = new StringBuilder();
        MaaCreateOrderViewModel maaCreateOrderViewModel5 = this.f15131d;
        if (maaCreateOrderViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        sb.append(maaCreateOrderViewModel5.O().a());
        sb.append('x');
        MaaCreateOrderViewModel maaCreateOrderViewModel6 = this.f15131d;
        if (maaCreateOrderViewModel6 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        sb.append(maaCreateOrderViewModel6.M().a());
        sb.append('x');
        MaaCreateOrderViewModel maaCreateOrderViewModel7 = this.f15131d;
        if (maaCreateOrderViewModel7 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        sb.append(maaCreateOrderViewModel7.N().a());
        bundle.putString("item_dimensions", sb.toString());
        MaaCreateOrderViewModel maaCreateOrderViewModel8 = this.f15131d;
        if (maaCreateOrderViewModel8 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bundle.putString("item_notes", maaCreateOrderViewModel8.X().a());
        FirebaseAnalytics firebaseAnalytics = this.e;
        if (firebaseAnalytics != null) {
            firebaseAnalytics.a("confirm_item_details", bundle);
        }
    }

    private final void g() {
        ArrayList arrayList = new ArrayList();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15131d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaCreateOrderViewModel.Y().a();
        MaaCreateOrderViewModel maaCreateOrderViewModel2 = this.f15131d;
        if (maaCreateOrderViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ArrayList<MaaItemCategory> arrayListA = maaCreateOrderViewModel2.Y().a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) arrayListA, "viewModel.itemCategories.value!!");
        int size = arrayListA.size();
        for (int i2 = 0; i2 < size; i2++) {
            MaaCreateOrderViewModel maaCreateOrderViewModel3 = this.f15131d;
            if (maaCreateOrderViewModel3 == null) {
                kotlin.jvm.internal.j.b("viewModel");
            }
            ArrayList<MaaItemCategory> arrayListA2 = maaCreateOrderViewModel3.Y().a();
            if (arrayListA2 == null) {
                kotlin.jvm.internal.j.a();
            }
            arrayList.add(arrayListA2.get(i2).getDescriptionId());
        }
        this.f15129b = new n(arrayList, requireContext(), b.g.dY, arrayList);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$populateCategoryList$2", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f15147b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int position) {
            return position != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        n(ArrayList arrayList, Context context, int i, List list) {
            super(context, i, list);
            this.f15147b = arrayList;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int position, View convertView, ViewGroup parent) {
            kotlin.jvm.internal.j.c(parent, "parent");
            View view = super.getView(position, convertView, parent);
            kotlin.jvm.internal.j.a((Object) view, "super.getView(position, convertView, parent)");
            if (view != null) {
                FontTextView fontTextView = (FontTextView) view;
                if (position == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    private final void h() {
        new ArrayList();
        MaaCreateOrderViewModel maaCreateOrderViewModel = this.f15131d;
        if (maaCreateOrderViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        ArrayList<String> arrayListA = maaCreateOrderViewModel.I().a();
        Context contextRequireContext = requireContext();
        int i2 = b.g.dY;
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        this.f15130c = new o(arrayListA, contextRequireContext, i2, arrayListA, this);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\"\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\f¸\u0006\u0000"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$populateItemValueList$1$1", "Landroid/widget/ArrayAdapter;", BuildConfig.FLAVOR, "getView", "Landroid/view/View;", "position", BuildConfig.FLAVOR, "convertView", "parent", "Landroid/view/ViewGroup;", "isEnabled", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o extends ArrayAdapter<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ArrayList f15148a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ PlatformCreateOrderItemFragment f15149b;

        @Override // android.widget.BaseAdapter, android.widget.ListAdapter
        public boolean isEnabled(int i) {
            return i != 0;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(ArrayList arrayList, Context context, int i, List list, PlatformCreateOrderItemFragment platformCreateOrderItemFragment) {
            super(context, i, list);
            this.f15148a = arrayList;
            this.f15149b = platformCreateOrderItemFragment;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            kotlin.jvm.internal.j.c(viewGroup, "parent");
            View view2 = super.getView(i, view, viewGroup);
            kotlin.jvm.internal.j.a((Object) view2, "super.getView(position, convertView, parent)");
            if (view2 != null) {
                FontTextView fontTextView = (FontTextView) view2;
                if (i == 0) {
                    fontTextView.setTextColor(-7829368);
                } else {
                    fontTextView.setTextColor(-16777216);
                }
                return view2;
            }
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.common.utils.ui.FontTextView");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i() {
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        id.anteraja.maa.common.utils.m.a((Activity) fVarRequireActivity, true, (CustomSpinnerDialogListener) this.g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view) {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a((Activity) fVarRequireActivity);
        View viewInflate = getLayoutInflater().inflate(b.g.bb, (ViewGroup) null);
        this.f = new PopupWindow(viewInflate, -2, -2, true);
        viewInflate.setOnTouchListener(new q());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        PopupWindow popupWindow = this.f;
        if (popupWindow != null) {
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            Window window = fVarRequireActivity2.getWindow();
            kotlin.jvm.internal.j.a((Object) window, "requireActivity().window");
            popupWindow.showAtLocation(window.getDecorView(), 8388659, view.getWidth(), iArr[1] + view.getHeight());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 15})
    static final class q implements View.OnTouchListener {
        q() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow = PlatformCreateOrderItemFragment.this.f;
            if (popupWindow == null) {
                return true;
            }
            popupWindow.dismiss();
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(View view) {
        UiHelper uiHelper = UiHelper.f16652a;
        androidx.fragment.app.f fVarRequireActivity = requireActivity();
        kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
        uiHelper.a((Activity) fVarRequireActivity);
        View viewInflate = getLayoutInflater().inflate(b.g.bc, (ViewGroup) null);
        this.f = new PopupWindow(viewInflate, -2, -2, true);
        viewInflate.setOnTouchListener(new p());
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        PopupWindow popupWindow = this.f;
        if (popupWindow != null) {
            androidx.fragment.app.f fVarRequireActivity2 = requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity2, "requireActivity()");
            Window window = fVarRequireActivity2.getWindow();
            kotlin.jvm.internal.j.a((Object) window, "requireActivity().window");
            popupWindow.showAtLocation(window.getDecorView(), 8388659, view.getWidth(), iArr[1] + view.getHeight());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "<anonymous parameter 0>", "Landroid/view/View;", "kotlin.jvm.PlatformType", "<anonymous parameter 1>", "Landroid/view/MotionEvent;", "onTouch"}, k = 3, mv = {1, 1, 15})
    static final class p implements View.OnTouchListener {
        p() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            PopupWindow popupWindow = PlatformCreateOrderItemFragment.this.f;
            if (popupWindow == null) {
                return true;
            }
            popupWindow.dismiss();
            return true;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$dialogListener$1", "Lid/anteraja/maa/common/utils/CustomSpinnerDialogListener;", "onItemSelected", BuildConfig.FLAVOR, "packaging", "Lid/anteraja/maa/db/service/model/MaaPackaging;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements CustomSpinnerDialogListener {
        k() {
        }

        @Override // id.anteraja.maa.common.utils.CustomSpinnerDialogListener
        public void a(MaaPackaging maaPackaging) {
            kotlin.jvm.internal.j.c(maaPackaging, "packaging");
            if (kotlin.jvm.internal.j.a((Object) maaPackaging.getPrice(), (Object) "0")) {
                PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).bk();
                return;
            }
            w<String> wVarW = PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).W();
            Context contextA = CommonLib.f16471b.a();
            int i = b.l.bb;
            String label = maaPackaging.getLabel();
            Objects.requireNonNull(label, "null cannot be cast to non-null type java.lang.String");
            String lowerCase = label.toLowerCase();
            kotlin.jvm.internal.j.b(lowerCase, "(this as java.lang.String).toLowerCase()");
            wVarW.b(contextA.getString(i, kotlin.text.n.e(lowerCase), StringUtils.f16651a.d(maaPackaging.getPrice())));
            PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).U().b(maaPackaging.getLabel());
            PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).V().b(Double.valueOf(Double.parseDouble(maaPackaging.getPrice())));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$itemValueTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class m implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        m() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (!kotlin.jvm.internal.j.a((Object) String.valueOf(s), (Object) BuildConfig.FLAVOR)) {
                String strValueOf = String.valueOf(s);
                Regex regex = new Regex("[^A-Za-z0-9 ]");
                String str = strValueOf;
                String strA = kotlin.jvm.internal.j.a((Object) regex.a(str, BuildConfig.FLAVOR), (Object) BuildConfig.FLAVOR) ? "0" : regex.a(str, BuildConfig.FLAVOR);
                PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).G().b(StringUtils.f16651a.d(strA));
                PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).H().b(Double.valueOf(Double.parseDouble(strA)));
                TextInputEditText textInputEditText = PlatformCreateOrderItemFragment.this.a().p;
                TextInputEditText textInputEditText2 = PlatformCreateOrderItemFragment.this.a().p;
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etValueItem");
                Editable text = textInputEditText2.getText();
                if (text == null) {
                    kotlin.jvm.internal.j.a();
                }
                textInputEditText.setSelection(text.length());
                return;
            }
            PlatformCreateOrderItemFragment.a(PlatformCreateOrderItemFragment.this).bI();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/createorder/PlatformCreateOrderItemFragment$dimensionTextWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        l() {
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x005b  */
        @Override // android.text.TextWatcher
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void onTextChanged(java.lang.CharSequence r19, int r20, int r21, int r22) {
            /*
                Method dump skipped, instruction units count: 347
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.createorder.PlatformCreateOrderItemFragment.l.onTextChanged(java.lang.CharSequence, int, int, int):void");
        }
    }
}
