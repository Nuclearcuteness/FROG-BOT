package p162T;

import p026D.C0513u;
import p041E6.C0900B;
import p041E6.InterfaceC0906e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p248c5.AbstractC6537b;
import p261e0.C6928a;
import p278g1.C7388o;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p407v.C11363c;
import p424x.AbstractC11883n;
import p424x.C11870a;
import p424x.C11875f;
import p424x.C11881l;

/* renamed from: T.h */
/* loaded from: classes3.dex */
public final class C4364h extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f16715n;

    /* renamed from: o */
    public final /* synthetic */ Object f16716o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC0906e f16717p;

    /* renamed from: q */
    public final /* synthetic */ int f16718q;

    /* renamed from: r */
    public final /* synthetic */ Object f16719r;

    /* renamed from: s */
    public final /* synthetic */ Object f16720s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4364h(InterfaceC5040a interfaceC5040a, Object obj, Object obj2, C6928a c6928a, int i8, int i9) {
        super(2);
        this.f16715n = i9;
        this.f16716o = interfaceC5040a;
        this.f16719r = obj;
        this.f16720s = obj2;
        this.f16717p = c6928a;
        this.f16718q = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f16715n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f16718q | 1);
                C6928a c6928a = (C6928a) this.f16717p;
                AbstractC4369i.m7485d((InterfaceC5040a) this.f16716o, (C7735n) this.f16719r, (C7388o) this.f16720s, c6928a, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f16718q | 1);
                C6928a c6928a2 = (C6928a) this.f16717p;
                AbstractC4283O0.m7422d((InterfaceC5040a) this.f16716o, (C4421s1) this.f16719r, (C11363c) this.f16720s, c6928a2, (C5155q) obj, m8587h02);
                break;
            case 2:
                ((Number) obj2).intValue();
                int m8587h03 = AbstractC5157r.m8587h0(this.f16718q) | 1;
                Object obj3 = this.f16719r;
                Object obj4 = this.f16720s;
                ((C6928a) this.f16717p).m12220h(this.f16716o, obj3, obj4, (C5155q) obj, m8587h03);
                break;
            case 3:
                ((Number) obj2).intValue();
                int m8587h04 = AbstractC5157r.m8587h0(this.f16718q | 1);
                C0513u c0513u = (C0513u) this.f16717p;
                AbstractC6537b.m11496a((C11881l) this.f16719r, (InterfaceC5040a) this.f16716o, (InterfaceC7738q) this.f16720s, c0513u, (C5155q) obj, m8587h04);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h05 = AbstractC5157r.m8587h0(this.f16718q | 1);
                C0513u c0513u2 = (C0513u) this.f16717p;
                AbstractC11883n.m19064d((C11875f) this.f16719r, (InterfaceC5040a) this.f16716o, (C11870a) this.f16720s, c0513u2, (C5155q) obj, m8587h05);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4364h(C6928a c6928a, Object obj, Object obj2, Object obj3, int i8) {
        super(2);
        this.f16715n = 2;
        this.f16717p = c6928a;
        this.f16716o = obj;
        this.f16719r = obj2;
        this.f16720s = obj3;
        this.f16718q = i8;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4364h(Object obj, InterfaceC5040a interfaceC5040a, Object obj2, C0513u c0513u, int i8, int i9) {
        super(2);
        this.f16715n = i9;
        this.f16719r = obj;
        this.f16716o = interfaceC5040a;
        this.f16720s = obj2;
        this.f16717p = c0513u;
        this.f16718q = i8;
    }
}
