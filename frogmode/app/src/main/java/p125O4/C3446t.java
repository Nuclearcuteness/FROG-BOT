package p125O4;

import p041E6.C0900B;
import p050F6.C1144m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: O4.t */
/* loaded from: classes3.dex */
public final class C3446t extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12442q;

    public C3446t() {
        super(2, null);
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3446t) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3446t(2, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        boolean isEmpty;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12442q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C3250A c3250a = C3250A.f11730a;
                this.f12442q = 1;
                if (C3250A.m5751a(this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            C1144m c1144m = C3250A.f11732c;
            synchronized (c1144m) {
                C3250A.f11734e = null;
                isEmpty = c1144m.isEmpty();
            }
            if (!isEmpty) {
                C3250A c3250a2 = C3250A.f11730a;
                C3250A.m5753c();
            }
            return C0900B.f3255a;
        } catch (Throwable th) {
            C1144m c1144m2 = C3250A.f11732c;
            synchronized (c1144m2) {
                C3250A.f11734e = null;
                if (!c1144m2.isEmpty()) {
                    C3250A c3250a3 = C3250A.f11730a;
                    C3250A.m5753c();
                }
                throw th;
            }
        }
    }
}
