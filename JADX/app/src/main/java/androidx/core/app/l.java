package androidx.core.app;

import android.app.Notification;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.k;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class l implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Notification.Builder f1899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final k.e f1900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RemoteViews f1901c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private RemoteViews f1902d;
    private final List<Bundle> e = new ArrayList();
    private final Bundle f = new Bundle();
    private int g;
    private RemoteViews h;

    l(k.e eVar) {
        this.f1900b = eVar;
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1899a = new Notification.Builder(eVar.f1891a, eVar.I);
        } else {
            this.f1899a = new Notification.Builder(eVar.f1891a);
        }
        Notification notification = eVar.P;
        this.f1899a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, eVar.h).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(eVar.f1894d).setContentText(eVar.e).setContentInfo(eVar.j).setContentIntent(eVar.f).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(eVar.g, (notification.flags & 128) != 0).setLargeIcon(eVar.i).setNumber(eVar.k).setProgress(eVar.r, eVar.s, eVar.t);
        if (Build.VERSION.SDK_INT < 21) {
            this.f1899a.setSound(notification.sound, notification.audioStreamType);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.f1899a.setSubText(eVar.p).setUsesChronometer(eVar.n).setPriority(eVar.l);
            Iterator<k.a> it = eVar.f1892b.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            if (eVar.B != null) {
                this.f.putAll(eVar.B);
            }
            if (Build.VERSION.SDK_INT < 20) {
                if (eVar.x) {
                    this.f.putBoolean("android.support.localOnly", true);
                }
                if (eVar.u != null) {
                    this.f.putString("android.support.groupKey", eVar.u);
                    if (eVar.v) {
                        this.f.putBoolean("android.support.isGroupSummary", true);
                    } else {
                        this.f.putBoolean("android.support.useSideChannel", true);
                    }
                }
                if (eVar.w != null) {
                    this.f.putString("android.support.sortKey", eVar.w);
                }
            }
            this.f1901c = eVar.F;
            this.f1902d = eVar.G;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            this.f1899a.setShowWhen(eVar.m);
            if (Build.VERSION.SDK_INT < 21 && eVar.R != null && !eVar.R.isEmpty()) {
                this.f.putStringArray("android.people", (String[]) eVar.R.toArray(new String[eVar.R.size()]));
            }
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.f1899a.setLocalOnly(eVar.x).setGroup(eVar.u).setGroupSummary(eVar.v).setSortKey(eVar.w);
            this.g = eVar.M;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1899a.setCategory(eVar.A).setColor(eVar.C).setVisibility(eVar.D).setPublicVersion(eVar.E).setSound(notification.sound, notification.audioAttributes);
            Iterator<String> it2 = eVar.R.iterator();
            while (it2.hasNext()) {
                this.f1899a.addPerson(it2.next());
            }
            this.h = eVar.H;
            if (eVar.f1893c.size() > 0) {
                Bundle bundle = eVar.a().getBundle("android.car.EXTENSIONS");
                bundle = bundle == null ? new Bundle() : bundle;
                Bundle bundle2 = new Bundle();
                for (int i = 0; i < eVar.f1893c.size(); i++) {
                    bundle2.putBundle(Integer.toString(i), m.a(eVar.f1893c.get(i)));
                }
                bundle.putBundle("invisible_actions", bundle2);
                eVar.a().putBundle("android.car.EXTENSIONS", bundle);
                this.f.putBundle("android.car.EXTENSIONS", bundle);
            }
        }
        if (Build.VERSION.SDK_INT >= 24) {
            this.f1899a.setExtras(eVar.B).setRemoteInputHistory(eVar.q);
            if (eVar.F != null) {
                this.f1899a.setCustomContentView(eVar.F);
            }
            if (eVar.G != null) {
                this.f1899a.setCustomBigContentView(eVar.G);
            }
            if (eVar.H != null) {
                this.f1899a.setCustomHeadsUpContentView(eVar.H);
            }
        }
        if (Build.VERSION.SDK_INT >= 26) {
            this.f1899a.setBadgeIconType(eVar.J).setShortcutId(eVar.K).setTimeoutAfter(eVar.L).setGroupAlertBehavior(eVar.M);
            if (eVar.z) {
                this.f1899a.setColorized(eVar.y);
            }
            if (!TextUtils.isEmpty(eVar.I)) {
                this.f1899a.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.f1899a.setAllowSystemGeneratedContextualActions(eVar.N);
            this.f1899a.setBubbleMetadata(k.d.a(eVar.O));
        }
        if (eVar.Q) {
            if (this.f1900b.v) {
                this.g = 2;
            } else {
                this.g = 1;
            }
            this.f1899a.setVibrate(null);
            this.f1899a.setSound(null);
            notification.defaults &= -2;
            notification.defaults &= -3;
            this.f1899a.setDefaults(notification.defaults);
            if (Build.VERSION.SDK_INT >= 26) {
                if (TextUtils.isEmpty(this.f1900b.u)) {
                    this.f1899a.setGroup("silent");
                }
                this.f1899a.setGroupAlertBehavior(this.g);
            }
        }
    }

    @Override // androidx.core.app.j
    public Notification.Builder a() {
        return this.f1899a;
    }

    public Notification b() {
        Bundle bundleA;
        RemoteViews remoteViewsD;
        RemoteViews remoteViewsC;
        k.f fVar = this.f1900b.o;
        if (fVar != null) {
            fVar.a(this);
        }
        RemoteViews remoteViewsB = fVar != null ? fVar.b(this) : null;
        Notification notificationC = c();
        if (remoteViewsB != null) {
            notificationC.contentView = remoteViewsB;
        } else if (this.f1900b.F != null) {
            notificationC.contentView = this.f1900b.F;
        }
        if (Build.VERSION.SDK_INT >= 16 && fVar != null && (remoteViewsC = fVar.c(this)) != null) {
            notificationC.bigContentView = remoteViewsC;
        }
        if (Build.VERSION.SDK_INT >= 21 && fVar != null && (remoteViewsD = this.f1900b.o.d(this)) != null) {
            notificationC.headsUpContentView = remoteViewsD;
        }
        if (Build.VERSION.SDK_INT >= 16 && fVar != null && (bundleA = k.a(notificationC)) != null) {
            fVar.a(bundleA);
        }
        return notificationC;
    }

    private void a(k.a aVar) {
        Notification.Action.Builder builder;
        Bundle bundle;
        if (Build.VERSION.SDK_INT >= 20) {
            IconCompat iconCompatA = aVar.a();
            if (Build.VERSION.SDK_INT >= 23) {
                builder = new Notification.Action.Builder(iconCompatA != null ? iconCompatA.e() : null, aVar.b(), aVar.c());
            } else {
                builder = new Notification.Action.Builder(iconCompatA != null ? iconCompatA.c() : 0, aVar.b(), aVar.c());
            }
            if (aVar.f() != null) {
                for (RemoteInput remoteInput : n.a(aVar.f())) {
                    builder.addRemoteInput(remoteInput);
                }
            }
            if (aVar.d() != null) {
                bundle = new Bundle(aVar.d());
            } else {
                bundle = new Bundle();
            }
            bundle.putBoolean("android.support.allowGeneratedReplies", aVar.e());
            if (Build.VERSION.SDK_INT >= 24) {
                builder.setAllowGeneratedReplies(aVar.e());
            }
            bundle.putInt("android.support.action.semanticAction", aVar.g());
            if (Build.VERSION.SDK_INT >= 28) {
                builder.setSemanticAction(aVar.g());
            }
            if (Build.VERSION.SDK_INT >= 29) {
                builder.setContextual(aVar.h());
            }
            bundle.putBoolean("android.support.action.showsUserInterface", aVar.j());
            builder.addExtras(bundle);
            this.f1899a.addAction(builder.build());
            return;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            this.e.add(m.a(this.f1899a, aVar));
        }
    }

    protected Notification c() {
        if (Build.VERSION.SDK_INT >= 26) {
            return this.f1899a.build();
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Notification notificationBuild = this.f1899a.build();
            if (this.g != 0) {
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) != 0 && this.g == 2) {
                    a(notificationBuild);
                }
                if (notificationBuild.getGroup() != null && (notificationBuild.flags & 512) == 0 && this.g == 1) {
                    a(notificationBuild);
                }
            }
            return notificationBuild;
        }
        if (Build.VERSION.SDK_INT >= 21) {
            this.f1899a.setExtras(this.f);
            Notification notificationBuild2 = this.f1899a.build();
            RemoteViews remoteViews = this.f1901c;
            if (remoteViews != null) {
                notificationBuild2.contentView = remoteViews;
            }
            RemoteViews remoteViews2 = this.f1902d;
            if (remoteViews2 != null) {
                notificationBuild2.bigContentView = remoteViews2;
            }
            RemoteViews remoteViews3 = this.h;
            if (remoteViews3 != null) {
                notificationBuild2.headsUpContentView = remoteViews3;
            }
            if (this.g != 0) {
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) != 0 && this.g == 2) {
                    a(notificationBuild2);
                }
                if (notificationBuild2.getGroup() != null && (notificationBuild2.flags & 512) == 0 && this.g == 1) {
                    a(notificationBuild2);
                }
            }
            return notificationBuild2;
        }
        if (Build.VERSION.SDK_INT >= 20) {
            this.f1899a.setExtras(this.f);
            Notification notificationBuild3 = this.f1899a.build();
            RemoteViews remoteViews4 = this.f1901c;
            if (remoteViews4 != null) {
                notificationBuild3.contentView = remoteViews4;
            }
            RemoteViews remoteViews5 = this.f1902d;
            if (remoteViews5 != null) {
                notificationBuild3.bigContentView = remoteViews5;
            }
            if (this.g != 0) {
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & 512) != 0 && this.g == 2) {
                    a(notificationBuild3);
                }
                if (notificationBuild3.getGroup() != null && (notificationBuild3.flags & 512) == 0 && this.g == 1) {
                    a(notificationBuild3);
                }
            }
            return notificationBuild3;
        }
        if (Build.VERSION.SDK_INT >= 19) {
            SparseArray<Bundle> sparseArrayA = m.a(this.e);
            if (sparseArrayA != null) {
                this.f.putSparseParcelableArray("android.support.actionExtras", sparseArrayA);
            }
            this.f1899a.setExtras(this.f);
            Notification notificationBuild4 = this.f1899a.build();
            RemoteViews remoteViews6 = this.f1901c;
            if (remoteViews6 != null) {
                notificationBuild4.contentView = remoteViews6;
            }
            RemoteViews remoteViews7 = this.f1902d;
            if (remoteViews7 != null) {
                notificationBuild4.bigContentView = remoteViews7;
            }
            return notificationBuild4;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            Notification notificationBuild5 = this.f1899a.build();
            Bundle bundleA = k.a(notificationBuild5);
            Bundle bundle = new Bundle(this.f);
            for (String str : this.f.keySet()) {
                if (bundleA.containsKey(str)) {
                    bundle.remove(str);
                }
            }
            bundleA.putAll(bundle);
            SparseArray<Bundle> sparseArrayA2 = m.a(this.e);
            if (sparseArrayA2 != null) {
                k.a(notificationBuild5).putSparseParcelableArray("android.support.actionExtras", sparseArrayA2);
            }
            RemoteViews remoteViews8 = this.f1901c;
            if (remoteViews8 != null) {
                notificationBuild5.contentView = remoteViews8;
            }
            RemoteViews remoteViews9 = this.f1902d;
            if (remoteViews9 != null) {
                notificationBuild5.bigContentView = remoteViews9;
            }
            return notificationBuild5;
        }
        return this.f1899a.getNotification();
    }

    private void a(Notification notification) {
        notification.sound = null;
        notification.vibrate = null;
        notification.defaults &= -2;
        notification.defaults &= -3;
    }
}
