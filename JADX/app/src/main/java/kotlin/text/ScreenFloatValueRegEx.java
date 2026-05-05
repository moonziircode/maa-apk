package kotlin.text;

import com.karumi.dexter.BuildConfig;
import kotlin.Metadata;

/* JADX INFO: renamed from: kotlin.l.m, reason: from Kotlin metadata */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lkotlin/text/ScreenFloatValueRegEx;", BuildConfig.FLAVOR, "()V", "value", "Lkotlin/text/Regex;", "kotlin-stdlib"}, k = 1, mv = {1, 4, 1})
final class ScreenFloatValueRegEx {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ScreenFloatValueRegEx f17462b = new ScreenFloatValueRegEx();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Regex f17461a = new Regex("[\\x00-\\x20]*[+-]?(NaN|Infinity|((" + ("((\\p{Digit}+)(\\.)?((\\p{Digit}+)?)([eE][+-]?(\\p{Digit}+))?)|(\\.((\\p{Digit}+))([eE][+-]?(\\p{Digit}+))?)|(((0[xX](\\p{XDigit}+)(\\.)?)|(0[xX](\\p{XDigit}+)?(\\.)(\\p{XDigit}+)))[pP][+-]?(\\p{Digit}+))") + ")[fFdD]?))[\\x00-\\x20]*");

    private ScreenFloatValueRegEx() {
    }
}
