package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.navigation.w;
import androidx.navigation.y;
import com.karumi.dexter.BuildConfig;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.sqlcipher.database.SQLiteDatabase;

/* JADX INFO: loaded from: classes.dex */
@w.b(a = "activity")
public class b extends w<a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f2781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Activity f2782b;

    public b(Context context) {
        this.f2781a = context;
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                this.f2782b = (Activity) context;
                return;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
    }

    @Override // androidx.navigation.w
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public a c() {
        return new a(this);
    }

    @Override // androidx.navigation.w
    public boolean b() {
        Activity activity = this.f2782b;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // androidx.navigation.w
    public n a(a aVar, Bundle bundle, t tVar, w.a aVar2) {
        androidx.core.app.c cVarB;
        Intent intent;
        int intExtra;
        if (aVar.a() == null) {
            throw new IllegalStateException("Destination " + aVar.f() + " does not have an Intent set.");
        }
        Intent intent2 = new Intent(aVar.a());
        if (bundle != null) {
            intent2.putExtras(bundle);
            String strB = aVar.b();
            if (!TextUtils.isEmpty(strB)) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(strB);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (bundle.containsKey(strGroup)) {
                        matcher.appendReplacement(stringBuffer, BuildConfig.FLAVOR);
                        stringBuffer.append(Uri.encode(bundle.get(strGroup).toString()));
                    } else {
                        throw new IllegalArgumentException("Could not find " + strGroup + " in " + bundle + " to fill data pattern " + strB);
                    }
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        boolean z = aVar2 instanceof C0072b;
        if (z) {
            intent2.addFlags(((C0072b) aVar2).a());
        }
        if (!(this.f2781a instanceof Activity)) {
            intent2.addFlags(SQLiteDatabase.CREATE_IF_NECESSARY);
        }
        if (tVar != null && tVar.a()) {
            intent2.addFlags(536870912);
        }
        Activity activity = this.f2782b;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", aVar.f());
        if (tVar != null) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", tVar.f());
            intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", tVar.g());
        }
        if (z && (cVarB = ((C0072b) aVar2).b()) != null) {
            androidx.core.app.a.a(this.f2781a, intent2, cVarB.a());
        } else {
            this.f2781a.startActivity(intent2);
        }
        if (tVar == null || this.f2782b == null) {
            return null;
        }
        int iD = tVar.d();
        int iE = tVar.e();
        if (iD == -1 && iE == -1) {
            return null;
        }
        if (iD == -1) {
            iD = 0;
        }
        this.f2782b.overridePendingTransition(iD, iE != -1 ? iE : 0);
        return null;
    }

    public static class a extends n {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Intent f2783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f2784b;

        @Override // androidx.navigation.n
        boolean c() {
            return false;
        }

        public a(w<? extends a> wVar) {
            super(wVar);
        }

        @Override // androidx.navigation.n
        public void a(Context context, AttributeSet attributeSet) {
            super.a(context, attributeSet);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attributeSet, y.b.f2874a);
            String string = typedArrayObtainAttributes.getString(y.b.f);
            if (string != null) {
                string = string.replace("${applicationId}", context.getPackageName());
            }
            a(string);
            String string2 = typedArrayObtainAttributes.getString(y.b.f2875b);
            if (string2 != null) {
                if (string2.charAt(0) == '.') {
                    string2 = context.getPackageName() + string2;
                }
                a(new ComponentName(context, string2));
            }
            b(typedArrayObtainAttributes.getString(y.b.f2876c));
            String string3 = typedArrayObtainAttributes.getString(y.b.f2877d);
            if (string3 != null) {
                a(Uri.parse(string3));
            }
            c(typedArrayObtainAttributes.getString(y.b.e));
            typedArrayObtainAttributes.recycle();
        }

        public final Intent a() {
            return this.f2783a;
        }

        public final a a(String str) {
            if (this.f2783a == null) {
                this.f2783a = new Intent();
            }
            this.f2783a.setPackage(str);
            return this;
        }

        public final a a(ComponentName componentName) {
            if (this.f2783a == null) {
                this.f2783a = new Intent();
            }
            this.f2783a.setComponent(componentName);
            return this;
        }

        public final a b(String str) {
            if (this.f2783a == null) {
                this.f2783a = new Intent();
            }
            this.f2783a.setAction(str);
            return this;
        }

        public final a a(Uri uri) {
            if (this.f2783a == null) {
                this.f2783a = new Intent();
            }
            this.f2783a.setData(uri);
            return this;
        }

        public final a c(String str) {
            this.f2784b = str;
            return this;
        }

        public final String b() {
            return this.f2784b;
        }
    }

    /* JADX INFO: renamed from: androidx.navigation.b$b, reason: collision with other inner class name */
    public static final class C0072b implements w.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.app.c f2786b;

        public int a() {
            return this.f2785a;
        }

        public androidx.core.app.c b() {
            return this.f2786b;
        }
    }
}
