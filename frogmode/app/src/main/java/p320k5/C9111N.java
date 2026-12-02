package p320k5;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;

/* renamed from: k5.N */
/* loaded from: classes3.dex */
public final class C9111N extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f38245q;

    /* renamed from: r */
    public String f38246r;

    /* renamed from: s */
    public int f38247s;

    /* renamed from: t */
    public /* synthetic */ Object f38248t;

    /* renamed from: u */
    public final /* synthetic */ C9227a f38249u;

    /* renamed from: v */
    public final /* synthetic */ int f38250v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9111N(C9227a c9227a, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38249u = c9227a;
        this.f38250v = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9111N) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9111N c9111n = new C9111N(this.f38249u, this.f38250v, interfaceC2717d);
        c9111n.f38248t = obj;
        return c9111n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x00e5, code lost:
    
        if (r13 != null) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0062, code lost:
    
        if (r11 == r3) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0103  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7641I m13224e;
        Object m13329C;
        String m15171b;
        String str;
        String str2;
        Object mo13253A;
        JSONObject jSONObject;
        String m15414G;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38247s;
        C9227a c9227a = this.f38249u;
        int i9 = this.f38250v;
        String str3 = c9227a.f38888b;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f38248t;
            C9278f0 c9278f0 = C9278f0.f39110a;
            String m15425k = C9278f0.m15425k(str3);
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9102M(i9, null, m15425k, c9227a), 3);
            m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9093L(i9, null, m15425k, c9227a), 3);
            this.f38248t = m13224e;
            this.f38247s = 1;
            m13329C = m13224e2.m13329C(this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                String str4 = this.f38246r;
                String str5 = this.f38245q;
                jSONObject = (JSONObject) this.f38248t;
                AbstractC4759u.m7881Y(obj);
                str2 = str4;
                m15171b = str5;
                mo13253A = obj;
                JSONObject jSONObject2 = (JSONObject) mo13253A;
                JSONArray optJSONArray = jSONObject2.optJSONArray("posts");
                int length = optJSONArray == null ? optJSONArray.length() : 0;
                C9278f0 c9278f02 = C9278f0.f39110a;
                String jSONObject3 = jSONObject2.toString();
                AbstractC5444k.m9027g(jSONObject3, "toString(...)");
                String str6 = c9227a.f38887a;
                ArrayList m15596g = AbstractC9375p0.m15596g(C9278f0.m15435x(jSONObject3, i9, str6, str3, m15171b));
                C9278f0.f39111b.put(c9227a.m15385b(), m15171b);
                int max = Math.max(length, jSONObject2.optInt("total"));
                String m15595f = AbstractC9375p0.m15595f(str6);
                int max2 = Math.max(m15596g.size(), max);
                int i10 = i9 + length;
                boolean z8 = length <= 0 && (max <= 0 ? length >= 50 : i10 < max);
                AbstractC5444k.m9028h(str6, "service");
                AbstractC5444k.m9028h(str3, "user");
                String m8445p = AbstractC5147m.m8445p("https://img.cum.st/creator/", AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str6).toString(), '/'), "/", AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str3).toString(), '/'), "/header-full.webp");
                AbstractC5444k.m9028h(str6, "service");
                AbstractC5444k.m9028h(str3, "user");
                String m8445p2 = AbstractC5147m.m8445p("https://img.cum.st/creator/", AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str6).toString(), '/'), "/", AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str3).toString(), '/'), "/avatar.webp");
                m15414G = jSONObject == null ? C9278f0.m15414G(jSONObject, "description") : null;
                if (m15414G == null) {
                    m15414G = "";
                }
                if (AbstractC7049p.m12354c1(m15414G)) {
                    m15414G = jSONObject != null ? C9278f0.m15414G(jSONObject, "bio") : null;
                    if (m15414G == null) {
                        m15414G = "";
                    }
                }
                if (AbstractC7049p.m12354c1(m15414G)) {
                    String m15414G2 = jSONObject != null ? C9278f0.m15414G(jSONObject, "about") : null;
                    m15414G = m15414G2 != null ? m15414G2 : "";
                }
                return new C9237b(m15171b, str2, m15595f, max2, m15596g, i10, z8, m8445p, m8445p2, AbstractC9053G4.m15171b(m15414G));
            }
            m13224e = (InterfaceC7641I) this.f38248t;
            AbstractC4759u.m7881Y(obj);
            m13329C = obj;
        }
        JSONObject jSONObject4 = (JSONObject) m13329C;
        C9278f0 c9278f03 = C9278f0.f39110a;
        String m15414G3 = jSONObject4 != null ? C9278f0.m15414G(jSONObject4, "name") : null;
        if (m15414G3 == null) {
            m15414G3 = "";
        }
        m15171b = AbstractC9053G4.m15171b(m15414G3);
        if (AbstractC7049p.m12354c1(m15171b)) {
            String m15414G4 = jSONObject4 != null ? C9278f0.m15414G(jSONObject4, "displayName") : null;
            if (m15414G4 == null) {
                m15414G4 = "";
            }
            m15171b = AbstractC9053G4.m15171b(m15414G4);
        }
        if (AbstractC7049p.m12354c1(m15171b) && (m15171b = (String) C9278f0.f39111b.get(c9227a.m15385b())) == null) {
            m15171b = "";
        }
        if (AbstractC7049p.m12354c1(m15171b)) {
            m15171b = AbstractC7049p.m12363l1(c9227a.m15384a(), "@");
        }
        int i11 = 0;
        while (true) {
            if (i11 >= str3.length()) {
                str = null;
                break;
            }
            if (!Character.isDigit(str3.charAt(i11))) {
                str = str3;
                break;
            }
            i11++;
        }
        if (str != null) {
            if (AbstractC7056w.m12391I0(str, "http", true)) {
                str = null;
            }
            if (str != null) {
                str2 = "@".concat(AbstractC7049p.m12363l1(str, "@"));
            }
        }
        str2 = m15171b;
        this.f38248t = jSONObject4;
        this.f38245q = m15171b;
        this.f38246r = str2;
        this.f38247s = 2;
        mo13253A = m13224e.mo13253A(this);
        if (mo13253A != enumC2975a) {
            jSONObject = jSONObject4;
            JSONObject jSONObject22 = (JSONObject) mo13253A;
            JSONArray optJSONArray2 = jSONObject22.optJSONArray("posts");
            if (optJSONArray2 == null) {
            }
            C9278f0 c9278f022 = C9278f0.f39110a;
            String jSONObject32 = jSONObject22.toString();
            AbstractC5444k.m9027g(jSONObject32, "toString(...)");
            String str62 = c9227a.f38887a;
            ArrayList m15596g2 = AbstractC9375p0.m15596g(C9278f0.m15435x(jSONObject32, i9, str62, str3, m15171b));
            C9278f0.f39111b.put(c9227a.m15385b(), m15171b);
            int max3 = Math.max(length, jSONObject22.optInt("total"));
            String m15595f2 = AbstractC9375p0.m15595f(str62);
            int max22 = Math.max(m15596g2.size(), max3);
            int i102 = i9 + length;
            if (length <= 0) {
            }
            AbstractC5444k.m9028h(str62, "service");
            AbstractC5444k.m9028h(str3, "user");
            String m8445p3 = AbstractC5147m.m8445p("https://img.cum.st/creator/", AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str62).toString(), '/'), "/", AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str3).toString(), '/'), "/header-full.webp");
            AbstractC5444k.m9028h(str62, "service");
            AbstractC5444k.m9028h(str3, "user");
            String m8445p22 = AbstractC5147m.m8445p("https://img.cum.st/creator/", AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str62).toString(), '/'), "/", AbstractC7049p.m12334F1(AbstractC7049p.m12333E1(str3).toString(), '/'), "/avatar.webp");
            if (jSONObject == null) {
            }
            if (m15414G == null) {
            }
            if (AbstractC7049p.m12354c1(m15414G)) {
            }
            if (AbstractC7049p.m12354c1(m15414G)) {
            }
            return new C9237b(m15171b, str2, m15595f2, max22, m15596g2, i102, z8, m8445p3, m8445p22, AbstractC9053G4.m15171b(m15414G));
        }
        return enumC2975a;
    }
}
