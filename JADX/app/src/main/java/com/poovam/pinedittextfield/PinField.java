package com.poovam.pinedittextfield;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Editable;
import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.karumi.dexter.BuildConfig;
import com.poovam.pinedittextfield.c;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.j;
import kotlin.text.n;
import kotlin.v;

/* JADX INFO: renamed from: com.poovam.pinedittextfield.b, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u008c\u00012\u00020\u0001:\u0004\u008c\u0001\u008d\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ2\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010Y2\u0006\u0010Z\u001a\u00020\u00112\u0006\u0010[\u001a\u00020\u00112\u0006\u0010\\\u001a\u00020\u00112\u0006\u0010]\u001a\u00020\u001dH\u0004J\u0017\u0010^\u001a\u0004\u0018\u00010_2\u0006\u0010`\u001a\u00020\tH\u0004¢\u0006\u0002\u0010aJ\b\u0010b\u001a\u00020\u0011H\u0014J\b\u0010c\u001a\u00020dH\u0002J\u0018\u0010e\u001a\u00020\t2\u0006\u0010f\u001a\u00020\t2\u0006\u0010g\u001a\u00020\tH\u0014J\u0018\u0010h\u001a\u00020\t2\u0006\u0010i\u001a\u00020\t2\u0006\u0010j\u001a\u00020\tH\u0014J\b\u0010k\u001a\u00020\fH\u0004J\b\u0010l\u001a\u00020\fH\u0004J-\u0010m\u001a\u00020W2\u0006\u0010n\u001a\u00020\t2\b\u0010o\u001a\u0004\u0018\u00010\t2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020W0qH\u0004¢\u0006\u0002\u0010rJ\b\u0010s\u001a\u00020\fH\u0004J\b\u0010t\u001a\u00020\fH\u0004J\u0010\u0010u\u001a\u00020W2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010v\u001a\u00020\fH\u0002J\b\u0010w\u001a\u00020WH\u0002J\b\u0010x\u001a\u00020\fH\u0016J\u0018\u0010y\u001a\u00020W2\u0006\u0010j\u001a\u00020\t2\u0006\u0010g\u001a\u00020\tH\u0014J\u0018\u0010z\u001a\u00020W2\u0006\u0010{\u001a\u00020\t2\u0006\u0010|\u001a\u00020\tH\u0014J-\u0010}\u001a\u00020W2\b\u0010~\u001a\u0004\u0018\u00010\u007f2\u0007\u0010\u0080\u0001\u001a\u00020\t2\u0007\u0010\u0081\u0001\u001a\u00020\t2\u0007\u0010\u0082\u0001\u001a\u00020\tH\u0014J\u0010\u0010\u0083\u0001\u001a\u00020W2\u0007\u0010\u0084\u0001\u001a\u00020\tJ\u0015\u0010\u0085\u0001\u001a\u00020W2\n\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0087\u0001H\u0016J\u0012\u0010\u0085\u0001\u001a\u00020W2\u0007\u0010\u0088\u0001\u001a\u00020\tH\u0016J\u0010\u0010\u0089\u0001\u001a\u00020W2\u0007\u0010\u008a\u0001\u001a\u00020\fJ\t\u0010\u008b\u0001\u001a\u00020\fH\u0004R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@DX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\"\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0019\"\u0004\b$\u0010\u001bR\u001a\u0010%\u001a\u00020\u001dX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010!R\u001c\u0010(\u001a\u00020\u00118FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001a\u0010+\u001a\u00020\u001dX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001f\"\u0004\b-\u0010!R$\u0010.\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0019\"\u0004\b0\u0010\u001bR\u001a\u00101\u001a\u000202X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001a\u00107\u001a\u00020\u001dX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001f\"\u0004\b9\u0010!R$\u0010:\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010>\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010;\"\u0004\b?\u0010=R\u000e\u0010@\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010A\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0014\"\u0004\bC\u0010\u0016R$\u0010D\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0019\"\u0004\bF\u0010\u001bR\u001c\u0010G\u001a\u0004\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\u001a\u0010M\u001a\u00020\tX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\u0019\"\u0004\bO\u0010\u001bR\u001a\u0010P\u001a\u00020\u001dX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u001f\"\u0004\bR\u0010!R\u001a\u0010S\u001a\u00020\u0011X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0014\"\u0004\bU\u0010\u0016¨\u0006\u008e\u0001"}, d2 = {"Lcom/poovam/pinedittextfield/PinField;", "Landroidx/appcompat/widget/AppCompatEditText;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attr", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", BuildConfig.FLAVOR, "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "cursorCurrentVisible", BuildConfig.FLAVOR, "cursorTimeout", BuildConfig.FLAVOR, "defaultWidth", "value", BuildConfig.FLAVOR, "distanceInBetween", "getDistanceInBetween", "()F", "setDistanceInBetween", "(F)V", "fieldBgColor", "getFieldBgColor", "()I", "setFieldBgColor", "(I)V", "fieldBgPaint", "Landroid/graphics/Paint;", "getFieldBgPaint", "()Landroid/graphics/Paint;", "setFieldBgPaint", "(Landroid/graphics/Paint;)V", "fieldColor", "getFieldColor", "setFieldColor", "fieldPaint", "getFieldPaint", "setFieldPaint", "highLightThickness", "getHighLightThickness", "setHighLightThickness", "highlightPaint", "getHighlightPaint", "setHighlightPaint", "highlightPaintColor", "getHighlightPaintColor", "setHighlightPaintColor", "highlightSingleFieldType", "Lcom/poovam/pinedittextfield/HighlightType;", "getHighlightSingleFieldType", "()Lcom/poovam/pinedittextfield/HighlightType;", "setHighlightSingleFieldType", "(Lcom/poovam/pinedittextfield/HighlightType;)V", "hintPaint", "getHintPaint", "setHintPaint", "isCursorEnabled", "()Z", "setCursorEnabled", "(Z)V", "isCustomBackground", "setCustomBackground", "lastCursorChangeState", "lineThickness", "getLineThickness", "setLineThickness", "numberOfFields", "getNumberOfFields", "setNumberOfFields", "onTextCompleteListener", "Lcom/poovam/pinedittextfield/PinField$OnTextCompleteListener;", "getOnTextCompleteListener", "()Lcom/poovam/pinedittextfield/PinField$OnTextCompleteListener;", "setOnTextCompleteListener", "(Lcom/poovam/pinedittextfield/PinField$OnTextCompleteListener;)V", "singleFieldWidth", "getSingleFieldWidth", "setSingleFieldWidth", "textPaint", "getTextPaint", "setTextPaint", "yPadding", "getYPadding", "setYPadding", "drawCursor", BuildConfig.FLAVOR, "canvas", "Landroid/graphics/Canvas;", "x", "y1", "y2", "paint", "getCharAt", BuildConfig.FLAVOR, "i", "(I)Ljava/lang/Character;", "getDefaultDistanceInBetween", "getPinFieldTransformation", "Landroid/text/method/TransformationMethod;", "getViewHeight", "desiredHeight", "heightMeasureSpec", "getViewWidth", "desiredWidth", "widthMeasureSpec", "highlightAllFields", "highlightCompletedFields", "highlightLogic", "currentPosition", "textLength", "onHighlight", "Lkotlin/Function0;", "(ILjava/lang/Integer;Lkotlin/jvm/functions/Function0;)V", "highlightNextField", "highlightNoFields", "initParams", "isPassword", "limitCharsToNoOfFields", "onCheckIsTextEditor", "onMeasure", "onSelectionChanged", "selStart", "selEnd", "onTextChanged", "text", BuildConfig.FLAVOR, "start", "lengthBefore", "lengthAfter", "setBackgroundResource", "resId", "setTextColor", "colors", "Landroid/content/res/ColorStateList;", "color", "setWillNotDraw", "willNotDraw", "shouldDrawHint", "Companion", "OnTextCompleteListener", "app_release"}, k = 1, mv = {1, 4, 2})
public class PinField extends AppCompatEditText {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f11078a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f11079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f11080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f11081d;
    private int e;
    private float f;
    private int g;
    private int h;
    private boolean i;
    private Paint j;
    private Paint k;
    private Paint l;
    private Paint m;
    private float n;
    private HighlightType o;
    private long p;
    private boolean q;
    private final long r;
    private boolean s;
    private float t;
    private b u;
    private int v;
    private Paint w;

    /* JADX INFO: renamed from: com.poovam.pinedittextfield.b$b */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/poovam/pinedittextfield/PinField$OnTextCompleteListener;", BuildConfig.FLAVOR, "onTextComplete", BuildConfig.FLAVOR, "enteredText", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 4, 2})
    public interface b {
        boolean a(String str);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onCheckIsTextEditor() {
        return true;
    }

    /* JADX INFO: renamed from: com.poovam.pinedittextfield.b$a */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/poovam/pinedittextfield/PinField$Companion;", BuildConfig.FLAVOR, "()V", "DEFAULT_DISTANCE_IN_BETWEEN", BuildConfig.FLAVOR, "app_release"}, k = 1, mv = {1, 4, 2})
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: getDistanceInBetween, reason: from getter */
    protected final float getF11080c() {
        return this.f11080c;
    }

    protected final void setDistanceInBetween(float f) {
        this.f11080c = f;
        requestLayout();
        invalidate();
    }

    /* JADX INFO: renamed from: getNumberOfFields, reason: from getter */
    public final int getF11081d() {
        return this.f11081d;
    }

    public final void setNumberOfFields(int i) {
        this.f11081d = i;
        g();
        invalidate();
    }

    /* JADX INFO: renamed from: getSingleFieldWidth, reason: from getter */
    protected final int getE() {
        return this.e;
    }

    protected final void setSingleFieldWidth(int i) {
        this.e = i;
    }

    /* JADX INFO: renamed from: getLineThickness, reason: from getter */
    public final float getF() {
        return this.f;
    }

    public final void setLineThickness(float f) {
        this.f = f;
        this.j.setStrokeWidth(f);
        this.m.setStrokeWidth(getHighLightThickness());
        invalidate();
    }

    /* JADX INFO: renamed from: getFieldColor, reason: from getter */
    public final int getG() {
        return this.g;
    }

    public final void setFieldColor(int i) {
        this.g = i;
        this.j.setColor(i);
        invalidate();
    }

    /* JADX INFO: renamed from: getHighlightPaintColor, reason: from getter */
    public final int getH() {
        return this.h;
    }

    public final void setHighlightPaintColor(int i) {
        this.h = i;
        this.m.setColor(i);
        invalidate();
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getI() {
        return this.i;
    }

    public final void setCursorEnabled(boolean z) {
        this.i = z;
        invalidate();
    }

    /* JADX INFO: renamed from: getFieldPaint, reason: from getter */
    protected final Paint getJ() {
        return this.j;
    }

    protected final void setFieldPaint(Paint paint) {
        j.d(paint, "<set-?>");
        this.j = paint;
    }

    /* JADX INFO: renamed from: getTextPaint, reason: from getter */
    protected final Paint getK() {
        return this.k;
    }

    protected final void setTextPaint(Paint paint) {
        j.d(paint, "<set-?>");
        this.k = paint;
    }

    /* JADX INFO: renamed from: getHintPaint, reason: from getter */
    protected final Paint getL() {
        return this.l;
    }

    protected final void setHintPaint(Paint paint) {
        j.d(paint, "<set-?>");
        this.l = paint;
    }

    /* JADX INFO: renamed from: getHighlightPaint, reason: from getter */
    protected final Paint getM() {
        return this.m;
    }

    protected final void setHighlightPaint(Paint paint) {
        j.d(paint, "<set-?>");
        this.m = paint;
    }

    /* JADX INFO: renamed from: getYPadding, reason: from getter */
    protected final float getN() {
        return this.n;
    }

    protected final void setYPadding(float f) {
        this.n = f;
    }

    /* JADX INFO: renamed from: getHighlightSingleFieldType, reason: from getter */
    protected final HighlightType getO() {
        return this.o;
    }

    protected final void setHighlightSingleFieldType(HighlightType highlightType) {
        j.d(highlightType, "<set-?>");
        this.o = highlightType;
    }

    public final void setCustomBackground(boolean z) {
        if (!z) {
            setBackgroundResource(c.a.f11084c);
        }
        this.s = z;
    }

    public final void setHighLightThickness(float f) {
        this.t = f;
    }

    public final float getHighLightThickness() {
        float f = this.f;
        return f + (0.7f * f);
    }

    /* JADX INFO: renamed from: getOnTextCompleteListener, reason: from getter */
    public final b getU() {
        return this.u;
    }

    public final void setOnTextCompleteListener(b bVar) {
        this.u = bVar;
    }

    /* JADX INFO: renamed from: getFieldBgColor, reason: from getter */
    public final int getV() {
        return this.v;
    }

    public final void setFieldBgColor(int i) {
        this.v = i;
        this.w.setColor(i);
        invalidate();
    }

    /* JADX INFO: renamed from: getFieldBgPaint, reason: from getter */
    public final Paint getW() {
        return this.w;
    }

    public final void setFieldBgPaint(Paint paint) {
        j.d(paint, "<set-?>");
        this.w = paint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinField(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        j.d(context, "context");
        j.d(attributeSet, "attr");
        this.f11079b = (int) d.a(60.0f);
        this.f11080c = -1.0f;
        this.f11081d = 4;
        this.f = d.a(1.0f);
        this.g = androidx.core.content.a.c(getContext(), c.a.f11082a);
        this.h = androidx.core.content.a.c(getContext(), c.a.f11083b);
        this.j = new Paint();
        this.k = new Paint();
        this.l = new Paint();
        this.m = new Paint();
        this.n = d.a(10.0f);
        this.o = HighlightType.ALL_FIELDS;
        this.p = -1L;
        this.q = true;
        this.r = 500L;
        this.t = this.f;
        this.v = androidx.core.content.a.c(getContext(), c.a.f11083b);
        this.w = new Paint();
        g();
        setWillNotDraw(false);
        setMaxLines(1);
        setSingleLine(true);
        this.j.setColor(this.g);
        this.j.setAntiAlias(true);
        this.j.setStyle(Paint.Style.STROKE);
        this.j.setStrokeWidth(this.f);
        this.k.setColor(getCurrentTextColor());
        this.k.setAntiAlias(true);
        this.k.setTextSize(getTextSize());
        this.k.setTextAlign(Paint.Align.CENTER);
        this.k.setStyle(Paint.Style.FILL);
        Paint paint = this.l;
        ColorStateList hintTextColors = getHintTextColors();
        j.b(hintTextColors, "hintTextColors");
        paint.setColor(hintTextColors.getDefaultColor());
        this.l.setAntiAlias(true);
        this.l.setTextSize(getTextSize());
        this.l.setTextAlign(Paint.Align.CENTER);
        this.l.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint(this.j);
        this.m = paint2;
        paint2.setColor(this.h);
        this.m.setStrokeWidth(getHighLightThickness());
        setFieldBgColor(0);
        this.w.setStyle(Paint.Style.FILL);
        a(attributeSet);
    }

    private final void a(AttributeSet attributeSet) {
        Context context = getContext();
        j.b(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, c.b.F, 0, 0);
        try {
            setNumberOfFields(typedArrayObtainStyledAttributes.getInt(c.b.Q, this.f11081d));
            setLineThickness(typedArrayObtainStyledAttributes.getDimension(c.b.P, this.f));
            setDistanceInBetween(typedArrayObtainStyledAttributes.getDimension(c.b.G, -1.0f));
            setFieldColor(typedArrayObtainStyledAttributes.getColor(c.b.I, this.g));
            setHighlightPaintColor(typedArrayObtainStyledAttributes.getColor(c.b.J, this.h));
            setCustomBackground(typedArrayObtainStyledAttributes.getBoolean(c.b.O, false));
            setCursorEnabled(typedArrayObtainStyledAttributes.getBoolean(c.b.N, false));
            this.o = typedArrayObtainStyledAttributes.getBoolean(c.b.K, true) ? HighlightType.ALL_FIELDS : HighlightType.NO_FIELDS;
            this.o = typedArrayObtainStyledAttributes.getBoolean(c.b.L, false) ? HighlightType.CURRENT_FIELD : HighlightType.ALL_FIELDS;
            this.o = HighlightType.e.a(typedArrayObtainStyledAttributes.getInt(c.b.M, this.o.getG()));
            setFieldBgColor(typedArrayObtainStyledAttributes.getColor(c.b.H, this.v));
            this.k.setTypeface(getTypeface());
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int iA = a(this.f11079b * this.f11081d, widthMeasureSpec);
        int i = iA / this.f11081d;
        this.e = i;
        setMeasuredDimension(iA, b(i, heightMeasureSpec));
    }

    protected int a(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? i : size;
        }
        return Math.min(i, size);
    }

    protected int b(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? i : size;
        }
        return Math.min(i, size);
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(color);
        Paint paint = this.k;
        if (paint != null) {
            paint.setColor(color);
        }
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        super.setTextColor(colors);
        Paint paint = this.k;
        if (paint != null) {
            if (colors == null) {
                colors = ColorStateList.valueOf(androidx.core.content.a.c(getContext(), R.color.black));
                j.b(colors, "ColorStateList.valueOf(\n…, android.R.color.black))");
            }
            paint.setColor(colors.getDefaultColor());
        }
    }

    @Override // android.widget.TextView
    protected void onSelectionChanged(int selStart, int selEnd) {
        Editable text = getText();
        j.a(text);
        setSelection(text.length());
    }

    @Override // android.view.View
    public final void setWillNotDraw(boolean willNotDraw) {
        super.setWillNotDraw(willNotDraw);
    }

    protected float getDefaultDistanceInBetween() {
        return this.e / (this.f11081d - 1);
    }

    private final void g() {
        setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f11081d)});
    }

    @Override // android.widget.TextView
    protected void onTextChanged(CharSequence text, int start, int lengthBefore, int lengthAfter) {
        super.onTextChanged(text, start, lengthBefore, lengthAfter);
        if (text == null || text.length() != this.f11081d) {
            return;
        }
        b bVar = this.u;
        if (bVar != null ? bVar.a(text.toString()) : false) {
            Object systemService = getContext().getSystemService("input_method");
            Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    protected final boolean b() {
        Editable text = getText();
        j.a(text);
        j.b(text, "text!!");
        if (!(text.length() == 0)) {
            Editable text2 = getText();
            j.a(text2);
            j.b(text2, "text!!");
            if (!n.a(text2)) {
                return false;
            }
        }
        if (isFocused() || getHint() == null) {
            return false;
        }
        j.b(getHint(), "hint");
        if (!(!n.a(r0))) {
            return false;
        }
        CharSequence hint = getHint();
        j.b(hint, "hint");
        return hint.length() > 0;
    }

    protected final void a(Canvas canvas, float f, float f2, float f3, Paint paint) {
        j.d(paint, "paint");
        if (System.currentTimeMillis() - this.p > 500) {
            this.q = !this.q;
            this.p = System.currentTimeMillis();
        }
        if (this.q && canvas != null) {
            canvas.drawLine(f, f2, f, f3, paint);
        }
        postInvalidateDelayed(this.r);
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.view.View
    public final void setBackgroundResource(int resId) {
        super.setBackgroundResource(resId);
    }

    protected final boolean c() {
        return this.o == HighlightType.CURRENT_FIELD;
    }

    protected final boolean d() {
        return this.o == HighlightType.COMPLETED_FIELDS;
    }

    protected final boolean e() {
        return this.o == HighlightType.ALL_FIELDS;
    }

    protected final boolean f() {
        return this.o == HighlightType.NO_FIELDS;
    }

    protected final void a(int i, Integer num, Function0<v> function0) {
        j.d(function0, "onHighlight");
        if (!hasFocus() || f()) {
            return;
        }
        if (c()) {
            if (i == (num != null ? num.intValue() : 0)) {
                function0.a();
                return;
            }
        }
        if (d()) {
            if (i < (num != null ? num.intValue() : 0)) {
                function0.a();
            }
        }
    }

    protected final Character a(int i) {
        Character chB;
        CharSequence transformation = getPinFieldTransformation().getTransformation(getText(), this);
        if (transformation != null && (chB = n.b(transformation, i)) != null) {
            return chB;
        }
        Editable text = getText();
        if (text != null) {
            return n.b(text, i);
        }
        return null;
    }

    private final TransformationMethod getPinFieldTransformation() {
        if (h()) {
            PasswordTransformationMethod passwordTransformationMethod = PasswordTransformationMethod.getInstance();
            j.b(passwordTransformationMethod, "PasswordTransformationMethod.getInstance()");
            return passwordTransformationMethod;
        }
        TransformationMethod transformationMethod = getTransformationMethod();
        j.b(transformationMethod, "transformationMethod");
        return transformationMethod;
    }

    private final boolean h() {
        int inputType = getInputType() & 4095;
        return (inputType == 129) || (inputType == 225) || (inputType == 18);
    }
}
