package com.google.android.gms.measurement;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.q;
import com.google.android.gms.f.j.bo;
import com.google.android.gms.measurement.internal.ey;
import com.google.android.gms.measurement.internal.fv;
import com.google.android.gms.measurement.internal.hd;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class AppMeasurement {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile AppMeasurement f7574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f7575b;

    public static class ConditionalUserProperty {
        public boolean mActive;
        public String mAppId;
        public long mCreationTimestamp;
        public String mExpiredEventName;
        public Bundle mExpiredEventParams;
        public String mName;
        public String mOrigin;
        public long mTimeToLive;
        public String mTimedOutEventName;
        public Bundle mTimedOutEventParams;
        public String mTriggerEventName;
        public long mTriggerTimeout;
        public String mTriggeredEventName;
        public Bundle mTriggeredEventParams;
        public long mTriggeredTimestamp;
        public Object mValue;

        public ConditionalUserProperty() {
        }

        ConditionalUserProperty(Bundle bundle) {
            q.a(bundle);
            this.mAppId = (String) fv.a(bundle, "app_id", String.class, null);
            this.mOrigin = (String) fv.a(bundle, "origin", String.class, null);
            this.mName = (String) fv.a(bundle, "name", String.class, null);
            this.mValue = fv.a(bundle, "value", Object.class, null);
            this.mTriggerEventName = (String) fv.a(bundle, "trigger_event_name", String.class, null);
            this.mTriggerTimeout = ((Long) fv.a(bundle, "trigger_timeout", Long.class, 0L)).longValue();
            this.mTimedOutEventName = (String) fv.a(bundle, "timed_out_event_name", String.class, null);
            this.mTimedOutEventParams = (Bundle) fv.a(bundle, "timed_out_event_params", Bundle.class, null);
            this.mTriggeredEventName = (String) fv.a(bundle, "triggered_event_name", String.class, null);
            this.mTriggeredEventParams = (Bundle) fv.a(bundle, "triggered_event_params", Bundle.class, null);
            this.mTimeToLive = ((Long) fv.a(bundle, "time_to_live", Long.class, 0L)).longValue();
            this.mExpiredEventName = (String) fv.a(bundle, "expired_event_name", String.class, null);
            this.mExpiredEventParams = (Bundle) fv.a(bundle, "expired_event_params", Bundle.class, null);
            this.mActive = ((Boolean) fv.a(bundle, "active", Boolean.class, false)).booleanValue();
            this.mCreationTimestamp = ((Long) fv.a(bundle, "creation_timestamp", Long.class, 0L)).longValue();
            this.mTriggeredTimestamp = ((Long) fv.a(bundle, "triggered_timestamp", Long.class, 0L)).longValue();
        }
    }

    public AppMeasurement(ey eyVar) {
        this.f7575b = new a(eyVar);
    }

    @Deprecated
    public static AppMeasurement getInstance(Context context) {
        hd hdVar;
        if (f7574a == null) {
            synchronized (AppMeasurement.class) {
                if (f7574a == null) {
                    try {
                        hdVar = (hd) Class.forName("com.google.firebase.analytics.FirebaseAnalytics").getDeclaredMethod("getScionFrontendApiImplementation", Context.class, Bundle.class).invoke(null, context, null);
                    } catch (ClassNotFoundException | Exception unused) {
                        hdVar = null;
                    }
                    if (hdVar != null) {
                        f7574a = new AppMeasurement(hdVar);
                    } else {
                        f7574a = new AppMeasurement(ey.a(context, new bo(0L, 0L, true, null, null, null, null, null), null));
                    }
                }
            }
        }
        return f7574a;
    }

    public void beginAdUnitExposure(String str) {
        this.f7575b.b(str);
    }

    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        this.f7575b.a(str, str2, bundle);
    }

    public void endAdUnitExposure(String str) {
        this.f7575b.c(str);
    }

    public long generateEventId() {
        return this.f7575b.a();
    }

    public String getAppInstanceId() {
        return this.f7575b.b();
    }

    public List<ConditionalUserProperty> getConditionalUserProperties(String str, String str2) {
        List<Bundle> listA = this.f7575b.a(str, str2);
        ArrayList arrayList = new ArrayList(listA == null ? 0 : listA.size());
        Iterator<Bundle> it = listA.iterator();
        while (it.hasNext()) {
            arrayList.add(new ConditionalUserProperty(it.next()));
        }
        return arrayList;
    }

    public String getCurrentScreenClass() {
        return this.f7575b.c();
    }

    public String getCurrentScreenName() {
        return this.f7575b.d();
    }

    public String getGmpAppId() {
        return this.f7575b.e();
    }

    public int getMaxUserProperties(String str) {
        return this.f7575b.a(str);
    }

    protected Map<String, Object> getUserProperties(String str, String str2, boolean z) {
        return this.f7575b.a(str, str2, z);
    }

    public void logEventInternal(String str, String str2, Bundle bundle) {
        this.f7575b.b(str, str2, bundle);
    }

    public void setConditionalUserProperty(ConditionalUserProperty conditionalUserProperty) {
        q.a(conditionalUserProperty);
        d dVar = this.f7575b;
        Bundle bundle = new Bundle();
        String str = conditionalUserProperty.mAppId;
        if (str != null) {
            bundle.putString("app_id", str);
        }
        String str2 = conditionalUserProperty.mOrigin;
        if (str2 != null) {
            bundle.putString("origin", str2);
        }
        String str3 = conditionalUserProperty.mName;
        if (str3 != null) {
            bundle.putString("name", str3);
        }
        Object obj = conditionalUserProperty.mValue;
        if (obj != null) {
            fv.a(bundle, obj);
        }
        String str4 = conditionalUserProperty.mTriggerEventName;
        if (str4 != null) {
            bundle.putString("trigger_event_name", str4);
        }
        bundle.putLong("trigger_timeout", conditionalUserProperty.mTriggerTimeout);
        String str5 = conditionalUserProperty.mTimedOutEventName;
        if (str5 != null) {
            bundle.putString("timed_out_event_name", str5);
        }
        Bundle bundle2 = conditionalUserProperty.mTimedOutEventParams;
        if (bundle2 != null) {
            bundle.putBundle("timed_out_event_params", bundle2);
        }
        String str6 = conditionalUserProperty.mTriggeredEventName;
        if (str6 != null) {
            bundle.putString("triggered_event_name", str6);
        }
        Bundle bundle3 = conditionalUserProperty.mTriggeredEventParams;
        if (bundle3 != null) {
            bundle.putBundle("triggered_event_params", bundle3);
        }
        bundle.putLong("time_to_live", conditionalUserProperty.mTimeToLive);
        String str7 = conditionalUserProperty.mExpiredEventName;
        if (str7 != null) {
            bundle.putString("expired_event_name", str7);
        }
        Bundle bundle4 = conditionalUserProperty.mExpiredEventParams;
        if (bundle4 != null) {
            bundle.putBundle("expired_event_params", bundle4);
        }
        bundle.putLong("creation_timestamp", conditionalUserProperty.mCreationTimestamp);
        bundle.putBoolean("active", conditionalUserProperty.mActive);
        bundle.putLong("triggered_timestamp", conditionalUserProperty.mTriggeredTimestamp);
        dVar.a(bundle);
    }

    public AppMeasurement(hd hdVar) {
        this.f7575b = new b(hdVar);
    }
}
