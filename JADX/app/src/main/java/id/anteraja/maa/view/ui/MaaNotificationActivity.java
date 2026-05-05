package id.anteraja.maa.view.ui;

import android.os.Bundle;
import android.view.View;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.ae;
import androidx.lifecycle.ah;
import androidx.lifecycle.x;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.R;
import id.anteraja.maa.model.MaaNotification;
import id.anteraja.maa.model.MaaNotificationMessage;
import id.anteraja.maa.view.adapter.MaaNotificationListener;
import id.anteraja.maa.view.adapter.MaaNotificationSection;
import id.anteraja.maa.viewmodel.MaaNotificationViewModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\n\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0013H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0002J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u0013H\u0014R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001b"}, d2 = {"Lid/anteraja/maa/view/ui/MaaNotificationActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lid/anteraja/maa/databinding/ActivityMaaNotificationBinding;", "getBinding", "()Lid/anteraja/maa/databinding/ActivityMaaNotificationBinding;", "setBinding", "(Lid/anteraja/maa/databinding/ActivityMaaNotificationBinding;)V", "listener", "id/anteraja/maa/view/ui/MaaNotificationActivity$listener$1", "Lid/anteraja/maa/view/ui/MaaNotificationActivity$listener$1;", "viewModel", "Lid/anteraja/maa/viewmodel/MaaNotificationViewModel;", "getViewModel", "()Lid/anteraja/maa/viewmodel/MaaNotificationViewModel;", "setViewModel", "(Lid/anteraja/maa/viewmodel/MaaNotificationViewModel;)V", "bindViewEvent", BuildConfig.FLAVOR, "bindViewModel", "initView", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "Companion", "app_release"}, k = 1, mv = {1, 1, 15})
public final class MaaNotificationActivity extends androidx.appcompat.app.d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f16909c = new a(null);
    private static io.a.a.a.d e = new io.a.a.a.d();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public id.anteraja.maa.b.a f16910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public MaaNotificationViewModel f16911b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f16912d = new d();

    public final id.anteraja.maa.b.a a() {
        id.anteraja.maa.b.a aVar = this.f16910a;
        if (aVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        return aVar;
    }

    public final MaaNotificationViewModel b() {
        MaaNotificationViewModel maaNotificationViewModel = this.f16911b;
        if (maaNotificationViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        return maaNotificationViewModel;
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/view/ui/MaaNotificationActivity$Companion;", BuildConfig.FLAVOR, "()V", "sectionedAdapter", "Lio/github/luizgrp/sectionedrecyclerviewadapter/SectionedRecyclerViewAdapter;", "app_release"}, k = 1, mv = {1, 1, 15})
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
        ViewDataBinding viewDataBindingA = androidx.databinding.e.a(this, R.layout.activity_maa_notification);
        kotlin.jvm.internal.j.a((Object) viewDataBindingA, "DataBindingUtil.setConte…ctivity_maa_notification)");
        this.f16910a = (id.anteraja.maa.b.a) viewDataBindingA;
        ae aeVarA = new ah(this).a(MaaNotificationViewModel.class);
        kotlin.jvm.internal.j.a((Object) aeVarA, "ViewModelProvider(this).…ionViewModel::class.java)");
        this.f16911b = (MaaNotificationViewModel) aeVarA;
        d();
        e();
        f();
    }

    private final void d() {
        e.a();
        id.anteraja.maa.b.a aVar = this.f16910a;
        if (aVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        RecyclerView recyclerView = aVar.f;
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        recyclerView.setAdapter(e);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "it", "Landroid/view/View;", "kotlin.jvm.PlatformType", "onClick"}, k = 3, mv = {1, 1, 15})
    static final class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            MaaNotificationActivity.this.onBackPressed();
        }
    }

    private final void e() {
        id.anteraja.maa.b.a aVar = this.f16910a;
        if (aVar == null) {
            kotlin.jvm.internal.j.b("binding");
        }
        aVar.f16398c.setOnClickListener(new b());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", BuildConfig.FLAVOR, "notification", BuildConfig.FLAVOR, "Lid/anteraja/maa/model/MaaNotification;", "kotlin.jvm.PlatformType", "onChanged"}, k = 3, mv = {1, 1, 15})
    static final class c<T> implements x<List<? extends MaaNotification>> {
        c() {
        }

        @Override // androidx.lifecycle.x
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void onChanged(List<MaaNotification> list) {
            MaaNotificationActivity.e.a();
            kotlin.jvm.internal.j.a((Object) list, "notification");
            if (!list.isEmpty()) {
                MaaNotificationActivity.e.a();
                for (MaaNotification maaNotification : list) {
                    MaaNotificationActivity.e.a(new MaaNotificationSection(maaNotification.getDate(), maaNotification.getListMessage(), MaaNotificationActivity.this.f16912d));
                }
            }
            RecyclerView recyclerView = MaaNotificationActivity.this.a().f;
            recyclerView.setLayoutManager(new LinearLayoutManager(MaaNotificationActivity.this, 1, false));
            recyclerView.setAdapter(MaaNotificationActivity.e);
        }
    }

    private final void f() {
        MaaNotificationViewModel maaNotificationViewModel = this.f16911b;
        if (maaNotificationViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaNotificationViewModel.b().a(this, new c());
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"id/anteraja/maa/view/ui/MaaNotificationActivity$listener$1", "Lid/anteraja/maa/view/adapter/MaaNotificationListener;", "onClickListener", BuildConfig.FLAVOR, "message", "Lid/anteraja/maa/model/MaaNotificationMessage;", "app_release"}, k = 1, mv = {1, 1, 15})
    public static final class d implements MaaNotificationListener {
        d() {
        }

        @Override // id.anteraja.maa.view.adapter.MaaNotificationListener
        public void a(MaaNotificationMessage maaNotificationMessage) {
            kotlin.jvm.internal.j.c(maaNotificationMessage, "message");
            MaaNotificationActivity.this.b().a(maaNotificationMessage.getId());
            if (kotlin.jvm.internal.j.a((Object) maaNotificationMessage.getType(), (Object) "DROPOFF")) {
                kotlin.jvm.internal.j.a((Object) maaNotificationMessage.getEvent(), (Object) "PAYMENT_SUCCESS");
            }
            MaaNotificationActivity.this.b().c();
        }
    }

    @Override // androidx.fragment.app.f, android.app.Activity
    protected void onResume() {
        super.onResume();
        MaaNotificationViewModel maaNotificationViewModel = this.f16911b;
        if (maaNotificationViewModel == null) {
            kotlin.jvm.internal.j.b("viewModel");
        }
        maaNotificationViewModel.c();
    }
}
