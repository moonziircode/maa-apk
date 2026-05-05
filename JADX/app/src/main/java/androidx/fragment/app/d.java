package androidx.fragment.app;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class d extends e implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Handler f2402a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Runnable f2403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DialogInterface.OnCancelListener f2404c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DialogInterface.OnDismissListener f2405d;
    private int e;
    private int f;
    private boolean g;
    private boolean h;
    private int i;
    private boolean j;
    private androidx.lifecycle.x<androidx.lifecycle.p> k;
    private Dialog l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }

    public d() {
        this.f2403b = new Runnable() { // from class: androidx.fragment.app.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.this.f2405d.onDismiss(d.this.l);
            }
        };
        this.f2404c = new DialogInterface.OnCancelListener() { // from class: androidx.fragment.app.d.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (d.this.l != null) {
                    d dVar = d.this;
                    dVar.onCancel(dVar.l);
                }
            }
        };
        this.f2405d = new DialogInterface.OnDismissListener() { // from class: androidx.fragment.app.d.3
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (d.this.l != null) {
                    d dVar = d.this;
                    dVar.onDismiss(dVar.l);
                }
            }
        };
        this.e = 0;
        this.f = 0;
        this.g = true;
        this.h = true;
        this.i = -1;
        this.k = new androidx.lifecycle.x<androidx.lifecycle.p>() { // from class: androidx.fragment.app.d.4
            @Override // androidx.lifecycle.x
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(androidx.lifecycle.p pVar) {
                if (pVar == null || !d.this.h) {
                    return;
                }
                View viewRequireView = d.this.requireView();
                if (viewRequireView.getParent() == null) {
                    if (d.this.l != null) {
                        if (n.a(3)) {
                            Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + d.this.l);
                        }
                        d.this.l.setContentView(viewRequireView);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
        };
        this.p = false;
    }

    public d(int i) {
        super(i);
        this.f2403b = new Runnable() { // from class: androidx.fragment.app.d.1
            @Override // java.lang.Runnable
            public void run() {
                d.this.f2405d.onDismiss(d.this.l);
            }
        };
        this.f2404c = new DialogInterface.OnCancelListener() { // from class: androidx.fragment.app.d.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (d.this.l != null) {
                    d dVar = d.this;
                    dVar.onCancel(dVar.l);
                }
            }
        };
        this.f2405d = new DialogInterface.OnDismissListener() { // from class: androidx.fragment.app.d.3
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (d.this.l != null) {
                    d dVar = d.this;
                    dVar.onDismiss(dVar.l);
                }
            }
        };
        this.e = 0;
        this.f = 0;
        this.g = true;
        this.h = true;
        this.i = -1;
        this.k = new androidx.lifecycle.x<androidx.lifecycle.p>() { // from class: androidx.fragment.app.d.4
            @Override // androidx.lifecycle.x
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void onChanged(androidx.lifecycle.p pVar) {
                if (pVar == null || !d.this.h) {
                    return;
                }
                View viewRequireView = d.this.requireView();
                if (viewRequireView.getParent() == null) {
                    if (d.this.l != null) {
                        if (n.a(3)) {
                            Log.d("FragmentManager", "DialogFragment " + this + " setting the content view on " + d.this.l);
                        }
                        d.this.l.setContentView(viewRequireView);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("DialogFragment can not be attached to a container view");
            }
        };
        this.p = false;
    }

    public void a(int i, int i2) {
        if (n.a(2)) {
            Log.d("FragmentManager", "Setting style and theme for DialogFragment " + this + " to " + i + ", " + i2);
        }
        this.e = i;
        if (i == 2 || i == 3) {
            this.f = R.style.Theme.Panel;
        }
        if (i2 != 0) {
            this.f = i2;
        }
    }

    public void a(n nVar, String str) {
        this.n = false;
        this.o = true;
        z zVarA = nVar.a();
        zVarA.a(this, str);
        zVarA.b();
    }

    public void a() {
        a(false, false);
    }

    public void b() {
        a(true, false);
    }

    private void a(boolean z, boolean z2) {
        if (this.n) {
            return;
        }
        this.n = true;
        this.o = false;
        Dialog dialog = this.l;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.l.dismiss();
            if (!z2) {
                if (Looper.myLooper() == this.f2402a.getLooper()) {
                    onDismiss(this.l);
                } else {
                    this.f2402a.post(this.f2403b);
                }
            }
        }
        this.m = true;
        if (this.i >= 0) {
            getParentFragmentManager().a(this.i, 1);
            this.i = -1;
            return;
        }
        z zVarA = getParentFragmentManager().a();
        zVarA.a(this);
        if (z) {
            zVarA.c();
        } else {
            zVarA.b();
        }
    }

    public Dialog c() {
        return this.l;
    }

    public final Dialog d() {
        Dialog dialogC = c();
        if (dialogC != null) {
            return dialogC;
        }
        throw new IllegalStateException("DialogFragment " + this + " does not have a Dialog.");
    }

    public int e() {
        return this.f;
    }

    public void a(boolean z) {
        this.g = z;
        Dialog dialog = this.l;
        if (dialog != null) {
            dialog.setCancelable(z);
        }
    }

    public void b(boolean z) {
        this.h = z;
    }

    @Override // androidx.fragment.app.e
    public void onAttach(Context context) {
        super.onAttach(context);
        getViewLifecycleOwnerLiveData().a(this.k);
        if (this.o) {
            return;
        }
        this.n = false;
    }

    @Override // androidx.fragment.app.e
    public void onDetach() {
        super.onDetach();
        if (!this.o && !this.n) {
            this.n = true;
        }
        getViewLifecycleOwnerLiveData().b(this.k);
    }

    @Override // androidx.fragment.app.e
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f2402a = new Handler();
        this.h = this.mContainerId == 0;
        if (bundle != null) {
            this.e = bundle.getInt("android:style", 0);
            this.f = bundle.getInt("android:theme", 0);
            this.g = bundle.getBoolean("android:cancelable", true);
            this.h = bundle.getBoolean("android:showsDialog", this.h);
            this.i = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.e
    void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.performCreateView(layoutInflater, viewGroup, bundle);
        if (this.mView != null || this.l == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.l.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.e
    h createFragmentContainer() {
        final h hVarCreateFragmentContainer = super.createFragmentContainer();
        return new h() { // from class: androidx.fragment.app.d.5
            @Override // androidx.fragment.app.h
            public View a(int i) {
                View viewA = d.this.a(i);
                if (viewA != null) {
                    return viewA;
                }
                if (hVarCreateFragmentContainer.a()) {
                    return hVarCreateFragmentContainer.a(i);
                }
                return null;
            }

            @Override // androidx.fragment.app.h
            public boolean a() {
                return d.this.f() || hVarCreateFragmentContainer.a();
            }
        };
    }

    View a(int i) {
        Dialog dialog = this.l;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    boolean f() {
        return this.p;
    }

    @Override // androidx.fragment.app.e
    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = super.onGetLayoutInflater(bundle);
        if (!this.h || this.j) {
            if (n.a(2)) {
                String str = "getting layout inflater for DialogFragment " + this;
                if (!this.h) {
                    Log.d("FragmentManager", "mShowsDialog = false: " + str);
                } else {
                    Log.d("FragmentManager", "mCreatingDialog = true: " + str);
                }
            }
            return layoutInflaterOnGetLayoutInflater;
        }
        b(bundle);
        if (n.a(2)) {
            Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
        }
        Dialog dialog = this.l;
        return dialog != null ? layoutInflaterOnGetLayoutInflater.cloneInContext(dialog.getContext()) : layoutInflaterOnGetLayoutInflater;
    }

    public void a(Dialog dialog, int i) {
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            }
            Window window = dialog.getWindow();
            if (window != null) {
                window.addFlags(24);
            }
        }
        dialog.requestWindowFeature(1);
    }

    public Dialog a(Bundle bundle) {
        if (n.a(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new Dialog(requireContext(), e());
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.m) {
            return;
        }
        if (n.a(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        a(true, true);
    }

    private void b(Bundle bundle) {
        if (this.h && !this.p) {
            try {
                this.j = true;
                Dialog dialogA = a(bundle);
                this.l = dialogA;
                if (this.h) {
                    a(dialogA, this.e);
                    f activity = getActivity();
                    if (activity != null) {
                        this.l.setOwnerActivity(activity);
                    }
                    this.l.setCancelable(this.g);
                    this.l.setOnCancelListener(this.f2404c);
                    this.l.setOnDismissListener(this.f2405d);
                    this.p = true;
                } else {
                    this.l = null;
                }
            } finally {
                this.j = false;
            }
        }
    }

    @Override // androidx.fragment.app.e
    public void onViewStateRestored(Bundle bundle) {
        Bundle bundle2;
        super.onViewStateRestored(bundle);
        if (this.l == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.l.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.e
    public void onStart() {
        super.onStart();
        Dialog dialog = this.l;
        if (dialog != null) {
            this.m = false;
            dialog.show();
        }
    }

    @Override // androidx.fragment.app.e
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Dialog dialog = this.l;
        if (dialog != null) {
            bundle.putBundle("android:savedDialogState", dialog.onSaveInstanceState());
        }
        int i = this.e;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.f;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.g;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.h;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.i;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // androidx.fragment.app.e
    public void onStop() {
        super.onStop();
        Dialog dialog = this.l;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // androidx.fragment.app.e
    public void onDestroyView() {
        super.onDestroyView();
        Dialog dialog = this.l;
        if (dialog != null) {
            this.m = true;
            dialog.setOnDismissListener(null);
            this.l.dismiss();
            if (!this.n) {
                onDismiss(this.l);
            }
            this.l = null;
            this.p = false;
        }
    }
}
