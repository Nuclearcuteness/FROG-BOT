package p162T;

import p004A3.C0137k;
import p041E6.C0900B;
import p062H0.C1355K;
import p121O0.AbstractC3222j;
import p121O0.AbstractC3234v;
import p121O0.C3213a;
import p121O0.C3223k;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6566e;
import p340m7.C10207e;

/* renamed from: T.n1 */
/* loaded from: classes3.dex */
public final class C4396n1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ C4221B2 f16934n;

    /* renamed from: o */
    public final /* synthetic */ String f16935o;

    /* renamed from: p */
    public final /* synthetic */ String f16936p;

    /* renamed from: q */
    public final /* synthetic */ String f16937q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f16938r;

    /* renamed from: s */
    public final /* synthetic */ C10207e f16939s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4396n1(C4221B2 c4221b2, String str, String str2, String str3, InterfaceC5040a interfaceC5040a, C10207e c10207e) {
        super(1);
        this.f16934n = c4221b2;
        this.f16935o = str;
        this.f16936p = str2;
        this.f16937q = str3;
        this.f16938r = interfaceC5040a;
        this.f16939s = c10207e;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object, java.util.Map] */
    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C3223k c3223k = (C3223k) obj;
        C4381k1 c4381k1 = new C4381k1(0, this.f16938r);
        InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
        c3223k.m5610h(AbstractC3222j.f11615t, new C3213a(this.f16935o, c4381k1));
        C4221B2 c4221b2 = this.f16934n;
        EnumC4226C2 enumC4226C2 = (EnumC4226C2) c4221b2.f15815b.f17955g.getValue();
        EnumC4226C2 enumC4226C22 = EnumC4226C2.f15832o;
        C10207e c10207e = this.f16939s;
        if (enumC4226C2 == enumC4226C22) {
            c3223k.m5610h(AbstractC3222j.f11613r, new C3213a(this.f16936p, new C1355K(c4221b2, c10207e, c4221b2, 3)));
        } else if (c4221b2.f15815b.m7678d().f17818a.containsKey(enumC4226C22)) {
            c3223k.m5610h(AbstractC3222j.f11614s, new C3213a(this.f16937q, new C0137k(c4221b2, 11, c10207e)));
        }
        return C0900B.f3255a;
    }
}
