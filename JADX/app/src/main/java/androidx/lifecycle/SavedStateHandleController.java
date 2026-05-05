package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.i;
import androidx.savedstate.b;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class SavedStateHandleController implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2658b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ac f2659c;

    SavedStateHandleController(String str, ac acVar) {
        this.f2657a = str;
        this.f2659c = acVar;
    }

    boolean a() {
        return this.f2658b;
    }

    void a(androidx.savedstate.b bVar, i iVar) {
        if (this.f2658b) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f2658b = true;
        iVar.a(this);
        bVar.a(this.f2657a, this.f2659c.a());
    }

    @Override // androidx.lifecycle.m
    public void a(p pVar, i.a aVar) {
        if (aVar == i.a.ON_DESTROY) {
            this.f2658b = false;
            pVar.getLifecycle().b(this);
        }
    }

    ac b() {
        return this.f2659c;
    }

    static SavedStateHandleController a(androidx.savedstate.b bVar, i iVar, String str, Bundle bundle) {
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, ac.a(bVar.a(str), bundle));
        savedStateHandleController.a(bVar, iVar);
        b(bVar, iVar);
        return savedStateHandleController;
    }

    static final class a implements b.a {
        a() {
        }

        @Override // androidx.savedstate.b.a
        public void a(androidx.savedstate.d dVar) {
            if (!(dVar instanceof aj)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on componentsthat implement ViewModelStoreOwner");
            }
            ai viewModelStore = ((aj) dVar).getViewModelStore();
            androidx.savedstate.b savedStateRegistry = dVar.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.a().iterator();
            while (it.hasNext()) {
                SavedStateHandleController.a(viewModelStore.a(it.next()), savedStateRegistry, dVar.getLifecycle());
            }
            if (viewModelStore.a().isEmpty()) {
                return;
            }
            savedStateRegistry.a(a.class);
        }
    }

    static void a(ae aeVar, androidx.savedstate.b bVar, i iVar) {
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) aeVar.b("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.a()) {
            return;
        }
        savedStateHandleController.a(bVar, iVar);
        b(bVar, iVar);
    }

    private static void b(final androidx.savedstate.b bVar, final i iVar) {
        i.b bVarA = iVar.a();
        if (bVarA == i.b.INITIALIZED || bVarA.a(i.b.STARTED)) {
            bVar.a(a.class);
        } else {
            iVar.a(new m() { // from class: androidx.lifecycle.SavedStateHandleController.1
                @Override // androidx.lifecycle.m
                public void a(p pVar, i.a aVar) {
                    if (aVar == i.a.ON_START) {
                        iVar.b(this);
                        bVar.a(a.class);
                    }
                }
            });
        }
    }
}
