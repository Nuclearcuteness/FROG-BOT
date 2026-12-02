package p150R4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p167T4.AbstractC4537L;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p248c5.AbstractC6526I;
import p248c5.C6535S;
import p295i0.InterfaceC7738q;
import p408v0.C11428g;

/* renamed from: R4.b3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3866b3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14066m = 2;

    /* renamed from: n */
    public final /* synthetic */ String f14067n;

    /* renamed from: o */
    public final /* synthetic */ boolean f14068o;

    /* renamed from: p */
    public final /* synthetic */ Object f14069p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f14070q;

    /* renamed from: r */
    public final /* synthetic */ boolean f14071r;

    /* renamed from: s */
    public final /* synthetic */ boolean f14072s;

    /* renamed from: t */
    public final /* synthetic */ int f14073t;

    /* renamed from: u */
    public final /* synthetic */ int f14074u;

    /* renamed from: v */
    public final /* synthetic */ Object f14075v;

    /* renamed from: w */
    public final /* synthetic */ Object f14076w;

    public /* synthetic */ C3866b3(Media media, boolean z8, String str, InterfaceC7738q interfaceC7738q, C6535S c6535s, boolean z9, boolean z10, Integer num, int i8, int i9) {
        this.f14075v = media;
        this.f14068o = z8;
        this.f14067n = str;
        this.f14070q = interfaceC7738q;
        this.f14076w = c6535s;
        this.f14071r = z9;
        this.f14072s = z10;
        this.f14069p = num;
        this.f14073t = i8;
        this.f14074u = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14066m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14073t | 1);
                C11428g c11428g = (C11428g) this.f14075v;
                boolean z8 = this.f14072s;
                AbstractC3780G1.m7006V(c11428g, this.f14067n, (InterfaceC5040a) this.f14076w, (InterfaceC5042c) this.f14069p, this.f14070q, this.f14068o, this.f14071r, z8, (C5155q) obj, m8587h0, this.f14074u);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14073t | 1);
                boolean z9 = this.f14072s;
                AbstractC4537L.m7587e(this.f14067n, this.f14068o, (InterfaceC5042c) this.f14069p, this.f14070q, (String) this.f14075v, (String) this.f14076w, this.f14071r, z9, (C5155q) obj, m8587h02, this.f14074u);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f14073t | 1);
                Integer num = (Integer) this.f14069p;
                AbstractC6526I.m11456a((Media) this.f14075v, this.f14068o, this.f14067n, this.f14070q, (C6535S) this.f14076w, this.f14071r, this.f14072s, num, (C5155q) obj, m8587h03, this.f14074u);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3866b3(String str, boolean z8, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, String str2, String str3, boolean z9, boolean z10, int i8, int i9) {
        this.f14067n = str;
        this.f14068o = z8;
        this.f14069p = interfaceC5042c;
        this.f14070q = interfaceC7738q;
        this.f14075v = str2;
        this.f14076w = str3;
        this.f14071r = z9;
        this.f14072s = z10;
        this.f14073t = i8;
        this.f14074u = i9;
    }

    public /* synthetic */ C3866b3(C11428g c11428g, String str, InterfaceC5040a interfaceC5040a, InterfaceC5042c interfaceC5042c, InterfaceC7738q interfaceC7738q, boolean z8, boolean z9, boolean z10, int i8, int i9) {
        this.f14075v = c11428g;
        this.f14067n = str;
        this.f14076w = interfaceC5040a;
        this.f14069p = interfaceC5042c;
        this.f14070q = interfaceC7738q;
        this.f14068o = z8;
        this.f14071r = z9;
        this.f14072s = z10;
        this.f14073t = i8;
        this.f14074u = i9;
    }
}
