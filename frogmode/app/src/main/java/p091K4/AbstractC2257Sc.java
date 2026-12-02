package p091K4;

import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p266e7.AbstractC7055v;
import p266e7.C7047n;
import p414v7.C11557A;
import p423w7.AbstractC11841E;
import p423w7.AbstractC11858o;
import p423w7.C11869z;

/* renamed from: K4.Sc */
/* loaded from: classes3.dex */
public abstract class AbstractC2257Sc {

    /* renamed from: a */
    public static final C7047n f8190a = new C7047n("window\\.__P\\s*=\\s*\"([A-Za-z0-9+/=]+)\"");

    /* renamed from: b */
    public static final Object f8191b = AbstractC1125G.m2226e0(new C0911j("english", "en"), new C0911j("spanish", "es"), new C0911j("portuguese", "pt"), new C0911j("french", "fr"), new C0911j("german", "de"), new C0911j("italian", "it"), new C0911j("arabic", "ar"), new C0911j("russian", "ru"), new C0911j("indonesian", "id"), new C0911j("korean", "ko"), new C0911j("japanese", "ja"), new C0911j("chinese", "zh"), new C0911j("danish", "da"), new C0911j("dutch", "nl"), new C0911j("finnish", "fi"), new C0911j("norwegian", "no"), new C0911j("polish", "pl"), new C0911j("swedish", "sv"), new C0911j("turkish", "tr"), new C0911j("thai", "th"), new C0911j("vietnamese", "vi"), new C0911j("hindi", "hi"), new C0911j("malay", "ms"));

    /* renamed from: a */
    public static Double m4411a(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E == null) {
            return null;
        }
        C11557A c11557a = AbstractC11858o.f50173a;
        return AbstractC7055v.m12381w0(abstractC11841E.mo19035a());
    }

    /* renamed from: b */
    public static String m4412b(String str, C11869z c11869z) {
        Object obj = c11869z.get(str);
        AbstractC11841E abstractC11841E = obj instanceof AbstractC11841E ? (AbstractC11841E) obj : null;
        if (abstractC11841E != null) {
            return AbstractC11858o.m19048e(abstractC11841E);
        }
        return null;
    }
}
