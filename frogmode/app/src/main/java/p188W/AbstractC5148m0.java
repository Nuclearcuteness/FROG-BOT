package p188W;

import p186V6.InterfaceC5040a;
import p195W6.AbstractC5444k;

/* renamed from: W.m0 */
/* loaded from: classes.dex */
public abstract class AbstractC5148m0 {

    /* renamed from: a */
    public final C5108S f20697a;

    public AbstractC5148m0(InterfaceC5040a interfaceC5040a) {
        this.f20697a = new C5108S(interfaceC5040a);
    }

    /* renamed from: a */
    public abstract C5150n0 mo8381a(Object obj);

    /* renamed from: b */
    public InterfaceC5119X0 mo8456b() {
        return this.f20697a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x003f, code lost:
    
        if (r0 != false) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC5119X0 m8457c(C5150n0 c5150n0, InterfaceC5119X0 interfaceC5119X0) {
        C5117W0 c5117w0;
        Object obj;
        Object obj2 = null;
        if (interfaceC5119X0 instanceof C5091J) {
            if (c5150n0.f20702d) {
                C5091J c5091j = (C5091J) interfaceC5119X0;
                C5136g0 c5136g0 = c5091j.f20586a;
                if (c5150n0.f20700b) {
                    obj = null;
                } else {
                    obj = c5150n0.f20703e;
                    if (obj == null) {
                        AbstractC5157r.m8547B("Unexpected form of a provided value");
                        throw null;
                    }
                }
                c5136g0.setValue(obj);
                c5117w0 = c5091j;
            }
            c5117w0 = null;
        } else {
            if (interfaceC5119X0 instanceof C5117W0) {
                boolean z8 = c5150n0.f20700b;
                Object obj3 = c5150n0.f20703e;
                if ((z8 || obj3 != null) && !c5150n0.f20702d) {
                    if (z8) {
                        obj3 = null;
                    } else if (obj3 == null) {
                        AbstractC5157r.m8547B("Unexpected form of a provided value");
                        throw null;
                    }
                    C5117W0 c5117w02 = (C5117W0) interfaceC5119X0;
                    boolean m9023c = AbstractC5444k.m9023c(obj3, c5117w02.f20653a);
                    c5117w0 = c5117w02;
                }
            } else if (interfaceC5119X0 instanceof C5073A) {
                c5150n0.getClass();
                ((C5073A) interfaceC5119X0).getClass();
            }
            c5117w0 = null;
        }
        if (c5117w0 != null) {
            return c5117w0;
        }
        boolean z9 = c5150n0.f20702d;
        Object obj4 = c5150n0.f20703e;
        if (z9) {
            InterfaceC5094K0 interfaceC5094K0 = c5150n0.f20701c;
            if (interfaceC5094K0 == null) {
                interfaceC5094K0 = C5112U.f20651r;
            }
            return new C5091J(AbstractC5157r.m8564S(obj4, interfaceC5094K0));
        }
        if (!c5150n0.f20700b) {
            if (obj4 == null) {
                AbstractC5157r.m8547B("Unexpected form of a provided value");
                throw null;
            }
            obj2 = obj4;
        }
        return new C5117W0(obj2);
    }
}
