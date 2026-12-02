package p278g1;

import p041E6.C0900B;
import p121O0.AbstractC3234v;
import p121O0.C3223k;
import p121O0.C3231s;
import p186V6.InterfaceC5042c;
import p195W6.AbstractC5445l;
import p249c7.InterfaceC6566e;

/* renamed from: g1.b */
/* loaded from: classes3.dex */
public final class C7375b extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: o */
    public static final C7375b f30241o = new C7375b(1, 0);

    /* renamed from: p */
    public static final C7375b f30242p = new C7375b(1, 1);

    /* renamed from: q */
    public static final C7375b f30243q = new C7375b(1, 2);

    /* renamed from: r */
    public static final C7375b f30244r = new C7375b(1, 3);

    /* renamed from: s */
    public static final C7375b f30245s = new C7375b(1, 4);

    /* renamed from: t */
    public static final C7375b f30246t = new C7375b(1, 5);

    /* renamed from: n */
    public final /* synthetic */ int f30247n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7375b(int i8, int i9) {
        super(i8);
        this.f30247n = i9;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        C0900B c0900b = C0900B.f3255a;
        switch (this.f30247n) {
            case 0:
                InterfaceC6566e[] interfaceC6566eArr = AbstractC3234v.f11684a;
                ((C3223k) obj).m5610h(C3231s.f11673r, c0900b);
                break;
            case 1:
                ((Number) obj).longValue();
                break;
            case 2:
                break;
            case 3:
                InterfaceC6566e[] interfaceC6566eArr2 = AbstractC3234v.f11684a;
                ((C3223k) obj).m5610h(C3231s.f11672q, c0900b);
                break;
            case 4:
                break;
            default:
                C7392s c7392s = (C7392s) obj;
                if (c7392s.isAttachedToWindow()) {
                    c7392s.m12773o();
                    break;
                }
                break;
        }
        return c0900b;
    }
}
