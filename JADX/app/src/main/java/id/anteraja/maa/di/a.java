package id.anteraja.maa.di;

import a.b.d;
import id.anteraja.maa.agent.network.CommissionApi;
import id.anteraja.maa.agent.network.MaaAgentApi;
import id.anteraja.maa.agent.network.MaaDropoffApi;
import id.anteraja.maa.agent.network.MaaSummaryApi;
import id.anteraja.maa.agent.network.MaaTaskApi;
import id.anteraja.maa.di.MaaMainComponent;
import id.anteraja.maa.network.MaaMainApi;
import id.anteraja.maa.viewmodel.MaaHomeViewModel;
import id.anteraja.maa.viewmodel.MaaMainHomeViewModel;
import id.anteraja.maa.viewmodel.MaaNotificationViewModel;
import id.anteraja.maa.viewmodel.MaaSplashViewModel;
import id.anteraja.maa.viewmodel.NonFirebaseNotifViewModel;
import id.anteraja.maa.viewmodel.b;
import id.anteraja.maa.viewmodel.g;
import id.anteraja.maa.viewmodel.i;

/* JADX INFO: loaded from: classes2.dex */
public final class a implements MaaMainComponent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MaaMainModule f16446a;

    @Override // id.anteraja.maa.di.MaaMainComponent
    public void a(MaaNotificationViewModel maaNotificationViewModel) {
    }

    private a(C0246a c0246a) {
        a(c0246a);
    }

    public static MaaMainComponent.a a() {
        return new C0246a();
    }

    private void a(C0246a c0246a) {
        this.f16446a = c0246a.f16447a;
    }

    @Override // id.anteraja.maa.di.MaaMainComponent
    public void a(MaaSplashViewModel maaSplashViewModel) {
        b(maaSplashViewModel);
    }

    @Override // id.anteraja.maa.di.MaaMainComponent
    public void a(MaaMainHomeViewModel maaMainHomeViewModel) {
        b(maaMainHomeViewModel);
    }

    @Override // id.anteraja.maa.di.MaaMainComponent
    public void a(NonFirebaseNotifViewModel nonFirebaseNotifViewModel) {
        b(nonFirebaseNotifViewModel);
    }

    @Override // id.anteraja.maa.di.MaaMainComponent
    public void a(MaaHomeViewModel maaHomeViewModel) {
        b(maaHomeViewModel);
    }

    private MaaSplashViewModel b(MaaSplashViewModel maaSplashViewModel) {
        g.a(maaSplashViewModel, (MaaMainApi) d.a(this.f16446a.a(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaSplashViewModel;
    }

    private MaaMainHomeViewModel b(MaaMainHomeViewModel maaMainHomeViewModel) {
        id.anteraja.maa.viewmodel.d.a(maaMainHomeViewModel, (MaaAgentApi) d.a(this.f16446a.b(), "Cannot return null from a non-@Nullable @Provides method"));
        id.anteraja.maa.viewmodel.d.a(maaMainHomeViewModel, (MaaMainApi) d.a(this.f16446a.a(), "Cannot return null from a non-@Nullable @Provides method"));
        id.anteraja.maa.viewmodel.d.a(maaMainHomeViewModel, (MaaTaskApi) d.a(this.f16446a.e(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaMainHomeViewModel;
    }

    private NonFirebaseNotifViewModel b(NonFirebaseNotifViewModel nonFirebaseNotifViewModel) {
        i.a(nonFirebaseNotifViewModel, (MaaAgentApi) d.a(this.f16446a.b(), "Cannot return null from a non-@Nullable @Provides method"));
        return nonFirebaseNotifViewModel;
    }

    private MaaHomeViewModel b(MaaHomeViewModel maaHomeViewModel) {
        b.a(maaHomeViewModel, (MaaSummaryApi) d.a(this.f16446a.c(), "Cannot return null from a non-@Nullable @Provides method"));
        b.a(maaHomeViewModel, (MaaAgentApi) d.a(this.f16446a.b(), "Cannot return null from a non-@Nullable @Provides method"));
        b.a(maaHomeViewModel, (MaaDropoffApi) d.a(this.f16446a.d(), "Cannot return null from a non-@Nullable @Provides method"));
        b.a(maaHomeViewModel, (CommissionApi) d.a(this.f16446a.f(), "Cannot return null from a non-@Nullable @Provides method"));
        return maaHomeViewModel;
    }

    /* JADX INFO: renamed from: id.anteraja.maa.c.a$a, reason: collision with other inner class name */
    private static final class C0246a implements MaaMainComponent.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MaaMainModule f16447a;

        private C0246a() {
        }

        @Override // id.anteraja.maa.di.MaaMainComponent.a
        public MaaMainComponent a() {
            if (this.f16447a == null) {
                throw new IllegalStateException(MaaMainModule.class.getCanonicalName() + " must be set");
            }
            return new a(this);
        }

        @Override // id.anteraja.maa.di.MaaMainComponent.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C0246a b(MaaMainModule maaMainModule) {
            this.f16447a = (MaaMainModule) d.a(maaMainModule);
            return this;
        }
    }
}
