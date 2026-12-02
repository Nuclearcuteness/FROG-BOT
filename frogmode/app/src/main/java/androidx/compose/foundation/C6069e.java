package androidx.compose.foundation;

import p000A.C0013n;
import p121O0.C3220h;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p349o.AbstractC10303E;
import p415w.InterfaceC11657a0;

/* renamed from: androidx.compose.foundation.e */
/* loaded from: classes3.dex */
public final class C6069e extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC11657a0 f24345n;

    /* renamed from: o */
    public final /* synthetic */ String f24346o;

    /* renamed from: p */
    public final /* synthetic */ C3220h f24347p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f24348q;

    /* renamed from: r */
    public final /* synthetic */ String f24349r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f24350s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6069e(InterfaceC11657a0 interfaceC11657a0, String str, C3220h c3220h, InterfaceC5040a interfaceC5040a, String str2, InterfaceC5040a interfaceC5040a2) {
        super(3);
        this.f24345n = interfaceC11657a0;
        this.f24346o = str;
        this.f24347p = c3220h;
        this.f24348q = interfaceC5040a;
        this.f24349r = str2;
        this.f24350s = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C5155q c5155q = (C5155q) obj2;
        ((Number) obj3).intValue();
        c5155q.m8506Y(-1525724089);
        Object m8497O = c5155q.m8497O();
        if (m8497O == C5145l.f20694a) {
            m8497O = AbstractC10303E.m16463q(c5155q);
        }
        C0013n c0013n = (C0013n) m8497O;
        InterfaceC7738q mo483j = AbstractC6073h.m10189a(C7735n.f31624m, c0013n, this.f24345n).mo483j(new CombinedClickableElement(c0013n, null, this.f24346o, this.f24347p, this.f24348q, this.f24349r, this.f24350s));
        c5155q.m8536q(false);
        return mo483j;
    }
}
