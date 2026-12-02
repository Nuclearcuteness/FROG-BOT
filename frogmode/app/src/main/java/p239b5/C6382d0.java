package p239b5;

import androidx.compose.p231ui.focus.AbstractC6093a;
import java.util.List;
import p026D.C0511s;
import p041E6.C0900B;
import p150R4.C3891g3;
import p159S4.C4155i0;
import p169T7.AbstractC4587d;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5112U;
import p188W.C5144k0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7972S3;
import p342n0.C10257p;
import p359p0.C10525d0;
import p359p0.C10548x;
import p408v0.AbstractC11418H;
import p408v0.C11427f;
import p408v0.C11428g;

/* renamed from: b5.d0 */
/* loaded from: classes3.dex */
public final class C6382d0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f25785n;

    /* renamed from: o */
    public final /* synthetic */ C10257p f25786o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f25787p;

    /* renamed from: q */
    public final /* synthetic */ String f25788q;

    /* renamed from: r */
    public final /* synthetic */ String f25789r;

    /* renamed from: s */
    public final /* synthetic */ C10257p f25790s;

    /* renamed from: t */
    public final /* synthetic */ int f25791t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5042c f25792u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f25793v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f25794w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f25795x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6382d0(List list, C10257p c10257p, InterfaceC5040a interfaceC5040a, String str, String str2, C10257p c10257p2, int i8, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        super(4);
        this.f25785n = list;
        this.f25786o = c10257p;
        this.f25787p = interfaceC5040a;
        this.f25788q = str;
        this.f25789r = str2;
        this.f25790s = c10257p2;
        this.f25791t = i8;
        this.f25792u = interfaceC5042c;
        this.f25793v = interfaceC5122Z;
        this.f25794w = interfaceC5122Z2;
        this.f25795x = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        C0511s c0511s = (C0511s) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(c0511s) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            InterfaceC6387g interfaceC6387g = (InterfaceC6387g) this.f25785n.get(intValue);
            c5155q.m8506Y(-1943405090);
            boolean m9023c = AbstractC5444k.m9023c(interfaceC6387g, C6379c.f25780a);
            C5112U c5112u = C5145l.f20694a;
            if (m9023c) {
                c5155q.m8506Y(-201237382);
                C11428g m7657s = AbstractC4587d.m7657s();
                c5155q.m8506Y(-1633490746);
                Object m8497O = c5155q.m8497O();
                if (m8497O == c5112u) {
                    m8497O = new C4155i0(this.f25793v, 9, this.f25794w);
                    c5155q.m8525i0(m8497O);
                }
                c5155q.m8536q(false);
                AbstractC6426z0.m10976b(390, 24, (InterfaceC5040a) m8497O, c5155q, null, "From your phone", m7657s, false);
                c5155q.m8536q(false);
            } else {
                boolean m9023c2 = AbstractC5444k.m9023c(interfaceC6387g, C6381d.f25784a);
                InterfaceC7738q interfaceC7738q = C7735n.f31624m;
                if (m9023c2) {
                    c5155q.m8506Y(-1943056031);
                    C11428g c11428g = AbstractC7972S3.f33317e;
                    if (c11428g == null) {
                        C11427f c11427f = new C11427f("Filled.Folder", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i9 = AbstractC11418H.f48460a;
                        C10525d0 c10525d0 = new C10525d0(C10548x.f44714b);
                        C5144k0 c5144k0 = new C5144k0(3);
                        c5144k0.m8413q(10.0f, 4.0f);
                        c5144k0.m8409m(4.0f);
                        c5144k0.m8407k(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        c5144k0.m8411o(2.0f, 18.0f);
                        c5144k0.m8407k(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                        c5144k0.m8410n(16.0f);
                        c5144k0.m8407k(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        c5144k0.m8420x(8.0f);
                        c5144k0.m8407k(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        c5144k0.m8410n(-8.0f);
                        c5144k0.m8412p(-2.0f, -2.0f);
                        c5144k0.m8405i();
                        C11427f.m18650a(c11427f, c5144k0.f20693a, 0, c10525d0);
                        c11428g = c11427f.m18651b();
                        AbstractC7972S3.f33317e = c11428g;
                    }
                    AbstractC6426z0.m10976b(6, 0, this.f25787p, c5155q, AbstractC6093a.m10257b(interfaceC7738q, this.f25786o), "From this TV", c11428g, !((Boolean) this.f25795x.getValue()).booleanValue());
                    c5155q.m8536q(false);
                } else {
                    c5155q.m8506Y(-1942706041);
                    boolean z8 = interfaceC6387g instanceof C6385f;
                    String str = z8 ? ((C6385f) interfaceC6387g).f25803a : interfaceC6387g instanceof C6377b ? ((C6377b) interfaceC6387g).f25777a.f5077b : null;
                    boolean m9023c3 = AbstractC5444k.m9023c(str, this.f25788q);
                    String str2 = interfaceC6387g instanceof C6377b ? ((C6377b) interfaceC6387g).f25777a.f5076a : z8 ? "Your photo" : this.f25789r;
                    if (m9023c3) {
                        interfaceC7738q = AbstractC6093a.m10257b(interfaceC7738q, this.f25790s);
                    }
                    c5155q.m8506Y(-1633490746);
                    InterfaceC5042c interfaceC5042c = this.f25792u;
                    boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8520g(str);
                    Object m8497O2 = c5155q.m8497O();
                    if (m8520g || m8497O2 == c5112u) {
                        m8497O2 = new C3891g3(1, str, interfaceC5042c);
                        c5155q.m8525i0(m8497O2);
                    }
                    c5155q.m8536q(false);
                    AbstractC6426z0.m10980f(str2, str, this.f25791t, m9023c3, (InterfaceC5040a) m8497O2, interfaceC7738q, c5155q, 0);
                    c5155q = c5155q;
                    c5155q.m8536q(false);
                }
            }
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
