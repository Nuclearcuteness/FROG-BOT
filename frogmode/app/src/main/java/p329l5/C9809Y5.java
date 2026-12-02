package p329l5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9223Z4;
import p320k5.C9273e5;
import p320k5.C9443w5;
import p320k5.EnumC9062H4;

/* renamed from: l5.Y5 */
/* loaded from: classes3.dex */
public final class C9809Y5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f41639q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f41640r;

    /* renamed from: s */
    public final /* synthetic */ C9132P2 f41641s;

    /* renamed from: t */
    public final /* synthetic */ boolean f41642t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f41643u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9809Y5(C9181U7 c9181u7, C9132P2 c9132p2, boolean z8, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41640r = c9181u7;
        this.f41641s = c9132p2;
        this.f41642t = z8;
        this.f41643u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9809Y5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9809Y5(this.f41640r, this.f41641s, this.f41642t, this.f41643u, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object next;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41639q;
        C9181U7 c9181u7 = this.f41640r;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C9443w5 c9443w5 = C9443w5.f39873a;
                EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
                C9132P2 c9132p2 = this.f41641s;
                this.f41639q = 1;
                obj = c9443w5.m15677h(enumC9062H4, c9132p2, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            C9223Z4 c9223z4 = (C9223Z4) obj;
            c9181u7.f38640b.m15341f(c9223z4.f38871a);
            Iterable iterable = (Iterable) c9223z4.f38874d;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : iterable) {
                C9273e5 c9273e5 = (C9273e5) obj2;
                if (c9273e5.f39089a > 0 && c9273e5.f39091c > 0) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            C0911j c0911j = null;
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int i9 = ((C9273e5) next).f39089a;
                    do {
                        Object next2 = it.next();
                        int i10 = ((C9273e5) next2).f39089a;
                        if (i9 < i10) {
                            next = next2;
                            i9 = i10;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            C9273e5 c9273e52 = (C9273e5) next;
            InterfaceC5122Z interfaceC5122Z = this.f41643u;
            if (this.f41642t && c9223z4.f38871a.f38359j && c9273e52 != null) {
                c0911j = new C0911j(new Integer(c9273e52.f39089a), new Integer(c9273e52.f39091c));
            }
            interfaceC5122Z.setValue(c0911j);
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
        }
        return C0900B.f3255a;
    }
}
