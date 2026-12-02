package p303j;

import android.content.res.Configuration;
import android.os.LocaleList;
import p360p1.C10555e;

/* renamed from: j.n */
/* loaded from: classes3.dex */
public abstract class AbstractC8870n {
    /* renamed from: a */
    public static void m14708a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales;
        LocaleList locales2;
        boolean equals;
        locales = configuration.getLocales();
        locales2 = configuration2.getLocales();
        equals = locales.equals(locales2);
        if (equals) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    /* renamed from: b */
    public static C10555e m14709b(Configuration configuration) {
        LocaleList locales;
        String languageTags;
        locales = configuration.getLocales();
        languageTags = locales.toLanguageTags();
        return C10555e.m17073b(languageTags);
    }

    /* renamed from: c */
    public static void m14710c(C10555e c10555e) {
        LocaleList forLanguageTags;
        forLanguageTags = LocaleList.forLanguageTags(c10555e.f44730a.mo17074a());
        LocaleList.setDefault(forLanguageTags);
    }

    /* renamed from: d */
    public static void m14711d(Configuration configuration, C10555e c10555e) {
        LocaleList forLanguageTags;
        forLanguageTags = LocaleList.forLanguageTags(c10555e.f44730a.mo17074a());
        configuration.setLocales(forLanguageTags);
    }
}
