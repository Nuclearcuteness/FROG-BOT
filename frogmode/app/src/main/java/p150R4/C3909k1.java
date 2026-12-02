package p150R4;

import com.google.android.gms.internal.cast.AbstractC6569A;
import java.util.Map;
import p041E6.C0900B;
import p125O4.C3419n0;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p228a5.AbstractC5988i;
import p241b7.AbstractC6437i;
import p248c5.AbstractC6526I;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8134j3;

/* renamed from: R4.k1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3909k1 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14282m;

    /* renamed from: n */
    public final /* synthetic */ boolean f14283n;

    /* renamed from: o */
    public final /* synthetic */ Object f14284o;

    public /* synthetic */ C3909k1(Object obj, boolean z8, int i8, int i9) {
        this.f14282m = i9;
        this.f14284o = obj;
        this.f14283n = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14282m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3780G1.m7011a((C3419n0) this.f14284o, this.f14283n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 1:
                AbstractC5988i.m9862f((Map) this.f14284o, this.f14283n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 2:
                AbstractC6526I.m11459d((InterfaceC5040a) this.f14284o, this.f14283n, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 3:
                AbstractC6569A.m11674y(AbstractC5157r.m8587h0(1), c5155q, (String) this.f14284o, this.f14283n);
                break;
            case 4:
                AbstractC6437i.m11030f(this.f14283n, (InterfaceC5042c) this.f14284o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC8134j3.m13764d(this.f14283n, (InterfaceC7738q) this.f14284o, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3909k1(boolean z8, Object obj, int i8, int i9) {
        this.f14282m = i9;
        this.f14283n = z8;
        this.f14284o = obj;
    }
}
