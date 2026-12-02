package p159S4;

import p041E6.C0900B;
import p044F0.InterfaceC1031j;
import p150R4.AbstractC3780G1;
import p167T4.AbstractC4582z;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p239b5.AbstractC6426z0;
import p295i0.InterfaceC7738q;

/* renamed from: S4.v1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4195v1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f15714m;

    /* renamed from: n */
    public final /* synthetic */ String f15715n;

    /* renamed from: o */
    public final /* synthetic */ Object f15716o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f15717p;

    /* renamed from: q */
    public final /* synthetic */ boolean f15718q;

    /* renamed from: r */
    public final /* synthetic */ boolean f15719r;

    /* renamed from: s */
    public final /* synthetic */ int f15720s;

    /* renamed from: t */
    public final /* synthetic */ int f15721t;

    public /* synthetic */ C4195v1(String str, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, int i8, int i9, int i10) {
        this.f15714m = i10;
        this.f15715n = str;
        this.f15716o = interfaceC5040a;
        this.f15717p = interfaceC7738q;
        this.f15718q = z8;
        this.f15719r = z9;
        this.f15720s = i8;
        this.f15721t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f15714m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f15720s | 1);
                boolean z8 = this.f15719r;
                int i8 = this.f15721t;
                AbstractC4107R1.m7276e(m8587h0, i8, (InterfaceC5040a) this.f15716o, (C5155q) obj, this.f15717p, this.f15715n, this.f15718q, z8);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f15720s | 1);
                boolean z9 = this.f15719r;
                int i9 = this.f15721t;
                AbstractC4582z.m7615n(m8587h02, i9, (InterfaceC5040a) this.f15716o, (C5155q) obj, this.f15717p, this.f15715n, this.f15718q, z9);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f15720s | 1);
                boolean z10 = this.f15719r;
                int i10 = this.f15721t;
                AbstractC4582z.m7609h(m8587h03, i10, (InterfaceC5040a) this.f15716o, (C5155q) obj, this.f15717p, this.f15715n, this.f15718q, z10);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int m8587h04 = AbstractC5157r.m8587h0(this.f15720s | 1);
                boolean z11 = this.f15719r;
                int i11 = this.f15721t;
                AbstractC6426z0.m10985k(m8587h04, i11, (InterfaceC5040a) this.f15716o, (C5155q) obj, this.f15717p, this.f15715n, this.f15718q, z11);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h05 = AbstractC5157r.m8587h0(this.f15720s | 1);
                boolean z12 = this.f15719r;
                AbstractC3780G1.m7041u(this.f15715n, this.f15718q, this.f15717p, (InterfaceC1031j) this.f15716o, z12, (C5155q) obj, m8587h05, this.f15721t);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4195v1(String str, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z9, int i8, int i9) {
        this.f15714m = 0;
        this.f15715n = str;
        this.f15718q = z8;
        this.f15716o = interfaceC5040a;
        this.f15717p = interfaceC7738q;
        this.f15719r = z9;
        this.f15720s = i8;
        this.f15721t = i9;
    }

    public /* synthetic */ C4195v1(String str, boolean z8, InterfaceC7738q interfaceC7738q, InterfaceC1031j interfaceC1031j, boolean z9, int i8, int i9) {
        this.f15714m = 4;
        this.f15715n = str;
        this.f15718q = z8;
        this.f15717p = interfaceC7738q;
        this.f15716o = interfaceC1031j;
        this.f15719r = z9;
        this.f15720s = i8;
        this.f15721t = i9;
    }
}
