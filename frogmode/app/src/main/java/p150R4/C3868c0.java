package p150R4;

import com.google.android.gms.internal.cast.AbstractC6569A;
import p041E6.C0900B;
import p129P.AbstractC3487a;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p295i0.InterfaceC7738q;
import p300i5.AbstractC8134j3;

/* renamed from: R4.c0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C3868c0 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f14084m = 0;

    /* renamed from: n */
    public final /* synthetic */ boolean f14085n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f14086o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC7738q f14087p;

    public /* synthetic */ C3868c0(InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, boolean z8, int i8) {
        this.f14086o = interfaceC5040a;
        this.f14087p = interfaceC7738q;
        this.f14085n = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f14084m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC3487a.m6324c(AbstractC5157r.m8587h0(1), this.f14086o, c5155q, this.f14087p, this.f14085n);
                break;
            case 1:
                AbstractC6569A.m11675z(AbstractC5157r.m8587h0(433), this.f14086o, c5155q, this.f14087p, this.f14085n);
                break;
            default:
                AbstractC8134j3.m13762b(AbstractC5157r.m8587h0(49), this.f14086o, c5155q, this.f14087p, this.f14085n);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C3868c0(InterfaceC7738q interfaceC7738q, boolean z8, InterfaceC5040a interfaceC5040a, int i8) {
        this.f14087p = interfaceC7738q;
        this.f14085n = z8;
        this.f14086o = interfaceC5040a;
    }

    public /* synthetic */ C3868c0(boolean z8, InterfaceC5040a interfaceC5040a, InterfaceC7738q interfaceC7738q, int i8) {
        this.f14085n = z8;
        this.f14086o = interfaceC5040a;
        this.f14087p = interfaceC7738q;
    }
}
