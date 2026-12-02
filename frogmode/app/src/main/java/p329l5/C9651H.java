package p329l5;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p281g4.C7484a;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9277f;
import p320k5.C9278f0;

/* renamed from: l5.H */
/* loaded from: classes3.dex */
public final class C9651H extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5122Z f40722q;

    /* renamed from: r */
    public final /* synthetic */ int f40723r;

    /* renamed from: s */
    public final /* synthetic */ Context f40724s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9651H(InterfaceC5122Z interfaceC5122Z, int i8, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40722q = interfaceC5122Z;
        this.f40723r = i8;
        this.f40724s = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9651H c9651h = (C9651H) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9651h.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9651H(this.f40722q, this.f40723r, this.f40724s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object obj2;
        String str;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Iterator it = ((List) this.f40722q.getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (((C9132P2) obj2).f38350a == this.f40723r) {
                break;
            }
        }
        C9132P2 c9132p2 = (C9132P2) obj2;
        if (c9132p2 != null) {
            C9278f0 c9278f0 = C9278f0.f39110a;
            C9277f m15424j = C9278f0.m15424j(c9132p2.f38365p);
            if (m15424j != null && (str = (String) AbstractC1147p.m2301M0(m15424j.f39106a)) != null) {
                Context context = this.f40724s;
                C7484a.m13007a(context).m13010b(AbstractC9778V1.m15960v(context, str, new Integer(1080), new Integer(1920)));
            }
        }
        return C0900B.f3255a;
    }
}
