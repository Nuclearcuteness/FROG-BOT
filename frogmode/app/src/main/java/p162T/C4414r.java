package p162T;

import p008B.C0241l0;
import p041E6.C0900B;
import p044F0.InterfaceC1031j;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p195W6.AbstractC5445l;
import p261e0.C6928a;
import p295i0.InterfaceC7725d;
import p295i0.InterfaceC7738q;
import p333m0.AbstractC10108l;
import p359p0.C10550z;
import p400u0.AbstractC11205b;

/* renamed from: T.r */
/* loaded from: classes3.dex */
public final class C4414r extends AbstractC5445l implements InterfaceC5044e {

    /* renamed from: n */
    public final /* synthetic */ int f17021n = 0;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC7738q f17022o;

    /* renamed from: p */
    public final /* synthetic */ float f17023p;

    /* renamed from: q */
    public final /* synthetic */ int f17024q;

    /* renamed from: r */
    public final /* synthetic */ int f17025r;

    /* renamed from: s */
    public final /* synthetic */ Object f17026s;

    /* renamed from: t */
    public final /* synthetic */ Object f17027t;

    /* renamed from: u */
    public final /* synthetic */ Object f17028u;

    /* renamed from: v */
    public final /* synthetic */ Object f17029v;

    /* renamed from: w */
    public final /* synthetic */ Object f17030w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4414r(C6928a c6928a, InterfaceC7738q interfaceC7738q, C6928a c6928a2, C6928a c6928a3, float f8, C0241l0 c0241l0, C4262J3 c4262j3, int i8, int i9) {
        super(2);
        this.f17026s = c6928a;
        this.f17022o = interfaceC7738q;
        this.f17027t = c6928a2;
        this.f17028u = c6928a3;
        this.f17023p = f8;
        this.f17029v = c0241l0;
        this.f17030w = c4262j3;
        this.f17024q = i8;
        this.f17025r = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f17021n) {
            case 0:
                ((Number) obj2).intValue();
                int m8587h0 = AbstractC5157r.m8587h0(this.f17024q | 1);
                C4262J3 c4262j3 = (C4262J3) this.f17030w;
                C6928a c6928a = (C6928a) this.f17026s;
                C6928a c6928a2 = (C6928a) this.f17028u;
                C0241l0 c0241l0 = (C0241l0) this.f17029v;
                AbstractC4434v.m7513b(c6928a, this.f17022o, (C6928a) this.f17027t, c6928a2, this.f17023p, c0241l0, c4262j3, (C5155q) obj, m8587h0, this.f17025r);
                break;
            default:
                ((Number) obj2).intValue();
                int m8587h02 = AbstractC5157r.m8587h0(this.f17024q | 1);
                InterfaceC1031j interfaceC1031j = (InterfaceC1031j) this.f17029v;
                AbstractC10108l.m16106I((AbstractC11205b) this.f17026s, (String) this.f17027t, this.f17022o, (InterfaceC7725d) this.f17028u, interfaceC1031j, this.f17023p, (C10550z) this.f17030w, (C5155q) obj, m8587h02, this.f17025r);
                break;
        }
        return C0900B.f3255a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4414r(AbstractC11205b abstractC11205b, String str, InterfaceC7738q interfaceC7738q, InterfaceC7725d interfaceC7725d, InterfaceC1031j interfaceC1031j, float f8, C10550z c10550z, int i8, int i9) {
        super(2);
        this.f17026s = abstractC11205b;
        this.f17027t = str;
        this.f17022o = interfaceC7738q;
        this.f17028u = interfaceC7725d;
        this.f17029v = interfaceC1031j;
        this.f17023p = f8;
        this.f17030w = c10550z;
        this.f17024q = i8;
        this.f17025r = i9;
    }
}
