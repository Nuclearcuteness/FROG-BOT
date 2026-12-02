package p188W;

import p093K6.InterfaceC2722i;
import p195W6.AbstractC5444k;
import p214Z.InterfaceC5784e;
import p234b0.C6282c;
import p234b0.C6294o;
import p243c0.C6443a;
import p243c0.C6444b;
import p252d0.C6818b;
import p322k7.C9528m0;

/* renamed from: W.U */
/* loaded from: classes.dex */
public final class C5112U implements InterfaceC2722i, InterfaceC5094K0 {

    /* renamed from: n */
    public static final /* synthetic */ C5112U f20647n = new C5112U(0);

    /* renamed from: o */
    public static final C5112U f20648o = new C5112U(1);

    /* renamed from: p */
    public static final C5112U f20649p = new C5112U(2);

    /* renamed from: q */
    public static final C5112U f20650q = new C5112U(3);

    /* renamed from: r */
    public static final C5112U f20651r = new C5112U(4);

    /* renamed from: m */
    public final /* synthetic */ int f20652m;

    public /* synthetic */ C5112U(int i8) {
        this.f20652m = i8;
    }

    /* renamed from: b */
    public static final void m8380b(C5112U c5112u) {
        C9528m0 c9528m0;
        InterfaceC5784e interfaceC5784e;
        C6444b c6444b;
        C9528m0 c9528m02 = C5168w0.f20834v;
        do {
            c9528m0 = C5168w0.f20834v;
            interfaceC5784e = (InterfaceC5784e) c9528m0.getValue();
            c6444b = (C6444b) interfaceC5784e;
            C6282c c6282c = c6444b.f25974o;
            C6443a c6443a = (C6443a) c6282c.get(c5112u);
            if (c6443a != null) {
                int hashCode = c5112u != null ? c5112u.hashCode() : 0;
                C6294o c6294o = c6282c.f25443m;
                C6294o m10867v = c6294o.m10867v(hashCode, c5112u, 0);
                if (c6294o != m10867v) {
                    c6282c = m10867v == null ? C6282c.f25442o : new C6282c(m10867v, c6282c.f25444n - 1);
                }
                C6818b c6818b = C6818b.f27295a;
                Object obj = c6443a.f25969a;
                boolean z8 = obj != c6818b;
                Object obj2 = c6443a.f25970b;
                if (z8) {
                    Object obj3 = c6282c.get(obj);
                    AbstractC5444k.m9025e(obj3);
                    c6282c = c6282c.m10840c(obj, new C6443a(((C6443a) obj3).f25969a, obj2));
                }
                if (obj2 != c6818b) {
                    Object obj4 = c6282c.get(obj2);
                    AbstractC5444k.m9025e(obj4);
                    c6282c = c6282c.m10840c(obj2, new C6443a(obj, ((C6443a) obj4).f25970b));
                }
                Object obj5 = obj != c6818b ? c6444b.f25972m : obj2;
                if (obj2 != c6818b) {
                    obj = c6444b.f25973n;
                }
                c6444b = new C6444b(obj5, obj, c6282c);
            }
            if (interfaceC5784e == c6444b) {
                return;
            }
        } while (!c9528m0.m15771h(interfaceC5784e, c6444b));
    }

    @Override // p188W.InterfaceC5094K0
    /* renamed from: a */
    public boolean mo8376a(Object obj, Object obj2) {
        switch (this.f20652m) {
            case 1:
                return false;
            case 2:
                return obj == obj2;
            default:
                return AbstractC5444k.m9023c(obj, obj2);
        }
    }

    public String toString() {
        switch (this.f20652m) {
            case 1:
                return "NeverEqualPolicy";
            case 2:
                return "ReferentialEqualityPolicy";
            case 3:
            default:
                return super.toString();
            case 4:
                return "StructuralEqualityPolicy";
            case 5:
                return "Empty";
        }
    }
}
