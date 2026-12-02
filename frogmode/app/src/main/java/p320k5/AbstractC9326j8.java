package p320k5;

import com.anilili.data.model.SubtitleItem;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import p008B.AbstractC0203L;
import p016B7.AbstractC0387c;
import p041E6.C0911j;
import p041E6.C0916o;
import p050F6.AbstractC1124F;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.C1119A;
import p050F6.C1157z;
import p068H7.C1497g;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p188W.AbstractC5147m;
import p188W.C5144k0;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p241b7.C6434f;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p329l5.C10044y2;
import p333m0.AbstractC10102f;
import p395t2.AbstractC10980c;
import p442z0.AbstractC12295c;
import p449z7.C12469C;
import p449z7.C12470D;
import p449z7.C12503x;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.j8 */
/* loaded from: classes3.dex */
public abstract class AbstractC9326j8 {

    /* renamed from: a */
    public static final C0916o f39295a = AbstractC12295c.m19507B(new C9405s3(9));

    /* renamed from: a */
    public static Object m15536a(String str, C10044y2 c10044y2) {
        Map unmodifiableMap;
        C12470D c12470d = AbstractC10102f.f43270b;
        if (c12470d == null) {
            AbstractC5444k.m9032l("httpClient");
            throw null;
        }
        C12505z m15538c = m15538c(str);
        if (m15538c == null) {
            throw new IllegalArgumentException("Enter an HTTPS add-on manifest link.");
        }
        C12469C m19709a = c12470d.m19709a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        m19709a.m19706b(5L, timeUnit);
        m19709a.m19705a(12L, timeUnit);
        C12470D c12470d2 = new C12470D(m19709a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C5144k0 c5144k0 = new C5144k0(4);
        c5144k0.m8417u("Accept", "application/json");
        C12503x m8404h = c5144k0.m8404h();
        byte[] bArr = AbstractC0387c.f1313a;
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = C1119A.f3913m;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            AbstractC5444k.m9027g(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return AbstractC9053G4.m15176g(c12470d2, new C1497g(m15538c, "GET", m8404h, null, unmodifiableMap), new C5370l1(22, m15538c), c10044y2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.util.List] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Serializable m15537b(EnumC9062H4 enumC9062H4, int i8, int i9, AbstractC3097c abstractC3097c) {
        C9286f8 c9286f8;
        int i10;
        EnumC9062H4 enumC9062H42;
        List list;
        String str;
        EnumC9062H4 enumC9062H43;
        int i11;
        String str2;
        ArrayList arrayList;
        Iterator it;
        if (abstractC3097c instanceof C9286f8) {
            c9286f8 = (C9286f8) abstractC3097c;
            int i12 = c9286f8.f39151v;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c9286f8.f39151v = i12 - Integer.MIN_VALUE;
                Object obj = c9286f8.f39150u;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i10 = c9286f8.f39151v;
                C1157z c1157z = C1157z.f3959m;
                if (i10 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9117N5 c9117n5 = C9117N5.f38291a;
                    AbstractC5444k.m9028h(enumC9062H4, "mode");
                    List list2 = C9117N5.f38297g;
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list2) {
                        C9099L5 c9099l5 = (C9099L5) obj2;
                        if (c9099l5.f38187e == enumC9062H4 && c9099l5.f38191i) {
                            C9117N5 c9117n52 = C9117N5.f38291a;
                            if (C9117N5.m15261f(c9099l5.f38183a)) {
                                arrayList2.add(obj2);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        C9443w5 c9443w5 = C9443w5.f39873a;
                        c9286f8.f39145p = enumC9062H4;
                        c9286f8.f39146q = arrayList2;
                        c9286f8.f39149t = i9;
                        c9286f8.f39151v = 1;
                        obj = c9443w5.m15679k(enumC9062H4, i8, c9286f8);
                        if (obj != enumC2975a) {
                            enumC9062H42 = enumC9062H4;
                            list = arrayList2;
                        }
                        return enumC2975a;
                    }
                    return c1157z;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i13 = c9286f8.f39149t;
                    it = c9286f8.f39148s;
                    List list3 = c9286f8.f39147r;
                    String str3 = (String) c9286f8.f39146q;
                    EnumC9062H4 enumC9062H44 = c9286f8.f39145p;
                    AbstractC4759u.m7881Y(obj);
                    i11 = i13;
                    arrayList = list3;
                    str2 = str3;
                    enumC9062H43 = enumC9062H44;
                    while (it.hasNext()) {
                        C9316i8 c9316i8 = new C9316i8(arrayList, (List) it.next(), enumC9062H43, i11, str2, null);
                        c9286f8.f39145p = enumC9062H43;
                        c9286f8.f39146q = str2;
                        c9286f8.f39147r = arrayList;
                        c9286f8.f39148s = it;
                        c9286f8.f39149t = i11;
                        c9286f8.f39151v = 2;
                        if (AbstractC7635F.m13212D(c9316i8, c9286f8) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    HashSet hashSet = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj3 : arrayList) {
                        if (hashSet.add(((SubtitleItem) obj3).getUrl())) {
                            arrayList3.add(obj3);
                        }
                    }
                    return arrayList3;
                }
                i9 = c9286f8.f39149t;
                list = (List) c9286f8.f39146q;
                enumC9062H42 = c9286f8.f39145p;
                AbstractC4759u.m7881Y(obj);
                str = (String) obj;
                if (str != null) {
                    enumC9062H43 = enumC9062H42;
                    i11 = i9;
                    str2 = str;
                    arrayList = new ArrayList();
                    it = AbstractC1147p.m2293E0(list, 3).iterator();
                    while (it.hasNext()) {
                    }
                    HashSet hashSet2 = new HashSet();
                    ArrayList arrayList32 = new ArrayList();
                    while (r14.hasNext()) {
                    }
                    return arrayList32;
                }
                return c1157z;
            }
        }
        c9286f8 = new C9286f8(abstractC3097c);
        Object obj4 = c9286f8.f39150u;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i10 = c9286f8.f39151v;
        C1157z c1157z2 = C1157z.f3959m;
        if (i10 != 0) {
        }
        str = (String) obj4;
        if (str != null) {
        }
        return c1157z2;
    }

    /* renamed from: c */
    public static final C12505z m15538c(String str) {
        C12505z c12505z;
        String m17932n = AbstractC10980c.m17932n(str, "input", str);
        if (AbstractC7056w.m12391I0(m17932n, "stremio://", true)) {
            String substring = m17932n.substring(10);
            AbstractC5444k.m9027g(substring, "substring(...)");
            m17932n = "https://".concat(substring);
        }
        if (m17932n.length() <= 8192) {
            int i8 = 0;
            while (true) {
                if (i8 >= m17932n.length()) {
                    try {
                        C12504y c12504y = new C12504y();
                        c12504y.m19782i(null, m17932n);
                        c12505z = c12504y.m19777d();
                    } catch (IllegalArgumentException unused) {
                        c12505z = null;
                    }
                    if (c12505z != null) {
                        String m12336H1 = AbstractC7049p.m12336H1(c12505z.f52735d, '.');
                        if (AbstractC9053G4.m15183n(c12505z) && c12505z.f52733b.length() <= 0 && c12505z.f52734c.length() <= 0 && c12505z.f52739h == null && c12505z.f52736e == 443 && !AbstractC5444k.m9023c(m12336H1, "localhost") && !AbstractC7056w.m12383A0(m12336H1, ".localhost", false) && !AbstractC7056w.m12383A0(m12336H1, ".local", false) && !AbstractC7056w.m12383A0(m12336H1, ".internal", false) && AbstractC7049p.m12341P0(m12336H1, '.')) {
                            int i9 = 0;
                            while (true) {
                                if (i9 >= m12336H1.length()) {
                                    break;
                                }
                                char charAt = m12336H1.charAt(i9);
                                if ('a' <= charAt && charAt < '{') {
                                    if (AbstractC7049p.m12341P0(m12336H1, ':') || !AbstractC7056w.m12383A0(c12505z.m19787b(), "/manifest.json", false)) {
                                        break;
                                    }
                                    return c12505z;
                                }
                                i9++;
                            }
                        }
                    }
                } else {
                    if (AbstractC3487a.m6315U(m17932n.charAt(i8))) {
                        break;
                    }
                    i8++;
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final String m15539d(String str, EnumC9062H4 enumC9062H4) {
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        byte[] digest = messageDigest.digest(bytes);
        AbstractC5444k.m9027g(digest, "digest(...)");
        StringBuilder m8452w = AbstractC5147m.m8452w("addon-", AbstractC1147p.m2306R0(AbstractC1145n.m2285s0(12, digest), "", null, null, 0, null, new C9124O3(27), 30), "-");
        m8452w.append(enumC9062H4.f37946m);
        return m8452w.toString();
    }

    /* renamed from: e */
    public static final String m15540e(int i8, String str, String str2, EnumC9062H4 enumC9062H4) {
        String str3;
        AbstractC5444k.m9028h(enumC9062H4, "mode");
        if (!AbstractC1130L.m2244W("stream", "subtitles").contains(str2)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C12505z m15538c = m15538c(str);
        if (m15538c == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        int ordinal = enumC9062H4.ordinal();
        if (ordinal == 2) {
            str3 = "movie/__IMDB__.json";
        } else {
            if (ordinal != 3) {
                throw new IllegalStateException("Movie and TV add-ons only");
            }
            C9443w5 c9443w5 = C9443w5.f39873a;
            C0911j m15665g = C9443w5.m15665g(i8);
            str3 = AbstractC0203L.m510k(((Number) m15665g.f3268m).intValue(), ((Number) m15665g.f3269n).intValue(), "series/__IMDB__:", ":", ".json");
        }
        C12504y m19791f = m15538c.m19791f();
        m19791f.m19779f(AbstractC7049p.m12364m1(m15538c.m19787b(), "manifest.json") + str2 + "/" + str3);
        return AbstractC7056w.m12388F0(m19791f.m19777d().f52740i, "__IMDB__", "{imdb}", false);
    }

    /* renamed from: f */
    public static final List m15541f(JSONArray jSONArray) {
        if (jSONArray == null) {
            return C1157z.f3959m;
        }
        C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
        ArrayList arrayList = new ArrayList();
        Iterator it = m6345m0.iterator();
        while (it.hasNext()) {
            Object opt = jSONArray.opt(((AbstractC1124F) it).mo2221a());
            String str = opt instanceof String ? (String) opt : null;
            if (str != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }
}
