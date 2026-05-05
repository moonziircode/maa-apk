package d.a;

import android.os.Build;
import android.util.Log;
import com.karumi.dexter.BuildConfig;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile b[] f11089a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b[] f11090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<b> f11091c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final b f11092d = new b() { // from class: d.a.a.1
        @Override // d.a.a.b
        public void a(String str, Object... objArr) {
            for (b bVar : a.f11089a) {
                bVar.a(str, objArr);
            }
        }

        @Override // d.a.a.b
        public void b(String str, Object... objArr) {
            for (b bVar : a.f11089a) {
                bVar.b(str, objArr);
            }
        }

        @Override // d.a.a.b
        public void c(String str, Object... objArr) {
            for (b bVar : a.f11089a) {
                bVar.c(str, objArr);
            }
        }

        @Override // d.a.a.b
        public void a(Throwable th) {
            for (b bVar : a.f11089a) {
                bVar.a(th);
            }
        }

        @Override // d.a.a.b
        protected void a(int i, String str, String str2, Throwable th) {
            throw new AssertionError("Missing override for log method.");
        }
    };

    public static void a(String str, Object... objArr) {
        f11092d.a(str, objArr);
    }

    public static b a(String str) {
        for (b bVar : f11089a) {
            bVar.f11094a.set(str);
        }
        return f11092d;
    }

    public static void a(b bVar) {
        Objects.requireNonNull(bVar, "tree == null");
        if (bVar == f11092d) {
            throw new IllegalArgumentException("Cannot plant Timber into itself.");
        }
        List<b> list = f11091c;
        synchronized (list) {
            list.add(bVar);
            f11089a = (b[]) list.toArray(new b[list.size()]);
        }
    }

    static {
        b[] bVarArr = new b[0];
        f11090b = bVarArr;
        f11089a = bVarArr;
    }

    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ThreadLocal<String> f11094a = new ThreadLocal<>();

        protected abstract void a(int i, String str, String str2, Throwable th);

        @Deprecated
        protected boolean a(int i) {
            return true;
        }

        String a() {
            String str = this.f11094a.get();
            if (str != null) {
                this.f11094a.remove();
            }
            return str;
        }

        public void a(String str, Object... objArr) {
            a(3, (Throwable) null, str, objArr);
        }

        public void b(String str, Object... objArr) {
            a(4, (Throwable) null, str, objArr);
        }

        public void c(String str, Object... objArr) {
            a(6, (Throwable) null, str, objArr);
        }

        public void a(Throwable th) {
            a(6, th, (String) null, new Object[0]);
        }

        protected boolean a(String str, int i) {
            return a(i);
        }

        private void a(int i, Throwable th, String str, Object... objArr) {
            String strA = a();
            if (a(strA, i)) {
                if (str != null && str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    if (objArr != null && objArr.length > 0) {
                        str = d(str, objArr);
                    }
                    if (th != null) {
                        str = str + "\n" + b(th);
                    }
                } else if (th == null) {
                    return;
                } else {
                    str = b(th);
                }
                a(i, strA, str, th);
            }
        }

        protected String d(String str, Object[] objArr) {
            return String.format(str, objArr);
        }

        private String b(Throwable th) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            return stringWriter.toString();
        }
    }

    /* JADX INFO: renamed from: d.a.a$a, reason: collision with other inner class name */
    public static class C0236a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final Pattern f11093b = Pattern.compile("(\\$\\d+)+$");

        protected String a(StackTraceElement stackTraceElement) {
            String className = stackTraceElement.getClassName();
            Matcher matcher = f11093b.matcher(className);
            if (matcher.find()) {
                className = matcher.replaceAll(BuildConfig.FLAVOR);
            }
            String strSubstring = className.substring(className.lastIndexOf(46) + 1);
            return (strSubstring.length() <= 23 || Build.VERSION.SDK_INT >= 24) ? strSubstring : strSubstring.substring(0, 23);
        }

        @Override // d.a.a.b
        final String a() {
            String strA = super.a();
            if (strA != null) {
                return strA;
            }
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace.length <= 5) {
                throw new IllegalStateException("Synthetic stacktrace didn't have enough elements: are you using proguard?");
            }
            return a(stackTrace[5]);
        }

        @Override // d.a.a.b
        protected void a(int i, String str, String str2, Throwable th) {
            int iMin;
            if (str2.length() < 4000) {
                if (i == 7) {
                    Log.wtf(str, str2);
                    return;
                } else {
                    Log.println(i, str, str2);
                    return;
                }
            }
            int i2 = 0;
            int length = str2.length();
            while (i2 < length) {
                int iIndexOf = str2.indexOf(10, i2);
                if (iIndexOf == -1) {
                    iIndexOf = length;
                }
                while (true) {
                    iMin = Math.min(iIndexOf, i2 + 4000);
                    String strSubstring = str2.substring(i2, iMin);
                    if (i == 7) {
                        Log.wtf(str, strSubstring);
                    } else {
                        Log.println(i, str, strSubstring);
                    }
                    if (iMin >= iIndexOf) {
                        break;
                    } else {
                        i2 = iMin;
                    }
                }
                i2 = iMin + 1;
            }
        }
    }
}
