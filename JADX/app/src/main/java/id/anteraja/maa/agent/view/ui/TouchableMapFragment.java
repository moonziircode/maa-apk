package id.anteraja.maa.agent.view.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.maps.SupportMapFragment;
import com.karumi.dexter.BuildConfig;
import id.anteraja.maa.agent.utils.TouchableWrapper;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0004H\u0016J&\u0010\b\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lid/anteraja/maa/agent/view/ui/TouchableMapFragment;", "Lcom/google/android/gms/maps/SupportMapFragment;", "()V", "mOriginalContentView", "Landroid/view/View;", "mTouchView", "Lid/anteraja/maa/agent/utils/TouchableWrapper;", "getView", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "parent", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "setTouchListener", BuildConfig.FLAVOR, "onTouchListener", "Lid/anteraja/maa/agent/utils/TouchableWrapper$OnTouchListener;", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TouchableMapFragment extends SupportMapFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private View f14172a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TouchableWrapper f14173b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashMap f14174c;

    public void a() {
        HashMap map = this.f14174c;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.google.android.gms.maps.SupportMapFragment, androidx.fragment.app.e
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
        a();
    }

    public final void a(TouchableWrapper.a aVar) {
        kotlin.jvm.internal.j.c(aVar, "onTouchListener");
        TouchableWrapper touchableWrapper = this.f14173b;
        if (touchableWrapper != null) {
            touchableWrapper.setTouchListener(aVar);
        }
    }

    @Override // com.google.android.gms.maps.SupportMapFragment, androidx.fragment.app.e
    public View onCreateView(LayoutInflater inflater, ViewGroup parent, Bundle savedInstanceState) {
        kotlin.jvm.internal.j.c(inflater, "inflater");
        this.f14172a = super.onCreateView(inflater, parent, savedInstanceState);
        androidx.fragment.app.f activity = getActivity();
        if (activity == null) {
            kotlin.jvm.internal.j.a();
        }
        kotlin.jvm.internal.j.a((Object) activity, "activity!!");
        TouchableWrapper touchableWrapper = new TouchableWrapper(activity);
        this.f14173b = touchableWrapper;
        if (touchableWrapper == null) {
            kotlin.jvm.internal.j.a();
        }
        touchableWrapper.addView(this.f14172a);
        return this.f14173b;
    }

    @Override // androidx.fragment.app.e
    /* JADX INFO: renamed from: getView, reason: from getter */
    public View getF14172a() {
        return this.f14172a;
    }
}
