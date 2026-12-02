package p239b5;

import java.util.List;
import p041E6.C0900B;
import p043F.C0966e;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p188W.InterfaceC5122Z;
import p244c1.C6457l;
import p293h7.AbstractC7635F;
import p320k5.EnumC8999A4;
import p329l5.C9948n5;
import p340m7.C10207e;
import p350o0.C10333c;

/* renamed from: b5.J */
/* loaded from: classes3.dex */
public final /* synthetic */ class C6359J implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f25682m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5040a f25683n;

    /* renamed from: o */
    public final /* synthetic */ Object f25684o;

    /* renamed from: p */
    public final /* synthetic */ Object f25685p;

    /* renamed from: q */
    public final /* synthetic */ Object f25686q;

    /* renamed from: r */
    public final /* synthetic */ Object f25687r;

    /* renamed from: s */
    public final /* synthetic */ Object f25688s;

    public /* synthetic */ C6359J(InterfaceC5040a interfaceC5040a, EnumC8999A4 enumC8999A4, C0966e c0966e, List list, C10207e c10207e, InterfaceC5122Z interfaceC5122Z) {
        this.f25683n = interfaceC5040a;
        this.f25684o = enumC8999A4;
        this.f25685p = c0966e;
        this.f25686q = list;
        this.f25687r = c10207e;
        this.f25688s = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f25682m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(224263);
                AbstractC6426z0.m10984j((String) this.f25684o, (String) this.f25685p, (String) this.f25686q, (InterfaceC5042c) this.f25688s, this.f25683n, (String) this.f25687r, (C5155q) obj, m8587h0);
                break;
            default:
                C10333c c10333c = (C10333c) obj;
                C6457l c6457l = (C6457l) obj2;
                boolean z8 = C10333c.m16533f(c10333c.f44133a) < ((float) ((int) (c6457l.f25998a >> 32))) * 0.3f;
                boolean z9 = C10333c.m16533f(c10333c.f44133a) > ((float) ((int) (c6457l.f25998a >> 32))) * 0.7f;
                if (z8 || z9) {
                    if (((EnumC8999A4) this.f25684o) != EnumC8999A4.f37678p) {
                        z8 = z9;
                    }
                    C0966e c0966e = (C0966e) this.f25685p;
                    int m6301E = AbstractC3487a.m6301E(c0966e.m2050j() + (z8 ? 1 : -1), 0, ((List) this.f25686q).size());
                    ((InterfaceC5040a) ((InterfaceC5122Z) this.f25688s).getValue()).mo15a();
                    AbstractC7635F.m13243x((C10207e) this.f25687r, null, null, new C9948n5(c0966e, m6301E, null), 3);
                } else {
                    this.f25683n.mo15a();
                }
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C6359J(String str, String str2, String str3, InterfaceC5042c interfaceC5042c, InterfaceC5040a interfaceC5040a, String str4, int i8) {
        this.f25684o = str;
        this.f25685p = str2;
        this.f25686q = str3;
        this.f25688s = interfaceC5042c;
        this.f25683n = interfaceC5040a;
        this.f25687r = str4;
    }
}
