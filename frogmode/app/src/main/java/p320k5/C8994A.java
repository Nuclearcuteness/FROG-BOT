package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: k5.A */
/* loaded from: classes3.dex */
public final class C8994A extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f37656q;

    /* renamed from: r */
    public int f37657r;

    /* renamed from: s */
    public int f37658s;

    /* renamed from: t */
    public /* synthetic */ Object f37659t;

    /* renamed from: u */
    public final /* synthetic */ C9132P2 f37660u;

    /* renamed from: v */
    public final /* synthetic */ int f37661v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8994A(C9132P2 c9132p2, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f37660u = c9132p2;
        this.f37661v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8994A) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8994A c8994a = new C8994A(this.f37660u, this.f37661v, interfaceC2717d);
        c8994a.f37659t = obj;
        return c8994a;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(1:(1:(1:(38:6|7|(1:9)(1:108)|10|(1:12)|13|(1:15)(1:107)|(1:17)|18|(1:22)|23|(1:25)|26|(2:27|(2:29|(2:32|33)(1:31))(2:105|106))|34|(3:36|(1:38)|(1:40))|104|42|(1:46)|47|(2:48|(5:50|(1:52)|53|(1:55)|(1:58)(1:57))(2:102|103))|(1:60)(1:101)|(2:62|(1:64))(1:100)|65|(1:67)|(1:69)(1:99)|70|(2:73|71)|74|75|(1:98)(1:79)|80|(1:82)(1:95)|(1:84)|85|(3:(1:88)|(1:90)|91)|92|93)(2:109|110))(1:111))(2:133|134))(2:135|(3:137|(2:139|(0)(1:141))(2:142|(1:144))|123)(2:145|146))|112|113|114|(1:116)(2:126|(1:128)(1:129))|117|118|(1:120)|121|(39:124|7|(0)(0)|10|(0)|13|(0)(0)|(0)|18|(2:20|22)|23|(0)|26|(3:27|(0)(0)|31)|34|(0)|104|42|(2:44|46)|47|(3:48|(0)(0)|57)|(0)(0)|(0)(0)|65|(0)|(0)(0)|70|(1:71)|74|75|(1:96)|98|80|(0)(0)|(0)|85|(0)|92|93)|123) */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x00b4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x00ce, code lost:
    
        r0 = p174U3.AbstractC4759u.m7903z(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0172, code lost:
    
        if (r11 != null) goto L85;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0205 A[LOOP:2: B:71:0x01ff->B:73:0x0205, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0101  */
    /* JADX WARN: Type inference failed for: r0v39, types: [h7.I] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C7643J m13224e;
        Object m13329C;
        C9227a c9227a;
        int intValue;
        Object mo13253A;
        List list;
        int length;
        JSONObject jSONObject;
        String optString;
        String m15171b;
        String str;
        String str2;
        int i8;
        String str3;
        String str4;
        String str5;
        Iterator it;
        String str6;
        int i9;
        Integer num;
        Iterator it2;
        String optString2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f37658s;
        int i11 = this.f37661v;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f37659t;
            C9227a m15592c = AbstractC9375p0.m15592c(this.f37660u);
            if (m15592c == null) {
                throw new IllegalStateException("This post has no creator identity");
            }
            if (AbstractC5444k.m9023c(m15592c.f38889c, "models-cumst")) {
                C9278f0 c9278f0 = C9278f0.f39110a;
                this.f37658s = 1;
                Object m13230k = AbstractC7635F.m13230k(new C9111N(m15592c, i11, null), this);
                if (m13230k != enumC2975a) {
                    return m13230k;
                }
            } else {
                C9278f0 c9278f02 = C9278f0.f39110a;
                String m15425k = C9278f0.m15425k(m15592c.f38888b);
                m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9464z(i11, null, m15425k, m15592c), 3);
                C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9455y(i11, null, m15425k, m15592c), 3);
                this.f37659t = m15592c;
                this.f37656q = m13224e;
                this.f37658s = 2;
                m13329C = m13224e2.m13329C(this);
                if (m13329C != enumC2975a) {
                    c9227a = m15592c;
                }
            }
            return enumC2975a;
        }
        if (i10 == 1) {
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        if (i10 != 2) {
            if (i10 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intValue = this.f37657r;
            list = (List) this.f37656q;
            C9227a c9227a2 = (C9227a) this.f37659t;
            AbstractC4759u.m7881Y(obj);
            c9227a = c9227a2;
            mo13253A = obj;
            jSONObject = (JSONObject) mo13253A;
            C9278f0 c9278f03 = C9278f0.f39110a;
            optString = jSONObject == null ? jSONObject.optString("name") : null;
            if (optString == null) {
                optString = "";
            }
            m15171b = AbstractC9053G4.m15171b(optString);
            str = AbstractC7056w.m12384B0(m15171b, c9227a.f38888b, true) ? m15171b : null;
            if (str == null) {
                str = "";
            }
            if (AbstractC7049p.m12354c1(str) && (str = (String) C9278f0.f39111b.get(c9227a.m15385b())) == null) {
                str = "";
            }
            if (AbstractC7049p.m12354c1(str)) {
                str = c9227a.m15384a();
            }
            str2 = str;
            i8 = 0;
            while (true) {
                str3 = c9227a.f38888b;
                if (i8 < str3.length()) {
                    str4 = null;
                    break;
                }
                if (!Character.isDigit(str3.charAt(i8))) {
                    str4 = str3;
                    break;
                }
                i8++;
            }
            if (str4 != null) {
                if (AbstractC7056w.m12391I0(str4, "http", true)) {
                    str4 = null;
                }
                if (str4 != null) {
                    str5 = "@".concat(AbstractC7049p.m12363l1(str4, "@"));
                }
            }
            str5 = str2;
            if (!AbstractC7049p.m12354c1(m15171b) && !m15171b.equals(str3)) {
                C9278f0.f39111b.put(c9227a.m15385b(), AbstractC7049p.m12363l1(str2, "@"));
            }
            List list2 = list;
            it = list2.iterator();
            while (true) {
                if (it.hasNext()) {
                    str6 = null;
                    break;
                }
                C9132P2 c9132p2 = (C9132P2) it.next();
                str6 = c9132p2.f38362m;
                if (AbstractC7049p.m12354c1(str6)) {
                    str6 = c9132p2.f38361l;
                }
                if (AbstractC7049p.m12354c1(str6)) {
                    str6 = null;
                }
                if (str6 != null) {
                    break;
                }
            }
            String str7 = str6 != null ? "" : str6;
            if (jSONObject == null) {
                i9 = jSONObject.optInt("post_count");
                int size = list.size();
                if (i9 < size) {
                    i9 = size;
                }
            } else {
                i9 = 0;
            }
            String m15595f = AbstractC9375p0.m15595f(c9227a.f38887a);
            num = new Integer(i9);
            if (num.intValue() <= 0) {
                num = null;
            }
            int intValue2 = num == null ? num.intValue() : list.size();
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(list2, 10));
            it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList.add(C9132P2.m15267a((C9132P2) it2.next(), null, null, null, 0, 0, null, null, null, null, null, null, AbstractC7049p.m12363l1(str2, "@"), 0, null, null, 16646143));
            }
            int i12 = i11 + intValue;
            boolean z8 = intValue <= 0 && (i9 <= 0 ? intValue >= 50 : i12 < i9);
            C9278f0 c9278f04 = C9278f0.f39110a;
            optString2 = jSONObject == null ? jSONObject.optString("description") : null;
            if (optString2 == null) {
                optString2 = "";
            }
            if (AbstractC7049p.m12354c1(optString2)) {
                String optString3 = jSONObject != null ? jSONObject.optString("bio") : null;
                optString2 = optString3 != null ? optString3 : "";
            }
            return new C9237b(str2, str5, m15595f, intValue2, arrayList, i12, z8, str7, str7, AbstractC9053G4.m15171b(optString2));
        }
        ?? r02 = (InterfaceC7641I) this.f37656q;
        c9227a = (C9227a) this.f37659t;
        AbstractC4759u.m7881Y(obj);
        m13224e = r02;
        m13329C = obj;
        String str8 = (String) m13329C;
        C9278f0 c9278f05 = C9278f0.f39110a;
        String obj2 = AbstractC7049p.m12333E1(str8).toString();
        if (AbstractC7056w.m12391I0(obj2, "[", false)) {
            length = new JSONArray(obj2).length();
        } else {
            JSONArray optJSONArray = new JSONObject(obj2).optJSONArray("posts");
            length = optJSONArray != null ? optJSONArray.length() : 0;
        }
        Object m7903z = Integer.valueOf(length);
        if (m7903z instanceof C0913l) {
            m7903z = 0;
        }
        intValue = ((Number) m7903z).intValue();
        ArrayList m15596g = AbstractC9375p0.m15596g(C9278f0.m15420e(C9278f0.f39110a, str8, i11));
        this.f37659t = c9227a;
        this.f37656q = m15596g;
        this.f37657r = intValue;
        this.f37658s = 3;
        mo13253A = m13224e.mo13253A(this);
        if (mo13253A != enumC2975a) {
            list = m15596g;
            jSONObject = (JSONObject) mo13253A;
            C9278f0 c9278f032 = C9278f0.f39110a;
            if (jSONObject == null) {
            }
            if (optString == null) {
            }
            m15171b = AbstractC9053G4.m15171b(optString);
            if (AbstractC7056w.m12384B0(m15171b, c9227a.f38888b, true)) {
            }
            if (str == null) {
            }
            if (AbstractC7049p.m12354c1(str)) {
                str = "";
            }
            if (AbstractC7049p.m12354c1(str)) {
            }
            str2 = str;
            i8 = 0;
            while (true) {
                str3 = c9227a.f38888b;
                if (i8 < str3.length()) {
                }
                i8++;
            }
            if (str4 != null) {
            }
            str5 = str2;
            if (!AbstractC7049p.m12354c1(m15171b)) {
                C9278f0.f39111b.put(c9227a.m15385b(), AbstractC7049p.m12363l1(str2, "@"));
            }
            List list22 = list;
            it = list22.iterator();
            while (true) {
                if (it.hasNext()) {
                }
            }
            if (str6 != null) {
            }
            if (jSONObject == null) {
            }
            String m15595f2 = AbstractC9375p0.m15595f(c9227a.f38887a);
            num = new Integer(i9);
            if (num.intValue() <= 0) {
            }
            if (num == null) {
            }
            ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(list22, 10));
            it2 = list22.iterator();
            while (it2.hasNext()) {
            }
            int i122 = i11 + intValue;
            if (intValue <= 0) {
            }
            C9278f0 c9278f042 = C9278f0.f39110a;
            if (jSONObject == null) {
            }
            if (optString2 == null) {
            }
            if (AbstractC7049p.m12354c1(optString2)) {
            }
            return new C9237b(str2, str5, m15595f2, intValue2, arrayList2, i122, z8, str7, str7, AbstractC9053G4.m15171b(optString2));
        }
        return enumC2975a;
    }
}
