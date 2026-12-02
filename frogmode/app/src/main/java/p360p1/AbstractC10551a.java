package p360p1;

import android.os.Build;
import java.util.Locale;
import p195W6.AbstractC5444k;
import p343n1.AbstractC10266a;

/* renamed from: p1.a */
/* loaded from: classes3.dex */
public abstract class AbstractC10551a {
    static {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 30) {
            AbstractC10266a.m16376b(30);
        }
        if (i8 >= 30) {
            AbstractC10266a.m16376b(31);
        }
        if (i8 >= 30) {
            AbstractC10266a.m16376b(33);
        }
        if (i8 >= 30) {
            AbstractC10266a.m16376b(1000000);
        }
    }

    /* renamed from: a */
    public static final boolean m17070a() {
        int i8 = Build.VERSION.SDK_INT;
        if (i8 >= 35) {
            return true;
        }
        if (i8 < 34) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        AbstractC5444k.m9027g(str, "CODENAME");
        if ("REL".equals(str)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String upperCase = str.toUpperCase(locale);
        AbstractC5444k.m9027g(upperCase, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        String upperCase2 = "VanillaIceCream".toUpperCase(locale);
        AbstractC5444k.m9027g(upperCase2, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        return upperCase.compareTo(upperCase2) >= 0;
    }
}
