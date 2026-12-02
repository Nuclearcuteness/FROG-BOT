package p184V4;

import com.google.android.gms.internal.cast.AbstractC6581D;
import p041E6.C0900B;
import p058G5.AbstractC1302e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;

/* renamed from: V4.h */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4980h implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f20067m = 1;

    /* renamed from: n */
    public final /* synthetic */ int f20068n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC5040a f20069o;

    public /* synthetic */ C4980h(int i8, int i9, InterfaceC5040a interfaceC5040a) {
        this.f20068n = i8;
        this.f20069o = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f20067m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC1302e.m2717a(this.f20069o, c5155q, AbstractC5157r.m8587h0(this.f20068n | 1));
                break;
            default:
                AbstractC6581D.m11782g(this.f20068n, this.f20069o, c5155q, AbstractC5157r.m8587h0(49));
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4980h(int i8, InterfaceC5040a interfaceC5040a) {
        this.f20069o = interfaceC5040a;
        this.f20068n = i8;
    }
}
