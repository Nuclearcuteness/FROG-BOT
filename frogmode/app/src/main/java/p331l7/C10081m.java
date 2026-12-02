package p331l7;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p195W6.C5457x;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p322k7.InterfaceC9519i;

/* renamed from: l7.m */
/* loaded from: classes.dex */
public final class C10081m implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ C5457x f43221m;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC7631D f43222n;

    /* renamed from: o */
    public final /* synthetic */ C10083o f43223o;

    /* renamed from: p */
    public final /* synthetic */ InterfaceC9519i f43224p;

    public C10081m(C5457x c5457x, InterfaceC7631D interfaceC7631D, C10083o c10083o, InterfaceC9519i interfaceC9519i) {
        this.f43221m = c5457x;
        this.f43222n = interfaceC7631D;
        this.f43223o = c10083o;
        this.f43224p = interfaceC9519i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C10080l c10080l;
        int i8;
        C10081m c10081m;
        if (interfaceC2717d instanceof C10080l) {
            c10080l = (C10080l) interfaceC2717d;
            int i9 = c10080l.f43220t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c10080l.f43220t = i9 - Integer.MIN_VALUE;
                Object obj2 = c10080l.f43218r;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c10080l.f43220t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) this.f43221m.f22113m;
                    if (interfaceC7692l0 != null) {
                        interfaceC7692l0.mo13203c(new C10084p("Child of the scoped flow was cancelled"));
                        c10080l.f43216p = this;
                        c10080l.f43217q = obj;
                        c10080l.f43220t = 1;
                        if (interfaceC7692l0.mo13201F(c10080l) == enumC2975a) {
                            return enumC2975a;
                        }
                    }
                    c10081m = this;
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = c10080l.f43217q;
                    c10081m = c10080l.f43216p;
                    AbstractC4759u.m7881Y(obj2);
                }
                c10081m.f43221m.f22113m = AbstractC7635F.m13243x(c10081m.f43222n, null, EnumC7633E.f31446p, new C10079k(c10081m.f43223o, c10081m.f43224p, obj, null), 1);
                return C0900B.f3255a;
            }
        }
        c10080l = new C10080l(this, interfaceC2717d);
        Object obj22 = c10080l.f43218r;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c10080l.f43220t;
        if (i8 != 0) {
        }
        c10081m.f43221m.f22113m = AbstractC7635F.m13243x(c10081m.f43222n, null, EnumC7633E.f31446p, new C10079k(c10081m.f43223o, c10081m.f43224p, obj, null), 1);
        return C0900B.f3255a;
    }
}
