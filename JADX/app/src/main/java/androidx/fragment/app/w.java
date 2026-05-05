package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.fragment.a;
import androidx.fragment.app.ah;
import androidx.fragment.app.e;
import androidx.lifecycle.i;

/* JADX INFO: loaded from: classes.dex */
class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m f2488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f2489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f2490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2491d = false;
    private int e = -1;
    private androidx.core.c.b f;
    private androidx.core.c.b g;

    w(m mVar, y yVar, e eVar) {
        this.f2488a = mVar;
        this.f2489b = yVar;
        this.f2490c = eVar;
    }

    w(m mVar, y yVar, ClassLoader classLoader, j jVar, v vVar) {
        this.f2488a = mVar;
        this.f2489b = yVar;
        e eVarC = jVar.c(classLoader, vVar.f2484a);
        this.f2490c = eVarC;
        if (vVar.j != null) {
            vVar.j.setClassLoader(classLoader);
        }
        eVarC.setArguments(vVar.j);
        eVarC.mWho = vVar.f2485b;
        eVarC.mFromLayout = vVar.f2486c;
        eVarC.mRestored = true;
        eVarC.mFragmentId = vVar.f2487d;
        eVarC.mContainerId = vVar.e;
        eVarC.mTag = vVar.f;
        eVarC.mRetainInstance = vVar.g;
        eVarC.mRemoving = vVar.h;
        eVarC.mDetached = vVar.i;
        eVarC.mHidden = vVar.k;
        eVarC.mMaxState = i.b.values()[vVar.l];
        if (vVar.m != null) {
            eVarC.mSavedFragmentState = vVar.m;
        } else {
            eVarC.mSavedFragmentState = new Bundle();
        }
        if (n.a(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + eVarC);
        }
    }

    w(m mVar, y yVar, e eVar, v vVar) {
        this.f2488a = mVar;
        this.f2489b = yVar;
        this.f2490c = eVar;
        eVar.mSavedViewState = null;
        eVar.mBackStackNesting = 0;
        eVar.mInLayout = false;
        eVar.mAdded = false;
        eVar.mTargetWho = eVar.mTarget != null ? eVar.mTarget.mWho : null;
        eVar.mTarget = null;
        if (vVar.m != null) {
            eVar.mSavedFragmentState = vVar.m;
        } else {
            eVar.mSavedFragmentState = new Bundle();
        }
    }

    e a() {
        return this.f2490c;
    }

    void a(int i) {
        this.e = i;
    }

    int b() {
        if (this.f2490c.mFragmentManager == null) {
            return this.f2490c.mState;
        }
        int iMin = this.e;
        if (this.f2490c.mFromLayout) {
            if (this.f2490c.mInLayout) {
                iMin = Math.max(this.e, 1);
            } else if (this.e < 3) {
                iMin = Math.min(iMin, this.f2490c.mState);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        if (!this.f2490c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        ah.b.a aVarA = null;
        if (n.f2453a && this.f2490c.mContainer != null) {
            aVarA = ah.a(this.f2490c.mContainer, this.f2490c.getParentFragmentManager()).a(this);
        }
        if (aVarA == ah.b.a.ADD) {
            iMin = Math.min(iMin, 5);
        } else if (aVarA == ah.b.a.REMOVE) {
            iMin = Math.max(iMin, 2);
        } else if (this.f2490c.mRemoving) {
            if (this.f2490c.isInBackStack()) {
                iMin = Math.min(iMin, 1);
            } else {
                iMin = Math.min(iMin, -1);
            }
        }
        if (this.f2490c.mDeferStart && this.f2490c.mState < 4) {
            iMin = Math.min(iMin, 3);
        }
        int i = AnonymousClass1.f2492a[this.f2490c.mMaxState.ordinal()];
        if (i == 1) {
            return iMin;
        }
        if (i == 2) {
            return Math.min(iMin, 4);
        }
        if (i == 3) {
            return Math.min(iMin, 1);
        }
        return Math.min(iMin, -1);
    }

    /* JADX INFO: renamed from: androidx.fragment.app.w$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2492a;

        static {
            int[] iArr = new int[i.b.values().length];
            f2492a = iArr;
            try {
                iArr[i.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2492a[i.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2492a[i.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    void c() {
        if (this.f2491d) {
            if (n.a(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + a());
                return;
            }
            return;
        }
        try {
            this.f2491d = true;
            while (true) {
                int iB = b();
                if (iB != this.f2490c.mState) {
                    if (iB > this.f2490c.mState) {
                        int i = this.f2490c.mState + 1;
                        androidx.core.c.b bVar = this.g;
                        if (bVar != null) {
                            bVar.b();
                        }
                        switch (i) {
                            case 0:
                                e();
                                break;
                            case 1:
                                f();
                                break;
                            case 2:
                                d();
                                g();
                                h();
                                i();
                                break;
                            case 3:
                                if (this.f2490c.mView != null && this.f2490c.mContainer != null) {
                                    ah ahVarA = ah.a(this.f2490c.mContainer, this.f2490c.getParentFragmentManager());
                                    androidx.core.c.b bVar2 = new androidx.core.c.b();
                                    this.f = bVar2;
                                    ahVarA.a(this, bVar2);
                                }
                                this.f2490c.mState = 3;
                                break;
                            case 4:
                                j();
                                break;
                            case 5:
                                this.f2490c.mState = 5;
                                break;
                            case 6:
                                k();
                                break;
                        }
                    } else {
                        int i2 = this.f2490c.mState - 1;
                        androidx.core.c.b bVar3 = this.f;
                        if (bVar3 != null) {
                            bVar3.b();
                        }
                        switch (i2) {
                            case -1:
                                s();
                                break;
                            case 0:
                                r();
                                break;
                            case 1:
                                q();
                                break;
                            case 2:
                                if (n.a(3)) {
                                    Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f2490c);
                                }
                                if (this.f2490c.mView != null && this.f2490c.mSavedViewState == null) {
                                    p();
                                }
                                if (this.f2490c.mView != null && this.f2490c.mContainer != null && this.e > -1) {
                                    ah ahVarA2 = ah.a(this.f2490c.mContainer, this.f2490c.getParentFragmentManager());
                                    androidx.core.c.b bVar4 = new androidx.core.c.b();
                                    this.g = bVar4;
                                    ahVarA2.b(this, bVar4);
                                }
                                this.f2490c.mState = 2;
                                break;
                            case 3:
                                m();
                                break;
                            case 4:
                                this.f2490c.mState = 4;
                                break;
                            case 5:
                                l();
                                break;
                        }
                    }
                } else {
                    return;
                }
            }
        } finally {
            this.f2491d = false;
        }
    }

    void d() {
        if (this.f2490c.mFromLayout && this.f2490c.mInLayout && !this.f2490c.mPerformedCreateView) {
            if (n.a(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2490c);
            }
            e eVar = this.f2490c;
            eVar.performCreateView(eVar.performGetLayoutInflater(eVar.mSavedFragmentState), null, this.f2490c.mSavedFragmentState);
            if (this.f2490c.mView != null) {
                this.f2490c.mView.setSaveFromParentEnabled(false);
                this.f2490c.mView.setTag(a.b.f2276a, this.f2490c);
                if (this.f2490c.mHidden) {
                    this.f2490c.mView.setVisibility(8);
                }
                e eVar2 = this.f2490c;
                eVar2.onViewCreated(eVar2.mView, this.f2490c.mSavedFragmentState);
                m mVar = this.f2488a;
                e eVar3 = this.f2490c;
                mVar.a(eVar3, eVar3.mView, this.f2490c.mSavedFragmentState, false);
            }
        }
    }

    void a(ClassLoader classLoader) {
        if (this.f2490c.mSavedFragmentState == null) {
            return;
        }
        this.f2490c.mSavedFragmentState.setClassLoader(classLoader);
        e eVar = this.f2490c;
        eVar.mSavedViewState = eVar.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        e eVar2 = this.f2490c;
        eVar2.mTargetWho = eVar2.mSavedFragmentState.getString("android:target_state");
        if (this.f2490c.mTargetWho != null) {
            e eVar3 = this.f2490c;
            eVar3.mTargetRequestCode = eVar3.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        if (this.f2490c.mSavedUserVisibleHint != null) {
            e eVar4 = this.f2490c;
            eVar4.mUserVisibleHint = eVar4.mSavedUserVisibleHint.booleanValue();
            this.f2490c.mSavedUserVisibleHint = null;
        } else {
            e eVar5 = this.f2490c;
            eVar5.mUserVisibleHint = eVar5.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        if (this.f2490c.mUserVisibleHint) {
            return;
        }
        this.f2490c.mDeferStart = true;
    }

    void e() {
        if (n.a(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f2490c);
        }
        w wVarC = null;
        if (this.f2490c.mTarget != null) {
            w wVarC2 = this.f2489b.c(this.f2490c.mTarget.mWho);
            if (wVarC2 == null) {
                throw new IllegalStateException("Fragment " + this.f2490c + " declared target fragment " + this.f2490c.mTarget + " that does not belong to this FragmentManager!");
            }
            e eVar = this.f2490c;
            eVar.mTargetWho = eVar.mTarget.mWho;
            this.f2490c.mTarget = null;
            wVarC = wVarC2;
        } else if (this.f2490c.mTargetWho != null && (wVarC = this.f2489b.c(this.f2490c.mTargetWho)) == null) {
            throw new IllegalStateException("Fragment " + this.f2490c + " declared target fragment " + this.f2490c.mTargetWho + " that does not belong to this FragmentManager!");
        }
        if (wVarC != null && (n.f2453a || wVarC.a().mState < 1)) {
            wVarC.c();
        }
        e eVar2 = this.f2490c;
        eVar2.mHost = eVar2.mFragmentManager.l();
        e eVar3 = this.f2490c;
        eVar3.mParentFragment = eVar3.mFragmentManager.m();
        this.f2488a.a(this.f2490c, false);
        this.f2490c.performAttach();
        this.f2488a.b(this.f2490c, false);
    }

    void f() {
        if (n.a(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f2490c);
        }
        if (!this.f2490c.mIsCreated) {
            m mVar = this.f2488a;
            e eVar = this.f2490c;
            mVar.a(eVar, eVar.mSavedFragmentState, false);
            e eVar2 = this.f2490c;
            eVar2.performCreate(eVar2.mSavedFragmentState);
            m mVar2 = this.f2488a;
            e eVar3 = this.f2490c;
            mVar2.b(eVar3, eVar3.mSavedFragmentState, false);
            return;
        }
        e eVar4 = this.f2490c;
        eVar4.restoreChildFragmentState(eVar4.mSavedFragmentState);
        this.f2490c.mState = 1;
    }

    void g() {
        String resourceName;
        if (this.f2490c.mFromLayout) {
            return;
        }
        if (n.a(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f2490c);
        }
        e eVar = this.f2490c;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = eVar.performGetLayoutInflater(eVar.mSavedFragmentState);
        ViewGroup viewGroup = null;
        if (this.f2490c.mContainer != null) {
            viewGroup = this.f2490c.mContainer;
        } else if (this.f2490c.mContainerId != 0) {
            if (this.f2490c.mContainerId == -1) {
                throw new IllegalArgumentException("Cannot create fragment " + this.f2490c + " for a container view with no id");
            }
            viewGroup = (ViewGroup) this.f2490c.mFragmentManager.n().a(this.f2490c.mContainerId);
            if (viewGroup == null && !this.f2490c.mRestored) {
                try {
                    resourceName = this.f2490c.getResources().getResourceName(this.f2490c.mContainerId);
                } catch (Resources.NotFoundException unused) {
                    resourceName = "unknown";
                }
                throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f2490c.mContainerId) + " (" + resourceName + ") for fragment " + this.f2490c);
            }
        }
        this.f2490c.mContainer = viewGroup;
        e eVar2 = this.f2490c;
        eVar2.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, eVar2.mSavedFragmentState);
        if (this.f2490c.mView != null) {
            boolean z = false;
            this.f2490c.mView.setSaveFromParentEnabled(false);
            this.f2490c.mView.setTag(a.b.f2276a, this.f2490c);
            if (viewGroup != null) {
                viewGroup.addView(this.f2490c.mView, this.f2489b.c(this.f2490c));
                if (n.f2453a) {
                    this.f2490c.mView.setVisibility(4);
                }
            }
            if (this.f2490c.mHidden) {
                this.f2490c.mView.setVisibility(8);
            }
            androidx.core.g.v.q(this.f2490c.mView);
            e eVar3 = this.f2490c;
            eVar3.onViewCreated(eVar3.mView, this.f2490c.mSavedFragmentState);
            m mVar = this.f2488a;
            e eVar4 = this.f2490c;
            mVar.a(eVar4, eVar4.mView, this.f2490c.mSavedFragmentState, false);
            e eVar5 = this.f2490c;
            if (eVar5.mView.getVisibility() == 0 && this.f2490c.mContainer != null) {
                z = true;
            }
            eVar5.mIsNewlyAdded = z;
        }
    }

    void h() {
        if (n.a(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f2490c);
        }
        e eVar = this.f2490c;
        eVar.performActivityCreated(eVar.mSavedFragmentState);
        m mVar = this.f2488a;
        e eVar2 = this.f2490c;
        mVar.c(eVar2, eVar2.mSavedFragmentState, false);
    }

    void i() {
        if (n.a(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this.f2490c);
        }
        if (this.f2490c.mView != null) {
            e eVar = this.f2490c;
            eVar.restoreViewState(eVar.mSavedFragmentState);
        }
        this.f2490c.mSavedFragmentState = null;
    }

    void j() {
        if (n.a(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f2490c);
        }
        this.f2490c.performStart();
        this.f2488a.c(this.f2490c, false);
    }

    void k() {
        if (n.a(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f2490c);
        }
        this.f2490c.performResume();
        this.f2488a.d(this.f2490c, false);
        this.f2490c.mSavedFragmentState = null;
        this.f2490c.mSavedViewState = null;
    }

    void l() {
        if (n.a(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f2490c);
        }
        this.f2490c.performPause();
        this.f2488a.e(this.f2490c, false);
    }

    void m() {
        if (n.a(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f2490c);
        }
        this.f2490c.performStop();
        this.f2488a.f(this.f2490c, false);
    }

    v n() {
        v vVar = new v(this.f2490c);
        if (this.f2490c.mState > -1 && vVar.m == null) {
            vVar.m = t();
            if (this.f2490c.mTargetWho != null) {
                if (vVar.m == null) {
                    vVar.m = new Bundle();
                }
                vVar.m.putString("android:target_state", this.f2490c.mTargetWho);
                if (this.f2490c.mTargetRequestCode != 0) {
                    vVar.m.putInt("android:target_req_state", this.f2490c.mTargetRequestCode);
                }
            }
        } else {
            vVar.m = this.f2490c.mSavedFragmentState;
        }
        return vVar;
    }

    e.d o() {
        Bundle bundleT;
        if (this.f2490c.mState <= -1 || (bundleT = t()) == null) {
            return null;
        }
        return new e.d(bundleT);
    }

    private Bundle t() {
        Bundle bundle = new Bundle();
        this.f2490c.performSaveInstanceState(bundle);
        this.f2488a.d(this.f2490c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f2490c.mView != null) {
            p();
        }
        if (this.f2490c.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f2490c.mSavedViewState);
        }
        if (!this.f2490c.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f2490c.mUserVisibleHint);
        }
        return bundle;
    }

    void p() {
        if (this.f2490c.mView == null) {
            return;
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f2490c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f2490c.mSavedViewState = sparseArray;
        }
    }

    void q() {
        this.f2490c.performDestroyView();
        this.f2488a.g(this.f2490c, false);
        this.f2490c.mContainer = null;
        this.f2490c.mView = null;
        this.f2490c.mViewLifecycleOwner = null;
        this.f2490c.mViewLifecycleOwnerLiveData.b((androidx.lifecycle.p) null);
        this.f2490c.mInLayout = false;
    }

    void r() {
        e eVarE;
        if (n.a(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f2490c);
        }
        boolean zIsChangingConfigurations = true;
        boolean z = this.f2490c.mRemoving && !this.f2490c.isInBackStack();
        if (z || this.f2489b.a().b(this.f2490c)) {
            k<?> kVar = this.f2490c.mHost;
            if (kVar instanceof androidx.lifecycle.aj) {
                zIsChangingConfigurations = this.f2489b.a().b();
            } else if (kVar.g() instanceof Activity) {
                zIsChangingConfigurations = true ^ ((Activity) kVar.g()).isChangingConfigurations();
            }
            if (z || zIsChangingConfigurations) {
                this.f2489b.a().f(this.f2490c);
            }
            this.f2490c.performDestroy();
            this.f2488a.h(this.f2490c, false);
            for (w wVar : this.f2489b.g()) {
                if (wVar != null) {
                    e eVarA = wVar.a();
                    if (this.f2490c.mWho.equals(eVarA.mTargetWho)) {
                        eVarA.mTarget = this.f2490c;
                        eVarA.mTargetWho = null;
                    }
                }
            }
            if (this.f2490c.mTargetWho != null) {
                e eVar = this.f2490c;
                eVar.mTarget = this.f2489b.e(eVar.mTargetWho);
            }
            this.f2489b.b(this);
            return;
        }
        if (this.f2490c.mTargetWho != null && (eVarE = this.f2489b.e(this.f2490c.mTargetWho)) != null && eVarE.mRetainInstance) {
            this.f2490c.mTarget = eVarE;
        }
        this.f2490c.mState = 0;
    }

    void s() {
        if (n.a(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f2490c);
        }
        this.f2490c.performDetach();
        boolean z = false;
        this.f2488a.i(this.f2490c, false);
        this.f2490c.mState = -1;
        this.f2490c.mHost = null;
        this.f2490c.mParentFragment = null;
        this.f2490c.mFragmentManager = null;
        if (this.f2490c.mRemoving && !this.f2490c.isInBackStack()) {
            z = true;
        }
        if (z || this.f2489b.a().b(this.f2490c)) {
            if (n.a(3)) {
                Log.d("FragmentManager", "initState called for fragment: " + this.f2490c);
            }
            this.f2490c.initState();
        }
    }
}
