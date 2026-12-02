package p300i5;

import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p247c4.AbstractC6513v;
import p295i0.InterfaceC7738q;

/* renamed from: i5.I2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7877I2 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f32448m;

    /* renamed from: n */
    public final /* synthetic */ String f32449n;

    /* renamed from: o */
    public final /* synthetic */ String f32450o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f32451p;

    public /* synthetic */ C7877I2(String str, String str2, InterfaceC7738q interfaceC7738q, int i8, int i9) {
        this.f32448m = i9;
        this.f32449n = str;
        this.f32450o = str2;
        this.f32451p = interfaceC7738q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f32448m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                int m8587h0 = AbstractC5157r.m8587h0(1);
                AbstractC7998V2.m13692n(this.f32449n, this.f32450o, this.f32451p, c5155q, m8587h0);
                break;
            default:
                int m8587h02 = AbstractC5157r.m8587h0(385);
                AbstractC6513v.m11421p(this.f32449n, this.f32450o, this.f32451p, c5155q, m8587h02);
                break;
        }
        return C0900B.f3255a;
    }
}
