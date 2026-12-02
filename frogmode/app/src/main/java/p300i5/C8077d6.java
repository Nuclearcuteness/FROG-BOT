package p300i5;

import com.anilili.data.model.EpisodeItem;
import com.anilili.data.model.ProviderData;
import java.net.URI;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import org.chromium.net.UrlRequest;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p100L4.EnumC2935s;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p320k5.AbstractC9053G4;
import p320k5.C9085K0;
import p320k5.C9132P2;
import p320k5.C9287g;
import p320k5.EnumC9062H4;
import p342n0.InterfaceC10251j;
import p437y4.C12120B1;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: i5.d6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8077d6 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f34143m;

    public /* synthetic */ C8077d6(int i8) {
        this.f34143m = i8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        Object m7903z;
        String ch;
        String ch2;
        C0900B c0900b = C0900B.f3255a;
        boolean z8 = false;
        switch (this.f34143m) {
            case 0:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Live stream");
                return c0900b;
            case 1:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3055d(false);
                return c0900b;
            case 2:
                float f8 = AbstractC8197p6.f35031a;
                return c0900b;
            case 3:
                ((Boolean) obj).getClass();
                float f9 = AbstractC7985T7.f33415a;
                return c0900b;
            case 4:
                InterfaceC10251j interfaceC10251j2 = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j2, "$this$focusProperties");
                interfaceC10251j2.mo3055d(false);
                return c0900b;
            case 5:
                EnumC2935s enumC2935s = (EnumC2935s) obj;
                AbstractC5444k.m9028h(enumC2935s, "it");
                return enumC2935s == EnumC2935s.f10602q ? "Best" : enumC2935s.f10606n;
            case 6:
                List list = (List) obj;
                AbstractC5444k.m9028h(list, "row");
                return ((EpisodeItem) AbstractC1147p.m2299K0(list)).getPipeId();
            case 7:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, "Video player");
                return c0900b;
            case 8:
                C12120B1 c12120b1 = (C12120B1) obj;
                AbstractC5444k.m9028h(c12120b1, "it");
                return AbstractC0203L.m515p(new StringBuilder(), c12120b1.f51141a, ":", c12120b1.f51142b.getRoute());
            case 9:
                C12120B1 c12120b12 = (C12120B1) obj;
                AbstractC5444k.m9028h(c12120b12, "it");
                return AbstractC0203L.m515p(new StringBuilder(), c12120b12.f51141a, ":", c12120b12.f51142b.getRoute());
            case 10:
                ProviderData providerData = (ProviderData) obj;
                return providerData.getName() + ":sub=" + providerData.getSub().size() + ",dub=" + providerData.getDub().size();
            case 11:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                return new C9287g((String) ((C1127I) c7045l.m12317a()).get(1), AbstractC7056w.m12388F0((String) ((C1127I) c7045l.m12317a()).get(2), "&amp;", "&", false), AbstractC9053G4.m15171b((String) ((C1127I) c7045l.m12317a()).get(3)));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                AbstractC5444k.m9028h((C9287g) obj, "it");
                return Boolean.valueOf(!AbstractC7049p.m12354c1(r0.f39154c));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                C7045l c7045l2 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l2, "thumbnail");
                try {
                    m7903z = new URI((String) ((C1127I) c7045l2.m12317a()).get(1));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                return (URI) (m7903z instanceof C0913l ? null : m7903z);
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                C7045l c7045l3 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l3, "match");
                Integer m12393K0 = AbstractC7056w.m12393K0(16, (String) ((C1127I) c7045l3.m12317a()).get(1));
                return (m12393K0 == null || (ch = Character.valueOf((char) m12393K0.intValue()).toString()) == null) ? c7045l3.m12319c() : ch;
            case AbstractC12295c.f51960e /* 15 */:
                C7045l c7045l4 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l4, "match");
                Integer m12393K02 = AbstractC7056w.m12393K0(16, (String) ((C1127I) c7045l4.m12317a()).get(1));
                return (m12393K02 == null || (ch2 = Character.valueOf((char) m12393K02.intValue()).toString()) == null) ? c7045l4.m12319c() : ch2;
            case 16:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "response");
                if (c12476j.m19739e()) {
                    AbstractC12477K abstractC12477K = c12476j.f52606s;
                    Object m19744m = abstractC12477K != null ? abstractC12477K.m19744m() : null;
                    return m19744m == null ? "" : m19744m;
                }
                throw new IllegalStateException(("Source returned HTTP " + c12476j.f52603p).toString());
            case 17:
                C7045l c7045l5 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l5, "it");
                return AbstractC9053G4.m15172c(c7045l5, 16);
            case 18:
                C7045l c7045l6 = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l6, "it");
                return AbstractC9053G4.m15172c(c7045l6, 10);
            case 19:
                String str = (String) obj;
                AbstractC5444k.m9028h(str, "it");
                if (str.length() <= 0) {
                    return str;
                }
                StringBuilder sb = new StringBuilder();
                String valueOf = String.valueOf(str.charAt(0));
                AbstractC5444k.m9026f(valueOf, "null cannot be cast to non-null type java.lang.String");
                String upperCase = valueOf.toUpperCase(Locale.ROOT);
                AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                sb.append((Object) upperCase);
                String substring = str.substring(1);
                AbstractC5444k.m9027g(substring, "substring(...)");
                sb.append(substring);
                return sb.toString();
            case 20:
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj;
                AbstractC5444k.m9028h(enumC9062H4, "it");
                return String.valueOf(enumC9062H4.f37946m);
            case 21:
                EnumC9062H4 enumC9062H42 = (EnumC9062H4) obj;
                AbstractC5444k.m9028h(enumC9062H42, "it");
                return String.valueOf(enumC9062H42.f37946m);
            case 22:
                Byte b8 = (Byte) obj;
                b8.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b8}, 1));
            case 23:
                Byte b9 = (Byte) obj;
                b9.byteValue();
                return String.format("%02X", Arrays.copyOf(new Object[]{b9}, 1));
            case 24:
                String str2 = (String) obj;
                AbstractC5444k.m9028h(str2, "it");
                C9085K0 c9085k0 = C9085K0.f38105a;
                return AbstractC5147m.m8427F("title:", C9085K0.m15220b(str2));
            case 25:
                C12505z c12505z = (C12505z) obj;
                AbstractC5444k.m9028h(c12505z, "it");
                String str3 = c12505z.f52735d;
                return AbstractC7049p.m12376y1('.', str3, str3);
            case 26:
                String str4 = (String) obj;
                int m12351Z0 = AbstractC7049p.m12351Z0(str4, '\t', 0, 6);
                if (m12351Z0 < 1) {
                    return null;
                }
                String substring2 = str4.substring(0, m12351Z0);
                AbstractC5444k.m9027g(substring2, "substring(...)");
                String substring3 = str4.substring(m12351Z0 + 1);
                AbstractC5444k.m9027g(substring3, "substring(...)");
                return new C0911j(substring2, AbstractC7049p.m12369r1(substring3, new char[]{','}, 0, 6));
            case 27:
                C12476J c12476j2 = (C12476J) obj;
                if (c12476j2.m19739e()) {
                    byte[] m19743c = c12476j2.m19741l(64L).m19743c();
                    String str5 = new String(m19743c, AbstractC7034a.f28354c);
                    if (AbstractC7056w.m12391I0(str5, "ID3", false) || AbstractC7056w.m12391I0(str5, "fLaC", false) || AbstractC7056w.m12391I0(str5, "OggS", false) || ((m19743c.length >= 4 && m19743c[0] == 26 && m19743c[1] == 69 && m19743c[2] == -33 && m19743c[3] == -93) || ((AbstractC7056w.m12391I0(str5, "RIFF", false) && AbstractC7056w.m12391I0(AbstractC7049p.m12343R0(8, str5), "WAVE", false)) || AbstractC7056w.m12391I0(AbstractC7049p.m12343R0(4, str5), "ftyp", false) || (m19743c.length >= 2 && (m19743c[0] & 255) == 255 && (m19743c[1] & 224) == 224)))) {
                        z8 = true;
                    }
                }
                return Boolean.valueOf(z8);
            case 28:
                C9132P2 c9132p2 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p2, "it");
                return Boolean.valueOf(AbstractC5444k.m9023c(c9132p2.f38354e, "ADULT_VIDEO"));
            default:
                C9132P2 c9132p22 = (C9132P2) obj;
                AbstractC5444k.m9028h(c9132p22, "it");
                return Boolean.valueOf(AbstractC5444k.m9023c(c9132p22.f38354e, "HENTAI_ANIME"));
        }
    }
}
