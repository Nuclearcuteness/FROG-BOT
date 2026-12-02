package p360p1;

import android.os.Build;
import java.util.Locale;
import p307j1.AbstractC8900l;

/* renamed from: p1.e */
/* loaded from: classes3.dex */
public final class C10555e {

    /* renamed from: b */
    public static final C10555e f44729b = m17072a(new Locale[0]);

    /* renamed from: a */
    public final InterfaceC10557g f44730a;

    public C10555e(InterfaceC10557g interfaceC10557g) {
        this.f44730a = interfaceC10557g;
    }

    /* renamed from: a */
    public static C10555e m17072a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? new C10555e(new C10558h(AbstractC8900l.m14809b(localeArr))) : new C10555e(new C10556f(localeArr));
    }

    /* renamed from: b */
    public static C10555e m17073b(String str) {
        if (str == null || str.isEmpty()) {
            return f44729b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i8 = 0; i8 < length; i8++) {
            String str2 = split[i8];
            int i9 = AbstractC10554d.f44728a;
            localeArr[i8] = Locale.forLanguageTag(str2);
        }
        return m17072a(localeArr);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C10555e) {
            return this.f44730a.equals(((C10555e) obj).f44730a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f44730a.hashCode();
    }

    public final String toString() {
        return this.f44730a.toString();
    }
}
