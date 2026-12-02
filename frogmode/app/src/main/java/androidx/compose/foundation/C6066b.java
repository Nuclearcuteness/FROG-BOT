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

/* renamed from: androidx.compose.foundation.b */
/* loaded from: classes.dex */
public final class C6066b extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ boolean f24331n;

    /* renamed from: o */
    public final /* synthetic */ String f24332o;

    /* renamed from: p */
    public final /* synthetic */ C3220h f24333p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f24334q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6066b(boolean z8, String str, C3220h c3220h, InterfaceC5040a interfaceC5040a) {
        super(3);
        this.f24331n = z8;
        this.f24332o = str;
        this.f24333p = c3220h;
        this.f24334q = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0013n c0013n;
        InterfaceC7738q mo483j;
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        c5155q.m8506Y(-756081143);
        InterfaceC11657a0 interfaceC11657a0 = (InterfaceC11657a0) c5155q.m8530l(AbstractC6073h.f24371a);
        boolean z8 = interfaceC11657a0 instanceof InterfaceC11667f0;
        if (z8) {
            c5155q.m8506Y(617140216);
            c5155q.m8536q(false);
            c0013n = null;
        } else {
            c5155q.m8506Y(617248189);
            Object m8497O = c5155q.m8497O();
            if (m8497O == C5145l.f20694a) {
                m8497O = AbstractC10303E.m16463q(c5155q);
            }
            c0013n = (C0013n) m8497O;
            c5155q.m8536q(false);
        }
        C0013n c0013n2 = c0013n;
        boolean z9 = this.f24331n;
        String str = this.f24332o;
        C3220h c3220h = this.f24333p;
        InterfaceC5040a interfaceC5040a = this.f24334q;
        if (z8) {
            mo483j = new ClickableElement(c0013n2, (InterfaceC11667f0) interfaceC11657a0, z9, str, c3220h, interfaceC5040a);
        } else if (interfaceC11657a0 == null) {
            mo483j = new ClickableElement(c0013n2, null, z9, str, c3220h, interfaceC5040a);
        } else {
            C7735n c7735n = C7735n.f31624m;
            mo483j = c0013n2 != null ? AbstractC6073h.m10189a(c7735n, c0013n2, interfaceC11657a0).mo483j(new ClickableElement(c0013n2, null, z9, str, c3220h, interfaceC5040a)) : AbstractC7739r.m13358a(c7735n, new C6067c(interfaceC11657a0, z9, str, c3220h, interfaceC5040a));
        }
        c5155q.m8536q(false);
        return mo483j;
    }
}
