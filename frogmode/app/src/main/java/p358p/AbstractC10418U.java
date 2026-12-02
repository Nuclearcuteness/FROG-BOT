package p358p;

import android.os.LocaleList;
import android.widget.TextView;

/* renamed from: p.U */
/* loaded from: classes3.dex */
public abstract class AbstractC10418U {
    /* renamed from: a */
    public static LocaleList m16699a(String str) {
        return LocaleList.forLanguageTags(str);
    }

    /* renamed from: b */
    public static void m16700b(TextView textView, LocaleList localeList) {
        textView.setTextLocales(localeList);
    }
}
