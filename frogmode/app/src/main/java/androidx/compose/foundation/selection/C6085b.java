package androidx.compose.foundation.selection;

import androidx.compose.foundation.AbstractC6073h;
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

/* renamed from: androidx.compose.foundation.selection.b */
/* loaded from: classes3.dex */
public final class C6085b extends AbstractC5445l implements InterfaceC5045f {

    /* renamed from: n */
    public final /* synthetic */ InterfaceC11657a0 f24453n;

    /* renamed from: o */
    public final /* synthetic */ boolean f24454o;

    /* renamed from: p */
    public final /* synthetic */ boolean f24455p;

    /* renamed from: q */
    public final /* synthetic */ C3220h f24456q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f24457r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6085b(InterfaceC11657a0 interfaceC11657a0, boolean z8, boolean z9, C3220h c3220h, InterfaceC5040a interfaceC5040a) {
        super(3);
        this.f24453n = interfaceC11657a0;
        this.f24454o = z8;
        this.f24455p = z9;
        this.f24456q = c3220h;
        this.f24457r = interfaceC5040a;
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
        InterfaceC7738q mo483j = AbstractC6073h.m10189a(C7735n.f31624m, c0013n, this.f24453n).mo483j(new SelectableElement(this.f24454o, c0013n, null, this.f24455p, this.f24456q, this.f24457r));
        c5155q.m8536q(false);
        return mo483j;
    }
}
