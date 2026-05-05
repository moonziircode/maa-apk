package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.InflateException;
import android.view.View;
import androidx.appcompat.a;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ap;
import androidx.appcompat.widget.p;
import androidx.appcompat.widget.q;
import androidx.appcompat.widget.s;
import androidx.appcompat.widget.w;
import androidx.core.g.v;
import com.karumi.dexter.BuildConfig;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Class<?>[] f259a = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[] f260b = {R.attr.onClick};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String[] f261c = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final androidx.b.g<String, Constructor<? extends View>> f262d = new androidx.b.g<>();
    private final Object[] e = new Object[2];

    protected View a(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    final View a(View view, String str, Context context, AttributeSet attributeSet, boolean z, boolean z2, boolean z3, boolean z4) {
        Context context2;
        View viewL;
        context2 = (!z || view == null) ? context : view.getContext();
        if (z2 || z3) {
            context2 = a(context2, attributeSet, z2, z3);
        }
        if (z4) {
            context2 = ap.a(context2);
        }
        str.hashCode();
        switch (str) {
            case "RatingBar":
                viewL = l(context2, attributeSet);
                a(viewL, str);
                break;
            case "CheckedTextView":
                viewL = i(context2, attributeSet);
                a(viewL, str);
                break;
            case "MultiAutoCompleteTextView":
                viewL = k(context2, attributeSet);
                a(viewL, str);
                break;
            case "TextView":
                viewL = a(context2, attributeSet);
                a(viewL, str);
                break;
            case "ImageButton":
                viewL = f(context2, attributeSet);
                a(viewL, str);
                break;
            case "SeekBar":
                viewL = m(context2, attributeSet);
                a(viewL, str);
                break;
            case "Spinner":
                viewL = e(context2, attributeSet);
                a(viewL, str);
                break;
            case "RadioButton":
                viewL = h(context2, attributeSet);
                a(viewL, str);
                break;
            case "ToggleButton":
                viewL = n(context2, attributeSet);
                a(viewL, str);
                break;
            case "ImageView":
                viewL = b(context2, attributeSet);
                a(viewL, str);
                break;
            case "AutoCompleteTextView":
                viewL = j(context2, attributeSet);
                a(viewL, str);
                break;
            case "CheckBox":
                viewL = g(context2, attributeSet);
                a(viewL, str);
                break;
            case "EditText":
                viewL = d(context2, attributeSet);
                a(viewL, str);
                break;
            case "Button":
                viewL = c(context2, attributeSet);
                a(viewL, str);
                break;
            default:
                viewL = a(context2, str, attributeSet);
                break;
        }
        if (viewL == null && context != context2) {
            viewL = b(context2, str, attributeSet);
        }
        if (viewL != null) {
            a(viewL, attributeSet);
        }
        return viewL;
    }

    protected AppCompatTextView a(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    protected AppCompatImageView b(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    protected AppCompatButton c(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    protected AppCompatEditText d(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    protected s e(Context context, AttributeSet attributeSet) {
        return new s(context, attributeSet);
    }

    protected AppCompatImageButton f(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    protected AppCompatCheckBox g(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    protected androidx.appcompat.widget.o h(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.o(context, attributeSet);
    }

    protected androidx.appcompat.widget.g i(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.g(context, attributeSet);
    }

    protected androidx.appcompat.widget.e j(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.e(context, attributeSet);
    }

    protected androidx.appcompat.widget.l k(Context context, AttributeSet attributeSet) {
        return new androidx.appcompat.widget.l(context, attributeSet);
    }

    protected p l(Context context, AttributeSet attributeSet) {
        return new p(context, attributeSet);
    }

    protected q m(Context context, AttributeSet attributeSet) {
        return new q(context, attributeSet);
    }

    protected w n(Context context, AttributeSet attributeSet) {
        return new w(context, attributeSet);
    }

    private void a(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    private View b(Context context, String str, AttributeSet attributeSet) {
        if (str.equals("view")) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.e;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return a(context, str, (String) null);
            }
            int i = 0;
            while (true) {
                String[] strArr = f261c;
                if (i >= strArr.length) {
                    return null;
                }
                View viewA = a(context, str, strArr[i]);
                if (viewA != null) {
                    return viewA;
                }
                i++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.e;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    private void a(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if (context instanceof ContextWrapper) {
            if (Build.VERSION.SDK_INT < 15 || v.D(view)) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f260b);
                String string = typedArrayObtainStyledAttributes.getString(0);
                if (string != null) {
                    view.setOnClickListener(new a(view, string));
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private View a(Context context, String str, String str2) throws InflateException, ClassNotFoundException {
        String str3;
        androidx.b.g<String, Constructor<? extends View>> gVar = f262d;
        Constructor<? extends View> constructor = gVar.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f259a);
            gVar.put(str, constructor);
        }
        constructor.setAccessible(true);
        return constructor.newInstance(this.e);
    }

    private static Context a(Context context, AttributeSet attributeSet, boolean z, boolean z2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.j.dO, 0, 0);
        int resourceId = z ? typedArrayObtainStyledAttributes.getResourceId(a.j.dP, 0) : 0;
        if (z2 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(a.j.dQ, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        return resourceId != 0 ? ((context instanceof androidx.appcompat.view.d) && ((androidx.appcompat.view.d) context).a() == resourceId) ? context : new androidx.appcompat.view.d(context, resourceId) : context;
    }

    private static class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final View f263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Method f265c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Context f266d;

        public a(View view, String str) {
            this.f263a = view;
            this.f264b = str;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f265c == null) {
                a(this.f263a.getContext());
            }
            try {
                this.f265c.invoke(this.f266d, view);
            } catch (IllegalAccessException e) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e);
            } catch (InvocationTargetException e2) {
                throw new IllegalStateException("Could not execute method for android:onClick", e2);
            }
        }

        private void a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f264b, View.class)) != null) {
                        this.f265c = method;
                        this.f266d = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id2 = this.f263a.getId();
            if (id2 == -1) {
                str = BuildConfig.FLAVOR;
            } else {
                str = " with id '" + this.f263a.getContext().getResources().getResourceEntryName(id2) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f264b + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f263a.getClass() + str);
        }
    }
}
