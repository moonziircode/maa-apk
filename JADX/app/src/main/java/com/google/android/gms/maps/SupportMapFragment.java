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
public class SupportMapFragment extends androidx.fragment.app.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f7511a = new b(this);

    static class a implements com.google.android.gms.maps.a.g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.fragment.app.e f7512a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.gms.maps.a.c f7513b;

        public a(androidx.fragment.app.e eVar, com.google.android.gms.maps.a.c cVar) {
            this.f7513b = (com.google.android.gms.maps.a.c) q.a(cVar);
            this.f7512a = (androidx.fragment.app.e) q.a(eVar);
        }

        @Override // com.google.android.gms.e.c
        public final void a(Activity activity, Bundle bundle, Bundle bundle2) {
            GoogleMapOptions googleMapOptions = (GoogleMapOptions) bundle.getParcelable("MapOptions");
            try {
                Bundle bundle3 = new Bundle();
                r.a(bundle2, bundle3);
                this.f7513b.a(com.google.android.gms.e.d.a(activity), googleMapOptions, bundle3);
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
                Bundle arguments = this.f7512a.getArguments();
                if (arguments != null && arguments.containsKey("MapOptions")) {
                    r.a(bundle2, "MapOptions", arguments.getParcelable("MapOptions"));
                }
                this.f7513b.a(bundle2);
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
                com.google.android.gms.e.b bVarA = this.f7513b.a(com.google.android.gms.e.d.a(layoutInflater), com.google.android.gms.e.d.a(viewGroup), bundle2);
                r.a(bundle2, bundle);
                return (View) com.google.android.gms.e.d.a(bVarA);
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void a() {
            try {
                this.f7513b.f();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void b() {
            try {
                this.f7513b.a();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void c() {
            try {
                this.f7513b.b();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void d() {
            try {
                this.f7513b.g();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void e() {
            try {
                this.f7513b.c();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void f() {
            try {
                this.f7513b.d();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void g() {
            try {
                this.f7513b.e();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        @Override // com.google.android.gms.e.c
        public final void b(Bundle bundle) {
            try {
                Bundle bundle2 = new Bundle();
                r.a(bundle, bundle2);
                this.f7513b.b(bundle2);
                r.a(bundle2, bundle);
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }

        public final void a(e eVar) {
            try {
                this.f7513b.a(new m(this, eVar));
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            }
        }
    }

    static class b extends com.google.android.gms.e.a<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.fragment.app.e f7514a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private com.google.android.gms.e.e<a> f7515b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Activity f7516c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final List<e> f7517d = new ArrayList();

        b(androidx.fragment.app.e eVar) {
            this.f7514a = eVar;
        }

        @Override // com.google.android.gms.e.a
        protected final void a(com.google.android.gms.e.e<a> eVar) {
            this.f7515b = eVar;
            i();
        }

        private final void i() {
            if (this.f7516c == null || this.f7515b == null || a() != null) {
                return;
            }
            try {
                d.a(this.f7516c);
                com.google.android.gms.maps.a.c cVarA = s.a(this.f7516c).a(com.google.android.gms.e.d.a(this.f7516c));
                if (cVarA == null) {
                    return;
                }
                this.f7515b.a(new a(this.f7514a, cVarA));
                Iterator<e> it = this.f7517d.iterator();
                while (it.hasNext()) {
                    a().a(it.next());
                }
                this.f7517d.clear();
            } catch (RemoteException e) {
                throw new com.google.android.gms.maps.model.e(e);
            } catch (com.google.android.gms.common.g unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void a(Activity activity) {
            this.f7516c = activity;
            i();
        }

        public final void a(e eVar) {
            if (a() != null) {
                a().a(eVar);
            } else {
                this.f7517d.add(eVar);
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f7511a.a(activity);
    }

    @Override // androidx.fragment.app.e
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            super.onInflate(activity, attributeSet, bundle);
            this.f7511a.a(activity);
            GoogleMapOptions googleMapOptionsA = GoogleMapOptions.a(activity, attributeSet);
            Bundle bundle2 = new Bundle();
            bundle2.putParcelable("MapOptions", googleMapOptionsA);
            this.f7511a.a(activity, bundle2, bundle);
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f7511a.a(bundle);
    }

    @Override // androidx.fragment.app.e
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewA = this.f7511a.a(layoutInflater, viewGroup, bundle);
        viewA.setClickable(true);
        return viewA;
    }

    @Override // androidx.fragment.app.e
    public void onResume() {
        super.onResume();
        this.f7511a.c();
    }

    @Override // androidx.fragment.app.e
    public void onPause() {
        this.f7511a.d();
        super.onPause();
    }

    @Override // androidx.fragment.app.e
    public void onStart() {
        super.onStart();
        this.f7511a.b();
    }

    @Override // androidx.fragment.app.e
    public void onStop() {
        this.f7511a.e();
        super.onStop();
    }

    @Override // androidx.fragment.app.e
    public void onDestroyView() {
        this.f7511a.f();
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.e
    public void onDestroy() {
        this.f7511a.g();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.e, android.content.ComponentCallbacks
    public void onLowMemory() {
        this.f7511a.h();
        super.onLowMemory();
    }

    @Override // androidx.fragment.app.e
    public void onActivityCreated(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(SupportMapFragment.class.getClassLoader());
        }
        super.onActivityCreated(bundle);
    }

    @Override // androidx.fragment.app.e
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(SupportMapFragment.class.getClassLoader());
        }
        super.onSaveInstanceState(bundle);
        this.f7511a.b(bundle);
    }

    public void a(e eVar) {
        q.b("getMapAsync must be called on the main thread.");
        this.f7511a.a(eVar);
    }

    @Override // androidx.fragment.app.e
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
    }
}
