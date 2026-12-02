package p257d5;

import java.util.Iterator;
import p017C.C0396I;
import p017C.C0423w;
import p017C.C0424x;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p159S4.C4067E;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p210Y3.C5755l;
import p247c4.C6505n;
import p293h7.InterfaceC7631D;
import p322k7.AbstractC9502Z;

/* renamed from: d5.v */
/* loaded from: classes3.dex */
public final class C6884v extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f27651q;

    /* renamed from: r */
    public final /* synthetic */ int f27652r;

    /* renamed from: s */
    public final /* synthetic */ C0396I f27653s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6884v(int i8, C0396I c0396i, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27652r = i8;
        this.f27653s = c0396i;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6884v) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6884v(this.f27652r, this.f27653s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0041, code lost:
    
        if (r10 == r0) goto L33;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f27651q;
        C0900B c0900b = C0900B.f3255a;
        C0396I c0396i = this.f27653s;
        int i10 = this.f27652r;
        Object obj2 = null;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (i10 >= 0 && i10 < 9) {
                C5755l m8581e0 = AbstractC5157r.m8581e0(new C4067E(c0396i, 7));
                C6883u c6883u = new C6883u(2, null);
                this.f27651q = 1;
                obj = AbstractC9502Z.m15757k(m8581e0, c6883u, this);
            }
            return c0900b;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return c0900b;
        }
        AbstractC4759u.m7881Y(obj);
        C0423w c0423w = (C0423w) obj;
        Iterator it = ((Iterable) c0423w.f1487j).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C0424x) next).f1495a == i10) {
                obj2 = next;
                break;
            }
        }
        C0424x c0424x = (C0424x) obj2;
        if (c0424x == null || (i8 = c0424x.f1510p) < c0423w.f1488k || i8 + c0424x.f1511q > c0423w.f1489l) {
            this.f27651q = 2;
            C6505n c6505n = C0396I.f1340x;
            if (c0396i.m964f(i10, 0, this) == enumC2975a) {
                return enumC2975a;
            }
        }
        return c0900b;
    }
}
