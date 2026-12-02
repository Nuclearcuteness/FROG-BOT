package p307j1;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.icu.text.DecimalFormatSymbols;
import android.net.Uri;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.widget.TextView;
import java.util.concurrent.Executor;
import p358p.C10434b0;

/* renamed from: j1.n */
/* loaded from: classes3.dex */
public abstract class AbstractC8902n {
    /* renamed from: a */
    public static String[] m14834a(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* renamed from: b */
    public static Executor m14835b(Context context) {
        return context.getMainExecutor();
    }

    /* renamed from: c */
    public static int m14836c(Object obj) {
        return ((Icon) obj).getResId();
    }

    /* renamed from: d */
    public static String m14837d(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    /* renamed from: e */
    public static int m14838e(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    /* renamed from: f */
    public static int m14839f(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    /* renamed from: g */
    public static int m14840g(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    /* renamed from: h */
    public static int m14841h(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    /* renamed from: i */
    public static int m14842i(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    /* renamed from: j */
    public static PrecomputedText.Params m14843j(C10434b0 c10434b0) {
        return c10434b0.getTextMetricsParams();
    }

    /* renamed from: k */
    public static int m14844k(Object obj) {
        return ((Icon) obj).getType();
    }

    /* renamed from: l */
    public static Uri m14845l(Object obj) {
        return ((Icon) obj).getUri();
    }

    /* renamed from: m */
    public static void m14846m(TextView textView, int i8) {
        textView.setFirstBaselineToTopHeight(i8);
    }

    /* renamed from: n */
    public static void m14847n(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    /* renamed from: o */
    public static boolean m14848o(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }
}
