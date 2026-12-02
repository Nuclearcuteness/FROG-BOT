package p162T;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p121O0.C3231s;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6566e;

/* renamed from: T.X */
/* loaded from: classes3.dex */
public final class C4317X extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C4317X f16400o = new C4317X(1, 0);

    /* renamed from: p */
    public static final C4317X f16401p = new C4317X(1, 1);

    /* renamed from: q */
    public static final C4317X f16402q = new C4317X(1, 2);

    /* renamed from: r */
    public static final C4317X f16403r = new C4317X(1, 3);

    /* renamed from: s */
    public static final C4317X f16404s = new C4317X(1, 4);

    /* renamed from: t */
    public static final C4317X f16405t = new C4317X(1, 5);

    /* renamed from: u */
    public static final C4317X f16406u = new C4317X(1, 6);

    /* renamed from: v */
    public static final C4317X f16407v = new C4317X(1, 7);

    /* renamed from: w */
    public static final C4317X f16408w = new C4317X(1, 8);

    /* renamed from: n */
    public final /* synthetic */ int f16409n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4317X(int i8, int i9) {
        super(i8);
        this.f16409n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f16409n) {
            case 0:
                AbstractC3234v.m5639j((C3223k) obj, 0);
                break;
            case 1:
                AbstractC3234v.m5639j((C3223k) obj, 1);
                break;
            case 2:
                AbstractC3234v.m5641l((C3223k) obj);
                break;
            case 3:
                break;
            case 4:
                InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
                ((C3223k) obj).m5610h(C3231s.f11673r, c0900b);
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            default:
                break;
        }
        return c0900b;
    }
}
