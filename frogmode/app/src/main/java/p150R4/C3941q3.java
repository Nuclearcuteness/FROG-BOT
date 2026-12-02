package p150R4;

import p039E4.C0854p0;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;

/* renamed from: R4.q3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3941q3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14427m;

    /* renamed from: n */
    public final /* synthetic */ int f14428n;

    /* renamed from: o */
    public final /* synthetic */ Integer f14429o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f14430p;

    /* renamed from: q */
    public final /* synthetic */ float f14431q;

    /* renamed from: r */
    public final /* synthetic */ long f14432r;

    /* renamed from: s */
    public final /* synthetic */ C0854p0 f14433s;

    /* renamed from: t */
    public final /* synthetic */ int f14434t;

    public /* synthetic */ C3941q3(int i8, Integer num, C0854p0 c0854p0, InterfaceC7738q interfaceC7738q, float f8, long j8, int i9) {
        this.f14427m = 3;
        this.f14428n = i8;
        this.f14429o = num;
        this.f14433s = c0854p0;
        this.f14430p = interfaceC7738q;
        this.f14431q = f8;
        this.f14432r = j8;
        this.f14434t = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14427m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14434t | 1);
                InterfaceC7738q interfaceC7738q = this.f14430p;
                long j8 = this.f14432r;
                C0854p0 c0854p0 = this.f14433s;
                int i8 = this.f14428n;
                AbstractC3487a.m6340k(this.f14431q, i8, m8587h0, j8, c0854p0, (C5155q) obj, interfaceC7738q, this.f14429o);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14434t | 1);
                InterfaceC7738q interfaceC7738q2 = this.f14430p;
                long j9 = this.f14432r;
                C0854p0 c0854p02 = this.f14433s;
                int i9 = this.f14428n;
                AbstractC3487a.m6340k(this.f14431q, i9, m8587h02, j9, c0854p02, (C5155q) obj, interfaceC7738q2, this.f14429o);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f14434t | 1);
                InterfaceC7738q interfaceC7738q3 = this.f14430p;
                long j10 = this.f14432r;
                C0854p0 c0854p03 = this.f14433s;
                int i10 = this.f14428n;
                AbstractC3487a.m6340k(this.f14431q, i10, m8587h03, j10, c0854p03, (C5155q) obj, interfaceC7738q3, this.f14429o);
                break;
            default:
                ((Integer) obj2).intValue();
                int m8587h04 = AbstractC5157r.m8587h0(this.f14434t | 1);
                int i11 = this.f14428n;
                Integer num = this.f14429o;
                C0854p0 c0854p04 = this.f14433s;
                AbstractC3487a.m6334h(this.f14431q, i11, m8587h04, this.f14432r, c0854p04, (C5155q) obj, this.f14430p, num);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3941q3(int i8, Integer num, InterfaceC7738q interfaceC7738q, float f8, long j8, C0854p0 c0854p0, int i9, int i10) {
        this.f14427m = i10;
        this.f14428n = i8;
        this.f14429o = num;
        this.f14430p = interfaceC7738q;
        this.f14431q = f8;
        this.f14432r = j8;
        this.f14433s = c0854p0;
        this.f14434t = i9;
    }
}
