package p091K4;

import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p266e7.AbstractC7055v;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11869z;

/* renamed from: K4.e1 */
/* loaded from: classes3.dex */
public abstract class AbstractC2407e1 {

    /* renamed from: a */
    public static final Object f8718a = AbstractC1125G.m2226e0(new C0911j("ind", "id"), new C0911j("tha", "th"), new C0911j("chi", "zh"), new C0911j("zho", "zh"), new C0911j("kor", "ko"), new C0911j("pol", "pl"), new C0911j("tur", "tr"), new C0911j("jpn", "ja"), new C0911j("eng", "en"), new C0911j("spa", "es"), new C0911j("por", "pt"), new C0911j("fre", "fr"), new C0911j("fra", "fr"), new C0911j("ger", "de"), new C0911j("deu", "de"), new C0911j("ita", "it"), new C0911j("rus", "ru"), new C0911j("ara", "ar"), new C0911j("vie", "vi"), new C0911j("may", "ms"), new C0911j("msa", "ms"));

    /* renamed from: a */
    public static Double m4599a(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E == null) {
            return null;
        }
        C11557A c11557a = AbstractC11858o.f50173a;
        return AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
    }

    /* renamed from: b */
    public static String m4600b(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }
}
