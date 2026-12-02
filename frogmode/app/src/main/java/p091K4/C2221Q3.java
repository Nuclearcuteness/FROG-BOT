package p091K4;

import android.net.Uri;
import com.anilili.data.model.SourceVariant;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p005A4.AbstractC0165m;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1147p;
import p050F6.C1157z;
import p059G6.C1326d;
import p093K6.InterfaceC2717d;
import p109M4.C3057n0;
import p125O4.AbstractC3252A1;
import p129P.AbstractC3487a;
import p133P4.C3531v;
import p159S4.C4077H0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5442i;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.C7636F0;
import p300i5.AbstractC7913L8;
import p300i5.C7851F6;
import p300i5.C7893J8;
import p300i5.C8179n8;
import p300i5.EnumC8193p2;
import p304j$.util.concurrent.ConcurrentHashMap;
import p320k5.C9023D1;
import p320k5.C9177U3;
import p320k5.C9186V3;
import p320k5.C9193W1;
import p320k5.C9211Y1;
import p320k5.C9290g2;
import p320k5.C9352m4;
import p320k5.C9370o4;
import p437y4.C12120B1;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: K4.Q3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C2221Q3 extends AbstractC5442i implements InterfaceC5044e {

    /* renamed from: u */
    public final /* synthetic */ int f8075u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2221Q3(int i8, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i8, i9, cls, obj, str, str2);
        this.f8075u = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
    
        if (p195W6.AbstractC5444k.m9023c(r0.f38824c, p266e7.AbstractC7049p.m12338J1(r2, '0')) != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b9  */
    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo3i(Object obj, Object obj2) {
        C7851F6 c7851f6;
        Object m7903z;
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        String str;
        C6433e it;
        int length;
        int i8;
        String str2;
        String str3;
        String str4;
        C12505z c12505z;
        String str5;
        int length2;
        int i9;
        boolean z8 = false;
        r4 = false;
        r4 = false;
        boolean z9 = false;
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = this.f22094n;
        switch (this.f8075u) {
            case 0:
                int intValue = ((Number) obj).intValue();
                String str6 = (String) obj2;
                AbstractC5444k.m9028h(str6, "p1");
                C2588r0 c2588r0 = (C2588r0) obj3;
                c2588r0.getClass();
                Integer m12394L0 = AbstractC7056w.m12394L0(str6);
                if (m12394L0 != null) {
                    c2588r0.f9317f.put(Integer.valueOf(intValue), Integer.valueOf(m12394L0.intValue()));
                }
                return c0900b;
            case 1:
                int intValue2 = ((Number) obj).intValue();
                String str7 = (String) obj2;
                AbstractC5444k.m9028h(str7, "p1");
                C2501kb c2501kb = (C2501kb) obj3;
                c2501kb.getClass();
                if (!AbstractC7049p.m12354c1(str7)) {
                    c2501kb.f9035d.put(Integer.valueOf(intValue2), str7);
                }
                return c0900b;
            case 2:
                int intValue3 = ((Number) obj).intValue();
                String str8 = (String) obj2;
                AbstractC5444k.m9028h(str8, "p1");
                C2243Rc c2243Rc = (C2243Rc) obj3;
                c2243Rc.getClass();
                c2243Rc.f8138e.put(Integer.valueOf(intValue3), str8);
                return c0900b;
            case 3:
                return ((C4077H0) obj3).m7249m(((Number) obj).intValue(), (InterfaceC2717d) obj2);
            case 4:
                return ((C4077H0) obj3).m7249m(((Number) obj).intValue(), (InterfaceC2717d) obj2);
            case 5:
                String str9 = (String) obj;
                long longValue = ((Number) obj2).longValue();
                AbstractC5444k.m9028h(str9, "p0");
                C7893J8 c7893j8 = (C7893J8) obj3;
                c7893j8.getClass();
                Object value = c7893j8.f32587c.getValue();
                C3531v c3531v = value instanceof C3531v ? (C3531v) value : null;
                if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null && !c7851f6.f32285w) {
                    try {
                        m7903z = Uri.parse(str9).getHost();
                    } catch (Throwable th) {
                        m7903z = AbstractC4759u.m7903z(th);
                    }
                    Object obj4 = m7903z;
                    if (obj4 instanceof C0913l) {
                        obj4 = null;
                    }
                    String str10 = (String) obj4;
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    String displayNumber = c7851f6.m13462g().getDisplayNumber();
                    if (str10 == null) {
                        str10 = "unknown";
                    }
                    StringBuilder sb = new StringBuilder("Watch playback stalled provider=");
                    String str11 = c7851f6.f32265c;
                    AbstractC0203L.m525z(sb, str11, " episode=", displayNumber, " streamHost=");
                    sb.append(str10);
                    sb.append(" positionMs=");
                    sb.append(longValue);
                    c3057n0.m5415e(sb.toString());
                    if (!AbstractC7913L8.m13534f(c7851f6.f32270h, str9) || c7893j8.m13526c0(c7851f6, str9, longValue, "stalled", true) != EnumC8193p2.f35005m) {
                        LinkedHashSet linkedHashSet = c7893j8.f32573P;
                        SourceVariant sourceVariant = c7851f6.f32267e;
                        if (linkedHashSet.add(new C12120B1(str11, sourceVariant))) {
                            C7636F0 c7636f0 = c7893j8.f32594f0;
                            InterfaceC2717d interfaceC2717d = null;
                            if (c7636f0 != null) {
                                c7636f0.mo13203c(null);
                            }
                            c7893j8.m13514P(c7851f6.m13462g().getNumber(), new C8179n8(c7893j8, c7851f6, interfaceC2717d, 1));
                        } else {
                            AbstractC0165m.m381D("Watch ignored repeat stall provider=", str11, " variant=", sourceVariant.getRoute(), c3057n0);
                        }
                    }
                }
                return c0900b;
            case 6:
                String str12 = (String) obj;
                String str13 = (String) obj2;
                AbstractC5444k.m9028h(str12, "p0");
                AbstractC5444k.m9028h(str13, "p1");
                C7893J8 c7893j82 = (C7893J8) obj3;
                c7893j82.getClass();
                AbstractC0165m.m381D("Watch changeSource requested provider=", str12, " variant=", str13, C3057n0.f11008a);
                c7893j82.m13525b0(str12, str13);
                return c0900b;
            case 7:
                String str14 = (String) obj;
                C9370o4 c9370o4 = (C9370o4) obj2;
                AbstractC5444k.m9028h(str14, "p0");
                AbstractC5444k.m9028h(c9370o4, "p1");
                ((C9290g2) obj3).getClass();
                try {
                    JSONArray jSONArray = new JSONArray(str14);
                    C1326d m7859A = AbstractC4759u.m7859A();
                    int length3 = jSONArray.length();
                    int i10 = 0;
                    while (i10 < length3) {
                        JSONObject optJSONObject2 = jSONArray.optJSONObject(i10);
                        if (optJSONObject2 != null && (optJSONObject = optJSONObject2.optJSONObject("sources")) != null && (optJSONArray = optJSONObject.optJSONArray("streams")) != null) {
                            String optString = optJSONObject2.optString("nanoid");
                            AbstractC5444k.m9027g(optString, "optString(...)");
                            String obj5 = AbstractC7049p.m12333E1(optString).toString();
                            String optString2 = optJSONObject2.optString("name");
                            AbstractC5444k.m9027g(optString2, "optString(...)");
                            String obj6 = AbstractC7049p.m12333E1(optString2).toString();
                            if (!optJSONObject2.isNull("nanoid") && !optJSONObject2.isNull("name") && obj5.length() != 0 && obj6.length() != 0) {
                                String optString3 = optJSONObject2.optString("country");
                                AbstractC5444k.m9027g(optString3, "optString(...)");
                                Locale locale = Locale.ROOT;
                                AbstractC5444k.m9027g(locale, "ROOT");
                                String upperCase = optString3.toUpperCase(locale);
                                AbstractC5444k.m9027g(upperCase, "toUpperCase(...)");
                                int i11 = 2;
                                if (upperCase.length() == 2) {
                                    while (i9 < upperCase.length()) {
                                        char charAt = upperCase.charAt(i9);
                                        i9 = ('A' <= charAt && charAt < '[') ? i9 + 1 : 0;
                                    }
                                    ConcurrentHashMap concurrentHashMap = C9290g2.f39161c;
                                    Object obj7 = concurrentHashMap.get(upperCase);
                                    if (obj7 == null) {
                                        obj7 = new Locale.Builder().setRegion(upperCase.equals("UK") ? "GB" : upperCase).build().getDisplayCountry(Locale.ENGLISH);
                                        Object putIfAbsent = concurrentHashMap.putIfAbsent(upperCase, obj7);
                                        if (putIfAbsent != null) {
                                            obj7 = putIfAbsent;
                                        }
                                    }
                                    str = (String) obj7;
                                    String str15 = str;
                                    JSONArray optJSONArray2 = optJSONObject2.optJSONArray("languages");
                                    C6434f m6345m0 = AbstractC3487a.m6345m0(z8 ? 1 : 0, optJSONArray2 == null ? optJSONArray2.length() : 0);
                                    ArrayList arrayList = new ArrayList();
                                    it = m6345m0.iterator();
                                    while (it.f25940o) {
                                        int mo2221a = it.mo2221a();
                                        if (optJSONArray2 == null || (str5 = optJSONArray2.optString(mo2221a)) == null || i11 > (length2 = str5.length()) || length2 >= 4 || str5.equals("zxx")) {
                                            str5 = null;
                                        }
                                        if (str5 != null) {
                                            arrayList.add(str5);
                                        }
                                        i11 = 2;
                                    }
                                    String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(arrayList), " ", null, null, 0, null, new C9023D1(4), 30);
                                    C9352m4 c9352m4 = C9352m4.f39410a;
                                    String str16 = "";
                                    String m15548A = C9352m4.m15548A("", obj6);
                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                    length = optJSONArray.length();
                                    i8 = 0;
                                    while (i8 < length) {
                                        String optString4 = optJSONArray.optString(i8);
                                        AbstractC5444k.m9025e(optString4);
                                        if (AbstractC7056w.m12391I0(optString4, "https://", z8) && linkedHashSet2.add(optString4)) {
                                            try {
                                                C12504y c12504y = new C12504y();
                                                c12504y.m19782i(null, optString4);
                                                c12505z = c12504y.m19777d();
                                            } catch (IllegalArgumentException unused) {
                                                c12505z = null;
                                            }
                                            if (c12505z != null && c12505z.f52733b.length() <= 0 && c12505z.f52734c.length() <= 0 && AbstractC1147p.m2294F0(C9290g2.f39164f, AbstractC3252A1.m5761a(str16, optString4))) {
                                                str2 = str16;
                                                C9186V3 c9186v3 = new C9186V3(AbstractC5147m.m8444o("famelack-", obj5, "-", AbstractC3487a.m6337i0(optString4.hashCode(), 16)), "famelack", c9370o4.f39536b, optString4, (String) null, (String) null, (String) null, (String) null, (List) null, 1008);
                                                AbstractC5444k.m9025e(str15);
                                                str3 = obj6;
                                                str4 = obj5;
                                                m7859A.add(new C9177U3(str4, str3, "", m15548A, str15, "", c9186v3, m2306R0));
                                                i8++;
                                                str16 = str2;
                                                obj5 = str4;
                                                obj6 = str3;
                                                z8 = false;
                                            }
                                        }
                                        str2 = str16;
                                        str3 = obj6;
                                        str4 = obj5;
                                        i8++;
                                        str16 = str2;
                                        obj5 = str4;
                                        obj6 = str3;
                                        z8 = false;
                                    }
                                }
                                str = c9370o4.f39538d;
                                String str152 = str;
                                JSONArray optJSONArray22 = optJSONObject2.optJSONArray("languages");
                                C6434f m6345m02 = AbstractC3487a.m6345m0(z8 ? 1 : 0, optJSONArray22 == null ? optJSONArray22.length() : 0);
                                ArrayList arrayList2 = new ArrayList();
                                it = m6345m02.iterator();
                                while (it.f25940o) {
                                }
                                String m2306R02 = AbstractC1147p.m2306R0(AbstractC1147p.m2295G0(arrayList2), " ", null, null, 0, null, new C9023D1(4), 30);
                                C9352m4 c9352m42 = C9352m4.f39410a;
                                String str162 = "";
                                String m15548A2 = C9352m4.m15548A("", obj6);
                                LinkedHashSet linkedHashSet22 = new LinkedHashSet();
                                length = optJSONArray.length();
                                i8 = 0;
                                while (i8 < length) {
                                }
                            }
                        }
                        i10++;
                        z8 = false;
                    }
                    return AbstractC4759u.m7898t(m7859A);
                } catch (JSONException unused2) {
                    return C1157z.f3959m;
                }
            case 8:
                String str17 = (String) obj;
                C9370o4 c9370o42 = (C9370o4) obj2;
                AbstractC5444k.m9028h(str17, "p0");
                AbstractC5444k.m9028h(c9370o42, "p1");
                ((C9352m4) obj3).getClass();
                return C9352m4.m15549B(str17, c9370o42);
            default:
                int intValue4 = ((Number) obj).intValue();
                String str18 = (String) obj2;
                AbstractC5444k.m9028h(str18, "p1");
                C9193W1 c9193w1 = (C9193W1) obj3;
                c9193w1.getClass();
                C9211Y1 c9211y1 = (C9211Y1) c9193w1.f38720E.get(Integer.valueOf(intValue4));
                if (c9211y1 != null) {
                    if (!AbstractC7049p.m12354c1(str18)) {
                        ArrayList arrayList3 = c9211y1.f38822a;
                        if (arrayList3 == null || !arrayList3.isEmpty()) {
                            int size = arrayList3.size();
                            int i12 = 0;
                            while (i12 < size) {
                                Object obj8 = arrayList3.get(i12);
                                i12++;
                                if (AbstractC7049p.m12340O0((String) obj8, str18, false)) {
                                }
                            }
                        }
                        String str19 = c9211y1.f38823b;
                        if (str19.length() <= 0 || !str19.equals(str18)) {
                            int i13 = 0;
                            while (true) {
                                if (i13 >= str18.length()) {
                                    break;
                                } else if (Character.isDigit(str18.charAt(i13))) {
                                    i13++;
                                }
                            }
                        }
                    }
                    z9 = true;
                }
                return Boolean.valueOf(z9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2221Q3(int i8, Object obj) {
        super(2, 0, C2588r0.class, obj, "seedPostId", "seedPostId(ILjava/lang/String;)V");
        this.f8075u = i8;
        switch (i8) {
            case 1:
                super(2, 0, C2501kb.class, obj, "seedTitleId", "seedTitleId(ILjava/lang/String;)V");
                break;
            case 2:
                super(2, 0, C2243Rc.class, obj, "seedSubjectPath", "seedSubjectPath(ILjava/lang/String;)V");
                break;
            default:
                break;
        }
    }
}
