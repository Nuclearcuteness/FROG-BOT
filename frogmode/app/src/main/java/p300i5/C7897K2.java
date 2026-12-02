package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.C7735n;
import p295i0.InterfaceC7738q;
import p408v0.C11420J;
import p408v0.C11428g;

/* renamed from: i5.K2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7897K2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f32662m;

    /* renamed from: n */
    public final /* synthetic */ String f32663n;

    /* renamed from: o */
    public final /* synthetic */ Object f32664o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f32665p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f32666q;

    /* renamed from: r */
    public final /* synthetic */ boolean f32667r;

    /* renamed from: s */
    public final /* synthetic */ boolean f32668s;

    /* renamed from: t */
    public final /* synthetic */ int f32669t;

    public /* synthetic */ C7897K2(String str, Object obj, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, int i8, int i9) {
        this.f32662m = i9;
        this.f32663n = str;
        this.f32664o = obj;
        this.f32665p = interfaceC5040a;
        this.f32666q = interfaceC7738q;
        this.f32667r = z8;
        this.f32668s = z9;
        this.f32669t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f32662m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f32669t | 1);
                String str = this.f32663n;
                boolean z8 = this.f32667r;
                boolean z9 = this.f32668s;
                AbstractC7998V2.m13683e(str, (C11420J) this.f32664o, this.f32665p, this.f32666q, z8, z9, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f32669t | 1);
                String str2 = this.f32663n;
                boolean z10 = this.f32667r;
                boolean z11 = this.f32668s;
                AbstractC7998V2.m13683e(str2, (C11420J) this.f32664o, this.f32665p, this.f32666q, z10, z11, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f32669t | 1);
                String str3 = this.f32663n;
                C11428g c11428g = (C11428g) this.f32664o;
                boolean z12 = this.f32667r;
                boolean z13 = this.f32668s;
                AbstractC7998V2.m13682d(str3, c11428g, this.f32665p, (C7735n) this.f32666q, z12, z13, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }
}
