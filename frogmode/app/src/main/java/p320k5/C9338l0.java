package p320k5;

import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.C7643J;
import p293h7.C7716x0;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p366p7.C10647a;
import p366p7.C10649c;

/* renamed from: k5.l0 */
/* loaded from: classes3.dex */
public final class C9338l0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f39334q;

    /* renamed from: r */
    public /* synthetic */ Object f39335r;

    /* renamed from: s */
    public final /* synthetic */ C9120O f39336s;

    /* renamed from: t */
    public final /* synthetic */ C9120O f39337t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9338l0(C9120O c9120o, C9120O c9120o2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39336s = c9120o;
        this.f39337t = c9120o2;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m15542s(InterfaceC5042c interfaceC5042c, AbstractC3097c abstractC3097c) {
        C9318j0 c9318j0;
        int i8;
        try {
            if (abstractC3097c instanceof C9318j0) {
                c9318j0 = (C9318j0) abstractC3097c;
                int i9 = c9318j0.f39264q;
                if ((i9 & Integer.MIN_VALUE) != 0) {
                    c9318j0.f39264q = i9 - Integer.MIN_VALUE;
                    Object obj = c9318j0.f39263p;
                    Object obj2 = EnumC2975a.f10724m;
                    i8 = c9318j0.f39264q;
                    if (i8 != 0) {
                        AbstractC4759u.m7881Y(obj);
                        c9318j0.f39264q = 1;
                        obj = interfaceC5042c.mo350c(c9318j0);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i8 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                    }
                    return (List) obj;
                }
            }
            if (i8 != 0) {
            }
            return (List) obj;
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            return C1157z.f3959m;
        }
        c9318j0 = new C9318j0(abstractC3097c);
        Object obj3 = c9318j0.f39263p;
        Object obj22 = EnumC2975a.f10724m;
        i8 = c9318j0.f39264q;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9338l0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9338l0 c9338l0 = new C9338l0(this.f39336s, this.f39337t, interfaceC2717d);
        c9338l0.f39335r = obj;
        return c9338l0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x008c, code lost:
    
        if (r9 == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x008e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0073, code lost:
    
        if (r9 == r0) goto L20;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39334q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f39335r;
            C7643J m13224e = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9308i0(this.f39336s, null), 3);
            C7643J m13224e2 = AbstractC7635F.m13224e(interfaceC7631D, null, null, new C9328k0(this.f39337t, null), 3);
            InterfaceC2723j interfaceC2723j = this.f11112n;
            AbstractC5444k.m9025e(interfaceC2723j);
            C10649c c10649c = new C10649c(interfaceC2723j);
            c10649c.m17141f(m13224e.m13337S(), new C9288g0(m13224e2, null));
            c10649c.m17141f(m13224e2.m13337S(), new C9298h0(m13224e, null));
            this.f39334q = 1;
            obj = C10649c.f45384r.get(c10649c) instanceof C10647a ? c10649c.m17138b(this) : c10649c.m17139d(this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return (List) obj;
            }
            AbstractC4759u.m7881Y(obj);
        }
        C0911j c0911j = (C0911j) obj;
        List list = (List) c0911j.f3268m;
        InterfaceC7641I interfaceC7641I = (InterfaceC7641I) c0911j.f3269n;
        if (!list.isEmpty()) {
            ((C7716x0) interfaceC7641I).mo13203c(null);
            return list;
        }
        this.f39334q = 2;
        obj = interfaceC7641I.mo13253A(this);
    }
}
