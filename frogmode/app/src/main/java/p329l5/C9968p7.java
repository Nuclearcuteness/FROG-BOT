package p329l5;

import java.util.List;
import p041E6.C0900B;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.C5155q;
import p320k5.C9181U7;

/* renamed from: l5.p7 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C9968p7 implements InterfaceC5044e {

    /* renamed from: m */
    public final /* synthetic */ int f42637m;

    /* renamed from: n */
    public final /* synthetic */ C9181U7 f42638n;

    /* renamed from: o */
    public final /* synthetic */ String f42639o;

    /* renamed from: p */
    public final /* synthetic */ List f42640p;

    /* renamed from: q */
    public final /* synthetic */ int f42641q;

    /* renamed from: r */
    public final /* synthetic */ int f42642r;

    public /* synthetic */ C9968p7(C9181U7 c9181u7, String str, List list, int i8, int i9, int i10) {
        this.f42637m = i10;
        this.f42638n = c9181u7;
        this.f42639o = str;
        this.f42640p = list;
        this.f42641q = i8;
        this.f42642r = i9;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        switch (this.f42637m) {
            case 0:
                ((Integer) obj2).getClass();
                int m8587h0 = AbstractC5157r.m8587h0(this.f42642r | 1);
                int i8 = this.f42641q;
                AbstractC9802X7.m15996i(i8, m8587h0, (C5155q) obj, this.f42639o, this.f42640p, this.f42638n);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int m8587h02 = AbstractC5157r.m8587h0(this.f42642r | 1);
                List list = this.f42640p;
                int i9 = this.f42641q;
                AbstractC9802X7.m16007t(i9, m8587h02, (C5155q) obj, this.f42639o, list, this.f42638n);
                break;
            default:
                ((Integer) obj2).getClass();
                int m8587h03 = AbstractC5157r.m8587h0(this.f42642r | 1);
                List list2 = this.f42640p;
                int i10 = this.f42641q;
                AbstractC9802X7.m16007t(i10, m8587h03, (C5155q) obj, this.f42639o, list2, this.f42638n);
                break;
        }
        return C0900B.f3255a;
    }

    public /* synthetic */ C9968p7(C9181U7 c9181u7, List list, int i8, String str, int i9) {
        this.f42637m = 0;
        this.f42638n = c9181u7;
        this.f42640p = list;
        this.f42641q = i8;
        this.f42639o = str;
        this.f42642r = i9;
    }
}
