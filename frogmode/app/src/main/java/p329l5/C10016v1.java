package p329l5;

import androidx.compose.foundation.layout.AbstractC6075a;
import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p159S4.C4079I;
import p162T.AbstractC4362g2;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5046g;
import p188W.C5130d0;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5445l;
import p261e0.AbstractC6929b;
import p295i0.C7735n;
import p320k5.C9180U6;
import p320k5.C9321j3;
import p396t3.C11122w;

/* renamed from: l5.v1 */
/* loaded from: classes3.dex */
public final class C10016v1 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f42944n;

    /* renamed from: o */
    public final /* synthetic */ List f42945o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5122Z f42946p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f42947q;

    /* renamed from: r */
    public final /* synthetic */ String f42948r;

    /* renamed from: s */
    public final /* synthetic */ List f42949s;

    /* renamed from: t */
    public final /* synthetic */ C5130d0 f42950t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42951u;

    /* renamed from: v */
    public final /* synthetic */ C9180U6 f42952v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10016v1(List list, List list2, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, String str, List list3, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z3, C9180U6 c9180u6) {
        super(4);
        this.f42944n = list;
        this.f42945o = list2;
        this.f42946p = interfaceC5122Z;
        this.f42947q = interfaceC5122Z2;
        this.f42948r = str;
        this.f42949s = list3;
        this.f42950t = c5130d0;
        this.f42951u = interfaceC5122Z3;
        this.f42952v = c9180u6;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        C0404d c0404d = (C0404d) obj;
        int intValue = ((Number) obj2).intValue();
        C5155q c5155q = (C5155q) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i8 = (c5155q.m8520g(c0404d) ? 4 : 2) | intValue2;
        } else {
            i8 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i8 |= c5155q.m8516e(intValue) ? 32 : 16;
        }
        if ((i8 & 147) == 146 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            int intValue3 = ((Number) this.f42944n.get(intValue)).intValue();
            c5155q.m8506Y(-1469351268);
            List list = this.f42945o;
            C9321j3 c9321j3 = (C9321j3) list.get(intValue3);
            C5130d0 c5130d0 = this.f42950t;
            String valueOf = (intValue3 == c5130d0.m8389f() && ((Boolean) this.f42951u.getValue()).booleanValue()) ? "Playing" : String.valueOf(intValue3 + 1);
            c5155q.m8506Y(-1224400529);
            InterfaceC5122Z interfaceC5122Z = this.f42946p;
            boolean m8524i = c5155q.m8524i(list) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8520g(this.f42947q) | c5155q.m8520g(this.f42948r) | c5155q.m8524i(this.f42949s) | c5155q.m8520g(c5130d0) | c5155q.m8516e(intValue3);
            Object m8497O = c5155q.m8497O();
            if (m8524i || m8497O == C5145l.f20694a) {
                C9890h1 c9890h1 = new C9890h1(intValue3, interfaceC5122Z, this.f42947q, this.f42950t, this.f42948r, this.f42945o, this.f42949s);
                c5155q.m8525i0(c9890h1);
                m8497O = c9890h1;
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
            c5155q.m8536q(false);
            AbstractC4362g2.m7469d(interfaceC5040a, AbstractC6075a.m10199j(AbstractC6079e.m10214e(C7735n.f31624m, 1.0f), 16, 0.0f, 2), ((C11122w) interfaceC5122Z.getValue()) != null, null, null, null, null, AbstractC6929b.m12224b(-1452936993, new C4079I(this.f42952v, valueOf, c9321j3, 17), c5155q), c5155q, 805306416, 504);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
