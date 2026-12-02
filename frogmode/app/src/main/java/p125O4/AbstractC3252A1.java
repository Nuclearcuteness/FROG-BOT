package p125O4;

import com.anilili.data.model.StreamItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1127I;
import p050F6.C1134c;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p119N6.C3208b;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7045l;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p333m0.AbstractC10102f;

/* renamed from: O4.A1 */
/* loaded from: classes3.dex */
public abstract class AbstractC3252A1 {

    /* renamed from: a */
    public static final Map f11746a;

    /* renamed from: b */
    public static final C7047n f11747b;

    /* renamed from: c */
    public static final Set f11748c;

    static {
        C3208b c3208b = EnumC3464x1.f12515C;
        ArrayList arrayList = new ArrayList();
        c3208b.getClass();
        C1134c c1134c = new C1134c(0, c3208b);
        while (c1134c.hasNext()) {
            EnumC3464x1 enumC3464x1 = (EnumC3464x1) c1134c.next();
            List m2288v0 = AbstractC1145n.m2288v0(enumC3464x1.f12529n);
            String lowerCase = enumC3464x1.f12528m.toLowerCase(Locale.ROOT);
            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
            ArrayList m2318d1 = AbstractC1147p.m2318d1(m2288v0, lowerCase);
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(m2318d1, 10));
            int size = m2318d1.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = m2318d1.get(i8);
                i8++;
                arrayList2.add(new C0911j((String) obj, enumC3464x1));
            }
            AbstractC1154w.m2361v0(arrayList, arrayList2);
        }
        f11746a = AbstractC1125G.m2232k0(arrayList);
        f11747b = new C7047n("^(?:<\\?[\\s\\S]*?\\?>\\s*|<!--[\\s\\S]*?-->\\s*)*<(?:[\\w.-]+:)?(MPD|SmoothStreamingMedia)(?=[\\s/>])");
        f11748c = AbstractC1130L.m2244W("avif", "avis", "heic", "heix", "hevc", "hevx", "mif1", "msf1");
    }

    /* renamed from: a */
    public static final EnumC3464x1 m5761a(String str, String str2) {
        AbstractC5444k.m9028h(str, "type");
        AbstractC5444k.m9028h(str2, "url");
        String m12376y1 = AbstractC7049p.m12376y1('?', str2, str2);
        String m12376y12 = AbstractC7049p.m12376y1('#', m12376y1, m12376y1);
        Locale locale = Locale.ROOT;
        String lowerCase = m12376y12.toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
        String lowerCase2 = AbstractC7049p.m12333E1(AbstractC7049p.m12376y1(';', str, str)).toString().toLowerCase(locale);
        AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
        Map map = f11746a;
        EnumC3464x1 enumC3464x1 = (EnumC3464x1) map.get(lowerCase2);
        if (AbstractC7056w.m12391I0(lowerCase, "rtsp://", false)) {
            return EnumC3464x1.f12519r;
        }
        EnumC3464x1 enumC3464x12 = (EnumC3464x1) map.get(AbstractC7049p.m12375x1('.', AbstractC7049p.m12375x1('/', lowerCase, lowerCase), ""));
        return (AbstractC7049p.m12340O0(lowerCase, ".ism/manifest", false) || AbstractC7049p.m12340O0(lowerCase, ".isml/manifest", false)) ? EnumC3464x1.f12518q : (enumC3464x12 == null || !enumC3464x12.m6251a()) ? (enumC3464x1 == null || !enumC3464x1.m6251a()) ? enumC3464x12 == null ? enumC3464x1 : enumC3464x12 : enumC3464x1 : enumC3464x12;
    }

    /* renamed from: b */
    public static final EnumC3464x1 m5762b(String str, byte[] bArr) {
        if (bArr.length != 0) {
            String m12338J1 = AbstractC7049p.m12338J1(new String(bArr, AbstractC7034a.f28352a), 65279, ' ', '\r', '\n', '\t');
            String str2 = new String(bArr, 0, Math.min(16, bArr.length), AbstractC7034a.f28354c);
            EnumC3464x1 m5761a = str != null ? m5761a(str, "") : null;
            if (AbstractC7056w.m12391I0(m12338J1, "<", false)) {
                C7045l m12323b = f11747b.m12323b(m12338J1, 0);
                String str3 = m12323b != null ? (String) ((C1127I) m12323b.m12317a()).get(1) : null;
                if (AbstractC5444k.m9023c(str3, "MPD")) {
                    return EnumC3464x1.f12517p;
                }
                if (AbstractC5444k.m9023c(str3, "SmoothStreamingMedia")) {
                    return EnumC3464x1.f12518q;
                }
            } else if (AbstractC7056w.m12391I0(m12338J1, "#EXTM3U", false)) {
                EnumC3464x1 enumC3464x1 = EnumC3464x1.f12516o;
                if (AbstractC7049p.m12340O0(m12338J1, "#EXT-X-", false)) {
                    return enumC3464x1;
                }
            } else if (!AbstractC7056w.m12391I0(m12338J1, "{", false) && !AbstractC7056w.m12391I0(m12338J1, "[", false) && !AbstractC7056w.m12391I0(str2, "ÿØÿ", false) && !AbstractC7056w.m12391I0(str2, "\u0089PNG", false) && !AbstractC7056w.m12391I0(str2, "GIF87a", false) && !AbstractC7056w.m12391I0(str2, "GIF89a", false) && (!AbstractC7056w.m12391I0(str2, "RIFF", false) || !AbstractC7056w.m12390H0(8, str2, "WEBP", false))) {
                if (AbstractC7056w.m12391I0(str2, "RIFF", false) && AbstractC7056w.m12390H0(8, str2, "AVI ", false)) {
                    return EnumC3464x1.f12525x;
                }
                if (AbstractC7056w.m12391I0(str2, "RIFF", false) && AbstractC7056w.m12390H0(8, str2, "WAVE", false)) {
                    return EnumC3464x1.f12527z;
                }
                if (AbstractC7056w.m12390H0(4, str2, "ftyp", false)) {
                    EnumC3464x1 enumC3464x12 = EnumC3464x1.f12520s;
                    if (!f11748c.contains(AbstractC7049p.m12332D1(4, AbstractC7049p.m12343R0(8, str2)))) {
                        return enumC3464x12;
                    }
                } else {
                    if (AbstractC7056w.m12391I0(str2, "\u001aEß£", false)) {
                        EnumC3464x1 enumC3464x13 = EnumC3464x1.f12522u;
                        return (m5761a == enumC3464x13 || AbstractC7049p.m12340O0(m12338J1, "webm", false)) ? enumC3464x13 : EnumC3464x1.f12521t;
                    }
                    if (AbstractC7056w.m12391I0(m12338J1, "FLV", false)) {
                        return EnumC3464x1.f12524w;
                    }
                    if (AbstractC7056w.m12391I0(m12338J1, "OggS", false)) {
                        return EnumC3464x1.f12526y;
                    }
                    if (AbstractC7056w.m12391I0(m12338J1, "fLaC", false)) {
                        return EnumC3464x1.f12513A;
                    }
                    if (str == null || !AbstractC7056w.m12391I0(str, "image/", true)) {
                        Iterable m6345m0 = AbstractC3487a.m6345m0(0, Math.min(188, bArr.length - 752));
                        if (!(m6345m0 instanceof Collection) || !((Collection) m6345m0).isEmpty()) {
                            C6433e it = m6345m0.iterator();
                            while (it.f25940o) {
                                int mo2221a = it.mo2221a();
                                Iterable c6434f = new C6434f(0, 4, 1);
                                if (!(c6434f instanceof Collection) || !((Collection) c6434f).isEmpty()) {
                                    C6433e it2 = c6434f.iterator();
                                    while (it2.f25940o) {
                                        if (bArr[(it2.mo2221a() * 188) + mo2221a] == 71) {
                                        }
                                    }
                                }
                                return EnumC3464x1.f12523v;
                            }
                        }
                        Iterable m6345m02 = AbstractC3487a.m6345m0(0, Math.min(bArr.length, 128));
                        if (!(m6345m02 instanceof Collection) || !((Collection) m6345m02).isEmpty()) {
                            C6433e it3 = m6345m02.iterator();
                            while (it3.f25940o) {
                                int i8 = bArr[it3.mo2221a()] & 255;
                                if (32 > i8 || i8 >= 127) {
                                    if (9 > i8 || i8 >= 14) {
                                        if (m5761a != null && !m5761a.m6251a()) {
                                            return m5761a;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(6:5|6|7|(1:(1:10)(2:15|16))(3:17|(2:21|(1:23))|24)|11|12))|28|6|7|(0)(0)|11|12|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0058, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        throw r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Enum m5763c(StreamItem streamItem, AbstractC3097c abstractC3097c) {
        C3468y1 c3468y1;
        int i8;
        if (abstractC3097c instanceof C3468y1) {
            c3468y1 = (C3468y1) abstractC3097c;
            int i9 = c3468y1.f12566q;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3468y1.f12566q = i9 - Integer.MIN_VALUE;
                Object obj = c3468y1.f12565p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3468y1.f12566q;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (AbstractC10102f.f43269a != null && AbstractC7056w.m12391I0(streamItem.getUrl(), "https://", false)) {
                        C3472z1 c3472z1 = new C3472z1(streamItem, null);
                        c3468y1.f12566q = 1;
                        obj = AbstractC7635F.m13218J(1800L, c3472z1, c3468y1);
                        if (obj == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    return null;
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return (EnumC3464x1) obj;
            }
        }
        c3468y1 = new C3468y1(abstractC3097c);
        Object obj2 = c3468y1.f12565p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3468y1.f12566q;
        if (i8 != 0) {
        }
        return (EnumC3464x1) obj2;
    }
}
