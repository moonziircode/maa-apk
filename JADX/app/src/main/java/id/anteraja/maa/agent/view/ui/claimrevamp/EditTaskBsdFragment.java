package id.anteraja.maa.agent.view.ui.claimrevamp;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.ae;
import androidx.lifecycle.ai;
import androidx.lifecycle.aj;
import androidx.lifecycle.x;
import com.google.android.material.textfield.TextInputLayout;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.hj;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.viewmodel.DropoffClaimViewModel;
import id.anteraja.maa.common.app.CommonLib;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontEditText;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.i;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.t;
import kotlin.reflect.KProperty;
import kotlin.text.Regex;
import kotlin.text.n;

/* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\b\u0010)\u001a\u00020'H\u0002J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020+J\u0006\u0010-\u001a\u00020+J\u0006\u0010.\u001a\u00020+J\u0012\u0010/\u001a\u00020'2\b\u00100\u001a\u0004\u0018\u000101H\u0016J&\u00102\u001a\u0004\u0018\u0001032\u0006\u00104\u001a\u0002052\b\u00106\u001a\u0004\u0018\u0001072\b\u00100\u001a\u0004\u0018\u000101H\u0016J\u001a\u00108\u001a\u00020'2\u0006\u00109\u001a\u0002032\b\u00100\u001a\u0004\u0018\u000101H\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\b\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010 \u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000eR\u001c\u0010#\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000e¨\u0006:"}, d2 = {"Lid/anteraja/maa/agent/view/ui/claimrevamp/EditTaskBsdFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentEditTaskBsdBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentEditTaskBsdBinding;", "binding$delegate", "Lkotlin/Lazy;", "height", BuildConfig.FLAVOR, "getHeight", "()Ljava/lang/String;", "setHeight", "(Ljava/lang/String;)V", "length", "getLength", "setLength", "selectedOpt", "getSelectedOpt", "setSelectedOpt", "task", "Lid/anteraja/maa/agent/model/MaaTask;", "getTask", "()Lid/anteraja/maa/agent/model/MaaTask;", "setTask", "(Lid/anteraja/maa/agent/model/MaaTask;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;", "viewModel$delegate", "weight", "getWeight", "setWeight", "width", "getWidth", "setWidth", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "isDataValid", BuildConfig.FLAVOR, "isDimensionValid", "isUpdate", "isWeightValid", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class EditTaskBsdFragment extends com.google.android.material.bottomsheet.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ KProperty[] f15001a = {t.a(new r(t.b(EditTaskBsdFragment.class), "binding", "getBinding()Lid/anteraja/maa/agent/databinding/FragmentEditTaskBsdBinding;")), t.a(new r(t.b(EditTaskBsdFragment.class), "viewModel", "getViewModel()Lid/anteraja/maa/agent/viewmodel/DropoffClaimViewModel;"))};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Lazy f15002b = i.a(new h());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Lazy f15003c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f15004d;
    private String e;
    private String f;
    private String g;
    private String h;
    private MaaTask i;
    private HashMap j;

    /* JADX INFO: Access modifiers changed from: private */
    public final hj r() {
        Lazy lazy = this.f15002b;
        KProperty kProperty = f15001a[0];
        return (hj) lazy.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DropoffClaimViewModel s() {
        Lazy lazy = this.f15003c;
        KProperty kProperty = f15001a[1];
        return (DropoffClaimViewModel) lazy.b();
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        q();
    }

    public void q() {
        HashMap map = this.j;
        if (map != null) {
            map.clear();
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b$h */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lid/anteraja/maa/agent/databinding/FragmentEditTaskBsdBinding;", "invoke"}, k = 3, mv = {1, 1, 15})
    static final class h extends Lambda implements Function0<hj> {
        h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final hj a() {
            return hj.a(EditTaskBsdFragment.this.getLayoutInflater());
        }
    }

    public EditTaskBsdFragment() {
        a aVar = new a(this);
        this.f15003c = ae.a(this, t.b(DropoffClaimViewModel.class), new b(aVar), (Function0) null);
        this.f15004d = "EDIT";
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF15004d() {
        return this.f15004d;
    }

    public final void a(String str) {
        this.e = str;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getE() {
        return this.e;
    }

    public final void b(String str) {
        this.f = str;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getF() {
        return this.f;
    }

    public final void c(String str) {
        this.g = str;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getG() {
        return this.g;
    }

    public final void d(String str) {
        this.h = str;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getH() {
        return this.h;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final MaaTask getI() {
        return this.i;
    }

    @Override // androidx.fragment.app.d, androidx.fragment.app.e
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        j.c(inflater, "inflater");
        hj hjVarR = r();
        j.a((Object) hjVarR, "binding");
        return hjVarR.a();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        t();
        u();
        v();
    }

    private final void t() {
        String strValueOf;
        String strValueOf2;
        String strValueOf3;
        Bundle arguments = getArguments();
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("taskInfo");
            if (serializable == null) {
                throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
            }
            MaaTask maaTask = (MaaTask) serializable;
            this.i = maaTask;
            if (maaTask != null) {
                r().f.setText(String.valueOf(maaTask.getParcelTotalWeight()));
                FontEditText fontEditText = r().e;
                Double length = ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getLength();
                fontEditText.setText((length == null || (strValueOf3 = String.valueOf(length.doubleValue())) == null) ? "0" : strValueOf3);
                FontEditText fontEditText2 = r().g;
                Double width = ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getWidth();
                fontEditText2.setText((width == null || (strValueOf2 = String.valueOf(width.doubleValue())) == null) ? "0" : strValueOf2);
                FontEditText fontEditText3 = r().f11541d;
                Double height = ((MaaDropoffItem) kotlin.collections.j.d((List) maaTask.getItems())).getHeight();
                fontEditText3.setText((height == null || (strValueOf = String.valueOf(height.doubleValue())) == null) ? "0" : strValueOf);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$1"}, k = 3, mv = {1, 1, 15})
    public static final class a extends Lambda implements Function0<androidx.fragment.app.e> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.fragment.app.e f15005a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.fragment.app.e eVar) {
            super(0);
            this.f15005a = eVar;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final androidx.fragment.app.e a() {
            return this.f15005a;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStore;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$2"}, k = 3, mv = {1, 1, 15})
    public static final class b extends Lambda implements Function0<ai> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f15006a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0 function0) {
            super(0);
            this.f15006a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ai a() {
            ai viewModelStore = ((aj) this.f15006a.a()).getViewModelStore();
            j.a((Object) viewModelStore, "ownerProducer().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b$c */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Double dB;
            Double dB2;
            Double dB3;
            Double dB4;
            Double dB5;
            Double dB6;
            Double dB7;
            Double dB8;
            EditTaskBsdFragment editTaskBsdFragment = EditTaskBsdFragment.this;
            FontEditText fontEditText = editTaskBsdFragment.r().f;
            j.a((Object) fontEditText, "binding.etWeight");
            editTaskBsdFragment.a(String.valueOf(fontEditText.getText()));
            EditTaskBsdFragment editTaskBsdFragment2 = EditTaskBsdFragment.this;
            FontEditText fontEditText2 = editTaskBsdFragment2.r().f11541d;
            j.a((Object) fontEditText2, "binding.etHeight");
            editTaskBsdFragment2.b(String.valueOf(fontEditText2.getText()));
            EditTaskBsdFragment editTaskBsdFragment3 = EditTaskBsdFragment.this;
            FontEditText fontEditText3 = editTaskBsdFragment3.r().g;
            j.a((Object) fontEditText3, "binding.etWidth");
            editTaskBsdFragment3.c(String.valueOf(fontEditText3.getText()));
            EditTaskBsdFragment editTaskBsdFragment4 = EditTaskBsdFragment.this;
            FontEditText fontEditText4 = editTaskBsdFragment4.r().e;
            j.a((Object) fontEditText4, "binding.etLength");
            editTaskBsdFragment4.d(String.valueOf(fontEditText4.getText()));
            if (EditTaskBsdFragment.this.n() && EditTaskBsdFragment.this.p()) {
                if (EditTaskBsdFragment.this.m()) {
                    MaaTask i = EditTaskBsdFragment.this.getI();
                    if (i != null) {
                        double dDoubleValue = 0.0d;
                        if (j.a((Object) EditTaskBsdFragment.this.s().p().b(), (Object) "CORE")) {
                            DropoffClaimViewModel dropoffClaimViewModelS = EditTaskBsdFragment.this.s();
                            String e = EditTaskBsdFragment.this.getE();
                            double dDoubleValue2 = (e == null || (dB8 = n.b(e)) == null) ? 0.0d : dB8.doubleValue();
                            String g = EditTaskBsdFragment.this.getG();
                            double dDoubleValue3 = (g == null || (dB7 = n.b(g)) == null) ? 0.0d : dB7.doubleValue();
                            String f = EditTaskBsdFragment.this.getF();
                            double dDoubleValue4 = (f == null || (dB6 = n.b(f)) == null) ? 0.0d : dB6.doubleValue();
                            String h = EditTaskBsdFragment.this.getH();
                            if (h != null && (dB5 = n.b(h)) != null) {
                                dDoubleValue = dB5.doubleValue();
                            }
                            dropoffClaimViewModelS.c(dDoubleValue2, dDoubleValue3, dDoubleValue4, dDoubleValue, i);
                            return;
                        }
                        DropoffClaimViewModel dropoffClaimViewModelS2 = EditTaskBsdFragment.this.s();
                        String e2 = EditTaskBsdFragment.this.getE();
                        double dDoubleValue5 = (e2 == null || (dB4 = n.b(e2)) == null) ? 0.0d : dB4.doubleValue();
                        String g2 = EditTaskBsdFragment.this.getG();
                        double dDoubleValue6 = (g2 == null || (dB3 = n.b(g2)) == null) ? 0.0d : dB3.doubleValue();
                        String f2 = EditTaskBsdFragment.this.getF();
                        double dDoubleValue7 = (f2 == null || (dB2 = n.b(f2)) == null) ? 0.0d : dB2.doubleValue();
                        String h2 = EditTaskBsdFragment.this.getH();
                        if (h2 != null && (dB = n.b(h2)) != null) {
                            dDoubleValue = dB.doubleValue();
                        }
                        dropoffClaimViewModelS2.a(dDoubleValue5, dDoubleValue6, dDoubleValue7, dDoubleValue, i);
                        return;
                    }
                    return;
                }
                EditTaskBsdFragment.this.a();
            }
        }
    }

    private final void u() {
        r().f11538a.setOnClickListener(new c());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b$d */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "onChanged", "(Ljava/lang/Double;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements x<Double> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Double d2) {
            Double dB;
            Double dB2;
            Double dB3;
            Double dB4;
            if (d2 != null) {
                d2.doubleValue();
                MaaTask i = EditTaskBsdFragment.this.getI();
                if (i != null) {
                    DropoffClaimViewModel dropoffClaimViewModelS = EditTaskBsdFragment.this.s();
                    String e = EditTaskBsdFragment.this.getE();
                    double dDoubleValue = 0.0d;
                    double dDoubleValue2 = (e == null || (dB4 = n.b(e)) == null) ? 0.0d : dB4.doubleValue();
                    String g = EditTaskBsdFragment.this.getG();
                    double dDoubleValue3 = (g == null || (dB3 = n.b(g)) == null) ? 0.0d : dB3.doubleValue();
                    String f = EditTaskBsdFragment.this.getF();
                    double dDoubleValue4 = (f == null || (dB2 = n.b(f)) == null) ? 0.0d : dB2.doubleValue();
                    String h = EditTaskBsdFragment.this.getH();
                    if (h != null && (dB = n.b(h)) != null) {
                        dDoubleValue = dB.doubleValue();
                    }
                    dropoffClaimViewModelS.b(dDoubleValue2, dDoubleValue3, dDoubleValue4, dDoubleValue, i);
                }
            }
        }
    }

    private final void v() {
        s().s().a(getViewLifecycleOwner(), new d());
        s().r().a(getViewLifecycleOwner(), new e());
        s().m().a(getViewLifecycleOwner(), new f());
        s().j().a(getViewLifecycleOwner(), new g());
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b$e */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaTask;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements x<MaaTask> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaTask maaTask) {
            if (maaTask != null) {
                EditTaskBsdFragment.this.getParentFragmentManager().a("submitDialog", androidx.core.c.a.a(kotlin.r.a("selectedOpt", EditTaskBsdFragment.this.getF15004d()), kotlin.r.a("updateTask", maaTask)));
                EditTaskBsdFragment.this.a();
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b$f */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012.\u0010\u0002\u001a*\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005 \u0006*\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lkotlin/Pair;", BuildConfig.FLAVOR, BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<Pair<? extends String, ? extends Boolean>> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Pair<String, Boolean> pair) {
            Boolean boolB = pair.b();
            if (boolB != null) {
                boolean zBooleanValue = boolB.booleanValue();
                String str = BuildConfig.FLAVOR;
                if (zBooleanValue) {
                    UiHelper uiHelper = UiHelper.f16652a;
                    Context contextRequireContext = EditTaskBsdFragment.this.requireContext();
                    j.a((Object) contextRequireContext, "requireContext()");
                    CoordinatorLayout coordinatorLayout = EditTaskBsdFragment.this.r().f11540c;
                    j.a((Object) coordinatorLayout, "binding.clToast");
                    CoordinatorLayout coordinatorLayout2 = coordinatorLayout;
                    String strA = pair.a();
                    if (strA != null) {
                        str = strA;
                    }
                    uiHelper.a(contextRequireContext, coordinatorLayout2, str);
                    return;
                }
                UiHelper uiHelper2 = UiHelper.f16652a;
                Context contextRequireContext2 = EditTaskBsdFragment.this.requireContext();
                j.a((Object) contextRequireContext2, "requireContext()");
                CoordinatorLayout coordinatorLayout3 = EditTaskBsdFragment.this.r().f11540c;
                j.a((Object) coordinatorLayout3, "binding.clToast");
                CoordinatorLayout coordinatorLayout4 = coordinatorLayout3;
                String strA2 = pair.a();
                if (strA2 != null) {
                    str = strA2;
                }
                uiHelper2.b(contextRequireContext2, coordinatorLayout4, str);
            }
        }
    }

    /* JADX INFO: renamed from: id.anteraja.maa.agent.view.ui.claimrevamp.b$g */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<Boolean> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                FontTextView fontTextView = EditTaskBsdFragment.this.r().h;
                j.a((Object) fontTextView, "binding.ftSubmit");
                fontTextView.setText(BuildConfig.FLAVOR);
                ConstraintLayout constraintLayout = EditTaskBsdFragment.this.r().f11538a;
                j.a((Object) constraintLayout, "binding.btnSubmit");
                constraintLayout.setEnabled(false);
                ProgressBar progressBar = EditTaskBsdFragment.this.r().i;
                j.a((Object) progressBar, "binding.loading");
                progressBar.setVisibility(0);
                return;
            }
            FontTextView fontTextView2 = EditTaskBsdFragment.this.r().h;
            j.a((Object) fontTextView2, "binding.ftSubmit");
            fontTextView2.setText("Ubah");
            ConstraintLayout constraintLayout2 = EditTaskBsdFragment.this.r().f11538a;
            j.a((Object) constraintLayout2, "binding.btnSubmit");
            constraintLayout2.setEnabled(true);
            ProgressBar progressBar2 = EditTaskBsdFragment.this.r().i;
            j.a((Object) progressBar2, "binding.loading");
            progressBar2.setVisibility(8);
        }
    }

    public final boolean m() {
        ArrayList<MaaDropoffItem> items;
        MaaDropoffItem maaDropoffItem;
        Double dB;
        ArrayList<MaaDropoffItem> items2;
        MaaDropoffItem maaDropoffItem2;
        Double dB2;
        ArrayList<MaaDropoffItem> items3;
        MaaDropoffItem maaDropoffItem3;
        Double dB3;
        Double dB4;
        String str = this.e;
        double dDoubleValue = 0.0d;
        double dDoubleValue2 = (str == null || (dB4 = n.b(str)) == null) ? 0.0d : dB4.doubleValue();
        MaaTask maaTask = this.i;
        if (maaTask == null || dDoubleValue2 != maaTask.getParcelTotalWeight()) {
            return true;
        }
        String str2 = this.f;
        double dDoubleValue3 = (str2 == null || (dB3 = n.b(str2)) == null) ? 0.0d : dB3.doubleValue();
        MaaTask maaTask2 = this.i;
        Double width = null;
        if (!j.a(dDoubleValue3, (maaTask2 == null || (items3 = maaTask2.getItems()) == null || (maaDropoffItem3 = (MaaDropoffItem) kotlin.collections.j.d((List) items3)) == null) ? null : maaDropoffItem3.getHeight())) {
            return true;
        }
        String str3 = this.h;
        double dDoubleValue4 = (str3 == null || (dB2 = n.b(str3)) == null) ? 0.0d : dB2.doubleValue();
        MaaTask maaTask3 = this.i;
        if (!j.a(dDoubleValue4, (maaTask3 == null || (items2 = maaTask3.getItems()) == null || (maaDropoffItem2 = (MaaDropoffItem) kotlin.collections.j.d((List) items2)) == null) ? null : maaDropoffItem2.getLength())) {
            return true;
        }
        String str4 = this.g;
        if (str4 != null && (dB = n.b(str4)) != null) {
            dDoubleValue = dB.doubleValue();
        }
        MaaTask maaTask4 = this.i;
        if (maaTask4 != null && (items = maaTask4.getItems()) != null && (maaDropoffItem = (MaaDropoffItem) kotlin.collections.j.d((List) items)) != null) {
            width = maaDropoffItem.getWidth();
        }
        return j.a(dDoubleValue, width) ^ true;
    }

    public final boolean n() {
        TextInputLayout textInputLayout = r().l;
        j.a((Object) textInputLayout, "binding.tilWeight");
        CharSequence charSequence = (CharSequence) null;
        textInputLayout.setError(charSequence);
        TextInputLayout textInputLayout2 = r().m;
        j.a((Object) textInputLayout2, "binding.tilWidth");
        textInputLayout2.setError(charSequence);
        TextInputLayout textInputLayout3 = r().j;
        j.a((Object) textInputLayout3, "binding.tilHeight");
        textInputLayout3.setError(charSequence);
        TextInputLayout textInputLayout4 = r().k;
        j.a((Object) textInputLayout4, "binding.tilLength");
        textInputLayout4.setError(charSequence);
        String str = this.e;
        if (str == null || n.a((CharSequence) str)) {
            TextInputLayout textInputLayout5 = r().l;
            j.a((Object) textInputLayout5, "binding.tilWeight");
            textInputLayout5.setError(CommonLib.f16471b.a().getString(b.l.N));
        } else if (o()) {
            return true;
        }
        return false;
    }

    public final boolean o() {
        TextInputLayout textInputLayout = r().l;
        j.a((Object) textInputLayout, "binding.tilWeight");
        textInputLayout.setError((CharSequence) null);
        String str = this.e;
        if (str == null) {
            return true;
        }
        if (new Regex("-?\\d+(\\.\\d+)?").a(str)) {
            return true;
        }
        TextInputLayout textInputLayout2 = r().l;
        j.a((Object) textInputLayout2, "binding.tilWeight");
        textInputLayout2.setError(CommonLib.f16471b.a().getString(b.l.ao));
        return true;
    }

    public final boolean p() {
        TextInputLayout textInputLayout = r().k;
        j.a((Object) textInputLayout, "binding.tilLength");
        CharSequence charSequence = (CharSequence) null;
        textInputLayout.setError(charSequence);
        TextInputLayout textInputLayout2 = r().j;
        j.a((Object) textInputLayout2, "binding.tilHeight");
        textInputLayout2.setError(charSequence);
        TextInputLayout textInputLayout3 = r().m;
        j.a((Object) textInputLayout3, "binding.tilWidth");
        textInputLayout3.setError(charSequence);
        String str = this.h;
        if (!(str == null || n.a((CharSequence) str))) {
            String str2 = this.g;
            if (!(str2 == null || n.a((CharSequence) str2))) {
                String str3 = this.f;
                if (!(str3 == null || n.a((CharSequence) str3))) {
                    String str4 = this.h;
                    if (str4 == null) {
                        j.a();
                    }
                    if (!new Regex("-?\\d+(\\.\\d+)?").a(str4)) {
                        TextInputLayout textInputLayout4 = r().k;
                        j.a((Object) textInputLayout4, "binding.tilLength");
                        textInputLayout4.setError(CommonLib.f16471b.a().getString(b.l.ao));
                    } else {
                        String str5 = this.g;
                        if (str5 == null) {
                            j.a();
                        }
                        if (!new Regex("-?\\d+(\\.\\d+)?").a(str5)) {
                            TextInputLayout textInputLayout5 = r().m;
                            j.a((Object) textInputLayout5, "binding.tilWidth");
                            textInputLayout5.setError(CommonLib.f16471b.a().getString(b.l.ao));
                        } else {
                            String str6 = this.f;
                            if (str6 == null) {
                                j.a();
                            }
                            if (new Regex("-?\\d+(\\.\\d+)?").a(str6)) {
                                return true;
                            }
                            TextInputLayout textInputLayout6 = r().j;
                            j.a((Object) textInputLayout6, "binding.tilHeight");
                            textInputLayout6.setError(CommonLib.f16471b.a().getString(b.l.ao));
                        }
                    }
                    return false;
                }
            }
        }
        String str7 = (String) null;
        this.h = str7;
        this.g = str7;
        this.f = str7;
        return true;
    }
}
