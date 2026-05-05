package androidx.appcompat.view.menu;

import android.content.DialogInterface;
import android.os.IBinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.a;
import androidx.appcompat.app.c;
import androidx.appcompat.view.menu.m;

/* JADX INFO: loaded from: classes.dex */
class h implements DialogInterface.OnClickListener, DialogInterface.OnDismissListener, DialogInterface.OnKeyListener, m.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    e f420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private g f421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private androidx.appcompat.app.c f422c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m.a f423d;

    public h(g gVar) {
        this.f421b = gVar;
    }

    public void a(IBinder iBinder) {
        g gVar = this.f421b;
        c.a aVar = new c.a(gVar.f());
        e eVar = new e(aVar.a(), a.g.k);
        this.f420a = eVar;
        eVar.a(this);
        this.f421b.a(this.f420a);
        aVar.a(this.f420a.a(), this);
        View viewP = gVar.p();
        if (viewP != null) {
            aVar.a(viewP);
        } else {
            aVar.a(gVar.o()).a(gVar.n());
        }
        aVar.a(this);
        androidx.appcompat.app.c cVarB = aVar.b();
        this.f422c = cVarB;
        cVarB.setOnDismissListener(this);
        WindowManager.LayoutParams attributes = this.f422c.getWindow().getAttributes();
        attributes.type = 1003;
        if (iBinder != null) {
            attributes.token = iBinder;
        }
        attributes.flags |= 131072;
        this.f422c.show();
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f422c.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f422c.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                this.f421b.a(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return this.f421b.performShortcut(i, keyEvent, 0);
    }

    public void a() {
        androidx.appcompat.app.c cVar = this.f422c;
        if (cVar != null) {
            cVar.dismiss();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f420a.a(this.f421b, true);
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void a(g gVar, boolean z) {
        if (z || gVar == this.f421b) {
            a();
        }
        m.a aVar = this.f423d;
        if (aVar != null) {
            aVar.a(gVar, z);
        }
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean a(g gVar) {
        m.a aVar = this.f423d;
        if (aVar != null) {
            return aVar.a(gVar);
        }
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        this.f421b.a((i) this.f420a.a().getItem(i), 0);
    }
}
