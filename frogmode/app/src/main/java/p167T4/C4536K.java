package p167T4;

import androidx.compose.foundation.AbstractC6073h;
import androidx.compose.foundation.selection.AbstractC6086c;
import p000A.C0013n;
import p121O0.C3220h;
import p141Q4.AbstractC3682f;
import p141Q4.C3679c;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p415w.InterfaceC11657a0;

/* renamed from: T4.K */
/* loaded from: classes3.dex */
public final class C4536K implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ boolean f17551m;

    /* renamed from: n */
    public final /* synthetic */ boolean f17552n;

    /* renamed from: o */
    public final /* synthetic */ int f17553o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f17554p;

    public C4536K(boolean z8, boolean z9, int i8, InterfaceC5040a interfaceC5040a) {
        this.f17551m = z8;
        this.f17552n = z9;
        this.f17553o = i8;
        this.f17554p = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        InterfaceC7738q interfaceC7738q = (InterfaceC7738q) obj;
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        AbstractC5444k.m9028h(interfaceC7738q, "$this$composed");
        c5155q.m8506Y(1348461478);
        C3679c c3679c = (C3679c) c5155q.m8530l(AbstractC3682f.f13371a);
        c5155q.m8506Y(1849434622);
        Object m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
            m8497O = AbstractC10303E.m16463q(c5155q);
        }
        C0013n c0013n = (C0013n) m8497O;
        c5155q.m8536q(false);
        InterfaceC11657a0 interfaceC11657a0 = c3679c.m6847i() ? null : (InterfaceC11657a0) c5155q.m8530l(AbstractC6073h.f24371a);
        InterfaceC7738q m10241a = AbstractC6086c.m10241a(interfaceC7738q, this.f17551m, c0013n, interfaceC11657a0, this.f17552n, new C3220h(this.f17553o), this.f17554p);
        c5155q.m8536q(false);
        return m10241a;
    }
}
