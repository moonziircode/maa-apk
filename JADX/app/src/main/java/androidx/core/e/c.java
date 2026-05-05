package androidx.core.e;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class c implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f2009a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Executor f2010b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Spannable f2011c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f2012d;
    private final PrecomputedText e;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final PrecomputedText.Params f2013a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final TextPaint f2014b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final TextDirectionHeuristic f2015c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f2016d;
        private final int e;

        /* JADX INFO: renamed from: androidx.core.e.c$a$a, reason: collision with other inner class name */
        public static class C0043a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final TextPaint f2017a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private TextDirectionHeuristic f2018b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f2019c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f2020d;

            public C0043a(TextPaint textPaint) {
                this.f2017a = textPaint;
                if (Build.VERSION.SDK_INT >= 23) {
                    this.f2019c = 1;
                    this.f2020d = 1;
                } else {
                    this.f2020d = 0;
                    this.f2019c = 0;
                }
                if (Build.VERSION.SDK_INT >= 18) {
                    this.f2018b = TextDirectionHeuristics.FIRSTSTRONG_LTR;
                } else {
                    this.f2018b = null;
                }
            }

            public C0043a a(int i) {
                this.f2019c = i;
                return this;
            }

            public C0043a b(int i) {
                this.f2020d = i;
                return this;
            }

            public C0043a a(TextDirectionHeuristic textDirectionHeuristic) {
                this.f2018b = textDirectionHeuristic;
                return this;
            }

            public a a() {
                return new a(this.f2017a, this.f2018b, this.f2019c, this.f2020d);
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f2013a = new PrecomputedText.Params.Builder(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.f2013a = null;
            }
            this.f2014b = textPaint;
            this.f2015c = textDirectionHeuristic;
            this.f2016d = i;
            this.e = i2;
        }

        public a(PrecomputedText.Params params) {
            this.f2014b = params.getTextPaint();
            this.f2015c = params.getTextDirection();
            this.f2016d = params.getBreakStrategy();
            this.e = params.getHyphenationFrequency();
            this.f2013a = Build.VERSION.SDK_INT < 29 ? null : params;
        }

        public TextPaint a() {
            return this.f2014b;
        }

        public TextDirectionHeuristic b() {
            return this.f2015c;
        }

        public int c() {
            return this.f2016d;
        }

        public int d() {
            return this.e;
        }

        public boolean a(a aVar) {
            if ((Build.VERSION.SDK_INT >= 23 && (this.f2016d != aVar.c() || this.e != aVar.d())) || this.f2014b.getTextSize() != aVar.a().getTextSize() || this.f2014b.getTextScaleX() != aVar.a().getTextScaleX() || this.f2014b.getTextSkewX() != aVar.a().getTextSkewX()) {
                return false;
            }
            if ((Build.VERSION.SDK_INT >= 21 && (this.f2014b.getLetterSpacing() != aVar.a().getLetterSpacing() || !TextUtils.equals(this.f2014b.getFontFeatureSettings(), aVar.a().getFontFeatureSettings()))) || this.f2014b.getFlags() != aVar.a().getFlags()) {
                return false;
            }
            if (Build.VERSION.SDK_INT >= 24) {
                if (!this.f2014b.getTextLocales().equals(aVar.a().getTextLocales())) {
                    return false;
                }
            } else if (Build.VERSION.SDK_INT >= 17 && !this.f2014b.getTextLocale().equals(aVar.a().getTextLocale())) {
                return false;
            }
            return this.f2014b.getTypeface() == null ? aVar.a().getTypeface() == null : this.f2014b.getTypeface().equals(aVar.a().getTypeface());
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (a(aVar)) {
                return Build.VERSION.SDK_INT < 18 || this.f2015c == aVar.b();
            }
            return false;
        }

        public int hashCode() {
            if (Build.VERSION.SDK_INT >= 24) {
                return androidx.core.f.c.a(Float.valueOf(this.f2014b.getTextSize()), Float.valueOf(this.f2014b.getTextScaleX()), Float.valueOf(this.f2014b.getTextSkewX()), Float.valueOf(this.f2014b.getLetterSpacing()), Integer.valueOf(this.f2014b.getFlags()), this.f2014b.getTextLocales(), this.f2014b.getTypeface(), Boolean.valueOf(this.f2014b.isElegantTextHeight()), this.f2015c, Integer.valueOf(this.f2016d), Integer.valueOf(this.e));
            }
            if (Build.VERSION.SDK_INT >= 21) {
                return androidx.core.f.c.a(Float.valueOf(this.f2014b.getTextSize()), Float.valueOf(this.f2014b.getTextScaleX()), Float.valueOf(this.f2014b.getTextSkewX()), Float.valueOf(this.f2014b.getLetterSpacing()), Integer.valueOf(this.f2014b.getFlags()), this.f2014b.getTextLocale(), this.f2014b.getTypeface(), Boolean.valueOf(this.f2014b.isElegantTextHeight()), this.f2015c, Integer.valueOf(this.f2016d), Integer.valueOf(this.e));
            }
            if (Build.VERSION.SDK_INT >= 18) {
                return androidx.core.f.c.a(Float.valueOf(this.f2014b.getTextSize()), Float.valueOf(this.f2014b.getTextScaleX()), Float.valueOf(this.f2014b.getTextSkewX()), Integer.valueOf(this.f2014b.getFlags()), this.f2014b.getTextLocale(), this.f2014b.getTypeface(), this.f2015c, Integer.valueOf(this.f2016d), Integer.valueOf(this.e));
            }
            if (Build.VERSION.SDK_INT >= 17) {
                return androidx.core.f.c.a(Float.valueOf(this.f2014b.getTextSize()), Float.valueOf(this.f2014b.getTextScaleX()), Float.valueOf(this.f2014b.getTextSkewX()), Integer.valueOf(this.f2014b.getFlags()), this.f2014b.getTextLocale(), this.f2014b.getTypeface(), this.f2015c, Integer.valueOf(this.f2016d), Integer.valueOf(this.e));
            }
            return androidx.core.f.c.a(Float.valueOf(this.f2014b.getTextSize()), Float.valueOf(this.f2014b.getTextScaleX()), Float.valueOf(this.f2014b.getTextSkewX()), Integer.valueOf(this.f2014b.getFlags()), this.f2014b.getTypeface(), this.f2015c, Integer.valueOf(this.f2016d), Integer.valueOf(this.e));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.f2014b.getTextSize());
            sb.append(", textScaleX=" + this.f2014b.getTextScaleX());
            sb.append(", textSkewX=" + this.f2014b.getTextSkewX());
            if (Build.VERSION.SDK_INT >= 21) {
                sb.append(", letterSpacing=" + this.f2014b.getLetterSpacing());
                sb.append(", elegantTextHeight=" + this.f2014b.isElegantTextHeight());
            }
            if (Build.VERSION.SDK_INT >= 24) {
                sb.append(", textLocale=" + this.f2014b.getTextLocales());
            } else if (Build.VERSION.SDK_INT >= 17) {
                sb.append(", textLocale=" + this.f2014b.getTextLocale());
            }
            sb.append(", typeface=" + this.f2014b.getTypeface());
            if (Build.VERSION.SDK_INT >= 26) {
                sb.append(", variationSettings=" + this.f2014b.getFontVariationSettings());
            }
            sb.append(", textDir=" + this.f2015c);
            sb.append(", breakStrategy=" + this.f2016d);
            sb.append(", hyphenationFrequency=" + this.e);
            sb.append("}");
            return sb.toString();
        }
    }

    public PrecomputedText a() {
        Spannable spannable = this.f2011c;
        if (spannable instanceof PrecomputedText) {
            return (PrecomputedText) spannable;
        }
        return null;
    }

    public a b() {
        return this.f2012d;
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.e.setSpan(obj, i, i2, i3);
        } else {
            this.f2011c.setSpan(obj, i, i2, i3);
        }
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.e.removeSpan(obj);
        } else {
            this.f2011c.removeSpan(obj);
        }
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        if (Build.VERSION.SDK_INT >= 29) {
            return (T[]) this.e.getSpans(i, i2, cls);
        }
        return (T[]) this.f2011c.getSpans(i, i2, cls);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f2011c.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f2011c.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f2011c.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.f2011c.nextSpanTransition(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f2011c.length();
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.f2011c.charAt(i);
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.f2011c.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f2011c.toString();
    }
}
