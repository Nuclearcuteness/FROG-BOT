package p193W4;

import android.app.Activity;
import com.anilili.MainActivity;
import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import com.anilili.data.model.StreamItem;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.chromium.net.UrlRequest;
import org.json.JSONArray;
import org.json.JSONObject;
import p008B.AbstractC0203L;
import p017C.InterfaceC0425y;
import p019C1.C0436f;
import p024C6.C0466c;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.C1127I;
import p078J.C1883t;
import p091K4.C2657w;
import p100L4.C2880c2;
import p100L4.EnumC2941u;
import p100L4.EnumC2947w;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p136P7.InterfaceC3590l;
import p141Q4.C3699w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p188W.C5089I;
import p188W.C5128c0;
import p195W6.AbstractC5444k;
import p195W6.C5456w;
import p195W6.C5457x;
import p248c5.C6541f;
import p257d5.C6862H;
import p259d7.AbstractC6904o;
import p264e5.C6961I0;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p266e7.C7044k;
import p266e7.C7045l;
import p266e7.C7047n;
import p273f5.C7302u;
import p273f5.C7305v;
import p300i5.AbstractC7937O3;
import p300i5.AbstractC7979T1;
import p300i5.C7946P3;
import p300i5.C8025Y2;
import p304j$.time.LocalDate;
import p304j$.time.LocalTime;
import p320k5.AbstractC9326j8;
import p320k5.C9042F2;
import p320k5.C9115N3;
import p320k5.C9137P7;
import p320k5.C9203X2;
import p320k5.C9276e8;
import p320k5.C9352m4;
import p320k5.EnumC9062H4;
import p320k5.EnumC9336k8;
import p322k7.C9528m0;
import p322k7.InterfaceC9495S;
import p333m0.AbstractC10102f;
import p339m6.InterfaceFutureC10167G;
import p342n0.InterfaceC10251j;
import p349o.AbstractC10303E;
import p350o0.C10333c;
import p350o0.C10336f;
import p359p0.AbstractC10513V;
import p359p0.C10512U;
import p359p0.C10548x;
import p377r0.InterfaceC10742d;
import p398t7.C11142f;
import p414v7.C11574S;
import p437y4.C12186a;
import p442z0.AbstractC12295c;
import p446z4.C12447k;
import p449z7.AbstractC12477K;
import p449z7.C12476J;
import p449z7.C12505z;

/* renamed from: W4.l1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5370l1 implements InterfaceC5042c {

    /* renamed from: m */
    public final /* synthetic */ int f21791m;

    /* renamed from: n */
    public final /* synthetic */ Object f21792n;

    public /* synthetic */ C5370l1(int i8, Object obj) {
        this.f21791m = i8;
        this.f21792n = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x038d  */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo350c(Object obj) {
        InterfaceC10742d interfaceC10742d;
        Object m7903z;
        boolean z8;
        Integer num;
        String str;
        Object m7903z2;
        InterfaceC3590l mo2384l;
        String optString;
        String str2;
        LinkedHashSet linkedHashSet;
        JSONArray optJSONArray;
        JSONArray optJSONArray2;
        C0900B c0900b = C0900B.f3255a;
        Object obj2 = this.f21792n;
        switch (this.f21791m) {
            case 0:
                Media media = (Media) obj;
                AbstractC5444k.m9028h(media, "media");
                C5379n2 c5379n2 = (C5379n2) ((Map) obj2).get(Integer.valueOf(media.getId()));
                if (c5379n2 == null) {
                    return null;
                }
                int i8 = c5379n2.f21852i;
                return i8 > 0 ? AbstractC0203L.m513n("MANGA  ·  ", i8, " CH") : "MANGA  ·  ONGOING";
            case 1:
                Integer num2 = (Integer) obj;
                num2.intValue();
                C5379n2 c5379n22 = (C5379n2) ((C6961I0) obj2).f27924d.get(num2);
                if (c5379n22 == null) {
                    return null;
                }
                int i9 = c5379n22.f21852i;
                return i9 > 0 ? AbstractC0203L.m513n("MANGA  ·  ", i9, " CH") : "MANGA  ·  ONGOING";
            case 2:
                InterfaceC10742d interfaceC10742d2 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d2, "$this$Canvas");
                C0466c c0466c = (C0466c) obj2;
                float floor = (float) Math.floor(C10336f.m16554d(interfaceC10742d2.mo2902c()) / c0466c.f1629b);
                float f8 = floor < 1.0f ? 1.0f : floor;
                float m16555e = C10336f.m16555e(interfaceC10742d2.mo2902c());
                int i10 = c0466c.f1629b;
                float f9 = i10 * f8;
                long m16042I = AbstractC10102f.m16042I((m16555e - f9) / 2.0f, (C10336f.m16552b(interfaceC10742d2.mo2902c()) - f9) / 2.0f);
                for (int i11 = 0; i11 < i10; i11++) {
                    int i12 = 0;
                    while (i12 < i10) {
                        if (i12 < 0 || i12 >= i10 || i11 < 0 || i11 >= i10 || !c0466c.f1631d[i11][i12]) {
                            interfaceC10742d = interfaceC10742d2;
                        } else {
                            interfaceC10742d = interfaceC10742d2;
                            AbstractC10303E.m16458l(interfaceC10742d, C10548x.f44714b, C10333c.m16537j(m16042I, AbstractC10102f.m16042I(i12 * f8, i11 * f8)), AbstractC10102f.m16043J(f8, f8), 0.0f, null, 0, 120);
                        }
                        i12++;
                        interfaceC10742d2 = interfaceC10742d;
                    }
                }
                return c0900b;
            case 3:
                InterfaceC10742d interfaceC10742d3 = (InterfaceC10742d) obj;
                AbstractC5444k.m9028h(interfaceC10742d3, "$this$drawBehind");
                Integer num3 = (Integer) obj2;
                C0911j[] c0911jArr = {new C0911j(Float.valueOf(0.0f), new C10548x(C10548x.m17061c(0.45f, AbstractC10513V.m16893c(num3.intValue())))), new C0911j(Float.valueOf(0.5f), new C10548x(C10548x.m17061c(0.14f, AbstractC10513V.m16893c(num3.intValue())))), new C0911j(Float.valueOf(1.0f), new C10548x(C10548x.f44720h))};
                long m16042I2 = AbstractC10102f.m16042I(C10336f.m16555e(interfaceC10742d3.mo2902c()) / 2.0f, 0.0f);
                float m16553c = C10336f.m16553c(interfaceC10742d3.mo2902c()) * 0.75f;
                ArrayList arrayList = new ArrayList(3);
                for (int i13 = 0; i13 < 3; i13++) {
                    arrayList.add(new C10548x(((C10548x) c0911jArr[i13].f3269n).f44723a));
                }
                ArrayList arrayList2 = new ArrayList(3);
                for (int i14 = 0; i14 < 3; i14++) {
                    arrayList2.add(Float.valueOf(((Number) c0911jArr[i14].f3268m).floatValue()));
                }
                AbstractC10303E.m16457k(interfaceC10742d3, new C10512U(arrayList, arrayList2, m16042I2, m16553c), 0L, 0L, 0.0f, null, null, 126);
                return c0900b;
            case 4:
                return Boolean.valueOf(((Integer) obj).intValue() > ((C6541f) obj2).f26424g);
            case 5:
                List list = (List) obj;
                AbstractC5444k.m9028h(list, "it");
                ((C6862H) obj2).m12183f(false, list);
                return c0900b;
            case 6:
                return ((C7044k) obj2).m12316h(((Integer) obj).intValue());
            case 7:
                C3223k c3223k = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k, "$this$semantics");
                AbstractC3234v.m5635f(c3223k, "Backdrop from " + ((C12186a) obj2).f51429c);
                return c0900b;
            case 8:
                String str3 = (String) obj;
                AbstractC5444k.m9028h(str3, "url");
                C12447k c12447k = C12447k.f52458a;
                return C12447k.m19681d(str3, ((C7305v) obj2).f30000a);
            case 9:
                InterfaceC0425y interfaceC0425y = (InterfaceC0425y) obj;
                AbstractC5444k.m9028h(interfaceC0425y, "$this$LazyColumn");
                ArrayList arrayList3 = ((C7302u) obj2).f29991b;
                int size = arrayList3.size();
                int i15 = 0;
                while (i15 < size) {
                    Object obj3 = arrayList3.get(i15);
                    i15++;
                    ((InterfaceC5042c) obj3).mo350c(interfaceC0425y);
                }
                return c0900b;
            case 10:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                C2880c2 c2880c2 = C2880c2.f10210a;
                EnumC2947w enumC2947w = (EnumC2947w) obj2;
                C2880c2.m5159d0((C0436f) AbstractC1125G.m2222a0(enumC2947w, C2880c2.f10168R2), booleanValue, (InterfaceC9495S) AbstractC1125G.m2222a0(enumC2947w, C2880c2.f10295o0));
                return c0900b;
            case 11:
                float floatValue = ((Float) obj).floatValue();
                Set set = AbstractC7979T1.f33363a;
                ((C5128c0) obj2).m8387g(floatValue);
                C2880c2 c2880c22 = C2880c2.f10210a;
                C2880c2.m5172k0(floatValue);
                return c0900b;
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                C3223k c3223k2 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k2, "$this$semantics");
                AbstractC3234v.m5635f(c3223k2, "Filler episode. Skip to " + ((C8025Y2) obj2).f33663a);
                return c0900b;
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                C7946P3 c7946p3 = (C7946P3) obj2;
                if (!c7946p3.f33178d) {
                    c7946p3.f33179e.mo350c(bool);
                }
                return c0900b;
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                float floatValue2 = ((Float) obj).floatValue();
                float f10 = AbstractC7937O3.f33126a;
                ((C5128c0) obj2).m8387g(floatValue2);
                return c0900b;
            case AbstractC12295c.f51960e /* 15 */:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C1883t(11, (InterfaceFutureC10167G) obj2);
            case 16:
                InterfaceC10251j interfaceC10251j = (InterfaceC10251j) obj;
                AbstractC5444k.m9028h(interfaceC10251j, "$this$focusProperties");
                interfaceC10251j.mo3056e(((C3699w) obj2).f13422a);
                return c0900b;
            case 17:
                ((C9528m0) obj2).m15772i((EpisodesResult) obj);
                return c0900b;
            case 18:
                StreamItem streamItem = (StreamItem) obj;
                AbstractC5444k.m9028h(streamItem, "it");
                return Boolean.valueOf(AbstractC5444k.m9023c(streamItem.getUrl(), ((StreamItem) obj2).getUrl()));
            case 19:
                C9203X2 c9203x2 = (C9203X2) obj;
                AbstractC5444k.m9028h(c9203x2, "list");
                List list2 = c9203x2.f38790c;
                List<C9137P7> list3 = list2;
                C9137P7 c9137p7 = (C9137P7) obj2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    for (C9137P7 c9137p72 : list3) {
                        if (AbstractC5444k.m9023c(c9137p72, c9137p7)) {
                            return c9203x2;
                        }
                        C9042F2 c9042f2 = C9042F2.f37831a;
                        if (C9042F2.m15153p(c9137p72.f38386c, c9137p72.f38387d, c9137p7.f38386c, c9137p7.f38387d)) {
                            return c9203x2;
                        }
                    }
                }
                return C9203X2.m15362a(c9203x2, null, AbstractC1147p.m2318d1(list2, c9137p7), 3);
            case 20:
                C7045l c7045l = (C7045l) obj;
                AbstractC5444k.m9028h(c7045l, "match");
                String str4 = (String) ((LinkedHashMap) obj2).get(((C1127I) c7045l.m12317a()).get(1));
                if (str4 == null) {
                    str4 = "";
                }
                C9115N3 c9115n3 = C9115N3.f38260a;
                try {
                    byte[] m15237g = C9115N3.m15237g(str4);
                    Charset charset = StandardCharsets.UTF_8;
                    AbstractC5444k.m9027g(charset, "UTF_8");
                    m7903z = new String(m15237g, charset);
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                return (CharSequence) (m7903z instanceof C0913l ? "" : m7903z);
            case 21:
                C0911j c0911j = (C0911j) obj;
                AbstractC5444k.m9028h(c0911j, "<destruct>");
                String str5 = (String) c0911j.f3268m;
                List m2296H0 = AbstractC1147p.m2296H0(C9352m4.f39426q.m12328h((String) c0911j.f3269n, 0), 1);
                ArrayList arrayList4 = new ArrayList();
                Iterator it = m2296H0.iterator();
                while (it.hasNext()) {
                    C7045l m12323b = C9352m4.f39427r.m12323b((String) it.next(), 0);
                    if (m12323b == null || (str = (String) AbstractC1147p.m2302N0(1, m12323b.m12317a())) == null) {
                        num = null;
                    } else {
                        try {
                            m7903z2 = Integer.valueOf(LocalTime.parse(str).toSecondOfDay());
                        } catch (Throwable th2) {
                            m7903z2 = AbstractC4759u.m7903z(th2);
                        }
                        if (m7903z2 instanceof C0913l) {
                            m7903z2 = null;
                        }
                        num = (Integer) m7903z2;
                    }
                    if (num != null) {
                        arrayList4.add(num);
                    }
                }
                if (!arrayList4.isEmpty()) {
                    if (!arrayList4.isEmpty()) {
                        int size2 = arrayList4.size();
                        int i16 = 0;
                        while (i16 < size2) {
                            Object obj4 = arrayList4.get(i16);
                            i16++;
                            if (((Number) obj4).intValue() < 21600) {
                            }
                        }
                    }
                    C7047n c7047n = C9352m4.f39430u;
                    if (!c7047n.m12322a(str5) && (!(m2296H0 instanceof Collection) || !m2296H0.isEmpty())) {
                        Iterator it2 = m2296H0.iterator();
                        while (it2.hasNext()) {
                            C7045l m12323b2 = C9352m4.f39428s.m12323b((String) it2.next(), 0);
                            String str6 = m12323b2 != null ? (String) AbstractC1147p.m2302N0(1, m12323b2.m12317a()) : null;
                            if (str6 == null) {
                                str6 = "";
                            }
                            if (!c7047n.m12322a(str6)) {
                            }
                        }
                    }
                    z8 = true;
                    C5456w c5456w = new C5456w();
                    c5456w.f22112m = !z8 ? 1L : 0L;
                    return AbstractC6904o.m12211x0(AbstractC1147p.m2292D0(m2296H0), new C2657w(new C5457x(), c5456w, str5, (LocalDate) obj2));
                }
                z8 = false;
                C5456w c5456w2 = new C5456w();
                c5456w2.f22112m = !z8 ? 1L : 0L;
                return AbstractC6904o.m12211x0(AbstractC1147p.m2292D0(m2296H0), new C2657w(new C5457x(), c5456w2, str5, (LocalDate) obj2));
            case 22:
                C12476J c12476j = (C12476J) obj;
                AbstractC5444k.m9028h(c12476j, "response");
                if (!c12476j.m19739e()) {
                    throw new IOException("The add-on did not return its manifest.");
                }
                C12505z c12505z = (C12505z) c12476j.f52600m.f5254b;
                if (c12505z.f52741j) {
                    C12505z c12505z2 = (C12505z) obj2;
                    if (AbstractC5444k.m9023c(c12505z.f52735d, c12505z2.f52735d)) {
                        AbstractC12477K abstractC12477K = c12476j.f52606s;
                        if (abstractC12477K == null || (mo2384l = abstractC12477K.mo2384l()) == null) {
                            throw new IOException("The add-on returned an empty manifest.");
                        }
                        if (mo2384l.mo6574j(262145L)) {
                            throw new IOException("The add-on manifest is too large.");
                        }
                        JSONObject jSONObject = new JSONObject(mo2384l.mo6583v());
                        JSONObject optJSONObject = jSONObject.optJSONObject("behaviorHints");
                        if (optJSONObject != null && optJSONObject.optBoolean("configurationRequired")) {
                            throw new IllegalArgumentException("Configure this add-on first, then paste its configured manifest link.");
                        }
                        String str7 = "name";
                        String optString2 = jSONObject.optString("name");
                        AbstractC5444k.m9027g(optString2, "optString(...)");
                        String m12332D1 = AbstractC7049p.m12332D1(100, AbstractC7049p.m12333E1(optString2).toString());
                        if (m12332D1.length() > 0) {
                            String optString3 = jSONObject.optString("id");
                            AbstractC5444k.m9027g(optString3, "optString(...)");
                            if (!AbstractC7049p.m12354c1(optString3)) {
                                JSONArray optJSONArray3 = jSONObject.optJSONArray("resources");
                                if (optJSONArray3 == null) {
                                    throw new IllegalArgumentException("This add-on has no streams.");
                                }
                                List m15541f = AbstractC9326j8.m15541f(jSONObject.optJSONArray("types"));
                                List m15541f2 = AbstractC9326j8.m15541f(jSONObject.optJSONArray("idPrefixes"));
                                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                                int length = optJSONArray3.length();
                                int i17 = 0;
                                while (i17 < length) {
                                    Object opt = optJSONArray3.opt(i17);
                                    if (opt instanceof String) {
                                        optString = (String) opt;
                                    } else {
                                        if (opt instanceof JSONObject) {
                                            optString = ((JSONObject) opt).optString(str7);
                                        }
                                        str2 = str7;
                                        i17++;
                                        str7 = str2;
                                    }
                                    if (AbstractC5444k.m9023c(optString, "stream")) {
                                        linkedHashSet = linkedHashSet2;
                                    } else {
                                        if (AbstractC5444k.m9023c(optString, "subtitles")) {
                                            linkedHashSet = linkedHashSet3;
                                        }
                                        str2 = str7;
                                        i17++;
                                        str7 = str2;
                                    }
                                    JSONObject jSONObject2 = opt instanceof JSONObject ? (JSONObject) opt : null;
                                    List m15541f3 = (jSONObject2 == null || (optJSONArray2 = jSONObject2.optJSONArray("idPrefixes")) == null) ? m15541f2 : AbstractC9326j8.m15541f(optJSONArray2);
                                    if (m15541f3.isEmpty()) {
                                        str2 = str7;
                                    } else {
                                        List list4 = m15541f3;
                                        str2 = str7;
                                        if (!(list4 instanceof Collection) || !list4.isEmpty()) {
                                            Iterator it3 = list4.iterator();
                                            while (it3.hasNext()) {
                                                Iterator it4 = it3;
                                                if (!AbstractC7056w.m12391I0("tt1234567", (String) it3.next(), false)) {
                                                    it3 = it4;
                                                }
                                            }
                                        }
                                        i17++;
                                        str7 = str2;
                                    }
                                    List m15541f4 = (jSONObject2 == null || (optJSONArray = jSONObject2.optJSONArray("types")) == null) ? m15541f : AbstractC9326j8.m15541f(optJSONArray);
                                    if (m15541f4.contains("movie")) {
                                        linkedHashSet.add(EnumC9062H4.f37939t);
                                    }
                                    if (m15541f4.contains("series")) {
                                        linkedHashSet.add(EnumC9062H4.f37940u);
                                    }
                                    i17++;
                                    str7 = str2;
                                }
                                if (linkedHashSet2.isEmpty() && linkedHashSet3.isEmpty()) {
                                    throw new IllegalArgumentException("This add-on provides no compatible streams or subtitles for IMDb titles.");
                                }
                                return new C9276e8(m12332D1, c12505z2.f52740i, linkedHashSet2, linkedHashSet3);
                            }
                        }
                        throw new IllegalArgumentException("This add-on manifest is incomplete.");
                    }
                }
                throw new IllegalArgumentException("The add-on redirected to another site.");
            case 23:
                C3223k c3223k3 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k3, "$this$semantics");
                AbstractC3234v.m5635f(c3223k3, ((EnumC2941u) obj2) == EnumC2941u.f10623o ? "Ascending order. Tap for descending" : "Descending order. Tap for ascending");
                return c0900b;
            case 24:
                AbstractC5444k.m9028h((C5089I) obj, "$this$DisposableEffect");
                return new C1883t(14, (Activity) obj2);
            case 25:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                C5371l2 c5371l2 = C5371l2.f21793a;
                String str8 = ((C5363j2) obj2).f21766a;
                AbstractC5444k.m9028h(str8, "id");
                C5371l2.f21797e = booleanValue2 ? AbstractC1130L.m2240S(C5371l2.f21797e, str8) : AbstractC1130L.m2243V(C5371l2.f21797e, str8);
                C5371l2.m8863c();
                return c0900b;
            case 26:
                C3223k c3223k4 = (C3223k) obj;
                AbstractC5444k.m9028h(c3223k4, "$this$semantics");
                AbstractC3234v.m5635f(c3223k4, ((EnumC9336k8) obj2).f39332m);
                return c0900b;
            case 27:
                int intValue = ((Integer) obj).intValue();
                StringBuilder sb = new StringBuilder();
                C11142f c11142f = (C11142f) obj2;
                sb.append(c11142f.f47436f[intValue]);
                sb.append(": ");
                sb.append(c11142f.f47437g[intValue].mo15775b());
                return sb.toString();
            case 28:
                int intValue2 = ((Integer) obj).intValue();
                StringBuilder sb2 = new StringBuilder();
                C11574S c11574s = (C11574S) obj2;
                sb2.append(c11574s.f49200e[intValue2]);
                sb2.append(": ");
                sb2.append(c11574s.mo15783k(intValue2).mo15775b());
                return sb2.toString();
            default:
                String str9 = (String) obj;
                AbstractC5444k.m9028h(str9, "it");
                int i18 = MainActivity.f26527Q;
                MainActivity mainActivity = (MainActivity) obj2;
                if (AbstractC5444k.m9023c(mainActivity.m11528m(), str9)) {
                    mainActivity.f26536O.setValue(null);
                }
                return c0900b;
        }
    }
}
