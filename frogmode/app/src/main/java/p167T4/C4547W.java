package p167T4;

import androidx.compose.foundation.layout.AbstractC6079e;
import java.util.List;
import p008B.C0183B;
import p041E6.C0900B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p188W.C5145l;
import p188W.C5155q;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p295i0.C7735n;

/* renamed from: T4.W */
/* loaded from: classes3.dex */
public final class C4547W implements InterfaceC5045f {

    /* renamed from: m */
    public final /* synthetic */ String f17631m;

    /* renamed from: n */
    public final /* synthetic */ List f17632n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5045f f17633o;

    /* renamed from: p */
    public final /* synthetic */ String f17634p;

    /* renamed from: q */
    public final /* synthetic */ EnumC4526A f17635q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5042c f17636r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5042c f17637s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5042c f17638t;

    /* renamed from: u */
    public final /* synthetic */ Object f17639u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f17640v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f17641w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5042c f17642x;

    /* renamed from: y */
    public final /* synthetic */ boolean f17643y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5040a f17644z;

    public C4547W(String str, List list, InterfaceC5045f interfaceC5045f, String str2, EnumC4526A enumC4526A, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5042c interfaceC5042c3, Object obj, InterfaceC5042c interfaceC5042c4, InterfaceC5042c interfaceC5042c5, InterfaceC5042c interfaceC5042c6, boolean z8, InterfaceC5040a interfaceC5040a) {
        this.f17631m = str;
        this.f17632n = list;
        this.f17633o = interfaceC5045f;
        this.f17634p = str2;
        this.f17635q = enumC4526A;
        this.f17636r = interfaceC5042c;
        this.f17637s = interfaceC5042c2;
        this.f17638t = interfaceC5042c3;
        this.f17639u = obj;
        this.f17640v = interfaceC5042c4;
        this.f17641w = interfaceC5042c5;
        this.f17642x = interfaceC5042c6;
        this.f17643y = z8;
        this.f17644z = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5045f
    /* renamed from: e */
    public final Object mo360e(Object obj, Object obj2, Object obj3) {
        C0183B c0183b = (C0183B) obj;
        C5155q c5155q = (C5155q) obj2;
        int intValue = ((Number) obj3).intValue();
        AbstractC5444k.m9028h(c0183b, "$this$MidnightDialogHost");
        if ((intValue & 6) == 0) {
            intValue |= c5155q.m8520g(c0183b) ? 4 : 2;
        }
        int i8 = intValue;
        if ((i8 & 19) == 18 && c5155q.m8487E()) {
            c5155q.m8500S();
        } else {
            c5155q.m8506Y(-845052407);
            String str = this.f17631m;
            if (str != null && !AbstractC7049p.m12354c1(str)) {
                AbstractC4537L.m7584b(0, 2, c5155q, null, str);
                AbstractC4759u.m7893n(c5155q, AbstractC6079e.m10221l(C7735n.f31624m, 6));
            }
            c5155q.m8536q(false);
            c5155q.m8506Y(-845047505);
            for (Object obj4 : this.f17632n) {
                String str2 = (String) this.f17636r.mo350c(obj4);
                String str3 = (String) this.f17637s.mo350c(obj4);
                String str4 = (String) this.f17638t.mo350c(obj4);
                boolean m9023c = AbstractC5444k.m9023c(obj4, this.f17639u);
                boolean booleanValue = ((Boolean) this.f17640v.mo350c(obj4)).booleanValue();
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) this.f17641w.mo350c(obj4);
                c5155q.m8506Y(-1224400529);
                InterfaceC5042c interfaceC5042c = this.f17642x;
                boolean m8520g = c5155q.m8520g(interfaceC5042c) | c5155q.m8524i(obj4);
                boolean z8 = this.f17643y;
                boolean m8522h = m8520g | c5155q.m8522h(z8);
                InterfaceC5040a interfaceC5040a = this.f17644z;
                boolean m8520g2 = m8522h | c5155q.m8520g(interfaceC5040a);
                Object m8497O = c5155q.m8497O();
                if (m8520g2 || m8497O == C5145l.f20694a) {
                    C4546V c4546v = new C4546V(interfaceC5042c, obj4, z8, interfaceC5040a, 0);
                    c5155q.m8525i0(c4546v);
                    m8497O = c4546v;
                }
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) m8497O;
                c5155q.m8536q(false);
                C5155q c5155q2 = c5155q;
                AbstractC4537L.m7583a(str2, m9023c, interfaceC5040a2, null, str3, str4, booleanValue, false, interfaceC5044e, c5155q2, 0, 392);
                c5155q = c5155q2;
            }
            C5155q c5155q3 = c5155q;
            c5155q3.m8536q(false);
            c5155q3.m8506Y(-845032040);
            InterfaceC5045f interfaceC5045f = this.f17633o;
            if (interfaceC5045f != null) {
                interfaceC5045f.mo360e(c0183b, c5155q3, Integer.valueOf(i8 & 14));
            }
            c5155q3.m8536q(false);
            String str5 = this.f17634p;
            if (str5 != null && !AbstractC7049p.m12354c1(str5)) {
                AbstractC4582z.m7610i(this.f17634p, null, this.f17635q, c5155q3, 0, 2);
            }
        }
        return C0900B.f3255a;
    }
}
