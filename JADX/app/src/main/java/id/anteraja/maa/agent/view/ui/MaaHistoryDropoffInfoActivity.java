package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.MaaDropoffItem;
import id.anteraja.maa.agent.model.MaaTask;
import id.anteraja.maa.agent.viewmodel.MaaHistoryDropoffInfoViewModel;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020'H\u0002J\b\u0010)\u001a\u00020'H\u0002J\u0012\u0010*\u001a\u00020'2\b\u0010+\u001a\u0004\u0018\u00010,H\u0014J\b\u0010-\u001a\u00020'H\u0002J\b\u0010.\u001a\u00020'H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0015X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010 \u001a\u00020!X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006/"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaHistoryDropoffInfoActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryDropoffBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryDropoffBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaHistoryDropoffBinding;)V", "isShowDetail", BuildConfig.FLAVOR, "()Z", "setShowDetail", "(Z)V", "itemInfo", "Lid/anteraja/maa/agent/model/MaaDropoffItem;", "getItemInfo", "()Lid/anteraja/maa/agent/model/MaaDropoffItem;", "setItemInfo", "(Lid/anteraja/maa/agent/model/MaaDropoffItem;)V", "listAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;", "getListAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;", "setListAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaHistoryDropoffAdapter;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaHistoryDropoffInfoViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaHistoryDropoffInfoViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaHistoryDropoffInfoViewModel;)V", "viewPagerAdapter", "Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "getViewPagerAdapter", "()Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;", "setViewPagerAdapter", "(Lid/anteraja/maa/agent/view/adapter/MaaViewPagerAdapter;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "selectTab", "showItemDetail", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaHistoryDropoffInfoActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.bn f13612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaHistoryDropoffInfoViewModel f13613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private MaaDropoffItem f13614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f13615d = true;

    private final void f() {
    }

    public final id.anteraja.maa.agent.b.bn a() {
        id.anteraja.maa.agent.b.bn bnVar = this.f13612a;
        if (bnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return bnVar;
    }

    public final void a(boolean z) {
        this.f13615d = z;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getF13615d() {
        return this.f13615d;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaHistoryDropoffInfoViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…nfoViewModel::class.java)");
        this.f13613b = (MaaHistoryDropoffInfoViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.N);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…vity_maa_history_dropoff)");
        id.anteraja.maa.agent.b.bn bnVar = (id.anteraja.maa.agent.b.bn) viewDataBindingA;
        this.f13612a = bnVar;
        if (bnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bnVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.bn bnVar2 = this.f13612a;
        if (bnVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaHistoryDropoffInfoViewModel maaHistoryDropoffInfoViewModel = this.f13613b;
        if (maaHistoryDropoffInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        bnVar2.a(maaHistoryDropoffInfoViewModel);
        c();
        d();
    }

    private final void c() {
        new MaaHistoryDropoffSenderFragment();
        new MaaHistoryDropoffRecipientFragment();
        MaaHistoryDropoffInfoViewModel maaHistoryDropoffInfoViewModel = this.f13613b;
        if (maaHistoryDropoffInfoViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        androidx.lifecycle.w<MaaTask> wVarG = maaHistoryDropoffInfoViewModel.g();
        Serializable serializableExtra = getIntent().getSerializableExtra("historyDetail");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.MaaTask");
        }
        wVarG.b((MaaTask) serializableExtra);
        MaaHistoryDropoffInfoViewModel maaHistoryDropoffInfoViewModel2 = this.f13613b;
        if (maaHistoryDropoffInfoViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaTask maaTaskA = maaHistoryDropoffInfoViewModel2.g().a();
        if (maaTaskA == null) {
            kotlin.jvm.internal.j.a();
        }
        this.f13614c = (MaaDropoffItem) kotlin.collections.j.d((List) maaTaskA.getItems());
        MaaHistoryDropoffInfoViewModel maaHistoryDropoffInfoViewModel3 = this.f13613b;
        if (maaHistoryDropoffInfoViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaHistoryDropoffInfoViewModel3.h();
        e();
        f();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaHistoryDropoffInfoActivity.this.onBackPressed();
        }
    }

    private final void d() {
        id.anteraja.maa.agent.b.bn bnVar = this.f13612a;
        if (bnVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bnVar.f11278c.setOnClickListener(new a());
        id.anteraja.maa.agent.b.bn bnVar2 = this.f13612a;
        if (bnVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bnVar2.s.setOnClickListener(new b());
        id.anteraja.maa.agent.b.bn bnVar3 = this.f13612a;
        if (bnVar3 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bnVar3.m.setOnClickListener(new c());
        id.anteraja.maa.agent.b.bn bnVar4 = this.f13612a;
        if (bnVar4 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        bnVar4.l.setOnClickListener(new d());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (MaaHistoryDropoffInfoActivity.this.getF13615d()) {
                AppCompatImageView appCompatImageView = MaaHistoryDropoffInfoActivity.this.a().m;
                kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.ivArrowUp");
                appCompatImageView.setVisibility(8);
                ConstraintLayout constraintLayout = MaaHistoryDropoffInfoActivity.this.a().f11279d;
                kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clDetail");
                constraintLayout.setVisibility(8);
                AppCompatImageView appCompatImageView2 = MaaHistoryDropoffInfoActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) appCompatImageView2, "binding.ivArrowDown");
                appCompatImageView2.setVisibility(0);
            } else {
                AppCompatImageView appCompatImageView3 = MaaHistoryDropoffInfoActivity.this.a().l;
                kotlin.jvm.internal.j.a((Object) appCompatImageView3, "binding.ivArrowDown");
                appCompatImageView3.setVisibility(8);
                ConstraintLayout constraintLayout2 = MaaHistoryDropoffInfoActivity.this.a().f11279d;
                kotlin.jvm.internal.j.a((Object) constraintLayout2, "binding.clDetail");
                constraintLayout2.setVisibility(0);
                AppCompatImageView appCompatImageView4 = MaaHistoryDropoffInfoActivity.this.a().m;
                kotlin.jvm.internal.j.a((Object) appCompatImageView4, "binding.ivArrowUp");
                appCompatImageView4.setVisibility(0);
            }
            MaaHistoryDropoffInfoActivity.this.a(!r6.getF13615d());
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setVisibility(8);
            ConstraintLayout constraintLayout = MaaHistoryDropoffInfoActivity.this.a().f11279d;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clDetail");
            constraintLayout.setVisibility(8);
            AppCompatImageView appCompatImageView = MaaHistoryDropoffInfoActivity.this.a().l;
            kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.ivArrowDown");
            appCompatImageView.setVisibility(0);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            kotlin.jvm.internal.j.a((Object) view, "it");
            view.setVisibility(8);
            ConstraintLayout constraintLayout = MaaHistoryDropoffInfoActivity.this.a().f11279d;
            kotlin.jvm.internal.j.a((Object) constraintLayout, "binding.clDetail");
            constraintLayout.setVisibility(0);
            AppCompatImageView appCompatImageView = MaaHistoryDropoffInfoActivity.this.a().m;
            kotlin.jvm.internal.j.a((Object) appCompatImageView, "binding.ivArrowUp");
            appCompatImageView.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:200:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x04e9  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0522  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final void e() {
        /*
            Method dump skipped, instruction units count: 1406
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: id.anteraja.maa.agent.view.ui.MaaHistoryDropoffInfoActivity.e():void");
    }
}
