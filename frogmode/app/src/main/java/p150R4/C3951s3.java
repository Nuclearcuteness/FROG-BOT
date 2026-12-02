package p150R4;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;
import p320k5.EnumC9062H4;

/* renamed from: R4.s3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3951s3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14495m;

    /* renamed from: n */
    public final /* synthetic */ boolean f14496n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f14497o;

    /* renamed from: p */
    public final /* synthetic */ Object f14498p;

    /* renamed from: q */
    public final /* synthetic */ float f14499q;

    /* renamed from: r */
    public final /* synthetic */ int f14500r;

    public /* synthetic */ C3951s3(EnumC9062H4 enumC9062H4, int i8, float f8, boolean z8, InterfaceC5040a interfaceC5040a, int i9) {
        this.f14495m = 2;
        this.f14498p = enumC9062H4;
        this.f14500r = i8;
        this.f14499q = f8;
        this.f14496n = z8;
        this.f14497o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f14495m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f14500r | 1);
                InterfaceC7738q interfaceC7738q = (InterfaceC7738q) this.f14498p;
                float f8 = this.f14499q;
                AbstractC3487a.m6330f(this.f14496n, this.f14497o, interfaceC7738q, f8, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f14500r | 1);
                InterfaceC7738q interfaceC7738q2 = (InterfaceC7738q) this.f14498p;
                float f9 = this.f14499q;
                AbstractC3487a.m6330f(this.f14496n, this.f14497o, interfaceC7738q2, f9, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f14496n;
                InterfaceC5040a interfaceC5040a = this.f14497o;
                AbstractC6569A.m11657h((EnumC9062H4) this.f14498p, this.f14500r, this.f14499q, z8, interfaceC5040a, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3951s3(boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, float f8, int i8, int i9) {
        this.f14495m = i9;
        this.f14496n = z8;
        this.f14497o = interfaceC5040a;
        this.f14498p = interfaceC7738q;
        this.f14499q = f8;
        this.f14500r = i8;
    }
}
