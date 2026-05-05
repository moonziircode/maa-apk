package id.anteraja.maa.agent.view.ui.topedremark;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.appcompat.widget.SearchView;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.p;
import androidx.lifecycle.x;
import androidx.navigation.o;
import androidx.navigation.v;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.material.textfield.TextInputEditText;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.b.jn;
import id.anteraja.maa.agent.model.MaaRemarks;
import id.anteraja.maa.agent.view.adapter.MaaRemarksListAdapter;
import id.anteraja.maa.agent.viewmodel.MaaRemarksViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.common.utils.ui.FontButton;
import id.anteraja.maa.common.utils.ui.FontTextView;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0002\f\u000f\u0018\u0000 (2\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0018H\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0002J&\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u001a\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u001e2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010'\u001a\u00020\u0018H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006)"}, d2 = {"Lid/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment;", "Landroidx/fragment/app/Fragment;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/FragmentMaaRemarkNoteBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/FragmentMaaRemarkNoteBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/FragmentMaaRemarkNoteBinding;)V", "remarksAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter;", "remarksListener", "id/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$remarksListener$1", "Lid/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$remarksListener$1;", "textWatcher", "id/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$textWatcher$1", "Lid/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$textWatcher$1;", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaRemarksViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "getFileSize", BuildConfig.FLAVOR, "initView", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "populateList", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaRemarkNoteFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16325c = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public jn f16326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaRemarksViewModel f16327b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private MaaRemarksListAdapter f16328d;
    private final k e = new k();
    private final l f = new l();
    private HashMap g;

    public void c() {
        HashMap map = this.g;
        if (map != null) {
            map.clear();
        }
    }

    @Override // androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        c();
    }

    public static final /* synthetic */ MaaRemarksListAdapter a(MaaRemarkNoteFragment maaRemarkNoteFragment) {
        MaaRemarksListAdapter maaRemarksListAdapter = maaRemarkNoteFragment.f16328d;
        if (maaRemarksListAdapter == null) {
            kotlin.jvm.internal.j.b("remarksAdapter");
        }
        return maaRemarksListAdapter;
    }

    public final jn a() {
        jn jnVar = this.f16326a;
        if (jnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return jnVar;
    }

    public final MaaRemarksViewModel b() {
        MaaRemarksViewModel maaRemarksViewModel = this.f16327b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaRemarksViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$Companion;", BuildConfig.FLAVOR, "()V", "KTP_REQUEST_CODE", BuildConfig.FLAVOR, "agent_release"}, k = 1, mv = {1, 1, 15})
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
        this.f16327b = (MaaRemarksViewModel) aeVarA;
        jn jnVarA = jn.a(inflater, container, false);
        kotlin.jvm.internal.j.a((Object) jnVarA, "FragmentMaaRemarkNoteBin…flater, container, false)");
        this.f16326a = jnVarA;
        if (jnVarA == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        jnVarA.a((p) this);
        jn jnVar = this.f16326a;
        if (jnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaRemarksViewModel maaRemarksViewModel = this.f16327b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        jnVar.a(maaRemarksViewModel);
        jn jnVar2 = this.f16326a;
        if (jnVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return jnVar2.d();
    }

    @Override // androidx.fragment.app.e
    public void onViewCreated(View view, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(view, "view");
        super.onViewCreated(view, savedInstanceState);
        d();
        e();
        f();
        MaaRemarksViewModel maaRemarksViewModel = this.f16327b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel.p();
    }

    private final void d() {
        g();
        jn jnVar = this.f16326a;
        if (jnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = jnVar.m;
        recyclerView.setLayoutManager(new LinearLayoutManager(requireActivity(), 1, false));
        MaaRemarksListAdapter maaRemarksListAdapter = this.f16328d;
        if (maaRemarksListAdapter == null) {
            kotlin.jvm.internal.j.b("remarksAdapter");
        }
        recyclerView.setAdapter(maaRemarksListAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaRemarkNoteFragment.this.requireActivity().onBackPressed();
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaRemarkNoteFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
        }
    }

    private final void e() {
        jn jnVar = this.f16326a;
        if (jnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        jnVar.f11679c.setOnClickListener(new c());
        jn jnVar2 = this.f16326a;
        if (jnVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        jnVar2.o.setOnQueryTextListener(new d());
        jn jnVar3 = this.f16326a;
        if (jnVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        jnVar3.f11680d.setOnClickListener(new e());
        jn jnVar4 = this.f16326a;
        if (jnVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        SwipeRefreshLayout swipeRefreshLayout = jnVar4.n;
        swipeRefreshLayout.setProgressBackgroundColorSchemeColor(androidx.core.content.a.c(requireActivity(), b.c.f11192c));
        swipeRefreshLayout.setColorSchemeColors(-1);
        swipeRefreshLayout.setOnRefreshListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\b"}, d2 = {"id/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$bindViewEvent$2", "Landroidx/appcompat/widget/SearchView$OnQueryTextListener;", "onQueryTextChange", BuildConfig.FLAVOR, "newText", BuildConfig.FLAVOR, "onQueryTextSubmit", "query", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements SearchView.b {
        d() {
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean a(String str) {
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaRemarkNoteFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
            SearchView searchView = MaaRemarkNoteFragment.this.a().o;
            kotlin.jvm.internal.j.a((Object) searchView, "binding.svRemarkCode");
            CharSequence query = searchView.getQuery();
            if (!(query == null || query.length() == 0)) {
                MaaRemarksViewModel maaRemarksViewModelB = MaaRemarkNoteFragment.this.b();
                SearchView searchView2 = MaaRemarkNoteFragment.this.a().o;
                kotlin.jvm.internal.j.a((Object) searchView2, "binding.svRemarkCode");
                maaRemarksViewModelB.a(searchView2.getQuery().toString());
            } else {
                UiHelper uiHelper2 = UiHelper.f16652a;
                View viewD = MaaRemarkNoteFragment.this.a().d();
                kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
                uiHelper2.a(viewD, "Input masih kosong");
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.b
        public boolean b(String str) {
            if (str == null || str.length() != 0) {
                return false;
            }
            MaaRemarkNoteFragment.this.b().q();
            MaaRemarkNoteFragment.this.a().o.clearFocus();
            return false;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            UiHelper uiHelper = UiHelper.f16652a;
            androidx.fragment.app.f fVarRequireActivity = MaaRemarkNoteFragment.this.requireActivity();
            kotlin.jvm.internal.j.a((Object) fVarRequireActivity, "requireActivity()");
            uiHelper.a((Activity) fVarRequireActivity);
            TextInputEditText textInputEditText = MaaRemarkNoteFragment.this.a().j;
            kotlin.jvm.internal.j.a((Object) textInputEditText, "binding.etNotes");
            Editable text = textInputEditText.getText();
            if (!(text == null || text.length() == 0)) {
                TextInputEditText textInputEditText2 = MaaRemarkNoteFragment.this.a().j;
                kotlin.jvm.internal.j.a((Object) textInputEditText2, "binding.etNotes");
                String.valueOf(textInputEditText2.getText());
            }
            o oVarA = id.anteraja.maa.agent.view.ui.topedremark.a.a();
            kotlin.jvm.internal.j.a((Object) oVarA, "MaaRemarkNoteFragmentDir…onRemarkNoteToRemarkPic()");
            v.a(view).a(oVarA);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002¨\u0006\u0003"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "onRefresh", "id/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$bindViewEvent$4$1"}, k = 3, mv = {1, 1, 15})
    static final class b implements SwipeRefreshLayout.b {
        b() {
        }

        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.b
        public final void a() {
            MaaRemarkNoteFragment.this.a().o.a((CharSequence) BuildConfig.FLAVOR, false);
            MaaRemarkNoteFragment.this.b().p();
            SwipeRefreshLayout swipeRefreshLayout = MaaRemarkNoteFragment.this.a().n;
            kotlin.jvm.internal.j.a((Object) swipeRefreshLayout, "binding.srlRemarks");
            swipeRefreshLayout.setRefreshing(false);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "error", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements x<String> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(String str) {
            String str2 = str;
            if (str2 == null || str2.length() == 0) {
                return;
            }
            UiHelper uiHelper = UiHelper.f16652a;
            View viewD = MaaRemarkNoteFragment.this.a().d();
            kotlin.jvm.internal.j.a((Object) viewD, "binding.root");
            String strA = MaaRemarkNoteFragment.this.b().n().a();
            if (strA == null) {
                kotlin.jvm.internal.j.a();
            }
            kotlin.jvm.internal.j.a((Object) strA, "viewModel.errorMessage.value!!");
            uiHelper.a(viewD, strA);
        }
    }

    private final void f() {
        MaaRemarksViewModel maaRemarksViewModel = this.f16327b;
        if (maaRemarksViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaRemarkNoteFragment maaRemarkNoteFragment = this;
        maaRemarksViewModel.n().a(maaRemarkNoteFragment, new f());
        MaaRemarksViewModel maaRemarksViewModel2 = this.f16327b;
        if (maaRemarksViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel2.f().a(maaRemarkNoteFragment, new g());
        MaaRemarksViewModel maaRemarksViewModel3 = this.f16327b;
        if (maaRemarksViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel3.b().a(maaRemarkNoteFragment, new h());
        MaaRemarksViewModel maaRemarksViewModel4 = this.f16327b;
        if (maaRemarksViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel4.e().a(maaRemarkNoteFragment, new i());
        MaaRemarksViewModel maaRemarksViewModel5 = this.f16327b;
        if (maaRemarksViewModel5 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaRemarksViewModel5.o().a(maaRemarkNoteFragment, new j());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/agent/model/MaaRemarks;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class g<T> implements x<ArrayList<MaaRemarks>> {
        g() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<MaaRemarks> arrayList) {
            MaaRemarksListAdapter maaRemarksListAdapterA = MaaRemarkNoteFragment.a(MaaRemarkNoteFragment.this);
            kotlin.jvm.internal.j.a((Object) arrayList, "it");
            maaRemarksListAdapterA.a(arrayList);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class h<T> implements x<Boolean> {
        h() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                ProgressBar progressBar = MaaRemarkNoteFragment.this.a().l;
                kotlin.jvm.internal.j.a((Object) progressBar, "binding.progressBar");
                progressBar.setVisibility(0);
            } else {
                ProgressBar progressBar2 = MaaRemarkNoteFragment.this.a().l;
                kotlin.jvm.internal.j.a((Object) progressBar2, "binding.progressBar");
                progressBar2.setVisibility(8);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/MaaRemarks;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class i<T> implements x<MaaRemarks> {
        i() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaRemarks maaRemarks) {
            FontButton fontButton = MaaRemarkNoteFragment.this.a().f11680d;
            kotlin.jvm.internal.j.a((Object) fontButton, "binding.btnConfirm");
            fontButton.setEnabled(maaRemarks != null);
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
                RecyclerView recyclerView = MaaRemarkNoteFragment.this.a().m;
                kotlin.jvm.internal.j.a((Object) recyclerView, "binding.rvItem");
                recyclerView.setVisibility(8);
                FontTextView fontTextView = MaaRemarkNoteFragment.this.a().q;
                kotlin.jvm.internal.j.a((Object) fontTextView, "binding.tvSearchNotFound");
                fontTextView.setVisibility(0);
                return;
            }
            RecyclerView recyclerView2 = MaaRemarkNoteFragment.this.a().m;
            kotlin.jvm.internal.j.a((Object) recyclerView2, "binding.rvItem");
            recyclerView2.setVisibility(0);
            FontTextView fontTextView2 = MaaRemarkNoteFragment.this.a().q;
            kotlin.jvm.internal.j.a((Object) fontTextView2, "binding.tvSearchNotFound");
            fontTextView2.setVisibility(8);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$remarksListener$1", "Lid/anteraja/maa/agent/view/adapter/MaaRemarksListAdapter$RemarksListener;", "onRemarkSelected", BuildConfig.FLAVOR, "remark", "Lid/anteraja/maa/agent/model/MaaRemarks;", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class k implements MaaRemarksListAdapter.b {
        k() {
        }

        @Override // id.anteraja.maa.agent.view.adapter.MaaRemarksListAdapter.b
        public void a(MaaRemarks maaRemarks) {
            kotlin.jvm.internal.j.c(maaRemarks, "remark");
            MaaRemarkNoteFragment.this.b().a(maaRemarks);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J*\u0010\u0006\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J*\u0010\f\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"id/anteraja/maa/agent/view/ui/topedremark/MaaRemarkNoteFragment$textWatcher$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class l implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        l() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            if (count == 0) {
                MaaRemarkNoteFragment.this.b().q();
            }
        }
    }

    private final void g() {
        this.f16328d = new MaaRemarksListAdapter(new ArrayList(), this.e);
    }
}
