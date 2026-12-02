package p228a5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p261e0.C6928a;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC7998V2;

/* renamed from: a5.b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5975b0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f23703m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7738q f23704n;

    /* renamed from: o */
    public final /* synthetic */ C6928a f23705o;

    public /* synthetic */ C5975b0(InterfaceC7738q interfaceC7738q, C6928a c6928a, int i8, int i9) {
        this.f23703m = i9;
        this.f23704n = interfaceC7738q;
        this.f23705o = c6928a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f23703m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(49);
                AbstractC5927D0.m9818h(this.f23704n, this.f23705o, c5155q, m8587h0);
                break;
            default:
                int m8587h02 = AbstractC5157r.m8587h0(49);
                AbstractC7998V2.m13686h(this.f23704n, this.f23705o, c5155q, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }
}
