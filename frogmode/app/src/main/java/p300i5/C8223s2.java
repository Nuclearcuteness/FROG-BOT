package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p247c4.AbstractC6513v;
import p295i0.InterfaceC7738q;
import p329l5.AbstractC9778V1;

/* renamed from: i5.s2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C8223s2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f35236m;

    /* renamed from: n */
    public final /* synthetic */ String f35237n;

    /* renamed from: o */
    public final /* synthetic */ boolean f35238o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f35239p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC7738q f35240q;

    /* renamed from: r */
    public final /* synthetic */ int f35241r;

    /* renamed from: s */
    public final /* synthetic */ int f35242s;

    public /* synthetic */ C8223s2(String str, boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8, int i9, int i10) {
        this.f35236m = i10;
        this.f35237n = str;
        this.f35238o = z8;
        this.f35239p = interfaceC5040a;
        this.f35240q = interfaceC7738q;
        this.f35241r = i8;
        this.f35242s = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f35236m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f35241r | 1);
                InterfaceC7738q interfaceC7738q = this.f35240q;
                int i8 = this.f35242s;
                AbstractC6513v.m11419n(m8587h0, i8, this.f35239p, (C5155q) obj, interfaceC7738q, this.f35237n, this.f35238o);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f35241r | 1);
                InterfaceC7738q interfaceC7738q2 = this.f35240q;
                int i9 = this.f35242s;
                AbstractC9778V1.m15942d(m8587h02, i9, this.f35239p, (C5155q) obj, interfaceC7738q2, this.f35237n, this.f35238o);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f35241r | 1);
                InterfaceC7738q interfaceC7738q3 = this.f35240q;
                int i10 = this.f35242s;
                AbstractC9778V1.m15942d(m8587h03, i10, this.f35239p, (C5155q) obj, interfaceC7738q3, this.f35237n, this.f35238o);
                break;
        }
        return C0900B.f3255a;
    }
}
