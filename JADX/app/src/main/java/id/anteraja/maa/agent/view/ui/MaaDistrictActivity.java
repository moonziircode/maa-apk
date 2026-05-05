package id.anteraja.maa.agent.view.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.view.adapter.MaaDistrictAdapter;
import id.anteraja.maa.agent.viewmodel.MaaDistrictViewModel;
import id.anteraja.maa.common.utils.UiHelper;
import id.anteraja.maa.db.service.model.District;
import java.util.ArrayList;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0010H\u0002J\b\u0010\u0012\u001a\u00020\u0010H\u0002J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0014J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\nH\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDistrictActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaDistrictBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaDistrictBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaDistrictBinding;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaDistrictViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaDistrictViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaDistrictViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "refreshDistrictList", "filter", BuildConfig.FLAVOR, "showDistrict", "Companion", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaDistrictActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f13453c = new a(null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static MaaDistrictAdapter f13454d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.am f13455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaDistrictViewModel f13456b;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Integer;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final e f13460a = new e();

        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Integer num) {
        }
    }

    private final void b() {
    }

    public final MaaDistrictViewModel a() {
        MaaDistrictViewModel maaDistrictViewModel = this.f13456b;
        if (maaDistrictViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaDistrictViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaDistrictActivity$Companion;", BuildConfig.FLAVOR, "()V", "districtAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaDistrictAdapter;", "agent_release"}, k = 1, mv = {1, 1, 15})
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
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaDistrictViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ictViewModel::class.java)");
        this.f13456b = (MaaDistrictViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.y);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ut.activity_maa_district)");
        id.anteraja.maa.agent.b.am amVar = (id.anteraja.maa.agent.b.am) viewDataBindingA;
        this.f13455a = amVar;
        if (amVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        amVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.am amVar2 = this.f13455a;
        if (amVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaDistrictViewModel maaDistrictViewModel = this.f13456b;
        if (maaDistrictViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        amVar2.a(maaDistrictViewModel);
        b();
        c();
        d();
        ArrayList arrayList = new ArrayList();
        MaaDistrictViewModel maaDistrictViewModel2 = this.f13456b;
        if (maaDistrictViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        f13454d = new MaaDistrictAdapter(arrayList, maaDistrictViewModel2);
        id.anteraja.maa.agent.b.am amVar3 = this.f13455a;
        if (amVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = amVar3.i;
        MaaDistrictActivity maaDistrictActivity = this;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(maaDistrictActivity);
        kotlin.jvm.internal.j.a((Object) recyclerView, "this");
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.a(new androidx.recyclerview.widget.d(maaDistrictActivity, linearLayoutManager.h()));
        recyclerView.setHasFixedSize(true);
        MaaDistrictAdapter maaDistrictAdapter = f13454d;
        if (maaDistrictAdapter == null) {
            kotlin.jvm.internal.j.b("districtAdapter");
        }
        recyclerView.setAdapter(maaDistrictAdapter);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J(\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016J(\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000f"}, d2 = {"id/anteraja/maa/agent/view/ui/MaaDistrictActivity$bindViewEvent$1", "Landroid/text/TextWatcher;", "afterTextChanged", BuildConfig.FLAVOR, "s", "Landroid/text/Editable;", "beforeTextChanged", BuildConfig.FLAVOR, "start", BuildConfig.FLAVOR, "count", "after", "onTextChanged", "cursorPosition", "before", "agent_release"}, k = 1, mv = {1, 1, 15})
    public static final class b implements TextWatcher {
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            kotlin.jvm.internal.j.c(s, "s");
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int cursorPosition, int before, int count) {
            kotlin.jvm.internal.j.c(s, "s");
        }

        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            kotlin.jvm.internal.j.c(s, "s");
            if (s.toString().length() > 2) {
                MaaDistrictActivity.this.a().c(s.toString());
            }
        }
    }

    private final void c() {
        id.anteraja.maa.agent.b.am amVar = this.f13455a;
        if (amVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        amVar.g.addTextChangedListener(new b());
        id.anteraja.maa.agent.b.am amVar2 = this.f13455a;
        if (amVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        amVar2.f11243c.setOnClickListener(new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaDistrictActivity.this.onBackPressed();
            UiHelper.f16652a.a((Activity) MaaDistrictActivity.this);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u000120\u0010\u0002\u001a,\u0012\u0004\u0012\u00020\u0004 \u0006*\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u00050\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Ljava/util/ArrayList;", "Lid/anteraja/maa/db/service/model/MaaDistrict;", "Lkotlin/collections/ArrayList;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<ArrayList<District>> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(ArrayList<District> arrayList) {
            MaaDistrictActivity maaDistrictActivity = MaaDistrictActivity.this;
            maaDistrictActivity.a(maaDistrictActivity.a());
        }
    }

    private final void d() {
        MaaDistrictViewModel maaDistrictViewModel = this.f13456b;
        if (maaDistrictViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaDistrictActivity maaDistrictActivity = this;
        maaDistrictViewModel.e().a(maaDistrictActivity, new d());
        MaaDistrictViewModel maaDistrictViewModel2 = this.f13456b;
        if (maaDistrictViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDistrictViewModel2.b().a(maaDistrictActivity, e.f13460a);
        MaaDistrictViewModel maaDistrictViewModel3 = this.f13456b;
        if (maaDistrictViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaDistrictViewModel3.c().a(maaDistrictActivity, new f());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "result", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class f<T> implements androidx.lifecycle.x<Boolean> {
        f() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            if (kotlin.jvm.internal.j.a((Object) bool, (Object) true)) {
                UiHelper.f16652a.a((Activity) MaaDistrictActivity.this);
                Intent intent = MaaDistrictActivity.this.getIntent();
                ArrayList<District> arrayListA = MaaDistrictActivity.this.a().e().a();
                if (arrayListA == null) {
                    kotlin.jvm.internal.j.a();
                }
                ArrayList<District> arrayList = arrayListA;
                Integer numA = MaaDistrictActivity.this.a().b().a();
                if (numA == null) {
                    kotlin.jvm.internal.j.a();
                }
                kotlin.jvm.internal.j.a((Object) numA, "viewModel.positionClicked.value!!");
                intent.putExtra("paramDistrict", arrayList.get(numA.intValue()));
                MaaDistrictActivity maaDistrictActivity = MaaDistrictActivity.this;
                maaDistrictActivity.setResult(-1, maaDistrictActivity.getIntent());
                MaaDistrictActivity.this.finish();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(MaaDistrictViewModel maaDistrictViewModel) {
        MaaDistrictAdapter maaDistrictAdapter = f13454d;
        if (maaDistrictAdapter == null) {
            kotlin.jvm.internal.j.b("districtAdapter");
        }
        ArrayList<District> arrayListA = maaDistrictViewModel.e().a();
        if (arrayListA == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) arrayListA, "viewModel.districtList.value!!");
        maaDistrictAdapter.a(arrayListA);
    }
}
