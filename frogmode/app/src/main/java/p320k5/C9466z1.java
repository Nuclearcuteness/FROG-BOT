package p320k5;

import android.content.Context;
import android.os.SystemClock;
import fr.acinq.secp256k1.Secp256k1CFunctions;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONTokener;
import p003A2.C0070g0;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0916o;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1127I;
import p050F6.C1157z;
import p059G6.C1325c;
import p059G6.C1326d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p125O4.C3328T2;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p169T7.AbstractC4587d;
import p174U3.AbstractC4759u;
import p178U7.AbstractC4814i;
import p186V6.InterfaceC5042c;
import p187V7.C5056h;
import p187V7.C5060l;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p196W7.C5470F;
import p205X7.AbstractC5693p;
import p205X7.C5682e;
import p222a.AbstractC5852a;
import p239b5.C6365P;
import p241b7.C6433e;
import p241b7.C6434f;
import p259d7.AbstractC6904o;
import p259d7.C6901l;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7042i;
import p266e7.C7045l;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p349o.AbstractC10303E;
import p357o7.ExecutorC10362d;
import p384s.C10835o;
import p442z0.AbstractC12295c;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.z1 */
/* loaded from: classes3.dex */
public final class C9466z1 {

    /* renamed from: a */
    public static final C9466z1 f39967a = new C9466z1();

    /* renamed from: b */
    public static final C0916o f39968b = AbstractC12295c.m19507B(new C6365P(24));

    /* renamed from: c */
    public static final LinkedHashMap f39969c;

    /* renamed from: d */
    public static final ArrayList f39970d;

    /* renamed from: e */
    public static final ArrayList f39971e;

    /* renamed from: f */
    public static final List f39972f;

    /* renamed from: g */
    public static final C10835o f39973g;

    /* renamed from: h */
    public static final C10835o f39974h;

    /* renamed from: i */
    public static volatile long f39975i;

    static {
        LinkedHashMap m2223b0 = AbstractC1125G.m2223b0(new C0911j("AudioAZ", "audioaz.com"), new C0911j("BookAudioBooks", "bookaudiobooks.com"), new C0911j("GoldenAudioBooks", "goldenaudiobooks.com"), new C0911j("FullLengthAudioBooks", "fulllengthaudiobooks.com"), new C0911j("HotAudioBooks", "hotaudiobooks.com"), new C0911j("Audiozaic", "audiozaic.com"));
        f39969c = m2223b0;
        ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC4759u.m7871M("Recordings"), C9042F2.f37833c);
        f39970d = m2317c1;
        f39971e = AbstractC1147p.m2317c1(AbstractC1147p.m2318d1(m2317c1, "New releases"), C9042F2.f37834d);
        Set keySet = m2223b0.keySet();
        AbstractC5444k.m9027g(keySet, "<get-keys>(...)");
        f39972f = AbstractC1147p.m2332r1(keySet);
        f39973g = new C10835o(80);
        f39974h = new C10835o(24);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15703a(String str, AbstractC3097c abstractC3097c) {
        C9229a1 c9229a1;
        int i8;
        String str2;
        C9466z1 c9466z1 = f39967a;
        if (abstractC3097c instanceof C9229a1) {
            c9229a1 = (C9229a1) abstractC3097c;
            int i9 = c9229a1.f38901s;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9229a1.f38901s = i9 - Integer.MIN_VALUE;
                Object obj = c9229a1.f38900r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9229a1.f38901s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    str2 = "https://audioaz.com/en/genre/" + str;
                    c9229a1.f38898p = str2;
                    c9229a1.f38899q = c9466z1;
                    c9229a1.f38901s = 1;
                    obj = c9466z1.m15721s(str2, c9229a1);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c9466z1 = c9229a1.f38899q;
                    str2 = c9229a1.f38898p;
                    AbstractC4759u.m7881Y(obj);
                }
                c9466z1.getClass();
                return m15710n((String) obj, 1, str2).f38707a;
            }
        }
        c9229a1 = new C9229a1(abstractC3097c);
        Object obj2 = c9229a1.f38900r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9229a1.f38901s;
        if (i8 != 0) {
        }
        c9466z1.getClass();
        return m15710n((String) obj2, 1, str2).f38707a;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15704b(InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C9385q1 c9385q1;
        int i8;
        try {
            if (abstractC3097c instanceof C9385q1) {
                c9385q1 = (C9385q1) abstractC3097c;
                int i9 = c9385q1.f39611q;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9385q1.f39611q = i9 - Integer.MIN_VALUE;
                    Object obj = c9385q1.f39610p;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c9385q1.f39611q;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c9385q1.f39611q = 1;
                        obj = interfaceC5042c.mo350c(c9385q1);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    return (List) obj;
                }
            }
            if (i8 != 0) {
            }
            return (List) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return C1157z.f3959m;
        }
        c9385q1 = new C9385q1(abstractC3097c);
        Object obj3 = c9385q1.f39610p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9385q1.f39611q;
    }

    /* renamed from: d */
    public static final void m15705d(C12505z c12505z, LinkedHashMap linkedHashMap, String str, String str2) {
        C12505z m19796k;
        if (AbstractC7049p.m12354c1(str) || (m19796k = c12505z.m19796k(str)) == null) {
            return;
        }
        if (!m19796k.f52741j || m19796k.f52733b.length() != 0 || m19796k.f52734c.length() != 0) {
            m19796k = null;
        }
        if (m19796k == null) {
            return;
        }
        String str3 = m19796k.f52740i;
        CharSequence charSequence = (CharSequence) linkedHashMap.get(str3);
        if (charSequence == null || AbstractC7049p.m12354c1(charSequence)) {
            linkedHashMap.put(str3, AbstractC7049p.m12333E1(str2).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [V7.l] */
    /* renamed from: e */
    public static ArrayList m15706e(String str, C9132P2 c9132p2) {
        C12505z c12505z;
        String str2;
        Object m7903z;
        JSONArray optJSONArray;
        JSONArray m15709m;
        C9321j3 c9321j3;
        AbstractC5444k.m9028h(str, "html");
        AbstractC5444k.m9028h(c9132p2, "item");
        String str3 = c9132p2.f38366q;
        C5056h m9043a = C5470F.m9043a(str, str3);
        AbstractC5444k.m9027g(m9043a, "parse(...)");
        AbstractC5444k.m9028h(str3, "<this>");
        C12504y c12504y = new C12504y();
        c12504y.m19782i(null, str3);
        int i8 = 0;
        if (AbstractC5444k.m9023c(c12504y.m19777d().f52735d, "audioaz.com") && (m15709m = m15709m(m9043a)) != null) {
            C6434f m6345m0 = AbstractC3487a.m6345m0(0, m15709m.length());
            ArrayList arrayList = new ArrayList();
            C6433e it = m6345m0.iterator();
            while (it.f25940o) {
                JSONObject optJSONObject = m15709m.optJSONObject(it.mo2221a());
                if (optJSONObject != null) {
                    arrayList.add(optJSONObject);
                }
            }
            List<JSONObject> m2324j1 = AbstractC1147p.m2324j1(arrayList, new C9392r(3));
            ArrayList arrayList2 = new ArrayList();
            for (JSONObject jSONObject : m2324j1) {
                String optString = jSONObject.optString("audio_url");
                AbstractC5444k.m9027g(optString, "optString(...)");
                String m15712r = m15712r(optString);
                if (AbstractC7049p.m12354c1(m15712r)) {
                    c9321j3 = null;
                } else {
                    String optString2 = jSONObject.optString("title");
                    if (AbstractC7049p.m12354c1(optString2)) {
                        optString2 = AbstractC10303E.m16467u(jSONObject.optInt("order"), "Chapter ");
                    }
                    String str4 = optString2;
                    AbstractC5444k.m9027g(str4, "ifBlank(...)");
                    c9321j3 = new C9321j3(str4, c9132p2.f38367r, m15712r, c9132p2.f38361l, null, null, null, null, 240);
                }
                if (c9321j3 != null) {
                    arrayList2.add(c9321j3);
                }
            }
            HashSet hashSet = new HashSet();
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i9 = 0;
            while (i9 < size) {
                Object obj = arrayList2.get(i9);
                i9++;
                if (hashSet.add(((C9321j3) obj).f39272c)) {
                    arrayList3.add(obj);
                }
            }
            if (!arrayList3.isEmpty()) {
                return arrayList3;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C12504y c12504y2 = new C12504y();
        c12504y2.m19782i(null, str3);
        C12505z m19777d = c12504y2.m19777d();
        ?? m9658U = AbstractC5852a.m9658U("article .entry-content, article .post-content, .entry-content", m9043a);
        if (m9658U != 0) {
            m9043a = m9658U;
        }
        Iterator it2 = AbstractC5852a.m9657T("script.wp-playlist-script, audio, a[href]", m9043a).iterator();
        AbstractC5444k.m9027g(it2, "iterator(...)");
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            AbstractC5444k.m9027g(next, "next(...)");
            C5060l c5060l = (C5060l) next;
            String str5 = c5060l.f20478p.f22192n;
            int hashCode = str5.hashCode();
            if (hashCode != -907685685) {
                if (hashCode != 97) {
                    if (hashCode == 93166550 && str5.equals("audio")) {
                        String mo8283h = c5060l.mo8283h("src");
                        if (AbstractC7049p.m12354c1(mo8283h)) {
                            C5060l m9658U2 = AbstractC5852a.m9658U("source[src]", c5060l);
                            String mo8283h2 = m9658U2 != null ? m9658U2.mo8283h("src") : null;
                            mo8283h = mo8283h2 != null ? mo8283h2 : "";
                        }
                        String mo8283h3 = c5060l.mo8283h("data-title");
                        if (AbstractC7049p.m12354c1(mo8283h3)) {
                            mo8283h3 = c5060l.mo8283h("title");
                        }
                        AbstractC5444k.m9027g(mo8283h3, "ifBlank(...)");
                        m15705d(m19777d, linkedHashMap, mo8283h, mo8283h3);
                    }
                } else if (str5.equals("a")) {
                    String mo8282a = c5060l.mo8282a("href");
                    AbstractC5444k.m9027g(mo8282a, "absUrl(...)");
                    try {
                        C12504y c12504y3 = new C12504y();
                        c12504y3.m19782i(null, mo8282a);
                        c12505z = c12504y3.m19777d();
                    } catch (IllegalArgumentException unused) {
                        c12505z = null;
                    }
                    if (c12505z != null) {
                        Set m2244W = AbstractC1130L.m2244W("mp3", "m4b", "m4a", "ogg", "opus");
                        String str6 = (String) AbstractC1147p.m2308T0(c12505z.f52737f);
                        if (str6 != null) {
                            str2 = AbstractC7049p.m12375x1('.', str6, str6).toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(str2, "toLowerCase(...)");
                        } else {
                            str2 = null;
                        }
                        if (AbstractC1147p.m2294F0(m2244W, str2)) {
                            String mo8283h4 = c5060l.mo8283h("title");
                            AbstractC5444k.m9027g(mo8283h4, "attr(...)");
                            m15705d(m19777d, linkedHashMap, c12505z.f52740i, mo8283h4);
                        }
                    }
                }
            } else if (str5.equals("script")) {
                try {
                    StringBuilder m7970c = AbstractC4814i.m7970c();
                    c5060l.m8293P(new C0070g0(5, m7970c));
                    m7903z = new JSONObject(AbstractC4814i.m7980m(m7970c));
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                if (m7903z instanceof C0913l) {
                    m7903z = null;
                }
                JSONObject jSONObject2 = (JSONObject) m7903z;
                if (jSONObject2 != null && AbstractC7056w.m12384B0(jSONObject2.optString("type", "audio"), "audio", true) && (optJSONArray = jSONObject2.optJSONArray("tracks")) != null) {
                    int length = optJSONArray.length();
                    for (int i10 = 0; i10 < length; i10++) {
                        JSONObject optJSONObject2 = optJSONArray.optJSONObject(i10);
                        if (optJSONObject2 != null) {
                            String optString3 = optJSONObject2.optString("src");
                            AbstractC5444k.m9027g(optString3, "optString(...)");
                            String m8267c0 = AbstractC4587d.m7633K(optJSONObject2.optString("title")).m8267c0();
                            AbstractC5444k.m9027g(m8267c0, "text(...)");
                            m15705d(m19777d, linkedHashMap, optString3, m8267c0);
                        }
                    }
                }
            }
        }
        Set entrySet = linkedHashMap.entrySet();
        AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
        Set set = entrySet;
        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(set, 10));
        for (Object obj2 : set) {
            int i11 = i8 + 1;
            if (i8 < 0) {
                AbstractC1148q.m2353p0();
                throw null;
            }
            Map.Entry entry = (Map.Entry) obj2;
            AbstractC5444k.m9025e(entry);
            Object key = entry.getKey();
            AbstractC5444k.m9027g(key, "component1(...)");
            String str7 = (String) key;
            Object value = entry.getValue();
            AbstractC5444k.m9027g(value, "component2(...)");
            String str8 = (String) value;
            if (AbstractC7049p.m12354c1(str8)) {
                str8 = AbstractC10303E.m16467u(i11, "Part ");
            }
            arrayList4.add(new C9321j3(str8, c9132p2.f38367r, str7, c9132p2.f38361l, null, null, null, AbstractC5444k.m9023c(m19777d.f52735d, "audiozaic.com") ? "https://audiozaic.com/" : "", 112));
            i8 = i11;
        }
        return arrayList4;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    /* renamed from: f */
    public static ArrayList m15707f(EnumC9062H4 enumC9062H4, String str, String str2) {
        EnumC9062H4 enumC9062H42 = EnumC9062H4.f37943x;
        List<String> list = enumC9062H4 == enumC9062H42 ? f39970d : f39972f;
        if (AbstractC1147p.m2294F0(enumC9062H4 == enumC9062H42 ? f39971e : list, str2)) {
            list = AbstractC1148q.m2347j0(str2);
        }
        ArrayList arrayList = new ArrayList();
        for (String str3 : list) {
            AbstractC1154w.m2361v0(arrayList, (enumC9062H4 == EnumC9062H4.f37943x && !AbstractC7049p.m12354c1(str) && C9314i6.f39246b.containsKey(str3)) ? AbstractC1148q.m2345h0(AbstractC5147m.m8427F("ytmusic:", str3), AbstractC5147m.m8427F("deezer:", str3), str3) : AbstractC4759u.m7871M(str3));
        }
        return arrayList;
    }

    /* renamed from: h */
    public static C9132P2 m15708h(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i8, int i9, String str8, int i10) {
        int i11 = (i10 & 128) != 0 ? 0 : i8;
        int i12 = (i10 & 256) != 0 ? 1 : i9;
        String str9 = (i10 & Secp256k1CFunctions.SECP256K1_FLAGS_BIT_CONTEXT_SIGN) != 0 ? "" : str8;
        AbstractC5444k.m9028h(str, "key");
        AbstractC5444k.m9028h(str2, "title");
        AbstractC5444k.m9028h(str4, "artist");
        AbstractC5444k.m9028h(str5, "cover");
        AbstractC5444k.m9028h(str6, "source");
        AbstractC5444k.m9028h(str7, "category");
        AbstractC5444k.m9028h(str9, "details");
        byte[] bytes = str.getBytes(AbstractC7034a.f28352a);
        AbstractC5444k.m9027g(bytes, "getBytes(...)");
        int hashCode = UUID.nameUUIDFromBytes(bytes).hashCode() & Integer.MAX_VALUE;
        return new C9132P2(hashCode, 0, str2, str7, str3, 0, 0, i12 < 1 ? 1 : i12, i11, true, hashCode, str5, null, str9, AbstractC4759u.m7871M(str7), str, str6, str4, false, false, null, 16519168);
    }

    /* renamed from: m */
    public static JSONArray m15709m(C5056h c5056h) {
        Object m7903z;
        Object m7903z2;
        StringBuilder sb = new StringBuilder();
        Iterator<E> it = AbstractC5852a.m9657T("script", c5056h).iterator();
        AbstractC5444k.m9027g(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            AbstractC5444k.m9027g(next, "next(...)");
            StringBuilder m7970c = AbstractC4814i.m7970c();
            ((C5060l) next).m8293P(new C0070g0(5, m7970c));
            String m7980m = AbstractC4814i.m7980m(m7970c);
            AbstractC5444k.m9027g(m7980m, "data(...)");
            String m12364m1 = AbstractC7049p.m12364m1(AbstractC7049p.m12333E1(m7980m).toString(), ";");
            if (AbstractC7056w.m12391I0(m12364m1, "self.__next_f.push(", false) && AbstractC7056w.m12383A0(m12364m1, ")", false)) {
                try {
                    m7903z2 = new JSONArray(AbstractC7049p.m12344S0(1, AbstractC7049p.m12374w1(m12364m1, ".push(", m12364m1)));
                } catch (Throwable th) {
                    m7903z2 = AbstractC4759u.m7903z(th);
                }
                JSONArray jSONArray = (JSONArray) (m7903z2 instanceof C0913l ? null : m7903z2);
                if (jSONArray != null && jSONArray.optInt(0) == 1) {
                    sb.append(jSONArray.optString(1));
                }
            }
        }
        String sb2 = sb.toString();
        Pattern compile = Pattern.compile("\"tracks\"\\s*:\\s*(?=\\[)");
        AbstractC5444k.m9027g(compile, "compile(...)");
        AbstractC5444k.m9028h(sb2, "input");
        Matcher matcher = compile.matcher(sb2);
        AbstractC5444k.m9027g(matcher, "matcher(...)");
        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, sb2);
        if (m6403k == null) {
            return null;
        }
        try {
            String substring = sb2.substring(m6403k.m12318b().f25936n + 1);
            AbstractC5444k.m9027g(substring, "substring(...)");
            Object nextValue = new JSONTokener(substring).nextValue();
            m7903z = nextValue instanceof JSONArray ? (JSONArray) nextValue : null;
        } catch (Throwable th2) {
            m7903z = AbstractC4759u.m7903z(th2);
        }
        return (JSONArray) (m7903z instanceof C0913l ? null : m7903z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f9, code lost:
    
        if (p266e7.AbstractC7049p.m12354c1(r8) == false) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:140:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0302 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0266 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x019e A[EDGE_INSN: B:60:0x019e->B:61:0x019e BREAK  A[LOOP:3: B:50:0x017a->B:94:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[LOOP:3: B:50:0x017a->B:94:?, LOOP_END, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C9190V7 m15710n(String str, int i8, String str2) {
        boolean z8;
        ArrayList m9657T;
        C12505z c12505z;
        C12505z c12505z2;
        Object obj;
        String str3;
        String m19793h;
        C12504y c12504y;
        C12505z c12505z3;
        int i9;
        String str4;
        C9132P2 c9132p2;
        String str5;
        Object obj2;
        String str6;
        C5060l m9658U;
        String mo8282a;
        AbstractC5444k.m9028h(str, "html");
        AbstractC5444k.m9028h(str2, "url");
        C12504y c12504y2 = new C12504y();
        c12504y2.m19782i(null, str2);
        C12505z m19777d = c12504y2.m19777d();
        String str7 = m19777d.f52735d;
        String str8 = "www.";
        String m12363l1 = AbstractC7049p.m12363l1(str7, "www.");
        C5056h m9043a = C5470F.m9043a(str, str2);
        AbstractC5444k.m9027g(m9043a, "parse(...)");
        boolean equals = m12363l1.equals("audioaz.com");
        if (equals) {
            C5682e m9657T2 = AbstractC5852a.m9657T("a.card-item[href], a.card-row-cover[href]", m9043a);
            AbstractC5444k.m9027g(m9657T2, "select(...)");
            m9657T = new ArrayList();
            int size = m9657T2.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj3 = m9657T2.get(i10);
                i10++;
                C5060l c5060l = (C5060l) obj3;
                String mo8283h = c5060l.mo8283h("href");
                boolean z9 = equals;
                AbstractC5444k.m9027g(mo8283h, "attr(...)");
                C5682e c5682e = m9657T2;
                int i11 = size;
                if (!AbstractC7049p.m12340O0(mo8283h, "/en/audiobook/", false)) {
                    String mo8283h2 = c5060l.mo8283h("href");
                    AbstractC5444k.m9027g(mo8283h2, "attr(...)");
                    if (!AbstractC7049p.m12340O0(mo8283h2, "/en/archive/", false)) {
                        equals = z9;
                        m9657T2 = c5682e;
                        size = i11;
                    }
                }
                m9657T.add(obj3);
                equals = z9;
                m9657T2 = c5682e;
                size = i11;
            }
            z8 = equals;
        } else {
            z8 = equals;
            m9657T = AbstractC5852a.m9657T("article h2 a[href], article h3 a[href], h2.entry-title a[href], h3.entry-title a[href], h2.post-title a[href], .post h2 a[href], .pt-cv-title a[href]", m9043a);
            AbstractC5444k.m9027g(m9657T, "select(...)");
        }
        ArrayList arrayList = new ArrayList();
        int size2 = m9657T.size();
        int i12 = 0;
        while (i12 < size2) {
            Object obj4 = m9657T.get(i12);
            i12++;
            C5060l c5060l2 = (C5060l) obj4;
            String mo8282a2 = c5060l2.mo8282a("href");
            AbstractC5444k.m9027g(mo8282a2, "absUrl(...)");
            try {
                C12504y c12504y3 = new C12504y();
                c12504y3.m19782i(null, mo8282a2);
                c12505z3 = c12504y3.m19777d();
            } catch (IllegalArgumentException unused) {
                c12505z3 = null;
            }
            if (c12505z3 != null) {
                if (!c12505z3.f52741j || !AbstractC7049p.m12363l1(c12505z3.f52735d, str8).equals(m12363l1) || c12505z3.m19787b().equals("/")) {
                    c12505z3 = null;
                }
                if (c12505z3 != null) {
                    String mo8283h3 = c5060l2.mo8283h("title");
                    if (z8) {
                        AbstractC5444k.m9025e(mo8283h3);
                    }
                    mo8283h3 = null;
                    if (mo8283h3 == null) {
                        mo8283h3 = c5060l2.m8267c0();
                        AbstractC5444k.m9027g(mo8283h3, "text(...)");
                    }
                    String str9 = mo8283h3;
                    if (!AbstractC7049p.m12354c1(str9)) {
                        if (z8) {
                            AbstractC5693p m9685x = AbstractC5852a.m9685x(".card-row");
                            C5060l c5060l3 = (C5060l) c5060l2.m8289L();
                            i9 = size2;
                            C5060l c5060l4 = c5060l2;
                            while (true) {
                                if (m9685x.mo9474d(c5060l3, c5060l4)) {
                                    break;
                                }
                                c5060l4 = c5060l4.f20497m;
                                if (c5060l4 == null) {
                                    c5060l4 = null;
                                    break;
                                }
                            }
                            if (c5060l4 != null) {
                                c5060l2 = c5060l4;
                            }
                        } else {
                            i9 = size2;
                            AbstractC5693p m9685x2 = AbstractC5852a.m9685x("article,.post,.pt-cv-ifield");
                            C5060l c5060l5 = (C5060l) c5060l2.m8289L();
                            C5060l c5060l6 = c5060l2;
                            while (true) {
                                if (m9685x2.mo9474d(c5060l5, c5060l6)) {
                                    break;
                                }
                                c5060l6 = c5060l6.f20497m;
                                if (c5060l6 == null) {
                                    c5060l6 = null;
                                    break;
                                }
                            }
                            c5060l2 = c5060l6 == null ? c5060l2.f20497m : c5060l6;
                        }
                        C5060l m9658U2 = c5060l2 != null ? AbstractC5852a.m9658U("img", c5060l2) : null;
                        str4 = str8;
                        Iterator it = AbstractC1148q.m2345h0("data-lazy-src", "data-src", "src").iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                str5 = null;
                                break;
                            }
                            String str10 = (String) it.next();
                            if (m9658U2 != null && (mo8282a = m9658U2.mo8282a(str10)) != null) {
                                str5 = m15712r(mo8282a);
                                if (!AbstractC7049p.m12354c1(str5)) {
                                    if (str5 == null) {
                                        break;
                                    }
                                }
                            }
                            str5 = null;
                            if (str5 == null) {
                            }
                        }
                        String str11 = str5 == null ? "" : str5;
                        String m8267c0 = (c5060l2 == null || (m9658U = AbstractC5852a.m9658U(".card-row-author,.card-item-author,[class*=item-author],a[href*=/en/author/]", c5060l2)) == null) ? null : m9658U.m8267c0();
                        String str12 = m8267c0 == null ? "" : m8267c0;
                        String m8448s = AbstractC5147m.m8448s(new StringBuilder("book:"), c12505z3.f52735d, c12505z3.m19787b());
                        Set entrySet = f39969c.entrySet();
                        AbstractC5444k.m9027g(entrySet, "<get-entries>(...)");
                        Iterator it2 = entrySet.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it2.next();
                            if (AbstractC5444k.m9023c(((Map.Entry) obj2).getValue(), m12363l1)) {
                                break;
                            }
                        }
                        Map.Entry entry = (Map.Entry) obj2;
                        if (entry == null || (str6 = (String) entry.getKey()) == null) {
                            str6 = "Audiobook";
                        }
                        c9132p2 = m15708h(m8448s, str9, "AUDIOBOOK", str12, str11, c12505z3.f52740i, str6, 0, 0, null, 896);
                        if (c9132p2 == null) {
                            arrayList.add(c9132p2);
                        }
                        size2 = i9;
                        str8 = str4;
                    }
                }
            }
            i9 = size2;
            str4 = str8;
            c9132p2 = null;
            if (c9132p2 == null) {
            }
            size2 = i9;
            str8 = str4;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size3 = arrayList.size();
        int i13 = 0;
        while (i13 < size3) {
            Object obj5 = arrayList.get(i13);
            i13++;
            if (hashSet.add(Integer.valueOf(((C9132P2) obj5).f38350a))) {
                arrayList2.add(obj5);
            }
        }
        C5682e m9657T3 = AbstractC5852a.m9657T("a[href]", m9043a);
        AbstractC5444k.m9027g(m9657T3, "select(...)");
        ArrayList arrayList3 = new ArrayList();
        int size4 = m9657T3.size();
        int i14 = 0;
        while (i14 < size4) {
            Object obj6 = m9657T3.get(i14);
            i14++;
            String mo8282a3 = ((C5060l) obj6).mo8282a("href");
            AbstractC5444k.m9027g(mo8282a3, "absUrl(...)");
            try {
                c12504y = new C12504y();
                c12505z = null;
            } catch (IllegalArgumentException unused2) {
                c12505z = null;
            }
            try {
                c12504y.m19782i(null, mo8282a3);
                c12505z2 = c12504y.m19777d();
            } catch (IllegalArgumentException unused3) {
                c12505z2 = c12505z;
                if (c12505z2 != null) {
                }
                obj = c12505z;
                if (obj != null) {
                }
            }
            if (c12505z2 != null) {
                if (!AbstractC5444k.m9023c(c12505z2.f52735d, str7)) {
                    c12505z2 = c12505z;
                }
                if (c12505z2 != null) {
                    if (z8) {
                        if (!c12505z2.m19787b().equals(m19777d.m19787b()) || !AbstractC5444k.m9023c(c12505z2.m19793h("q"), m19777d.m19793h("q"))) {
                            c12505z2 = c12505z;
                        }
                        obj = (c12505z2 == null || (m19793h = c12505z2.m19793h("page")) == null) ? c12505z : AbstractC7056w.m12394L0(m19793h);
                    } else {
                        Pattern compile = Pattern.compile("/page/(\\d+)/?$");
                        AbstractC5444k.m9027g(compile, "compile(...)");
                        String m19787b = c12505z2.m19787b();
                        Matcher matcher = compile.matcher(m19787b);
                        AbstractC5444k.m9027g(matcher, "matcher(...)");
                        C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, m19787b);
                        if (m6403k != null && (str3 = (String) ((C1127I) m6403k.m12317a()).get(1)) != null) {
                            obj = AbstractC7056w.m12394L0(str3);
                        }
                        obj = c12505z;
                    }
                    if (obj != null) {
                        arrayList3.add(obj);
                    }
                }
            }
            obj = c12505z;
            if (obj != null) {
            }
        }
        Integer num = (Integer) AbstractC1147p.m2309U0(arrayList3);
        int intValue = num != null ? num.intValue() : i8;
        boolean z10 = intValue > i8;
        Integer valueOf = (i8 == 1 && z10 && !arrayList2.isEmpty()) ? Integer.valueOf((arrayList2.size() * (intValue - 1)) + 1) : (i8 != 1 || z10) ? null : Integer.valueOf(arrayList2.size());
        return new C9190V7(arrayList2, i8, z10, valueOf, valueOf != null && z10);
    }

    /* renamed from: q */
    public static Object m15711q(C9466z1 c9466z1, String str, JSONObject jSONObject, AbstractC3097c abstractC3097c, int i8) {
        String str2 = (i8 & 2) != 0 ? "FrogMode/1.0 (Android)" : "FrogMode/1.0 (+https://frogmode.finalant8.chatgpt.site)";
        if ((i8 & 4) != 0) {
            jSONObject = null;
        }
        c9466z1.getClass();
        return AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9430v1(str, str2, jSONObject, null), abstractC3097c);
    }

    /* renamed from: r */
    public static String m15712r(String str) {
        C12505z c12505z;
        String str2 = null;
        try {
            C12504y c12504y = new C12504y();
            c12504y.m19782i(null, str);
            c12505z = c12504y.m19777d();
        } catch (IllegalArgumentException unused) {
            c12505z = null;
        }
        if (c12505z != null) {
            if (!c12505z.f52741j || c12505z.f52733b.length() != 0 || c12505z.f52734c.length() != 0) {
                c12505z = null;
            }
            if (c12505z != null) {
                str2 = c12505z.f52740i;
            }
        }
        return str2 == null ? "" : str2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15713c(int i8, AbstractC3097c abstractC3097c, String str, String str2) {
        C9210Y0 c9210y0;
        int i9;
        C12505z m19777d;
        C9466z1 c9466z1;
        String str3;
        C6433e it;
        int size;
        int i10;
        Integer num;
        boolean z8;
        C12505z c12505z;
        JSONArray jSONArray;
        String str4;
        String str5;
        C6433e c6433e;
        Object obj;
        Object obj2;
        String str6;
        String m12377z1;
        String m12374w1;
        JSONArray optJSONArray;
        int i11 = i8;
        if (abstractC3097c instanceof C9210Y0) {
            c9210y0 = (C9210Y0) abstractC3097c;
            int i12 = c9210y0.f38821u;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                c9210y0.f38821u = i12 - Integer.MIN_VALUE;
                Object obj3 = c9210y0.f38819s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i9 = c9210y0.f38821u;
                LinkedHashMap linkedHashMap = f39969c;
                C12505z c12505z2 = null;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj3);
                    String str7 = (String) AbstractC1125G.m2222a0(str2, linkedHashMap);
                    String m8427F = AbstractC5147m.m8427F("https://", str7);
                    if (AbstractC5444k.m9023c(str7, "audioaz.com")) {
                        String str8 = m8427F + (AbstractC7049p.m12354c1(str) ? "/en/browse" : "/en/search");
                        AbstractC5444k.m9028h(str8, "<this>");
                        C12504y c12504y = new C12504y();
                        c12504y.m19782i(null, str8);
                        C12504y m19791f = c12504y.m19777d().m19791f();
                        if (!AbstractC7049p.m12354c1(str)) {
                            m19791f.m19776c("q", str);
                        }
                        if (i11 > 1) {
                            m19791f.m19776c("page", String.valueOf(i11));
                        }
                        m19777d = m19791f.m19777d();
                        c9210y0.f38816p = m19777d;
                        c9210y0.f38817q = this;
                        c9210y0.f38818r = i11;
                        c9210y0.f38821u = 2;
                        obj3 = m15721s(m19777d.f52740i, c9210y0);
                        if (obj3 != enumC2975a) {
                            c9466z1 = this;
                            String str9 = m19777d.f52740i;
                            c9466z1.getClass();
                            return m15710n((String) obj3, i11, str9);
                        }
                    } else {
                        String str10 = m8427F + "/wp-json/wp/v2/posts";
                        AbstractC5444k.m9028h(str10, "<this>");
                        C12504y c12504y2 = new C12504y();
                        c12504y2.m19782i(null, str10);
                        C12504y m19791f2 = c12504y2.m19777d().m19791f();
                        m19791f2.m19776c("per_page", "30");
                        m19791f2.m19776c("page", String.valueOf(i11));
                        m19791f2.m19776c("_embed", "wp:featuredmedia");
                        m19791f2.m19776c("_fields", "link,title,featured_media,_links,_embedded");
                        if (!AbstractC7049p.m12354c1(str)) {
                            m19791f2.m19776c("search", str);
                        }
                        C12505z m19777d2 = m19791f2.m19777d();
                        c9210y0.f38816p = str2;
                        c9210y0.f38818r = i11;
                        c9210y0.f38821u = 1;
                        obj3 = m15711q(this, m19777d2.f52740i, null, c9210y0, 6);
                        if (obj3 != enumC2975a) {
                            str3 = str2;
                            int i13 = i11;
                            C9192W0 c9192w0 = (C9192W0) obj3;
                            JSONArray jSONArray2 = new JSONArray(c9192w0.f38713a);
                            AbstractC5444k.m9028h(str3, "source");
                            String str11 = (String) AbstractC1125G.m2222a0(str3, linkedHashMap);
                            C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray2.length());
                            ArrayList arrayList = new ArrayList();
                            it = m6345m0.iterator();
                            while (it.f25940o) {
                            }
                            JSONArray jSONArray3 = jSONArray2;
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList2 = new ArrayList();
                            size = arrayList.size();
                            i10 = 0;
                            while (i10 < size) {
                            }
                            num = c9192w0.f38715c;
                            if (num == null) {
                            }
                            return new C9190V7(arrayList2, i13, z8, c9192w0.f38714b, 16);
                        }
                    }
                    return enumC2975a;
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i11 = c9210y0.f38818r;
                    c9466z1 = c9210y0.f38817q;
                    m19777d = (C12505z) c9210y0.f38816p;
                    AbstractC4759u.m7881Y(obj3);
                    String str92 = m19777d.f52740i;
                    c9466z1.getClass();
                    return m15710n((String) obj3, i11, str92);
                }
                i11 = c9210y0.f38818r;
                str3 = (String) c9210y0.f38816p;
                AbstractC4759u.m7881Y(obj3);
                int i132 = i11;
                C9192W0 c9192w02 = (C9192W0) obj3;
                JSONArray jSONArray22 = new JSONArray(c9192w02.f38713a);
                AbstractC5444k.m9028h(str3, "source");
                String str112 = (String) AbstractC1125G.m2222a0(str3, linkedHashMap);
                C6434f m6345m02 = AbstractC3487a.m6345m0(0, jSONArray22.length());
                ArrayList arrayList3 = new ArrayList();
                it = m6345m02.iterator();
                while (it.f25940o) {
                    JSONObject optJSONObject = jSONArray22.optJSONObject(it.mo2221a());
                    if (optJSONObject == null) {
                        jSONArray = jSONArray22;
                        str4 = str3;
                        str5 = str112;
                        c6433e = it;
                        obj = c12505z2;
                    } else {
                        String optString = optJSONObject.optString("link");
                        AbstractC5444k.m9027g(optString, "optString(...)");
                        String m15712r = m15712r(optString);
                        try {
                            C12504y c12504y3 = new C12504y();
                            c12504y3.m19782i(c12505z2, m15712r);
                            c12505z = c12504y3.m19777d();
                        } catch (IllegalArgumentException unused) {
                            c12505z = c12505z2;
                        }
                        if (c12505z != null) {
                            if (!AbstractC7049p.m12363l1(c12505z.f52735d, "www.").equals(str112)) {
                                c12505z = c12505z2;
                            }
                            if (c12505z != null) {
                                JSONObject optJSONObject2 = optJSONObject.optJSONObject("title");
                                Object optString2 = optJSONObject2 != null ? optJSONObject2.optString("rendered") : c12505z2;
                                String str12 = optString2;
                                if (optString2 == null) {
                                    str12 = "";
                                }
                                String m8267c0 = AbstractC4587d.m7633K(str12).m8267c0();
                                AbstractC5444k.m9027g(m8267c0, "text(...)");
                                Pattern compile = Pattern.compile("(?i)^(?:\\[(?:listen|download)]\\s*)+");
                                AbstractC5444k.m9027g(compile, "compile(...)");
                                String replaceAll = compile.matcher(m8267c0).replaceAll("");
                                AbstractC5444k.m9027g(replaceAll, "replaceAll(...)");
                                String obj4 = AbstractC7049p.m12333E1(replaceAll).toString();
                                if (obj4.length() == 0) {
                                    jSONArray = jSONArray22;
                                    str4 = str3;
                                    str5 = str112;
                                    c6433e = it;
                                    obj = null;
                                } else {
                                    jSONArray = jSONArray22;
                                    C6901l c6901l = new C6901l(C7047n.m12321c(new C7047n("(?i)\\s+(?:[–—-]\\s+)?by\\s+"), obj4));
                                    Object obj5 = null;
                                    while (true) {
                                        obj2 = obj5;
                                        if (!c6901l.hasNext()) {
                                            break;
                                        }
                                        Object next = c6901l.next();
                                        String str13 = str112;
                                        C6433e c6433e2 = it;
                                        String substring = obj4.substring(0, ((C7045l) next).m12318b().f25935m);
                                        AbstractC5444k.m9027g(substring, "substring(...)");
                                        obj5 = AbstractC7049p.m12340O0(substring, "audiobook", true) ? next : obj2;
                                        str112 = str13;
                                        it = c6433e2;
                                    }
                                    str5 = str112;
                                    c6433e = it;
                                    C7045l c7045l = (C7045l) obj2;
                                    boolean z9 = c7045l == null && !str3.equals("Audiozaic") && AbstractC7049p.m12340O0(obj4, " – ", false);
                                    if (c7045l != null) {
                                        str4 = str3;
                                        m12377z1 = obj4.substring(c7045l.m12318b().f25936n + 1);
                                        AbstractC5444k.m9027g(m12377z1, "substring(...)");
                                    } else {
                                        str4 = str3;
                                        if (z9) {
                                            m12377z1 = AbstractC7049p.m12377z1(obj4, " – ", obj4);
                                        } else {
                                            str6 = "";
                                            if (c7045l == null) {
                                                m12374w1 = obj4.substring(0, c7045l.m12318b().f25935m);
                                                AbstractC5444k.m9027g(m12374w1, "substring(...)");
                                            } else {
                                                m12374w1 = z9 ? AbstractC7049p.m12374w1(obj4, " – ", obj4) : obj4;
                                            }
                                            Pattern compile2 = Pattern.compile("(?i)\\s+audiobook(?:\\s+(?:free|online))?(?=$|[”\":(]|\\s+\\()");
                                            AbstractC5444k.m9027g(compile2, "compile(...)");
                                            String replaceAll2 = compile2.matcher(m12374w1).replaceAll("");
                                            AbstractC5444k.m9027g(replaceAll2, "replaceAll(...)");
                                            Pattern compile3 = Pattern.compile("^[“\"]([^”\"]+)[”\"]");
                                            AbstractC5444k.m9027g(compile3, "compile(...)");
                                            String replaceAll3 = compile3.matcher(replaceAll2).replaceAll("$1");
                                            AbstractC5444k.m9027g(replaceAll3, "replaceAll(...)");
                                            String obj6 = AbstractC7049p.m12333E1(replaceAll3).toString();
                                            String str14 = !AbstractC7049p.m12354c1(obj6) ? obj4 : obj6;
                                            JSONObject optJSONObject3 = optJSONObject.optJSONObject("_embedded");
                                            JSONObject optJSONObject4 = (optJSONObject3 != null || (optJSONArray = optJSONObject3.optJSONArray("wp:featuredmedia")) == null) ? null : optJSONArray.optJSONObject(0);
                                            String optString3 = optJSONObject4 == null ? optJSONObject4.optString("source_url") : null;
                                            obj = m15708h(AbstractC5147m.m8448s(new StringBuilder("book:"), c12505z.f52735d, c12505z.m19787b()), str14, "AUDIOBOOK", str6, m15712r(optString3 != null ? optString3 : ""), c12505z.f52740i, str4, 0, 0, null, 896);
                                            if (obj == null) {
                                                arrayList3.add(obj);
                                            }
                                            jSONArray22 = jSONArray;
                                            str3 = str4;
                                            str112 = str5;
                                            it = c6433e;
                                            c12505z2 = null;
                                        }
                                    }
                                    str6 = m12377z1;
                                    if (c7045l == null) {
                                    }
                                    Pattern compile22 = Pattern.compile("(?i)\\s+audiobook(?:\\s+(?:free|online))?(?=$|[”\":(]|\\s+\\()");
                                    AbstractC5444k.m9027g(compile22, "compile(...)");
                                    String replaceAll22 = compile22.matcher(m12374w1).replaceAll("");
                                    AbstractC5444k.m9027g(replaceAll22, "replaceAll(...)");
                                    Pattern compile32 = Pattern.compile("^[“\"]([^”\"]+)[”\"]");
                                    AbstractC5444k.m9027g(compile32, "compile(...)");
                                    String replaceAll32 = compile32.matcher(replaceAll22).replaceAll("$1");
                                    AbstractC5444k.m9027g(replaceAll32, "replaceAll(...)");
                                    String obj62 = AbstractC7049p.m12333E1(replaceAll32).toString();
                                    if (!AbstractC7049p.m12354c1(obj62)) {
                                    }
                                    JSONObject optJSONObject32 = optJSONObject.optJSONObject("_embedded");
                                    if (optJSONObject32 != null) {
                                    }
                                    if (optJSONObject4 == null) {
                                    }
                                    obj = m15708h(AbstractC5147m.m8448s(new StringBuilder("book:"), c12505z.f52735d, c12505z.m19787b()), str14, "AUDIOBOOK", str6, m15712r(optString3 != null ? optString3 : ""), c12505z.f52740i, str4, 0, 0, null, 896);
                                    if (obj == null) {
                                    }
                                    jSONArray22 = jSONArray;
                                    str3 = str4;
                                    str112 = str5;
                                    it = c6433e;
                                    c12505z2 = null;
                                }
                            }
                        }
                        jSONArray = jSONArray22;
                        str4 = str3;
                        str5 = str112;
                        c6433e = it;
                        obj = null;
                        if (obj == null) {
                        }
                        jSONArray22 = jSONArray;
                        str3 = str4;
                        str112 = str5;
                        it = c6433e;
                        c12505z2 = null;
                    }
                    if (obj == null) {
                    }
                    jSONArray22 = jSONArray;
                    str3 = str4;
                    str112 = str5;
                    it = c6433e;
                    c12505z2 = null;
                }
                JSONArray jSONArray32 = jSONArray22;
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList22 = new ArrayList();
                size = arrayList3.size();
                i10 = 0;
                while (i10 < size) {
                    Object obj7 = arrayList3.get(i10);
                    i10++;
                    if (hashSet2.add(Integer.valueOf(((C9132P2) obj7).f38350a))) {
                        arrayList22.add(obj7);
                    }
                }
                num = c9192w02.f38715c;
                if (num == null) {
                    z8 = i132 < num.intValue();
                } else {
                    z8 = jSONArray32.length() == 30;
                }
                return new C9190V7(arrayList22, i132, z8, c9192w02.f38714b, 16);
            }
        }
        c9210y0 = new C9210Y0(this, abstractC3097c);
        Object obj32 = c9210y0.f38819s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i9 = c9210y0.f38821u;
        LinkedHashMap linkedHashMap2 = f39969c;
        C12505z c12505z22 = null;
        if (i9 != 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0033  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15714g(EnumC9062H4 enumC9062H4, String str, String str2, int i8, AbstractC3097c abstractC3097c) {
        C9219Z0 c9219z0;
        int i9;
        C9201X0 c9201x0;
        long j8;
        C9190V7 c9190v7;
        if (abstractC3097c instanceof C9219Z0) {
            c9219z0 = (C9219Z0) abstractC3097c;
            int i10 = c9219z0.f38864t;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c9219z0.f38864t = i10 - Integer.MIN_VALUE;
                Object obj = c9219z0.f38862r;
                Object obj2 = EnumC2975a.f10724m;
                i9 = c9219z0.f38864t;
                C10835o c10835o = f39973g;
                if (i9 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C9201X0 c9201x02 = new C9201X0(i8, AbstractC7049p.m12333E1(str).toString(), str2, enumC9062H4);
                    long nanoTime = System.nanoTime();
                    C0911j c0911j = (C0911j) c10835o.m17402b(c9201x02);
                    if (c0911j != null) {
                        C0911j c0911j2 = nanoTime - ((Number) c0911j.f3268m).longValue() < TimeUnit.MINUTES.toNanos(5L) ? c0911j : null;
                        if (c0911j2 != null) {
                            return c0911j2.f3269n;
                        }
                    }
                    if (enumC9062H4 == EnumC9062H4.f37944y) {
                        c9219z0.f38860p = c9201x02;
                        c9219z0.f38861q = nanoTime;
                        c9219z0.f38864t = 1;
                        Object m15713c = m15713c(i8, c9219z0, str, str2);
                        if (m15713c != obj2) {
                            c9201x0 = c9201x02;
                            obj = m15713c;
                            j8 = nanoTime;
                            c9190v7 = (C9190V7) obj;
                        }
                    } else if (AbstractC7056w.m12391I0(str2, "ytmusic:", false)) {
                        C9390q6 c9390q6 = C9390q6.f39626a;
                        String m12363l1 = AbstractC7049p.m12363l1(str2, "ytmusic:");
                        c9219z0.f38860p = c9201x02;
                        c9219z0.f38861q = nanoTime;
                        c9219z0.f38864t = 2;
                        Object m15616k = c9390q6.m15616k(i8, c9219z0, str, m12363l1);
                        if (m15616k != obj2) {
                            c9201x0 = c9201x02;
                            obj = m15616k;
                            j8 = nanoTime;
                            c9190v7 = (C9190V7) obj;
                        }
                    } else if (AbstractC7056w.m12391I0(str2, "deezer:", false)) {
                        C9314i6 c9314i6 = C9314i6.f39245a;
                        String m12363l12 = AbstractC7049p.m12363l1(str2, "deezer:");
                        c9219z0.f38860p = c9201x02;
                        c9219z0.f38861q = nanoTime;
                        c9219z0.f38864t = 3;
                        Object m15534j = c9314i6.m15534j(i8, c9219z0, str, m12363l12);
                        if (m15534j != obj2) {
                            c9201x0 = c9201x02;
                            obj = m15534j;
                            j8 = nanoTime;
                            c9190v7 = (C9190V7) obj;
                        }
                    } else if (str2.equals("Recordings")) {
                        c9219z0.f38860p = c9201x02;
                        c9219z0.f38861q = nanoTime;
                        c9219z0.f38864t = 4;
                        Object m15720p = m15720p(str, c9219z0);
                        if (m15720p != obj2) {
                            c9201x0 = c9201x02;
                            obj = m15720p;
                            j8 = nanoTime;
                            c9190v7 = (C9190V7) obj;
                        }
                    } else {
                        C9042F2 c9042f2 = C9042F2.f37831a;
                        c9219z0.f38860p = c9201x02;
                        c9219z0.f38861q = nanoTime;
                        c9219z0.f38864t = 5;
                        Object m15159g = c9042f2.m15159g(i8, c9219z0, str, str2);
                        if (m15159g != obj2) {
                            c9201x0 = c9201x02;
                            obj = m15159g;
                            j8 = nanoTime;
                            c9190v7 = (C9190V7) obj;
                        }
                    }
                    return obj2;
                }
                if (i9 == 1) {
                    j8 = c9219z0.f38861q;
                    c9201x0 = c9219z0.f38860p;
                    AbstractC4759u.m7881Y(obj);
                    c9190v7 = (C9190V7) obj;
                } else if (i9 == 2) {
                    j8 = c9219z0.f38861q;
                    c9201x0 = c9219z0.f38860p;
                    AbstractC4759u.m7881Y(obj);
                    c9190v7 = (C9190V7) obj;
                } else if (i9 == 3) {
                    j8 = c9219z0.f38861q;
                    c9201x0 = c9219z0.f38860p;
                    AbstractC4759u.m7881Y(obj);
                    c9190v7 = (C9190V7) obj;
                } else if (i9 == 4) {
                    j8 = c9219z0.f38861q;
                    c9201x0 = c9219z0.f38860p;
                    AbstractC4759u.m7881Y(obj);
                    c9190v7 = (C9190V7) obj;
                } else {
                    if (i9 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j8 = c9219z0.f38861q;
                    c9201x0 = c9219z0.f38860p;
                    AbstractC4759u.m7881Y(obj);
                    c9190v7 = (C9190V7) obj;
                }
                c10835o.m17403c(c9201x0, new C0911j(new Long(j8), c9190v7));
                return c9190v7;
            }
        }
        c9219z0 = new C9219Z0(this, abstractC3097c);
        Object obj3 = c9219z0.f38862r;
        Object obj22 = EnumC2975a.f10724m;
        i9 = c9219z0.f38864t;
        C10835o c10835o2 = f39973g;
        if (i9 != 0) {
        }
        c10835o2.m17403c(c9201x0, new C0911j(new Long(j8), c9190v7));
        return c9190v7;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15715i(C9321j3 c9321j3, long j8, AbstractC3097c abstractC3097c) {
        C9349m1 c9349m1;
        int i8;
        Object obj;
        C9005B1 c9005b1;
        long j9;
        C6433e it;
        int size;
        int i9;
        C6434f m12318b;
        C9321j3 c9321j32 = c9321j3;
        int i10 = 1;
        if (abstractC3097c instanceof C9349m1) {
            c9349m1 = (C9349m1) abstractC3097c;
            int i11 = c9349m1.f39389u;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9349m1.f39389u = i11 - Integer.MIN_VALUE;
                Object obj2 = c9349m1.f39387s;
                Object obj3 = EnumC2975a.f10724m;
                i8 = c9349m1.f39389u;
                Object obj4 = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    C12504y c12504y = new C12504y();
                    c12504y.m19782i(null, "https://lrclib.net/api/search");
                    C12504y m19791f = c12504y.m19777d().m19791f();
                    m19791f.m19776c("artist_name", c9321j32.f39271b);
                    m19791f.m19776c("track_name", c9321j32.f39270a);
                    C12505z m19777d = m19791f.m19777d();
                    C9005B1 c9005b12 = C9472z7.f39993d;
                    c9349m1.f39384p = c9321j32;
                    c9349m1.f39385q = c9005b12;
                    c9349m1.f39386r = j8;
                    c9349m1.f39389u = 1;
                    Object m15721s = m15721s(m19777d.f52740i, c9349m1);
                    if (m15721s == obj3) {
                        return obj3;
                    }
                    obj = m15721s;
                    c9005b1 = c9005b12;
                    j9 = j8;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j9 = c9349m1.f39386r;
                    C9005B1 c9005b13 = c9349m1.f39385q;
                    C9321j3 c9321j33 = c9349m1.f39384p;
                    AbstractC4759u.m7881Y(obj2);
                    c9005b1 = c9005b13;
                    c9321j32 = c9321j33;
                    obj = obj2;
                }
                JSONArray jSONArray = new JSONArray((String) obj);
                c9005b1.getClass();
                AbstractC5444k.m9028h(c9321j32, "track");
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, jSONArray.length());
                ArrayList arrayList = new ArrayList();
                it = m6345m0.iterator();
                while (it.f25940o) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(it.mo2221a());
                    if (optJSONObject != null) {
                        arrayList.add(optJSONObject);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                size = arrayList.size();
                i9 = 0;
                while (i9 < size) {
                    Object obj5 = arrayList.get(i9);
                    i9++;
                    JSONObject jSONObject = (JSONObject) obj5;
                    C9042F2 c9042f2 = C9042F2.f37831a;
                    String optString = jSONObject.optString("trackName");
                    AbstractC5444k.m9027g(optString, "optString(...)");
                    String optString2 = jSONObject.optString("artistName");
                    AbstractC5444k.m9027g(optString2, "optString(...)");
                    if (C9042F2.m15153p(optString, optString2, c9321j32.f39270a, c9321j32.f39271b)) {
                        arrayList2.add(obj5);
                    }
                }
                for (JSONObject jSONObject2 : AbstractC1147p.m2324j1(arrayList2, new C9454x7(new C3328T2(i10, j9), j9))) {
                    String m15100f = C9005B1.m15100f(jSONObject2, "syncedLyrics");
                    AbstractC5444k.m9028h(m15100f, "value");
                    C1326d m7859A = AbstractC4759u.m7859A();
                    Iterator it2 = AbstractC7049p.m12358g1(m15100f).iterator();
                    while (true) {
                        C7042i c7042i = (C7042i) it2;
                        if (!c7042i.hasNext()) {
                            break;
                        }
                        String str = (String) c7042i.next();
                        List<C7045l> m12199B0 = AbstractC6904o.m12199B0(C7047n.m12321c(C9472z7.f39994e, str));
                        C7045l c7045l = (C7045l) AbstractC1147p.m2308T0(m12199B0);
                        if (c7045l == null || (m12318b = c7045l.m12318b()) == null) {
                            it2 = it2;
                            obj4 = obj4;
                        } else {
                            String substring = str.substring(m12318b.f25936n + 1);
                            AbstractC5444k.m9027g(substring, "substring(...)");
                            String obj6 = AbstractC7049p.m12333E1(substring).toString();
                            for (C7045l c7045l2 : m12199B0) {
                                c7045l2.getClass();
                                m7859A.add(new C9388q4(Long.parseLong(AbstractC7049p.m12360i1((String) ((C1127I) c7045l2.m12317a()).get(3))) + (Long.parseLong((String) ((C1127I) c7045l2.m12317a()).get(2)) * 1000) + (Long.parseLong((String) ((C1127I) c7045l2.m12317a()).get(1)) * 60000), obj6));
                                it2 = it2;
                                obj4 = obj4;
                            }
                        }
                    }
                    Object obj7 = obj4;
                    C1326d m7898t = AbstractC4759u.m7898t(m7859A);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ListIterator listIterator = m7898t.listIterator(0);
                    while (true) {
                        C1325c c1325c = (C1325c) listIterator;
                        if (!c1325c.hasNext()) {
                            break;
                        }
                        Object next = c1325c.next();
                        Long valueOf = Long.valueOf(((C9388q4) next).f39621a);
                        Object obj8 = linkedHashMap.get(valueOf);
                        if (obj8 == null) {
                            obj8 = new ArrayList();
                            linkedHashMap.put(valueOf, obj8);
                        }
                        ((List) obj8).add(next);
                    }
                    TreeMap treeMap = new TreeMap(linkedHashMap);
                    ArrayList arrayList3 = new ArrayList(treeMap.size());
                    for (Map.Entry entry : treeMap.entrySet()) {
                        Long l8 = (Long) entry.getKey();
                        List list = (List) entry.getValue();
                        AbstractC5444k.m9025e(l8);
                        long longValue = l8.longValue();
                        AbstractC5444k.m9025e(list);
                        List list2 = list;
                        ArrayList arrayList4 = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            arrayList4.add(((C9388q4) it3.next()).f39622b);
                        }
                        ArrayList arrayList5 = new ArrayList();
                        int size2 = arrayList4.size();
                        int i12 = 0;
                        while (i12 < size2) {
                            Object obj9 = arrayList4.get(i12);
                            i12++;
                            if (((String) obj9).length() > 0) {
                                arrayList5.add(obj9);
                            }
                        }
                        arrayList3.add(new C9388q4(longValue, AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(arrayList5), "\n", null, null, 0, null, null, 62)));
                    }
                    List list3 = C9005B1.m15099e(j9, jSONObject2) ? arrayList3 : C1157z.f3959m;
                    String m15100f2 = C9005B1.m15100f(jSONObject2, "plainLyrics");
                    if (AbstractC7049p.m12354c1(m15100f2)) {
                        m15100f2 = AbstractC1147p.m2306R0(arrayList3, "\n", null, null, 0, null, C9463y7.f39957t, 30);
                    }
                    boolean optBoolean = jSONObject2.optBoolean("instrumental");
                    if (!list3.isEmpty() || m15100f2.length() > 0 || optBoolean) {
                        return new C9472z7(m15100f2, list3, optBoolean);
                    }
                    obj4 = obj7;
                }
                return obj4;
            }
        }
        c9349m1 = new C9349m1(this, abstractC3097c);
        Object obj22 = c9349m1.f39387s;
        Object obj32 = EnumC2975a.f10724m;
        i8 = c9349m1.f39389u;
        Object obj42 = null;
        if (i8 != 0) {
        }
        JSONArray jSONArray2 = new JSONArray((String) obj);
        c9005b1.getClass();
        AbstractC5444k.m9028h(c9321j32, "track");
        C6434f m6345m02 = AbstractC3487a.m6345m0(0, jSONArray2.length());
        ArrayList arrayList6 = new ArrayList();
        it = m6345m02.iterator();
        while (it.f25940o) {
        }
        ArrayList arrayList22 = new ArrayList();
        size = arrayList6.size();
        i9 = 0;
        while (i9 < size) {
        }
        while (r1.hasNext()) {
        }
        return obj42;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x017a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15716j(C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9358n1 c9358n1;
        int i8;
        Object obj;
        long j8;
        C9466z1 c9466z1;
        JSONArray m15709m;
        C9321j3 c9321j3;
        C9132P2 c9132p22 = c9132p2;
        if (abstractC3097c instanceof C9358n1) {
            c9358n1 = (C9358n1) abstractC3097c;
            int i9 = c9358n1.f39462u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9358n1.f39462u = i9 - Integer.MIN_VALUE;
                Object obj2 = c9358n1.f39460s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9358n1.f39462u;
                C10835o c10835o = f39974h;
                C9321j3 c9321j32 = null;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    C0911j c0911j = (C0911j) c10835o.m17402b(c9132p22.f38366q);
                    if (c0911j != null) {
                        if (elapsedRealtime - ((Number) c0911j.f3268m).longValue() >= 900000) {
                            c0911j = null;
                        }
                        if (c0911j != null) {
                            return c0911j.f3269n;
                        }
                    }
                    String str = c9132p22.f38366q;
                    AbstractC5444k.m9028h(str, "<this>");
                    C12504y c12504y = new C12504y();
                    c12504y.m19782i(null, str);
                    if (!AbstractC5444k.m9023c(c12504y.m19777d().f52735d, "audioaz.com")) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    c9358n1.f39457p = c9132p22;
                    c9358n1.f39458q = this;
                    c9358n1.f39459r = elapsedRealtime;
                    c9358n1.f39462u = 1;
                    Object m15721s = m15721s(str, c9358n1);
                    if (m15721s == enumC2975a) {
                        return enumC2975a;
                    }
                    obj = m15721s;
                    j8 = elapsedRealtime;
                    c9466z1 = this;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    j8 = c9358n1.f39459r;
                    C9466z1 c9466z12 = c9358n1.f39458q;
                    C9132P2 c9132p23 = c9358n1.f39457p;
                    AbstractC4759u.m7881Y(obj2);
                    c9466z1 = c9466z12;
                    c9132p22 = c9132p23;
                    obj = obj2;
                }
                C5056h m9043a = C5470F.m9043a((String) obj, c9132p22.f38366q);
                AbstractC5444k.m9027g(m9043a, "parse(...)");
                c9466z1.getClass();
                m15709m = m15709m(m9043a);
                if (m15709m != null) {
                    return C1157z.f3959m;
                }
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, m15709m.length());
                ArrayList arrayList = new ArrayList();
                C6433e it = m6345m0.iterator();
                while (it.f25940o) {
                    JSONObject optJSONObject = m15709m.optJSONObject(it.mo2221a());
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("audio_url");
                        AbstractC5444k.m9027g(optString, "optString(...)");
                        String m15712r = m15712r(optString);
                        if (m15712r.length() != 0) {
                            List m2345h0 = AbstractC1148q.m2345h0(optJSONObject.optString("attribution"), optJSONObject.optString("license"), optJSONObject.optString("license_url"), optJSONObject.optString("source_page"));
                            ArrayList arrayList2 = new ArrayList();
                            for (Object obj3 : m2345h0) {
                                String str2 = (String) obj3;
                                AbstractC5444k.m9025e(str2);
                                if (!AbstractC7049p.m12354c1(str2) && !str2.equals("null")) {
                                    arrayList2.add(obj3);
                                }
                            }
                            String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(arrayList2), "\n", null, null, 0, null, null, 62);
                            String string = optJSONObject.getString("title");
                            AbstractC5444k.m9027g(string, "getString(...)");
                            String optString2 = optJSONObject.optString("artist");
                            AbstractC5444k.m9027g(optString2, "optString(...)");
                            c9321j3 = new C9321j3(string, optString2, m15712r, null, m2306R0, null, null, null, 232);
                            if (c9321j3 == null) {
                                arrayList.add(c9321j3);
                            }
                            c9321j32 = null;
                        }
                    }
                    c9321j3 = c9321j32;
                    if (c9321j3 == null) {
                    }
                    c9321j32 = null;
                }
                if (!arrayList.isEmpty()) {
                    c10835o.m17403c(c9132p22.f38366q, new C0911j(new Long(j8), arrayList));
                }
                return arrayList;
            }
        }
        c9358n1 = new C9358n1(this, abstractC3097c);
        Object obj22 = c9358n1.f39460s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9358n1.f39462u;
        C10835o c10835o2 = f39974h;
        C9321j3 c9321j322 = null;
        if (i8 != 0) {
        }
        C5056h m9043a2 = C5470F.m9043a((String) obj, c9132p22.f38366q);
        AbstractC5444k.m9027g(m9043a2, "parse(...)");
        c9466z1.getClass();
        m15709m = m15709m(m9043a2);
        if (m15709m != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable m15717k(AbstractC3097c abstractC3097c) {
        C9367o1 c9367o1;
        int i8;
        String str;
        int size;
        int i9;
        int i10;
        int size2;
        String m8267c0;
        if (abstractC3097c instanceof C9367o1) {
            c9367o1 = (C9367o1) abstractC3097c;
            int i11 = c9367o1.f39514s;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                c9367o1.f39514s = i11 - Integer.MIN_VALUE;
                Object obj = c9367o1.f39512q;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9367o1.f39514s;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9367o1.f39511p = "https://audioaz.com/en/relax";
                    c9367o1.f39514s = 1;
                    Object m15721s = m15721s("https://audioaz.com/en/relax", c9367o1);
                    if (m15721s == enumC2975a) {
                        return enumC2975a;
                    }
                    str = "https://audioaz.com/en/relax";
                    obj = m15721s;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c9367o1.f39511p;
                    AbstractC4759u.m7881Y(obj);
                }
                C5056h m9043a = C5470F.m9043a((String) obj, str);
                AbstractC5444k.m9027g(m9043a, "parse(...)");
                C5682e m9657T = AbstractC5852a.m9657T("a[href^=/en/relax/]", m9043a);
                AbstractC5444k.m9027g(m9657T, "select(...)");
                ArrayList arrayList = new ArrayList();
                size = m9657T.size();
                i9 = 0;
                i10 = 0;
                while (i10 < size) {
                    Object obj2 = m9657T.get(i10);
                    i10++;
                    C5060l c5060l = (C5060l) obj2;
                    c5060l.getClass();
                    C5060l m9658U = AbstractC5852a.m9658U("b", c5060l);
                    C9132P2 c9132p2 = null;
                    c9132p2 = null;
                    c9132p2 = null;
                    if (m9658U != null && (m8267c0 = m9658U.m8267c0()) != null) {
                        String str2 = !AbstractC7049p.m12354c1(m8267c0) ? m8267c0 : null;
                        if (str2 != null) {
                            String mo8282a = c5060l.mo8282a("href");
                            AbstractC5444k.m9027g(mo8282a, "absUrl(...)");
                            String concat = "audioaz-mix:".concat(mo8282a);
                            C5060l m9658U2 = AbstractC5852a.m9658U("span", c5060l);
                            String m8267c02 = m9658U2 != null ? m9658U2.m8267c0() : null;
                            if (m8267c02 == null) {
                                m8267c02 = "";
                            }
                            c9132p2 = m15708h(concat, str2, "MIX", "AudioAZ", "", mo8282a, "Recordings", 0, 0, m8267c02, 384);
                        }
                    }
                    if (c9132p2 != null) {
                        arrayList.add(c9132p2);
                    }
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList2 = new ArrayList();
                size2 = arrayList.size();
                while (i9 < size2) {
                    Object obj3 = arrayList.get(i9);
                    i9++;
                    if (AbstractC10303E.m16444H(((C9132P2) obj3).f38350a, hashSet)) {
                        arrayList2.add(obj3);
                    }
                }
                return arrayList2;
            }
        }
        c9367o1 = new C9367o1(this, abstractC3097c);
        Object obj4 = c9367o1.f39512q;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9367o1.f39514s;
        if (i8 != 0) {
        }
        C5056h m9043a2 = C5470F.m9043a((String) obj4, str);
        AbstractC5444k.m9027g(m9043a2, "parse(...)");
        C5682e m9657T2 = AbstractC5852a.m9657T("a[href^=/en/relax/]", m9043a2);
        AbstractC5444k.m9027g(m9657T2, "select(...)");
        ArrayList arrayList3 = new ArrayList();
        size = m9657T2.size();
        i9 = 0;
        i10 = 0;
        while (i10 < size) {
        }
        HashSet hashSet2 = new HashSet();
        ArrayList arrayList22 = new ArrayList();
        size2 = arrayList3.size();
        while (i9 < size2) {
        }
        return arrayList22;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15718l(String str, JSONObject jSONObject, AbstractC3097c abstractC3097c) {
        C9376p1 c9376p1;
        int i8;
        if (abstractC3097c instanceof C9376p1) {
            c9376p1 = (C9376p1) abstractC3097c;
            int i9 = c9376p1.f39564r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9376p1.f39564r = i9 - Integer.MIN_VALUE;
                Object obj = c9376p1.f39562p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9376p1.f39564r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (!AbstractC1130L.m2244W("search", "browse", "player").contains(str)) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    String m8443n = AbstractC5147m.m8443n("https://music.youtube.com/youtubei/v1/", str, "?prettyPrint=false");
                    c9376p1.f39564r = 1;
                    obj = m15711q(this, m8443n, jSONObject, c9376p1, 2);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return new JSONObject(((C9192W0) obj).f38713a);
            }
        }
        c9376p1 = new C9376p1(this, abstractC3097c);
        Object obj2 = c9376p1.f39562p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9376p1.f39564r;
        if (i8 != 0) {
        }
        return new JSONObject(((C9192W0) obj2).f38713a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15719o(String str, AbstractC3097c abstractC3097c) {
        C9394r1 c9394r1;
        int i8;
        if (abstractC3097c instanceof C9394r1) {
            c9394r1 = (C9394r1) abstractC3097c;
            int i9 = c9394r1.f39646r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9394r1.f39646r = i9 - Integer.MIN_VALUE;
                Object obj = c9394r1.f39644p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9394r1.f39646r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9394r1.f39646r = 1;
                    obj = m15711q(this, str, null, c9394r1, 4);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C9192W0) obj).f38713a;
            }
        }
        c9394r1 = new C9394r1(this, abstractC3097c);
        Object obj2 = c9394r1.f39644p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9394r1.f39646r;
        if (i8 != 0) {
        }
        return ((C9192W0) obj2).f38713a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x004b, code lost:
    
        if (r13 == r1) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15720p(String str, AbstractC3097c abstractC3097c) {
        C9403s1 c9403s1;
        int i8;
        String str2;
        Iterator it;
        List list;
        if (abstractC3097c instanceof C9403s1) {
            c9403s1 = (C9403s1) abstractC3097c;
            int i9 = c9403s1.f39708u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9403s1.f39708u = i9 - Integer.MIN_VALUE;
                Object obj = c9403s1.f39706s;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c9403s1.f39708u;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9403s1.f39703p = str;
                    c9403s1.f39708u = 1;
                    obj = m15717k(c9403s1);
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        it = c9403s1.f39705r;
                        list = c9403s1.f39704q;
                        str2 = c9403s1.f39703p;
                        AbstractC4759u.m7881Y(obj);
                        while (it.hasNext()) {
                            C9421u1 c9421u1 = new C9421u1((List) it.next(), str2, list, null);
                            c9403s1.f39703p = str2;
                            c9403s1.f39704q = list;
                            c9403s1.f39705r = it;
                            c9403s1.f39708u = 2;
                            if (AbstractC7635F.m13212D(c9421u1, c9403s1) == obj2) {
                                return obj2;
                            }
                        }
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj3 : list) {
                            if (AbstractC10303E.m16444H(((C9132P2) obj3).f38350a, hashSet)) {
                                arrayList.add(obj3);
                            }
                        }
                        return new C9190V7((List) arrayList, 1, false, new Integer(arrayList.size()), 16);
                    }
                    str = c9403s1.f39703p;
                    AbstractC4759u.m7881Y(obj);
                }
                List list2 = (List) obj;
                if (!AbstractC7049p.m12354c1(str)) {
                    return new C9190V7(list2, 1, false, new Integer(list2.size()), 16);
                }
                List list3 = list2;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : list3) {
                    if (AbstractC7049p.m12340O0(((C9132P2) obj4).f38352c, str, true)) {
                        arrayList2.add(obj4);
                    }
                }
                ArrayList m2334t1 = AbstractC1147p.m2334t1(arrayList2);
                str2 = str;
                it = AbstractC1147p.m2293E0(list3, 3).iterator();
                list = m2334t1;
                while (it.hasNext()) {
                }
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList3 = new ArrayList();
                while (r13.hasNext()) {
                }
                return new C9190V7((List) arrayList3, 1, false, new Integer(arrayList3.size()), 16);
            }
        }
        c9403s1 = new C9403s1(this, abstractC3097c);
        Object obj5 = c9403s1.f39706s;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9403s1.f39708u;
        if (i8 != 0) {
        }
        List list22 = (List) obj5;
        if (!AbstractC7049p.m12354c1(str)) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15721s(String str, AbstractC3097c abstractC3097c) {
        C9439w1 c9439w1;
        int i8;
        if (abstractC3097c instanceof C9439w1) {
            c9439w1 = (C9439w1) abstractC3097c;
            int i9 = c9439w1.f39859r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9439w1.f39859r = i9 - Integer.MIN_VALUE;
                Object obj = c9439w1.f39857p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c9439w1.f39859r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    c9439w1.f39859r = 1;
                    obj = m15711q(this, str, null, c9439w1, 6);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                return ((C9192W0) obj).f38713a;
            }
        }
        c9439w1 = new C9439w1(this, abstractC3097c);
        Object obj2 = c9439w1.f39857p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c9439w1.f39859r;
        if (i8 != 0) {
        }
        return ((C9192W0) obj2).f38713a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x02d6, code lost:
    
        if (r1 == r10) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0276, code lost:
    
        if (r7 == null) goto L111;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x02ff A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15722t(Context context, C9132P2 c9132p2, AbstractC3097c abstractC3097c) {
        C9448x1 c9448x1;
        int i8;
        String m12363l1;
        C9132P2 c9132p22;
        C9132P2 c9132p23;
        C9132P2 c9132p24;
        C9321j3 c9321j3;
        String str;
        ArrayList m15706e;
        String str2;
        String str3;
        C9466z1 c9466z1;
        if (abstractC3097c instanceof C9448x1) {
            c9448x1 = (C9448x1) abstractC3097c;
            int i9 = c9448x1.f39911u;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c9448x1.f39911u = i9 - Integer.MIN_VALUE;
                C9448x1 c9448x12 = c9448x1;
                Object obj = c9448x12.f39909s;
                Object obj2 = EnumC2975a.f10724m;
                i8 = c9448x12.f39911u;
                C1157z c1157z = C1157z.f3959m;
                Object obj3 = null;
                switch (i8) {
                    case 0:
                        AbstractC4759u.m7881Y(obj);
                        boolean m12391I0 = AbstractC7056w.m12391I0(c9132p2.f38365p, "ytmusic:track:", false);
                        String str4 = c9132p2.f38365p;
                        if (m12391I0) {
                            C9042F2 c9042f2 = C9042F2.f37831a;
                            String m12375x1 = AbstractC7049p.m12375x1(':', str4, str4);
                            c9448x12.f39906p = c9132p2;
                            c9448x12.f39911u = 1;
                            obj = c9042f2.m15160j(context, c9132p2.f38352c, c9132p2.f38367r, c9132p2.f38371v, m12375x1, c9132p2.f38373x, c9448x12);
                            if (obj != obj2) {
                                c9132p24 = c9132p2;
                                c9321j3 = (C9321j3) obj;
                                if (c9321j3 != null) {
                                    int length = c9321j3.f39273d.length();
                                    C9321j3 c9321j32 = c9321j3;
                                    if (length == 0) {
                                        c9321j32 = C9321j3.m15535a(c9321j3, c9132p24.f38361l);
                                    }
                                    obj3 = c9321j32;
                                }
                                return AbstractC1148q.m2347j0(obj3);
                            }
                        } else if (AbstractC7056w.m12391I0(str4, "audius:", false)) {
                            C9042F2 c9042f22 = C9042F2.f37831a;
                            c9448x12.f39911u = 2;
                            Object m15164t = c9042f22.m15164t(c9132p2, c9448x12);
                            if (m15164t != obj2) {
                                return m15164t;
                            }
                        } else if (AbstractC7056w.m12391I0(str4, "deezer:", false)) {
                            C9042F2 c9042f23 = C9042F2.f37831a;
                            c9448x12.f39911u = 3;
                            Object m15161k = c9042f23.m15161k(context, c9132p2, c9448x12);
                            if (m15161k != obj2) {
                                return m15161k;
                            }
                        } else if (AbstractC7056w.m12391I0(str4, "audioaz-mix:", false)) {
                            c9448x12.f39911u = 4;
                            Object m15716j = m15716j(c9132p2, c9448x12);
                            if (m15716j != obj2) {
                                return m15716j;
                            }
                        } else {
                            if (AbstractC7056w.m12391I0(str4, "recording:", false)) {
                                return AbstractC4759u.m7871M(new C9321j3(c9132p2.f38352c, c9132p2.f38367r, c9132p2.f38366q, c9132p2.f38361l, c9132p2.f38363n, null, null, null, 224));
                            }
                            if (AbstractC7056w.m12391I0(str4, "server:", false)) {
                                String m12374w1 = AbstractC7049p.m12374w1(str4, "server:", str4);
                                return AbstractC4759u.m7871M(new C9321j3(c9132p2.f38352c, c9132p2.f38367r, c9132p2.f38366q, c9132p2.f38361l, null, AbstractC7049p.m12376y1(':', m12374w1, m12374w1), null, null, 208));
                            }
                            if (!AbstractC7056w.m12391I0(str4, "audio-link:", false)) {
                                if (AbstractC7056w.m12391I0(str4, "document:", false)) {
                                    return AbstractC4759u.m7871M(new C9321j3(c9132p2.f38352c, c9132p2.f38367r, c9132p2.f38366q, c9132p2.f38361l, null, null, null, null, 240));
                                }
                                if (AbstractC5444k.m9023c(c9132p2.f38354e, "AUDIOBOOK")) {
                                    String str5 = c9132p2.f38366q;
                                    AbstractC5444k.m9028h(str5, "<this>");
                                    C12504y c12504y = new C12504y();
                                    c12504y.m19782i(null, str5);
                                    m12363l1 = AbstractC7049p.m12363l1(c12504y.m19777d().f52735d, "www.");
                                    if (!f39969c.values().contains(m12363l1)) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    c9448x12.f39906p = c9132p2;
                                    c9448x12.f39907q = m12363l1;
                                    c9448x12.f39911u = 6;
                                    obj = m15721s(str5, c9448x12);
                                    if (obj != obj2) {
                                        c9132p22 = c9132p2;
                                        String str6 = (String) obj;
                                        m15706e = m15706e(str6, c9132p22);
                                        if (m15706e.isEmpty() || !AbstractC5444k.m9023c(m12363l1, "audiozaic.com")) {
                                            return m15706e;
                                        }
                                        String str7 = c9132p22.f38366q;
                                        AbstractC5444k.m9028h(str7, "detailUrl");
                                        C5056h m9043a = C5470F.m9043a(str6, str7);
                                        AbstractC5444k.m9027g(m9043a, "parse(...)");
                                        C5060l m9658U = AbstractC5852a.m9658U("a[href*=/file-audio]", m9043a);
                                        if (m9658U == null || (str2 = m9658U.mo8282a("href")) == null) {
                                            C5682e m9657T = AbstractC5852a.m9657T("[onclick]", m9043a);
                                            AbstractC5444k.m9027g(m9657T, "select(...)");
                                            int size = m9657T.size();
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 >= size) {
                                                    str2 = null;
                                                    break;
                                                } else {
                                                    Object obj4 = m9657T.get(i10);
                                                    i10++;
                                                    Pattern compile = Pattern.compile("window\\.open\\(\\s*['\"]([^'\"]+)['\"]");
                                                    AbstractC5444k.m9027g(compile, "compile(...)");
                                                    String mo8283h = ((C5060l) obj4).mo8283h("onclick");
                                                    AbstractC5444k.m9027g(mo8283h, "attr(...)");
                                                    Matcher matcher = compile.matcher(mo8283h);
                                                    AbstractC5444k.m9027g(matcher, "matcher(...)");
                                                    C7045l m6403k = AbstractC3488b.m6403k(matcher, 0, mo8283h);
                                                    String str8 = m6403k != null ? (String) ((C1127I) m6403k.m12317a()).get(1) : null;
                                                    if (str8 != null) {
                                                        str2 = str8;
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                        C12504y c12504y2 = new C12504y();
                                        c12504y2.m19782i(null, str7);
                                        C12505z m19796k = c12504y2.m19777d().m19796k(str2);
                                        if (m19796k != null) {
                                            if (!m19796k.f52741j || !AbstractC5444k.m9023c(m19796k.f52735d, "audiozaic.com") || !AbstractC5444k.m9023c(AbstractC7049p.m12336H1(m19796k.m19787b(), '/'), "/file-audio") || m19796k.f52733b.length() != 0 || m19796k.f52734c.length() != 0) {
                                                m19796k = null;
                                            }
                                            if (m19796k != null) {
                                                str3 = m19796k.f52740i;
                                                if (str3 != null) {
                                                    c9466z1 = f39967a;
                                                    c9448x12.f39906p = c9132p22;
                                                    c9448x12.f39907q = str3;
                                                    c9448x12.f39908r = c9466z1;
                                                    c9448x12.f39911u = 7;
                                                    obj = c9466z1.m15721s(str3, c9448x12);
                                                    break;
                                                }
                                                if (obj3 != null) {
                                                    return obj3;
                                                }
                                            }
                                        }
                                        str3 = null;
                                        if (str3 != null) {
                                        }
                                        if (obj3 != null) {
                                        }
                                    }
                                }
                                return c1157z;
                            }
                            ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                            C9457y1 c9457y1 = new C9457y1(null, context, c9132p2);
                            c9448x12.f39906p = c9132p2;
                            c9448x12.f39911u = 5;
                            obj = AbstractC7635F.m13216H(executorC10362d, c9457y1, c9448x12);
                            if (obj != obj2) {
                                c9132p23 = c9132p2;
                                str = (String) obj;
                                if (str != null) {
                                    C9042F2 c9042f24 = C9042F2.f37831a;
                                    String str9 = !C9042F2.m15152n(str) ? str : null;
                                    if (str9 != null) {
                                        obj3 = new C9321j3(c9132p23.f38352c, c9132p23.f38367r, str9, c9132p23.f38361l, null, null, null, null, 240);
                                    }
                                }
                                return AbstractC1148q.m2347j0(obj3);
                            }
                        }
                        return obj2;
                    case 1:
                        c9132p24 = c9448x12.f39906p;
                        AbstractC4759u.m7881Y(obj);
                        c9321j3 = (C9321j3) obj;
                        if (c9321j3 != null) {
                        }
                        return AbstractC1148q.m2347j0(obj3);
                    case 2:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 3:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 4:
                        AbstractC4759u.m7881Y(obj);
                        return obj;
                    case 5:
                        c9132p23 = c9448x12.f39906p;
                        AbstractC4759u.m7881Y(obj);
                        str = (String) obj;
                        if (str != null) {
                        }
                        return AbstractC1148q.m2347j0(obj3);
                    case 6:
                        m12363l1 = c9448x12.f39907q;
                        c9132p22 = c9448x12.f39906p;
                        AbstractC4759u.m7881Y(obj);
                        String str62 = (String) obj;
                        m15706e = m15706e(str62, c9132p22);
                        if (m15706e.isEmpty()) {
                            break;
                        }
                        return m15706e;
                    case 7:
                        c9466z1 = c9448x12.f39908r;
                        str3 = c9448x12.f39907q;
                        C9132P2 c9132p25 = c9448x12.f39906p;
                        AbstractC4759u.m7881Y(obj);
                        c9132p22 = c9132p25;
                        C9132P2 m15267a = C9132P2.m15267a(c9132p22, null, null, null, 0, 0, null, null, null, null, null, str3, null, 0, null, null, 16711679);
                        c9466z1.getClass();
                        obj3 = m15706e((String) obj, m15267a);
                        if (obj3 != null) {
                            return c1157z;
                        }
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
        }
        c9448x1 = new C9448x1(this, abstractC3097c);
        C9448x1 c9448x122 = c9448x1;
        Object obj5 = c9448x122.f39909s;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9448x122.f39911u;
        C1157z c1157z2 = C1157z.f3959m;
        Object obj32 = null;
        switch (i8) {
        }
    }
}
