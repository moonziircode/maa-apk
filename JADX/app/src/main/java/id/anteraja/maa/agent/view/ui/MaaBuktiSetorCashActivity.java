package id.anteraja.maa.agent.view.ui;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.b;
import id.anteraja.maa.agent.model.response.MaaCashflowDetails;
import id.anteraja.maa.agent.viewmodel.MaaBuktiSetorCashViewModel;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.TypeCastException;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u000e\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0010J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lid/anteraja/maa/agent/view/ui/MaaBuktiSetorCashActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/agent/databinding/ActivityMaaBuktiSetorCashBinding;", "getBinding", "()Lid/anteraja/maa/agent/databinding/ActivityMaaBuktiSetorCashBinding;", "setBinding", "(Lid/anteraja/maa/agent/databinding/ActivityMaaBuktiSetorCashBinding;)V", "viewModel", "Lid/anteraja/maa/agent/viewmodel/MaaBuktiSetorCashViewModel;", "getViewModel", "()Lid/anteraja/maa/agent/viewmodel/MaaBuktiSetorCashViewModel;", "setViewModel", "(Lid/anteraja/maa/agent/viewmodel/MaaBuktiSetorCashViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "convertImageBinary", "bitmap", "Landroid/graphics/Bitmap;", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class MaaBuktiSetorCashActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.agent.b.t f13317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaBuktiSetorCashViewModel f13318b;

    public final id.anteraja.maa.agent.b.t a() {
        id.anteraja.maa.agent.b.t tVar = this.f13317a;
        if (tVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return tVar;
    }

    public final MaaBuktiSetorCashViewModel b() {
        MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel = this.f13318b;
        if (maaBuktiSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaBuktiSetorCashViewModel;
    }

    @Override // androidx.appcompat.app.d, androidx.fragment.app.f, androidx.activity.b, androidx.core.app.g, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        androidx.lifecycle.ae aeVarA = new androidx.lifecycle.ah(this).a(MaaBuktiSetorCashViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this@M…ashViewModel::class.java)");
        this.f13318b = (MaaBuktiSetorCashViewModel) aeVarA;
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, b.g.n);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ity_maa_bukti_setor_cash)");
        id.anteraja.maa.agent.b.t tVar = (id.anteraja.maa.agent.b.t) viewDataBindingA;
        this.f13317a = tVar;
        if (tVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        tVar.a((androidx.lifecycle.p) this);
        id.anteraja.maa.agent.b.t tVar2 = this.f13317a;
        if (tVar2 == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel = this.f13318b;
        if (maaBuktiSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        tVar2.a(maaBuktiSetorCashViewModel);
        MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel2 = this.f13318b;
        if (maaBuktiSetorCashViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        androidx.lifecycle.w<MaaCashflowDetails> wVarB = maaBuktiSetorCashViewModel2.b();
        Serializable serializableExtra = getIntent().getSerializableExtra("historyDetails");
        if (serializableExtra == null) {
            throw new TypeCastException("null cannot be cast to non-null type id.anteraja.maa.agent.model.response.MaaCashflowDetails");
        }
        wVarB.b((MaaCashflowDetails) serializableExtra);
        c();
        d();
        e();
    }

    public final void c() {
        MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel = this.f13318b;
        if (maaBuktiSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaBuktiSetorCashViewModel.l();
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaBuktiSetorCashActivity.this.onBackPressed();
        }
    }

    public final void d() {
        id.anteraja.maa.agent.b.t tVar = this.f13317a;
        if (tVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        tVar.f12009c.setOnClickListener(new a());
    }

    public final void e() {
        MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel = this.f13318b;
        if (maaBuktiSetorCashViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        MaaBuktiSetorCashActivity maaBuktiSetorCashActivity = this;
        maaBuktiSetorCashViewModel.h().a(maaBuktiSetorCashActivity, new b());
        MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel2 = this.f13318b;
        if (maaBuktiSetorCashViewModel2 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaBuktiSetorCashViewModel2.b().a(maaBuktiSetorCashActivity, new c());
        MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel3 = this.f13318b;
        if (maaBuktiSetorCashViewModel3 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaBuktiSetorCashViewModel3.j().a(maaBuktiSetorCashActivity, new d());
        MaaBuktiSetorCashViewModel maaBuktiSetorCashViewModel4 = this.f13318b;
        if (maaBuktiSetorCashViewModel4 == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaBuktiSetorCashViewModel4.k().a(maaBuktiSetorCashActivity, new e());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/graphics/Bitmap;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class b<T> implements androidx.lifecycle.x<Bitmap> {
        b() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Bitmap bitmap) {
            if (bitmap != null) {
                MaaBuktiSetorCashActivity.this.a(bitmap);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Lid/anteraja/maa/agent/model/response/MaaCashflowDetails;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements androidx.lifecycle.x<MaaCashflowDetails> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(MaaCashflowDetails maaCashflowDetails) {
            if (maaCashflowDetails.getUrl() != null) {
                MaaBuktiSetorCashActivity.this.b().m();
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class d<T> implements androidx.lifecycle.x<Boolean> {
        d() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                MaaBuktiSetorCashActivity.this.b().i().b(0);
            } else {
                MaaBuktiSetorCashActivity.this.b().i().b(8);
            }
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", BuildConfig.FLAVOR, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Boolean;)V"}, k = 3, mv = {1, 1, 15})
    static final class e<T> implements androidx.lifecycle.x<Boolean> {
        e() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(Boolean bool) {
            kotlin.jvm.internal.j.a((Object) bool, "it");
            if (bool.booleanValue()) {
                com.bumptech.glide.b.a((androidx.fragment.app.f) MaaBuktiSetorCashActivity.this).a(Integer.valueOf(b.e.B)).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().h().a(com.bumptech.glide.load.b.PREFER_ARGB_8888).c(Integer.MIN_VALUE)).b(b.e.B).a(MaaBuktiSetorCashActivity.this.a().j);
            }
        }
    }

    public final void a(Bitmap bitmap) {
        kotlin.jvm.internal.j.c(bitmap, "bitmap");
        com.bumptech.glide.i iVarB = com.bumptech.glide.b.a((androidx.fragment.app.f) this).a(bitmap).a((com.bumptech.glide.f.a<?>) new com.bumptech.glide.f.f().h().a(com.bumptech.glide.load.b.PREFER_ARGB_8888).c(Integer.MIN_VALUE)).b(b.e.B);
        id.anteraja.maa.agent.b.t tVar = this.f13317a;
        if (tVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        iVarB.a(tVar.j);
    }
}
