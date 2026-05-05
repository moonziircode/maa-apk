package com.google.android.gms.maps;

import android.app.Activity;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.maps.a.r;
import com.google.android.gms.maps.a.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class i extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f7532a = new b(this);

    static class a implements com.google.android.gms.maps.a.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.fragment.app.e f7533a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.maps.a.e f7534b;

        public a(androidx.fragment.app.e eVar, com.google.android.gms.maps.a.e eVar2) {
            this.f7534b = (com.google.android.gms.maps.a.e) q.a(eVar2);
            this.f7533a = (androidx.fragment.app.e) q.a(eVar);
        }

        @Override // com.google.android.gms.e.c
        public final void a(Activity activity, Bundle bundle, Bundle bundle2) {
            try {
                Bundle bundle3 = new Bundle();
                r.a(bundle2, bundle3);
                this.f7534b.a(com.google.android.gms.e.d.a(activity), (StreetViewPanoramaOptions) null, bundle3);
                r.a(bundle3, bundle2);
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void a(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                r.a(bundle, bundle2);
                Bundle arguments = this.f7533a.getArguments();
                if (arguments != null && arguments.containsKey("StreetViewPanoramaOptions")) {
                    r.a(bundle2, "StreetViewPanoramaOptions", arguments.getParcelable("StreetViewPanoramaOptions"));
                }
                this.f7534b.a(bundle2);
                r.a(bundle2, bundle);
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                r.a(bundle, bundle2);
                com.google.android.gms.e.b bVarA = this.f7534b.a(com.google.android.gms.e.d.a(layoutInflater), com.google.android.gms.e.d.a(viewGroup), bundle2);
                r.a(bundle2, bundle);
                return (View) com.google.android.gms.e.d.a(bVarA);
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void a() {
            try {
                this.f7534b.f();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void b() {
            try {
                this.f7534b.a();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void c() {
            try {
                this.f7534b.b();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void d() {
            try {
                this.f7534b.g();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void e() {
            try {
                this.f7534b.c();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void f() {
            try {
                this.f7534b.d();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void g() {
            try {
                this.f7534b.e();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void b(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                r.a(bundle, bundle2);
                this.f7534b.b(bundle2);
                r.a(bundle2, bundle);
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        public final void a(f fVar) {
            try {
                this.f7534b.a(new n(this, fVar));
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }
    }

    static class b extends com.google.android.gms.e.a<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.fragment.app.e f7535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.gms.e.e<a> f7536b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Activity f7537c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<f> f7538d = new ArrayList();

        b(androidx.fragment.app.e eVar) {
            this.f7535a = eVar;
        }

        @Override // com.google.android.gms.e.a
        protected final void a(com.google.android.gms.e.e<a> eVar) {
            this.f7536b = eVar;
            i();
        }

        private final void i() {
            if (this.f7537c == null || this.f7536b == null || a() != null) {
                return;
            }
            try {
                d.a(this.f7537c);
                this.f7536b.a(new a(this.f7535a, s.a(this.f7537c).b(com.google.android.gms.e.d.a(this.f7537c))));
                Iterator<f> it = this.f7538d.iterator();
                while (it.hasNext()) {
                    a().a(it.next());
                }
                this.f7538d.clear();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            } catch (com.google.android.gms.common.g unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Activity activity) {
            this.f7537c = activity;
            i();
        }
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f7532a.a(activity);
    }

    @Override // androidx.fragment.app.e
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            super.onInflate(activity, attributeSet, bundle);
            this.f7532a.a(activity);
            this.f7532a.a(activity, new Bundle(), bundle);
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7532a.a(bundle);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f7532a.a(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.e
    public void onStart() {
        super.onStart();
        this.f7532a.b();
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        this.f7532a.c();
    }

    @Override // androidx.fragment.app.e
    public void onPause() {
        this.f7532a.d();
        super.onPause();
    }

    @Override // androidx.fragment.app.e
    public void onStop() {
        this.f7532a.e();
        super.onStop();
    }

    @Override // androidx.fragment.app.e
    public void onDestroyView() {
        this.f7532a.f();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        this.f7532a.g();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f7532a.h();
        super.onLowMemory();
    }

    @Override // androidx.fragment.app.e
    public void onActivityCreated(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(i.class.getClassLoader());
        }
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.e
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(i.class.getClassLoader());
        }
        super.onSaveInstanceState(bundle);
        this.f7532a.b(bundle);
    }

    @Override // androidx.fragment.app.e
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }
}
