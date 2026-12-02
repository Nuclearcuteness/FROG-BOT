package p419w3;

import android.text.Html;
import java.util.regex.Pattern;

/* renamed from: w3.H */
/* loaded from: classes3.dex */
public abstract class AbstractC11733H {

    /* renamed from: a */
    public static final Pattern f49641a = Pattern.compile("(&#13;)?&#10;");

    /* renamed from: a */
    public static String m18955a(CharSequence charSequence) {
        return f49641a.matcher(Html.escapeHtml(charSequence)).replaceAll("<br>");
    }
}
