package p239b5;

import android.content.Context;
import androidx.compose.p231ui.focus.AbstractC6093a;
import java.util.Iterator;
import java.util.List;
import p017C.C0404d;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p066H4.C1453f;
import p159S4.C4155i0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5046g;
import p188W.C5112U;
import p188W.C5145l;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p340m7.C10207e;
import p342n0.C10257p;

/* renamed from: b5.v0 */
/* loaded from: classes3.dex */
public final class C6418v0 extends AbstractC5445l implements InterfaceC5046g {

    /* renamed from: n */
    public final /* synthetic */ List f25902n;

    /* renamed from: o */
    public final /* synthetic */ C10257p f25903o;

    /* renamed from: p */
    public final /* synthetic */ boolean f25904p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f25905q;

    /* renamed from: r */
    public final /* synthetic */ boolean f25906r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f25907s;

    /* renamed from: t */
    public final /* synthetic */ Context f25908t;

    /* renamed from: u */
    public final /* synthetic */ C10207e f25909u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f25910v;

    /* renamed from: w */
    public final /* synthetic */ long f25911w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f25912x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f25913y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f25914z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6418v0(List list, C10257p c10257p, boolean z8, InterfaceC5122Z interfaceC5122Z, boolean z9, InterfaceC5040a interfaceC5040a, Context context, C10207e c10207e, InterfaceC5042c interfaceC5042c, long j8, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4) {
        super(4);
        this.f25902n = list;
        this.f25903o = c10257p;
        this.f25904p = z8;
        this.f25905q = interfaceC5122Z;
        this.f25906r = z9;
        this.f25907s = interfaceC5040a;
        this.f25908t = context;
        this.f25909u = c10207e;
        this.f25910v = interfaceC5042c;
        this.f25911w = j8;
        this.f25912x = interfaceC5122Z2;
        this.f25913y = interfaceC5122Z3;
        this.f25914z = interfaceC5122Z4;
    }

    @Override // p186V6.InterfaceC5046g
    /* renamed from: l */
    public final Object mo358l(Object obj, Object obj2, Object obj3, Object obj4) {
        int i8;
        InterfaceC5122Z interfaceC5122Z;
        Object obj5;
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
            C1453f c1453f = (C1453f) this.f25902n.get(intValue);
            c5155q.m8506Y(2060753968);
            String str = c1453f.f5078a;
            InterfaceC5122Z interfaceC5122Z2 = this.f25912x;
            Iterator it = ((List) interfaceC5122Z2.getValue()).iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                interfaceC5122Z = this.f25905q;
                if (!hasNext) {
                    obj5 = null;
                    break;
                }
                obj5 = it.next();
                if (AbstractC5444k.m9023c(((C1453f) obj5).f5078a, (String) interfaceC5122Z.getValue())) {
                    break;
                }
            }
            C1453f c1453f2 = (C1453f) obj5;
            if (c1453f2 == null) {
                c1453f2 = (C1453f) AbstractC1147p.m2299K0((List) interfaceC5122Z2.getValue());
            }
            boolean m9023c = AbstractC5444k.m9023c(str, c1453f2.f5078a);
            boolean m9023c2 = AbstractC5444k.m9023c(c1453f.f5078a, (String) interfaceC5122Z.getValue());
            InterfaceC7738q interfaceC7738q = C7735n.f31624m;
            if (m9023c) {
                interfaceC7738q = AbstractC6093a.m10257b(interfaceC7738q, this.f25903o);
            }
            InterfaceC7738q interfaceC7738q2 = interfaceC7738q;
            c5155q.m8506Y(-1224400529);
            boolean m8522h = c5155q.m8522h(this.f25904p) | c5155q.m8520g(c1453f) | c5155q.m8520g(interfaceC5122Z) | c5155q.m8522h(this.f25906r) | c5155q.m8520g(this.f25907s) | c5155q.m8524i(this.f25908t);
            C10207e c10207e = this.f25909u;
            boolean m8524i = m8522h | c5155q.m8524i(c10207e);
            Object m8497O = c5155q.m8497O();
            C5112U c5112u = C5145l.f20694a;
            if (m8524i || m8497O == c5112u) {
                C6414t0 c6414t0 = new C6414t0(this.f25904p, c1453f, this.f25906r, this.f25907s, this.f25913y, this.f25905q, this.f25908t, c10207e, this.f25914z);
                c5155q.m8525i0(c6414t0);
                m8497O = c6414t0;
            }
            InterfaceC5040a interfaceC5040a = (InterfaceC5040a) m8497O;
            c5155q.m8536q(false);
            c5155q.m8506Y(-1633490746);
            InterfaceC5042c interfaceC5042c = this.f25910v;
            boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8520g(c1453f);
            Object m8497O2 = c5155q.m8497O();
            if (m8520g || m8497O2 == c5112u) {
                m8497O2 = new C4155i0(interfaceC5042c, 10, c1453f);
                c5155q.m8525i0(m8497O2);
            }
            c5155q.m8536q(false);
            AbstractC6426z0.m10993s(c1453f, m9023c2, this.f25904p, interfaceC5040a, (InterfaceC5040a) m8497O2, this.f25911w, interfaceC7738q2, c5155q, 0);
            c5155q.m8536q(false);
        }
        return C0900B.f3255a;
    }
}
