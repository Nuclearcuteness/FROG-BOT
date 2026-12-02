package p193W4;

import com.anilili.data.model.StudioNode;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import org.chromium.net.UrlRequest;
import p026D.C0481D;
import p026D.C0498f;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p057G4.C1285n;
import p091K4.AbstractC2017B9;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5444k;
import p202X4.AbstractC5663i;
import p222a.AbstractC5852a;
import p228a5.EnumC6012u;
import p259d7.AbstractC6904o;
import p259d7.C6901l;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p266e7.EnumC7048o;
import p273f5.C7301t1;
import p423w7.C11852i;
import p442z0.AbstractC12295c;
import p449z7.C12505z;

/* renamed from: W4.a0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5325a0 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21568m;

    public /* synthetic */ C5325a0(int i8) {
        this.f21568m = i8;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[LOOP:0: B:28:0x00db->B:40:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v3, types: [E6.l] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        String str;
        C12505z c12505z;
        C0900B c0900b = C0900B.f3255a;
        switch (this.f21568m) {
            case 0:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "it");
                C5257D0 c5257d0 = C5257D0.f21180a;
                return new C0911j(C5257D0.m8764l((String) ((C1127I) c7045l.m12317a()).get(2)), ((C1127I) c7045l.m12317a()).get(1));
            case 1:
                AbstractC5444k.m9028h((C0911j) obj, "it");
                return Boolean.valueOf(!AbstractC7049p.m12354c1((CharSequence) r12.f3268m));
            case 2:
                C7045l c7045l2 = (C7045l) obj;
                C5257D0 c5257d02 = C5257D0.f21180a;
                return new C5411w(C5257D0.m8764l((String) ((C1127I) c7045l2.m12317a()).get(2)), "https://mangapark.one" + ((C1127I) c7045l2.m12317a()).get(1));
            case 3:
                return ((C5411w) obj).f22018b;
            case 4:
                C7045l c7045l3 = (C7045l) obj;
                C5257D0 c5257d03 = C5257D0.f21180a;
                return new C5411w(C5257D0.m8764l((String) ((C1127I) c7045l3.m12317a()).get(2)), (String) ((C1127I) c7045l3.m12317a()).get(1));
            case 5:
                return ((C5411w) obj).f22018b;
            case 6:
                return (String) ((C1127I) ((C7045l) obj).m12317a()).get(1);
            case 7:
                C0911j c0911j = (C0911j) obj;
                String str2 = (String) c0911j.f3268m;
                String str3 = (String) c0911j.f3269n;
                try {
                    String host = new URI(str3).getHost();
                    if (host != null) {
                        String lowerCase = host.toLowerCase(Locale.ROOT);
                        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                        str = lowerCase;
                    } else {
                        str = null;
                    }
                } catch (Throwable th) {
                    str = AbstractC4759u.m7903z(th);
                }
                String str4 = str instanceof C0913l ? null : str;
                if (AbstractC7056w.m12391I0(str3, "https://", false) && ((AbstractC7049p.m12340O0(str2, "MANGA Plus", true) && AbstractC5444k.m9023c(str4, "mangaplus.shueisha.co.jp")) || (AbstractC7049p.m12340O0(str2, "VIZ", true) && (AbstractC5444k.m9023c(str4, "viz.com") || (str4 != null && AbstractC7056w.m12383A0(str4, ".viz.com", false)))))) {
                    r6 = true;
                }
                return Boolean.valueOf(r6);
            case 8:
                return (String) ((C0911j) obj).f3268m;
            case 9:
                C7045l c7045l4 = (C7045l) obj;
                C5257D0 c5257d04 = C5257D0.f21180a;
                return new C0911j(C5257D0.m8764l((String) ((C1127I) c7045l4.m12317a()).get(2)), ((C1127I) c7045l4.m12317a()).get(1));
            case 10:
                C7045l c7045l5 = (C7045l) obj;
                C5257D0 c5257d05 = C5257D0.f21180a;
                return new C0911j(C5257D0.m8764l((String) ((C1127I) c7045l5.m12317a()).get(2)), ((C1127I) c7045l5.m12317a()).get(1));
            case 11:
                C11852i c11852i = (C11852i) obj;
                AbstractC5444k.m9028h(c11852i, "$this$Json");
                c11852i.f50154c = true;
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C7045l c7045l6 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l6, "match");
                String m8801a = AbstractC5275J0.m8801a((String) ((C1127I) c7045l6.m12317a()).get(1), "href");
                if (m8801a == null) {
                    return null;
                }
                Pattern compile = Pattern.compile("^/(shonenjump|vizmanga)/chapters/[a-z0-9-]+$");
                AbstractC5444k.m9027g(compile, "compile(...)");
                if (!compile.matcher(m8801a).matches()) {
                    return null;
                }
                C7045l c7045l7 = (C7045l) AbstractC6904o.m12209v0(C7047n.m12321c(new C7047n("<div\\b[^>]*class=['\"][^'\"]*line-solid[^'\"]*['\"][^>]*>(.*?)</div>", AbstractC1130L.m2244W(EnumC7048o.f28389n, EnumC7048o.f28391p)), (CharSequence) ((C1127I) c7045l6.m12317a()).get(2)));
                String str5 = c7045l7 != null ? (String) ((C1127I) c7045l7.m12317a()).get(1) : null;
                if (str5 == null) {
                    str5 = (String) ((C1127I) c7045l6.m12317a()).get(2);
                }
                String m8806f = AbstractC5275J0.m8806f(str5);
                if (AbstractC7049p.m12354c1(m8806f)) {
                    return null;
                }
                String m8801a2 = AbstractC5275J0.m8801a((String) ((C1127I) c7045l6.m12317a()).get(2), "data-original");
                if (m8801a2 == null) {
                    m8801a2 = "";
                }
                String concat = "https://www.viz.com".concat(m8801a);
                String str6 = AbstractC7056w.m12391I0(m8801a2, "https://", false) ? m8801a2 : null;
                return new C5387p2(m8806f, concat, str6 != null ? str6 : "");
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C5387p2 c5387p2 = (C5387p2) obj;
                AbstractC5444k.m9028h(c5387p2, "it");
                return c5387p2.f21902b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                AbstractC5444k.m9028h((List) obj, "it");
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                String str7 = (String) obj;
                AbstractC5444k.m9028h(str7, "it");
                return str7;
            case 16:
                C0911j c0911j2 = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j2, "it");
                return Integer.valueOf(((C5399s2) c0911j2.f3268m).f21973a.f21844a);
            case 17:
                C5411w c5411w = (C5411w) obj;
                AbstractC5444k.m9028h(c5411w, "it");
                return c5411w.f22018b;
            case 18:
                List list = (List) obj;
                AbstractC5444k.m9028h(list, "it");
                return ((C7301t1) AbstractC1147p.m2299K0(list)).f29986a;
            case 19:
                AbstractC5444k.m9028h((String) obj, "it");
                return c0900b;
            case 20:
                AbstractC5444k.m9028h((StudioNode) obj, "it");
                return c0900b;
            case 21:
                C7045l c7045l8 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l8, "entry");
                C7047n c7047n = AbstractC2017B9.f7277a;
                String m4164d = AbstractC2017B9.m4164d((String) ((C1127I) c7045l8.m12317a()).get(1), "data-ep-num");
                if (!C5395r2.f21935e.m12325e(m4164d)) {
                    m4164d = null;
                }
                if (m4164d == null) {
                    return null;
                }
                C6901l c6901l = new C6901l(C7047n.m12321c(C5395r2.f21936f, (CharSequence) ((C1127I) c7045l8.m12317a()).get(2)));
                while (true) {
                    if (c6901l.hasNext()) {
                        String str8 = (String) ((C1127I) ((C7045l) c6901l.next()).m12317a()).get(1);
                        if (AbstractC2017B9.m4164d(str8, "data-lang").equalsIgnoreCase("en")) {
                            C5395r2 c5395r2 = C5395r2.f21931a;
                            c12505z = C5395r2.m8873a(AbstractC2017B9.m4164d(str8, "href"));
                            if (c12505z != null && C5395r2.f21934d.m12325e(c12505z.m19787b())) {
                                if (c12505z == null) {
                                }
                            }
                        }
                        c12505z = null;
                        if (c12505z == null) {
                        }
                    } else {
                        c12505z = null;
                    }
                }
                if (c12505z == null) {
                    return null;
                }
                return new C5411w("Chapter ".concat(m4164d), c12505z.f52740i);
            case 22:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "it");
                return Boolean.valueOf(str9.length() > 0);
            case 23:
                String str10 = (String) obj;
                AbstractC5444k.m9028h(str10, "it");
                return new C0911j(AbstractC5663i.m9463c(AbstractC7049p.m12376y1('=', str10, str10)), AbstractC5663i.m9463c(AbstractC7049p.m12373v1('=', str10, "")));
            case 24:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 25:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 26:
                AbstractC5444k.m9028h((C0481D) obj, "$this$item");
                return new C0498f(AbstractC5852a.m9666e(C0481D.f1708b));
            case 27:
                C1285n c1285n = (C1285n) obj;
                AbstractC5444k.m9028h(c1285n, "it");
                return c1285n.f4404a;
            case 28:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b8}, 1));
            default:
                EnumC6012u enumC6012u = (EnumC6012u) obj;
                AbstractC5444k.m9028h(enumC6012u, "it");
                return enumC6012u.name();
        }
    }
}
