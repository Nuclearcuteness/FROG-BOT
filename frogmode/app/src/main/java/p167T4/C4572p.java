package p167T4;

import p015B6.C0377o;
import p041E6.C0900B;
import p100L4.EnumC2941u;
import p184V4.AbstractC4912E0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p239b5.AbstractC6419w;
import p261e0.C6928a;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p320k5.C9181U7;
import p329l5.AbstractC9761T2;
import p329l5.AbstractC9778V1;

/* renamed from: T4.p */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4572p implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f17740m;

    /* renamed from: n */
    public final /* synthetic */ int f17741n;

    /* renamed from: o */
    public final /* synthetic */ int f17742o;

    /* renamed from: p */
    public final /* synthetic */ Object f17743p;

    /* renamed from: q */
    public final /* synthetic */ Object f17744q;

    /* renamed from: r */
    public final /* synthetic */ Object f17745r;

    public /* synthetic */ C4572p(InterfaceC7738q interfaceC7738q, C0377o c0377o, C6928a c6928a, int i8, int i9) {
        this.f17740m = 2;
        this.f17744q = interfaceC7738q;
        this.f17743p = c0377o;
        this.f17745r = c6928a;
        this.f17741n = i8;
        this.f17742o = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17740m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f17741n | 1);
                C6928a c6928a = (C6928a) this.f17745r;
                AbstractC4582z.m7612k((InterfaceC5040a) this.f17743p, (InterfaceC7738q) this.f17744q, c6928a, (C5155q) obj, m8587h0, this.f17742o);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f17741n | 1);
                EnumC4526A enumC4526A = (EnumC4526A) this.f17745r;
                AbstractC4582z.m7610i((String) this.f17743p, (C7735n) this.f17744q, enumC4526A, (C5155q) obj, m8587h02, this.f17742o);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f17741n | 1);
                C6928a c6928a2 = (C6928a) this.f17745r;
                AbstractC4912E0.m8171h((InterfaceC7738q) this.f17744q, (C0377o) this.f17743p, c6928a2, (C5155q) obj, m8587h03, this.f17742o);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(this.f17741n | 1);
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f17744q;
                AbstractC6419w.m10968a((String) this.f17745r, (InterfaceC5040a) this.f17743p, interfaceC7738q, (C5155q) obj, m8587h04, this.f17742o);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int m8587h05 = AbstractC5157r.m8587h0(this.f17741n | 1);
                String str = (String) this.f17745r;
                AbstractC9778V1.m15956r((String) this.f17743p, (InterfaceC7738q) this.f17744q, str, (C5155q) obj, m8587h05, this.f17742o);
                break;
            case 5:
                ((Integer) obj2).getClass();
                int m8587h06 = AbstractC5157r.m8587h0(this.f17741n | 1);
                InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) this.f17744q;
                AbstractC9778V1.m15943e((EnumC2941u) this.f17745r, (InterfaceC5040a) this.f17743p, interfaceC7738q2, (C5155q) obj, m8587h06, this.f17742o);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h07 = AbstractC5157r.m8587h0(this.f17741n | 1);
                C6928a c6928a3 = (C6928a) this.f17745r;
                AbstractC9761T2.m15922k((C9181U7) this.f17743p, (String) this.f17744q, c6928a3, (C5155q) obj, m8587h07, this.f17742o);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4572p(Object obj, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8, int i9, int i10) {
        this.f17740m = i10;
        this.f17745r = obj;
        this.f17743p = interfaceC5040a;
        this.f17744q = interfaceC7738q;
        this.f17741n = i8;
        this.f17742o = i9;
    }

    public /* synthetic */ C4572p(Object obj, Object obj2, Object obj3, int i8, int i9, int i10) {
        this.f17740m = i10;
        this.f17743p = obj;
        this.f17744q = obj2;
        this.f17745r = obj3;
        this.f17741n = i8;
        this.f17742o = i9;
    }
}
