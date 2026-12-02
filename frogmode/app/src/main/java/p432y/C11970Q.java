package p432y;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.C5457x;
import p313j7.C8947e;

/* renamed from: y.Q */
/* loaded from: classes3.dex */
public final class C11970Q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C5457x f50574q;

    /* renamed from: r */
    public int f50575r;

    /* renamed from: s */
    public /* synthetic */ Object f50576s;

    /* renamed from: t */
    public final /* synthetic */ C5457x f50577t;

    /* renamed from: u */
    public final /* synthetic */ AbstractC11975T f50578u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11970Q(C5457x c5457x, AbstractC11975T abstractC11975T, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50577t = c5457x;
        this.f50578u = abstractC11975T;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11970Q) mo4m((InterfaceC2717d) obj2, (InterfaceC5042c) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11970Q c11970q = new C11970Q(this.f50577t, this.f50578u, interfaceC2717d);
        c11970q.f50576s = obj;
        return c11970q;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0041 -> B:6:0x0053). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004d -> B:5:0x0050). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC5042c interfaceC5042c;
        Object obj2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50575r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC5042c = (InterfaceC5042c) this.f50576s;
            r1 = this.f50577t;
            obj2 = r1.f22113m;
            if (obj2 instanceof C12042u) {
            }
            return C0900B.f3255a;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C5457x c5457x = this.f50574q;
        interfaceC5042c = (InterfaceC5042c) this.f50576s;
        AbstractC4759u.m7881Y(obj);
        AbstractC12044v abstractC12044v = (AbstractC12044v) obj;
        c5457x.f22113m = abstractC12044v;
        c5457x = this.f50577t;
        obj2 = c5457x.f22113m;
        if (!(obj2 instanceof C12042u) || (obj2 instanceof C12036r)) {
            return C0900B.f3255a;
        }
        abstractC12044v = null;
        C12038s c12038s = obj2 instanceof C12038s ? (C12038s) obj2 : null;
        if (c12038s != null) {
            interfaceC5042c.mo350c(c12038s);
        }
        C8947e c8947e = this.f50578u.f50596F;
        if (c8947e != null) {
            this.f50576s = interfaceC5042c;
            this.f50574q = c5457x;
            this.f50575r = 1;
            obj = c8947e.mo14930d(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            AbstractC12044v abstractC12044v2 = (AbstractC12044v) obj;
        }
        c5457x.f22113m = abstractC12044v2;
        c5457x = this.f50577t;
        obj2 = c5457x.f22113m;
        if (obj2 instanceof C12042u) {
        }
        return C0900B.f3255a;
    }
}
