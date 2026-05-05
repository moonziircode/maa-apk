package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.os.Handler;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.fg;
import id.anteraja.maa.agent.model.MaaSubmissionDetails;
import id.anteraja.maa.agent.view.adapter.MaaSubmissionAdapter;
import id.anteraja.maa.agent.viewmodel.MaaSubmissionListViewModel;
import id.anteraja.maa.common.utils.Button;
import id.anteraja.maa.common.utils.Constants;
import id.anteraja.maa.common.utils.CustomDialogListener;
import id.anteraja.maa.common.utils.CustomSubmissionDialogListener;
import id.anteraja.maa.common.utils.UiHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0006\n\u0013\u001c\u001f\"%\u0018\u0000 <2\u00020\u0001:\u0001<B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020*H\u0002J\b\u0010,\u001a\u00020*H\u0002J\u0006\u0010-\u001a\u00020.J\u0012\u0010/\u001a\u00020*2\b\u00100\u001a\u0004\u0018\u000101H\u0014J\b\u00102\u001a\u00020*H\u0014J\b\u00103\u001a\u00020*H\u0002J\b\u00104\u001a\u00020*H\u0002J\b\u00105\u001a\u00020*H\u0002J\b\u00106\u001a\u00020*H\u0002J\b\u00107\u001a\u00020*H\u0002J\u0010\u00108\u001a\u00020*2\u0006\u00109\u001a\u00020:H\u0002J\b\u0010;\u001a\u00020*H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0010\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001dR\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 R\u0010\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0004\n\u0002\u0010#R\u0010\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0004\n\u0002\u0010&R\u000e\u0010'\u001a\u00020(X\u0082.¢\u0006\u0002\n\u0000¨\u0006="}, d2 = {"Lid/anteraja/maa/agent/view/ui/RevampSubmissionListActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "adapterList", "Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter;", "getAdapterList", "()Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter;", "setAdapterList", "(Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter;)V", "awbRollListener", "id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$awbRollListener$1", "Lid/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$awbRollListener$1;", "binding", "Lid/anteraja/maa/agent/databinding/ActivityRevampSubmissionListBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityRevampSubmissionListBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityRevampSubmissionListBinding;)V", "deleteListener", "id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$deleteListener$1", "Lid/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$deleteListener$1;", "dialog", "Landroidx/appcompat/app/AlertDialog;", "getDialog", "()Landroidx/appcompat/app/AlertDialog;", "setDialog", "(Landroidx/appcompat/app/AlertDialog;)V", "rejectDeleteDialogListener", "id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$rejectDeleteDialogListener$1", "Lid/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$rejectDeleteDialogListener$1;", "scrollListener", "id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$scrollListener$1", "Lid/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$scrollListener$1;", "submissionDetailsDialogListener", "id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$submissionDetailsDialogListener$1", "Lid/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$submissionDetailsDialogListener$1;", "submiteTypeListener", "id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$submiteTypeListener$1", "Lid/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$submiteTypeListener$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaSubmissionListViewModel;", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "isDeleteGranted", BuildConfig.FLAVOR, "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "populateList", "showDeleteDialogTerminateContract", "showDeleteDialogTutupToko", "showRejectedDeleteDialog", "showRequestAwbRollDialog", "showSubmissionDetailsDialog", "submissionDetails", "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "showSubmissionTypeDialog", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class RevampSubmissionListActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f14136d = new a(null);
    private static int l = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public fg f14137a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaSubmissionAdapter f14138b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.appcompat.app.c f14139c;
    private MaaSubmissionListViewModel e;
    private final s f = new s();
    private final b g = new b();
    private final n h = new n();
    private final r i = new r();
    private final p j = new p();
    private final q k = new q();

    public static final /* synthetic */ MaaSubmissionListViewModel a(RevampSubmissionListActivity revampSubmissionListActivity) {
        MaaSubmissionListViewModel maaSubmissionListViewModel = revampSubmissionListActivity.e;
        if (maaSubmissionListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaSubmissionListViewModel;
    }

    public final MaaSubmissionAdapter a() {
        MaaSubmissionAdapter maaSubmissionAdapter = this.f14138b;
        if (maaSubmissionAdapter == null) {
            kotlin.jvm.internal.j.b("adapterList");
        }
        return maaSubmissionAdapter;
    }

    public final androidx.appcompat.app.c b() {
        androidx.appcompat.app.c cVar = this.f14139c;
        if (cVar == null) {
            kotlin.jvm.internal.j.b("dialog");
        }
        return cVar;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$Companion;", BuildConfig.FLAVOR, "()V", "selectedPosition", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaSubmissionListViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…istViewModel::class.java)");
        this.e = (MaaSubmissionListViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.aN);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…y_revamp_submission_list)");
        this.f14137a = (fg) viewDataBindingA;
        c();
        e();
        f();
    }

    private final void c() {
        SpannableString spannableString = new SpannableString(getString(b.l.aE));
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        this.f14139c = UiHelper.f16652a.a(this, spannableString, Integer.valueOf(b.e.z));
        d();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$populateList$1", "Lid/anteraja/maa/agent/view/adapter/MaaSubmissionAdapter$SubmissionListener;", "onClickedListener", BuildConfig.FLAVOR, "submission", "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "position", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class o implements MaaSubmissionAdapter.c {
        o() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaSubmissionAdapter.c
        public void a(MaaSubmissionDetails maaSubmissionDetails, int i) {
            kotlin.jvm.internal.j.c(maaSubmissionDetails, "submission");
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).c().b(Integer.valueOf(i));
            RevampSubmissionListActivity.this.a(maaSubmissionDetails);
        }
    }

    private final void d() {
        o oVar = new o();
        MaaSubmissionListViewModel maaSubmissionListViewModel = this.e;
        if (maaSubmissionListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        this.f14138b = new MaaSubmissionAdapter(oVar, maaSubmissionListViewModel);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RevampSubmissionListActivity.this.onBackPressed();
        }
    }

    private final void e() {
        fg fgVar = this.f14137a;
        if (fgVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fgVar.f11410c.setOnClickListener(new c());
        fg fgVar2 = this.f14137a;
        if (fgVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fgVar2.e.setOnClickListener(new d());
        fg fgVar3 = this.f14137a;
        if (fgVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fgVar3.f.setOnClickListener(new e());
        fg fgVar4 = this.f14137a;
        if (fgVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fgVar4.g.setOnClickListener(new f());
        fg fgVar5 = this.f14137a;
        if (fgVar5 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fgVar5.h.setOnClickListener(new g());
        fg fgVar6 = this.f14137a;
        if (fgVar6 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = fgVar6.l;
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        MaaSubmissionAdapter maaSubmissionAdapter = this.f14138b;
        if (maaSubmissionAdapter == null) {
            kotlin.jvm.internal.j.b("adapterList");
        }
        recyclerView.setAdapter(maaSubmissionAdapter);
        recyclerView.a(this.k);
        fg fgVar7 = this.f14137a;
        if (fgVar7 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        fgVar7.k.setOnClickListener(new h());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$bindViewEvent$2", "Landroid/view/View$OnClickListener;", "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).b().b(Constants.f16514a.a());
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$bindViewEvent$3", "Landroid/view/View$OnClickListener;", "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).b().b("AWB_ROLL");
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$bindViewEvent$4", "Landroid/view/View$OnClickListener;", "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).b().b("STORE_CLOSING");
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$bindViewEvent$5", "Landroid/view/View$OnClickListener;", "onClick", BuildConfig.FLAVOR, "v", "Landroid/view/View;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).b().b("CONTRACT_TERMINATION");
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            RevampSubmissionListActivity.this.startActivity(id.anteraja.maa.common.utils.w.b(RevampSubmissionListActivity.this, MaaTambahPengajuanActivity.class));
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements androidx.lifecycle.x<List<MaaSubmissionDetails>> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<MaaSubmissionDetails> list) {
            MaaSubmissionAdapter maaSubmissionAdapterA = RevampSubmissionListActivity.this.a();
            kotlin.jvm.internal.j.a((Object) list, "it");
            maaSubmissionAdapterA.a(list);
        }
    }

    private final void f() {
        MaaSubmissionListViewModel maaSubmissionListViewModel = this.e;
        if (maaSubmissionListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        RevampSubmissionListActivity revampSubmissionListActivity = this;
        maaSubmissionListViewModel.e().a(revampSubmissionListActivity, new i());
        MaaSubmissionListViewModel maaSubmissionListViewModel2 = this.e;
        if (maaSubmissionListViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSubmissionListViewModel2.h().a(revampSubmissionListActivity, new j());
        MaaSubmissionListViewModel maaSubmissionListViewModel3 = this.e;
        if (maaSubmissionListViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSubmissionListViewModel3.g().a(revampSubmissionListActivity, new k());
        MaaSubmissionListViewModel maaSubmissionListViewModel4 = this.e;
        if (maaSubmissionListViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSubmissionListViewModel4.f().a(revampSubmissionListActivity, new l());
        MaaSubmissionListViewModel maaSubmissionListViewModel5 = this.e;
        if (maaSubmissionListViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSubmissionListViewModel5.i().a(revampSubmissionListActivity, new m());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class j<T> implements androidx.lifecycle.x<Boolean> {
        j() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                RevampSubmissionListActivity.this.b().show();
                new Handler().postDelayed(new Runnable() { // from class: id.anteraja.maa.agent.view.ui.RevampSubmissionListActivity.j.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        RevampSubmissionListActivity.this.b().dismiss();
                    }
                }, 2000L);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class k<T> implements androidx.lifecycle.x<ArrayList<MaaSubmissionDetails>> {
        k() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaSubmissionDetails> arrayList) {
            MaaSubmissionAdapter maaSubmissionAdapterA = RevampSubmissionListActivity.this.a();
            int iP = RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).p();
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            maaSubmissionAdapterA.a(iP, arrayList, RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).getN());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaSubmissionDetails;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class l<T> implements androidx.lifecycle.x<ArrayList<MaaSubmissionDetails>> {
        l() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaSubmissionDetails> arrayList) {
            MaaSubmissionAdapter maaSubmissionAdapterA = RevampSubmissionListActivity.this.a();
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            maaSubmissionAdapterA.a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class m<T> implements androidx.lifecycle.x<Boolean> {
        m() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$submiteTypeListener$1", "Lid/anteraja/maa/common/utils/CustomSubmissionTypeDialogListener;", "onButtonYesClicked", BuildConfig.FLAVOR, "typeSelected", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class s {
        s() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(id.anteraja.maa.agent.model.MaaSubmissionDetails r14) {
        /*
            Method dump skipped, instruction units count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.RevampSubmissionListActivity.a(id.anteraja.maa.agent.model.MaaSubmissionDetails):void");
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$awbRollListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b implements CustomDialogListener {
        b() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = be.$EnumSwitchMapping$0[button.ordinal()];
            if (i == 1) {
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).n();
            } else {
                if (i != 2) {
                    return;
                }
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$deleteListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class n implements CustomDialogListener {
        n() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = be.$EnumSwitchMapping$1[button.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
            } else if (kotlin.jvm.internal.j.a((Object) RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).s().getType(), (Object) "CONTRACT_TERMINATION")) {
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).m();
            } else {
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).l();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$submissionDetailsDialogListener$1", "Lid/anteraja/maa/common/utils/CustomSubmissionDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class r implements CustomSubmissionDialogListener {
        r() {
        }

        @Override // id.anteraja.maa.common.utils.CustomSubmissionDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            int i = be.$EnumSwitchMapping$2[button.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
            } else if (kotlin.jvm.internal.j.a((Object) RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).s().getType(), (Object) "CONTRACT_TERMINATION")) {
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).m();
            } else {
                RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).l();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$rejectDeleteDialogListener$1", "Lid/anteraja/maa/common/utils/CustomDialogListener;", "onButtonClicked", BuildConfig.FLAVOR, "button", "Lid/anteraja/maa/common/utils/Button;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class p implements CustomDialogListener {
        p() {
        }

        @Override // id.anteraja.maa.common.utils.CustomDialogListener
        public void a(Button button) {
            kotlin.jvm.internal.j.c(button, "button");
            if (be.$EnumSwitchMapping$3[button.ordinal()] != 1) {
                return;
            }
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).j();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaSubmissionListViewModel maaSubmissionListViewModel = this.e;
        if (maaSubmissionListViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaSubmissionListViewModel.j();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/RevampSubmissionListActivity$scrollListener$1", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "onScrollStateChanged", BuildConfig.FLAVOR, "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "newState", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class q extends RecyclerView.n {
        q() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
            kotlin.jvm.internal.j.c(recyclerView, "recyclerView");
            super.onScrollStateChanged(recyclerView, newState);
            if (recyclerView.canScrollVertically(1) || RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).r()) {
                return;
            }
            RevampSubmissionListActivity.a(RevampSubmissionListActivity.this).k();
        }
    }
}
