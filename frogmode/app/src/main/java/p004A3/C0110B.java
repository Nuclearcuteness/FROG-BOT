package p004A3;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5128c0;
import p188W.C5146l0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p195W6.C5453t;
import p195W6.C5457x;
import p251d.C6792b;
import p322k7.C9513f;
import p322k7.C9515g;
import p322k7.C9541x;
import p322k7.InterfaceC9519i;
import p331l7.AbstractC10071c;
import p407v.C11400u0;

/* renamed from: A3.B */
/* loaded from: classes.dex */
public final class C0110B implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ int f424m;

    /* renamed from: n */
    public final /* synthetic */ Object f425n;

    /* renamed from: o */
    public final /* synthetic */ Object f426o;

    /* renamed from: p */
    public final /* synthetic */ Object f427p;

    public C0110B(C5146l0 c5146l0, C11400u0 c11400u0, InterfaceC5122Z interfaceC5122Z) {
        this.f424m = 3;
        this.f426o = c5146l0;
        this.f427p = c11400u0;
        this.f425n = interfaceC5122Z;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00fd  */
    /* JADX WARN: Type inference failed for: r9v22, types: [M6.i, V6.e] */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C9513f c9513f;
        int i8;
        C9541x c9541x;
        int i9;
        C0110B c0110b;
        boolean z8;
        switch (this.f424m) {
            case 0:
                C6792b c6792b = (C6792b) obj;
                if (((List) ((InterfaceC5122Z) this.f425n).getValue()).size() > 1) {
                    ((InterfaceC5122Z) this.f426o).setValue(Boolean.TRUE);
                    ((C5128c0) this.f427p).m8387g(c6792b.m12121a());
                }
                return C0900B.f3255a;
            case 1:
                if (interfaceC2717d instanceof C9513f) {
                    c9513f = (C9513f) interfaceC2717d;
                    int i10 = c9513f.f40111r;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c9513f.f40111r = i10 - Integer.MIN_VALUE;
                        Object obj2 = c9513f.f40109p;
                        EnumC2975a enumC2975a = EnumC2975a.f10724m;
                        i8 = c9513f.f40111r;
                        C0900B c0900b = C0900B.f3255a;
                        if (i8 != 0) {
                            AbstractC4759u.m7881Y(obj2);
                            ((C9515g) this.f425n).getClass();
                            C5457x c5457x = (C5457x) this.f426o;
                            Object obj3 = c5457x.f22113m;
                            if (obj3 == AbstractC10071c.f43196b || !AbstractC5444k.m9023c(obj3, obj)) {
                                c5457x.f22113m = obj;
                                c9513f.f40111r = 1;
                                if (((InterfaceC9519i) this.f427p).mo2j(obj, c9513f) == enumC2975a) {
                                    return enumC2975a;
                                }
                            }
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            AbstractC4759u.m7881Y(obj2);
                        }
                        return c0900b;
                    }
                }
                c9513f = new C9513f(this, interfaceC2717d);
                Object obj22 = c9513f.f40109p;
                EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
                i8 = c9513f.f40111r;
                C0900B c0900b2 = C0900B.f3255a;
                if (i8 != 0) {
                }
                return c0900b2;
            case 2:
                if (interfaceC2717d instanceof C9541x) {
                    c9541x = (C9541x) interfaceC2717d;
                    int i11 = c9541x.f40192t;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        c9541x.f40192t = i11 - Integer.MIN_VALUE;
                        Object obj4 = c9541x.f40190r;
                        EnumC2975a enumC2975a3 = EnumC2975a.f10724m;
                        i9 = c9541x.f40192t;
                        C0900B c0900b3 = C0900B.f3255a;
                        if (i9 != 0) {
                            AbstractC4759u.m7881Y(obj4);
                            if (((C5453t) this.f425n).f22109m) {
                                c9541x.f40192t = 1;
                                if (((InterfaceC9519i) this.f426o).mo2j(obj, c9541x) == enumC2975a3) {
                                    return enumC2975a3;
                                }
                                return c0900b3;
                            }
                            c9541x.f40188p = this;
                            c9541x.f40189q = obj;
                            c9541x.f40192t = 2;
                            obj4 = ((AbstractC3103i) this.f427p).mo3i(obj, c9541x);
                            if (obj4 == enumC2975a3) {
                                return enumC2975a3;
                            }
                            c0110b = this;
                            if (!((Boolean) obj4).booleanValue()) {
                            }
                            return c0900b3;
                        }
                        if (i9 != 1) {
                            if (i9 == 2) {
                                obj = c9541x.f40189q;
                                c0110b = c9541x.f40188p;
                                AbstractC4759u.m7881Y(obj4);
                                if (!((Boolean) obj4).booleanValue()) {
                                    ((C5453t) c0110b.f425n).f22109m = true;
                                    c9541x.f40188p = null;
                                    c9541x.f40189q = null;
                                    c9541x.f40192t = 3;
                                    if (((InterfaceC9519i) c0110b.f426o).mo2j(obj, c9541x) == enumC2975a3) {
                                        return enumC2975a3;
                                    }
                                }
                                return c0900b3;
                            }
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                        AbstractC4759u.m7881Y(obj4);
                        return c0900b3;
                    }
                }
                c9541x = new C9541x(this, interfaceC2717d);
                Object obj42 = c9541x.f40190r;
                EnumC2975a enumC2975a32 = EnumC2975a.f10724m;
                i9 = c9541x.f40192t;
                C0900B c0900b32 = C0900B.f3255a;
                if (i9 != 0) {
                }
            default:
                if (((Boolean) obj).booleanValue()) {
                    InterfaceC5044e interfaceC5044e = (InterfaceC5044e) ((InterfaceC5122Z) this.f425n).getValue();
                    C11400u0 c11400u0 = (C11400u0) this.f427p;
                    z8 = ((Boolean) interfaceC5044e.mo3i(c11400u0.f48374a.mo5284c(), c11400u0.f48377d.getValue())).booleanValue();
                } else {
                    z8 = false;
                }
                ((C5146l0) this.f426o).setValue(Boolean.valueOf(z8));
                return C0900B.f3255a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0110B(C5453t c5453t, InterfaceC9519i interfaceC9519i, InterfaceC5044e interfaceC5044e) {
        this.f424m = 2;
        this.f425n = c5453t;
        this.f426o = interfaceC9519i;
        this.f427p = (AbstractC3103i) interfaceC5044e;
    }

    public /* synthetic */ C0110B(Object obj, Object obj2, Object obj3, int i8) {
        this.f424m = i8;
        this.f425n = obj;
        this.f426o = obj2;
        this.f427p = obj3;
    }
}
