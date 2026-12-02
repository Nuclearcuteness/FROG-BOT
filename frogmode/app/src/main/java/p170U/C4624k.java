package p170U;

import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.C5455v;
import p195W6.C5457x;
import p244c1.AbstractC6463r;
import p264e5.AbstractC7027x0;
import p293h7.AbstractC7635F;
import p293h7.EnumC7633E;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p300i5.AbstractC7985T7;
import p300i5.C7893J8;
import p300i5.C8253v2;
import p322k7.InterfaceC9519i;
import p331l7.C10068G;
import p340m7.AbstractC10203a;

/* renamed from: U.k */
/* loaded from: classes3.dex */
public final class C4624k implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f17922m;

    /* renamed from: n */
    public final Object f17923n;

    /* renamed from: o */
    public final Object f17924o;

    /* renamed from: p */
    public final Object f17925p;

    /* JADX WARN: Multi-variable type inference failed */
    public C4624k(C5457x c5457x, InterfaceC7631D interfaceC7631D, InterfaceC5044e interfaceC5044e) {
        this.f17922m = 0;
        this.f17923n = c5457x;
        this.f17924o = interfaceC7631D;
        this.f17925p = (AbstractC3103i) interfaceC5044e;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0  */
    /* JADX WARN: Type inference failed for: r5v3, types: [M6.i, V6.e] */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C4623j c4623j;
        int i8;
        C4624k c4624k;
        boolean z8 = true;
        Object obj2 = this.f17925p;
        Object obj3 = this.f17924o;
        C0900B c0900b = C0900B.f3255a;
        Object obj4 = this.f17923n;
        switch (this.f17922m) {
            case 0:
                if (interfaceC2717d instanceof C4623j) {
                    c4623j = (C4623j) interfaceC2717d;
                    int i9 = c4623j.f17921t;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c4623j.f17921t = i9 - Integer.MIN_VALUE;
                        Object obj5 = c4623j.f17919r;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c4623j.f17921t;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj5);
                            InterfaceC7692l0 interfaceC7692l0 = (InterfaceC7692l0) ((C5457x) obj4).f22113m;
                            if (interfaceC7692l0 != null) {
                                interfaceC7692l0.mo13203c(new C4619f());
                                c4623j.f17917p = this;
                                c4623j.f17918q = obj;
                                c4623j.f17921t = 1;
                                if (interfaceC7692l0.mo13201F(c4623j) == enumC2975a) {
                                    return enumC2975a;
                                }
                            }
                            c4624k = this;
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj = c4623j.f17918q;
                            c4624k = c4623j.f17917p;
                            AbstractC4759u.m7881Y(obj5);
                        }
                        C5457x c5457x = (C5457x) c4624k.f17923n;
                        EnumC7633E enumC7633E = EnumC7633E.f31446p;
                        ?? r52 = (AbstractC3103i) c4624k.f17925p;
                        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) c4624k.f17924o;
                        c5457x.f22113m = AbstractC7635F.m13243x(interfaceC7631D, null, enumC7633E, new C4622i(r52, obj, interfaceC7631D, null), 1);
                        return c0900b;
                    }
                }
                c4623j = new C4623j(this, interfaceC2717d);
                Object obj52 = c4623j.f17919r;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c4623j.f17921t;
                if (i8 != 0) {
                }
                C5457x c5457x2 = (C5457x) c4624k.f17923n;
                EnumC7633E enumC7633E2 = EnumC7633E.f31446p;
                ?? r522 = (AbstractC3103i) c4624k.f17925p;
                InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) c4624k.f17924o;
                c5457x2.f22113m = AbstractC7635F.m13243x(interfaceC7631D2, null, enumC7633E2, new C4622i(r522, obj, interfaceC7631D2, null), 1);
                return c0900b;
            case 1:
                C0911j c0911j = (C0911j) obj;
                int intValue = ((Number) c0911j.f3268m).intValue();
                int intValue2 = ((Number) c0911j.f3269n).intValue();
                C5455v c5455v = (C5455v) obj4;
                int i10 = c5455v.f22111m;
                C5455v c5455v2 = (C5455v) obj3;
                if (intValue >= i10 && (intValue != i10 || intValue2 >= c5455v2.f22111m)) {
                    z8 = false;
                }
                float f8 = AbstractC7027x0.f28337a;
                ((InterfaceC5122Z) obj2).setValue(Boolean.valueOf(z8));
                c5455v.f22111m = intValue;
                c5455v2.f22111m = intValue2;
                return c0900b;
            case 2:
                ((C7893J8) obj4).m13511K();
                float f9 = AbstractC7985T7.f33415a;
                InterfaceC5044e interfaceC5044e = (InterfaceC5044e) ((InterfaceC5122Z) obj3).getValue();
                Boolean bool = (Boolean) ((InterfaceC5122Z) obj2).getValue();
                bool.getClass();
                interfaceC5044e.mo3i((C8253v2) obj, bool);
                return c0900b;
            default:
                Object m11178L = AbstractC6463r.m11178L((InterfaceC2723j) obj4, obj, obj3, (C10068G) obj2, interfaceC2717d);
                return m11178L == EnumC2975a.f10724m ? m11178L : c0900b;
        }
    }

    public /* synthetic */ C4624k(Object obj, Object obj2, InterfaceC5122Z interfaceC5122Z, int i8) {
        this.f17922m = i8;
        this.f17923n = obj;
        this.f17924o = obj2;
        this.f17925p = interfaceC5122Z;
    }

    public C4624k(InterfaceC9519i interfaceC9519i, InterfaceC2723j interfaceC2723j) {
        this.f17922m = 3;
        this.f17923n = interfaceC2723j;
        this.f17924o = AbstractC10203a.m16310k(interfaceC2723j);
        this.f17925p = new C10068G(interfaceC9519i, null);
    }
}
