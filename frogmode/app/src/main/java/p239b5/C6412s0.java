package p239b5;

import android.app.Activity;
import android.content.Context;
import java.util.List;
import p041E6.C0900B;
import p066H4.C1453f;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p188W.InterfaceC5122Z;
import p193W4.C5370l1;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p320k5.C9002A7;
import p320k5.C9020C7;
import p320k5.C9047F7;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9137P7;
import p320k5.C9141Q2;
import p320k5.C9181U7;
import p320k5.C9203X2;
import p320k5.C9261d3;
import p320k5.C9402s0;
import p320k5.EnumC9062H4;
import p340m7.C10207e;

/* renamed from: b5.s0 */
/* loaded from: classes3.dex */
public final class C6412s0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f25879m;

    /* renamed from: n */
    public final /* synthetic */ Object f25880n;

    /* renamed from: o */
    public final /* synthetic */ Object f25881o;

    /* renamed from: p */
    public final /* synthetic */ Object f25882p;

    /* renamed from: q */
    public final /* synthetic */ Object f25883q;

    public /* synthetic */ C6412s0(Object obj, Object obj2, Object obj3, Object obj4, int i8) {
        this.f25879m = i8;
        this.f25881o = obj;
        this.f25882p = obj2;
        this.f25883q = obj3;
        this.f25880n = obj4;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f25880n;
        Object obj2 = this.f25883q;
        Object obj3 = this.f25882p;
        Object obj4 = this.f25881o;
        switch (this.f25879m) {
            case 0:
                Activity m6308M = AbstractC3487a.m6308M((Context) obj4);
                if (!(m6308M != null)) {
                    m6308M = null;
                }
                if (m6308M != null) {
                    List list = AbstractC6426z0.f25929a;
                    C1453f c1453f = (C1453f) obj3;
                    ((InterfaceC5122Z) obj).setValue(c1453f);
                    AbstractC7635F.m13243x((C10207e) obj2, null, null, new C6410r0(m6308M, c1453f, null), 3);
                    break;
                }
                break;
            case 1:
                String str = ((C9203X2) obj3).f38788a;
                AbstractC5444k.m9028h(str, "id");
                ((C9261d3) obj4).m15407d(new C5370l1(19, (C9137P7) obj2), str);
                ((InterfaceC5122Z) obj).setValue(Boolean.FALSE);
                break;
            case 2:
                C9402s0 c9402s0 = (C9402s0) obj2;
                EnumC9062H4 enumC9062H4 = (EnumC9062H4) obj3;
                if (c9402s0.m15638h(enumC9062H4)) {
                    C9181U7 m15643m = c9402s0.m15643m(enumC9062H4);
                    C9132P2 c9132p2 = (C9132P2) obj4;
                    m15643m.f38640b.m15341f(c9132p2);
                    if (enumC9062H4 != ((C9181U7) obj).f38639a) {
                        c9402s0.m15644n(enumC9062H4);
                    }
                    m15643m.m15318o(new C9002A7(c9132p2.f38350a));
                    break;
                }
                break;
            default:
                C9141Q2 c9141q2 = (C9141Q2) obj4;
                String str2 = c9141q2.f38401b;
                C9181U7 c9181u7 = (C9181U7) obj3;
                C9047F7 c9047f7 = (C9047F7) obj2;
                if (!c9141q2.f38403d) {
                    if (!c9181u7.f38639a.m15199b()) {
                        c9181u7.m15318o(new C9020C7(c9047f7.f37878a, c9141q2.f38404e, str2));
                        break;
                    } else {
                        C9132P2 c9132p22 = (C9132P2) obj;
                        c9181u7.f38640b.m15341f(c9132p22);
                        c9181u7.m15318o(new C9101L7(c9132p22.f38350a, 1));
                        break;
                    }
                } else {
                    c9181u7.m15318o(new C9047F7(c9047f7.f37878a, c9141q2.f38400a, str2));
                    break;
                }
        }
        return c0900b;
    }
}
