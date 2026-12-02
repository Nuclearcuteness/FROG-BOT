package androidx.compose.foundation;

import p000A.C0013n;
import p121O0.C3220h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.AbstractC7739r;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p415w.InterfaceC11657a0;
import p415w.InterfaceC11667f0;

/* renamed from: androidx.compose.foundation.d */
/* loaded from: classes.dex */
public final class C6068d extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ String f24340n;

    /* renamed from: o */
    public final /* synthetic */ C3220h f24341o;

    /* renamed from: p */
    public final /* synthetic */ String f24342p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f24343q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f24344r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6068d(String str, C3220h c3220h, String str2, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2) {
        super(3);
        this.f24340n = str;
        this.f24341o = c3220h;
        this.f24342p = str2;
        this.f24343q = interfaceC5040a;
        this.f24344r = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0013n c0013n;
        InterfaceC7738q mo483j;
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        c5155q.m8506Y(1969174843);
        InterfaceC11657a0 interfaceC11657a0 = (InterfaceC11657a0) c5155q.m8530l(AbstractC6073h.f24371a);
        boolean z8 = interfaceC11657a0 instanceof InterfaceC11667f0;
        if (z8) {
            c5155q.m8506Y(-1726989699);
            c5155q.m8536q(false);
            c0013n = null;
        } else {
            c5155q.m8506Y(-1726881726);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = AbstractC10303E.m16463q(c5155q);
            }
            c0013n = (C0013n) m8497O;
            c5155q.m8536q(false);
        }
        C0013n c0013n2 = c0013n;
        String str = this.f24340n;
        C3220h c3220h = this.f24341o;
        String str2 = this.f24342p;
        InterfaceC5040a interfaceC5040a = this.f24343q;
        InterfaceC5040a interfaceC5040a2 = this.f24344r;
        if (z8) {
            mo483j = new CombinedClickableElement(c0013n2, (InterfaceC11667f0) interfaceC11657a0, str, c3220h, interfaceC5040a2, str2, interfaceC5040a);
        } else if (interfaceC11657a0 == null) {
            mo483j = new CombinedClickableElement(c0013n2, null, str, c3220h, interfaceC5040a2, str2, interfaceC5040a);
        } else {
            C7735n c7735n = C7735n.f31624m;
            mo483j = c0013n2 != null ? AbstractC6073h.m10189a(c7735n, c0013n2, interfaceC11657a0).mo483j(new CombinedClickableElement(c0013n2, null, str, c3220h, interfaceC5040a2, str2, interfaceC5040a)) : AbstractC7739r.m13358a(c7735n, new C6069e(interfaceC11657a0, str, c3220h, interfaceC5040a2, str2, interfaceC5040a));
        }
        c5155q.m8536q(false);
        return mo483j;
    }
}
