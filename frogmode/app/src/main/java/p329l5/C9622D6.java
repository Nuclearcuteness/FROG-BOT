package p329l5;

import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p247c4.AbstractC6513v;
import p320k5.C9181U7;

/* renamed from: l5.D6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9622D6 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f40569m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f40570n;

    /* renamed from: o */
    public final /* synthetic */ List f40571o;

    public /* synthetic */ C9622D6(C9181U7 c9181u7, List list, int i8, int i9) {
        this.f40569m = i9;
        this.f40570n = c9181u7;
        this.f40571o = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        int i8 = this.f40569m;
        C5155q c5155q = (C5155q) obj;
        ((Integer) obj2).getClass();
        switch (i8) {
            case 0:
                AbstractC6513v.m11412g(this.f40570n, this.f40571o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            case 1:
                AbstractC6513v.m11412g(this.f40570n, this.f40571o, c5155q, AbstractC5157r.m8587h0(1));
                break;
            default:
                AbstractC9802X7.m15989b(this.f40570n, this.f40571o, c5155q, AbstractC5157r.m8587h0(1));
                break;
        }
        return C0900B.f3255a;
    }
}
