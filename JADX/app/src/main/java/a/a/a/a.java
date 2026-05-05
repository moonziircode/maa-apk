package a.a.a;

import android.util.Log;
import androidx.fragment.app.e;
import androidx.fragment.app.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static void a(e eVar) {
        a.b.d.a(eVar, "fragment");
        d dVarB = b(eVar);
        if (Log.isLoggable("dagger.android.support", 3)) {
            Log.d("dagger.android.support", String.format("An injector for %s was found in %s", eVar.getClass().getCanonicalName(), dVarB.getClass().getCanonicalName()));
        }
        a.a.a<e> aVarS_ = dVarB.S_();
        a.b.d.a(aVarS_, "%s.supportFragmentInjector() returned null", dVarB.getClass());
        aVarS_.a(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static d b(e eVar) {
        e parentFragment = eVar;
        do {
            parentFragment = parentFragment.getParentFragment();
            if (parentFragment == 0) {
                f activity = eVar.getActivity();
                if (activity instanceof d) {
                    return (d) activity;
                }
                if (activity.getApplication() instanceof d) {
                    return (d) activity.getApplication();
                }
                throw new IllegalArgumentException(String.format("No injector was found for %s", eVar.getClass().getCanonicalName()));
            }
        } while (!(parentFragment instanceof d));
        return (d) parentFragment;
    }
}
