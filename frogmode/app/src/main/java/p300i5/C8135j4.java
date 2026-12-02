package p300i5;

import com.anilili.data.model.StreamItem;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p100L4.EnumC2926p;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p172U1.C4662M;
import p172U1.C4718v0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p188W.C5132e0;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.j4 */
/* loaded from: classes3.dex */
public final class C8135j4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ List f34649q;

    /* renamed from: r */
    public final /* synthetic */ C5136g0 f34650r;

    /* renamed from: s */
    public final /* synthetic */ C5136g0 f34651s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f34652t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f34653u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f34654v;

    /* renamed from: w */
    public final /* synthetic */ StreamItem f34655w;

    /* renamed from: x */
    public final /* synthetic */ C5132e0 f34656x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8135j4(List list, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5136g0 c5136g03, StreamItem streamItem, C5132e0 c5132e0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34649q = list;
        this.f34650r = c5136g0;
        this.f34651s = c5136g02;
        this.f34652t = interfaceC5122Z;
        this.f34653u = interfaceC5122Z2;
        this.f34654v = c5136g03;
        this.f34655w = streamItem;
        this.f34656x = c5132e0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C8135j4 c8135j4 = (C8135j4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c8135j4.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8135j4(this.f34649q, this.f34650r, this.f34651s, this.f34652t, this.f34653u, this.f34654v, this.f34655w, this.f34656x, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        List m13805M;
        Integer m5218b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        List list = AbstractC8276x5.f35673a;
        C11122w c11122w = (C11122w) this.f34650r.getValue();
        C0900B c0900b = C0900B.f3255a;
        if (c11122w != null) {
            C5136g0 c5136g0 = this.f34651s;
            if (!((Boolean) c5136g0.getValue()).booleanValue() && ((Integer) this.f34652t.getValue()) == null) {
                InterfaceC5122Z interfaceC5122Z = this.f34653u;
                if (((EnumC2926p) interfaceC5122Z.getValue()) != EnumC2926p.f10568q) {
                    C4662M mo5676O0 = c11122w.mo5676O0();
                    String str = mo5676O0 != null ? mo5676O0.f18120a : null;
                    C5136g0 c5136g02 = this.f34654v;
                    if (AbstractC5444k.m9023c(str, ((StreamItem) c5136g02.getValue()).getUrl()) && c11122w.mo5700b() == 3 && (m5218b = ((EnumC2926p) interfaceC5122Z.getValue()).m5218b((m13805M = AbstractC8276x5.m13805M(c11122w, this.f34649q)))) != null) {
                        int intValue = m5218b.intValue();
                        Integer num = ((EnumC2926p) interfaceC5122Z.getValue()).f10575o;
                        boolean z8 = true;
                        boolean z9 = num != null && intValue > num.intValue();
                        boolean m13822b0 = AbstractC8276x5.m13822b0(c11122w, intValue);
                        if (m13822b0) {
                            C4718v0 mo5747y0 = c11122w.mo5747y0();
                            AbstractC5444k.m9027g(mo5747y0, "getTrackSelectionParameters(...)");
                            c11122w.mo5729p0(mo5747y0.mo1404a().mo1393d(2).mo1394e().mo1403p(2, false).mo1397j(Integer.MAX_VALUE, intValue).mo1391b());
                        } else {
                            z8 = AbstractC8276x5.m13845q(this.f34655w, this.f34649q, c5136g02, this.f34656x, this.f34652t, c11122w, new Integer(intValue));
                        }
                        if (z8) {
                            c5136g0.setValue(Boolean.TRUE);
                            C3057n0 c3057n0 = C3057n0.f11008a;
                            String str2 = ((EnumC2926p) interfaceC5122Z.getValue()).f10573m;
                            String str3 = m13822b0 ? "adaptive-ceiling" : "separate-stream";
                            StringBuilder m8450u = AbstractC5147m.m8450u("PlayerSurface default quality=", intValue, str2, " target=", "p mode=");
                            m8450u.append(str3);
                            m8450u.append(" fallbackToLowest=");
                            m8450u.append(z9);
                            m8450u.append(" heights=");
                            m8450u.append(m13805M);
                            c3057n0.m5415e(m8450u.toString());
                        }
                    }
                }
            }
        }
        return c0900b;
    }
}
