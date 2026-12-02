package p300i5;

import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p241b7.AbstractC6437i;
import p320k5.C9243b5;

/* renamed from: i5.V3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C7999V3 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f33544m = 1;

    /* renamed from: n */
    public final /* synthetic */ boolean f33545n;

    /* renamed from: o */
    public final /* synthetic */ boolean f33546o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC5040a f33547p;

    /* renamed from: q */
    public final /* synthetic */ Object f33548q;

    public /* synthetic */ C7999V3(int i8, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, boolean z8, boolean z9) {
        this.f33545n = z8;
        this.f33546o = z9;
        this.f33547p = interfaceC5040a;
        this.f33548q = interfaceC5040a2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f33544m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(1);
                boolean z8 = this.f33545n;
                boolean z9 = this.f33546o;
                AbstractC8008W3.m13695a(this.f33547p, (List) this.f33548q, z8, z9, (C5155q) obj, m8587h0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(1);
                InterfaceC5040a interfaceC5040a = this.f33547p;
                InterfaceC5040a interfaceC5040a2 = (InterfaceC5040a) this.f33548q;
                AbstractC7985T7.m13650d(this.f33545n, this.f33546o, interfaceC5040a, interfaceC5040a2, (C5155q) obj, m8587h02);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(1);
                C9243b5 c9243b5 = (C9243b5) this.f33548q;
                boolean z10 = this.f33546o;
                InterfaceC5040a interfaceC5040a3 = this.f33547p;
                AbstractC6437i.m11040p(c9243b5, this.f33545n, z10, interfaceC5040a3, (C5155q) obj, m8587h03);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C7999V3(InterfaceC5040a interfaceC5040a, List list, boolean z8, boolean z9, int i8) {
        this.f33547p = interfaceC5040a;
        this.f33548q = list;
        this.f33545n = z8;
        this.f33546o = z9;
    }

    public /* synthetic */ C7999V3(C9243b5 c9243b5, boolean z8, boolean z9, InterfaceC5040a interfaceC5040a, int i8) {
        this.f33548q = c9243b5;
        this.f33545n = z8;
        this.f33546o = z9;
        this.f33547p = interfaceC5040a;
    }
}
