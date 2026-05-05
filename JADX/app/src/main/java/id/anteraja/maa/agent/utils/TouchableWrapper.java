package id.anteraja.maa.agent.utils;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: renamed from: id.anteraja.maa.agent.utils.e, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lid/anteraja/maa/agent/utils/TouchableWrapper;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onTouchListener", "Lid/anteraja/maa/agent/utils/TouchableWrapper$OnTouchListener;", "dispatchTouchEvent", BuildConfig.FLAVOR, "event", "Landroid/view/MotionEvent;", "setTouchListener", BuildConfig.FLAVOR, "OnTouchListener", "agent_release"}, k = 1, mv = {1, 1, 15})
public final class TouchableWrapper extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f12727a;

    /* JADX INFO: renamed from: id.anteraja.maa.agent.utils.e$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&¨\u0006\u0005"}, d2 = {"Lid/anteraja/maa/agent/utils/TouchableWrapper$OnTouchListener;", BuildConfig.FLAVOR, "onRelease", BuildConfig.FLAVOR, "onTouch", "agent_release"}, k = 1, mv = {1, 1, 15})
    public interface a {
        void a();

        void b();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TouchableWrapper(Context context) {
        super(context);
        j.c(context, "context");
    }

    public final void setTouchListener(a aVar) {
        j.c(aVar, "onTouchListener");
        this.f12727a = aVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        a aVar;
        j.c(event, "event");
        int action = event.getAction();
        if (action == 0) {
            a aVar2 = this.f12727a;
            if (aVar2 != null) {
                aVar2.a();
            }
        } else if (action == 1) {
            a aVar3 = this.f12727a;
            if (aVar3 != null) {
                aVar3.b();
            }
        } else if (action == 11) {
            a aVar4 = this.f12727a;
            if (aVar4 != null) {
                aVar4.a();
            }
        } else if (action == 12 && (aVar = this.f12727a) != null) {
            aVar.b();
        }
        return super.dispatchTouchEvent(event);
    }
}
