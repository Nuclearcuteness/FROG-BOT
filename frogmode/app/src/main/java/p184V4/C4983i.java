package p184V4;

import p041E6.C0900B;
import p058G5.AbstractC1302e;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p264e5.AbstractC7027x0;

/* renamed from: V4.i */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4983i implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f20087m = 1;

    /* renamed from: n */
    public final /* synthetic */ String f20088n;

    /* renamed from: o */
    public final /* synthetic */ boolean f20089o;

    /* renamed from: p */
    public final /* synthetic */ boolean f20090p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5040a f20091q;

    public /* synthetic */ C4983i(String str, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, int i8) {
        this.f20088n = str;
        this.f20089o = z8;
        this.f20090p = z9;
        this.f20091q = interfaceC5040a;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f20087m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(7);
                String str = this.f20088n;
                AbstractC1302e.m2720c(m8587h0, this.f20091q, (C5155q) obj, str, this.f20089o, this.f20090p);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f20090p;
                AbstractC7027x0.m12304o(m8587h02, this.f20091q, (C5155q) obj, this.f20088n, this.f20089o, z8);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C4983i(boolean z8, boolean z9, String str, InterfaceC5040a interfaceC5040a, int i8) {
        this.f20089o = z8;
        this.f20090p = z9;
        this.f20088n = str;
        this.f20091q = interfaceC5040a;
    }
}
