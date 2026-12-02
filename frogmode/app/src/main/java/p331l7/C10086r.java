package p331l7;

import p041E6.C0900B;
import p050F6.C1122D;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p174U3.AbstractC4759u;
import p313j7.C8947e;
import p322k7.InterfaceC9519i;

/* renamed from: l7.r */
/* loaded from: classes.dex */
public final class C10086r implements InterfaceC9519i {

    /* renamed from: m */
    public final /* synthetic */ C8947e f43233m;

    /* renamed from: n */
    public final /* synthetic */ int f43234n;

    public C10086r(C8947e c8947e, int i8) {
        this.f43233m = c8947e;
        this.f43234n = i8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (p293h7.AbstractC7635F.m13219K(r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0048, code lost:
    
        if (r5.f43233m.mo14928a(r0, r7) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // p322k7.InterfaceC9519i
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo2j(Object obj, InterfaceC2717d interfaceC2717d) {
        C10085q c10085q;
        int i8;
        if (interfaceC2717d instanceof C10085q) {
            c10085q = (C10085q) interfaceC2717d;
            int i9 = c10085q.f43232r;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c10085q.f43232r = i9 - Integer.MIN_VALUE;
                Object obj2 = c10085q.f43230p;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c10085q.f43232r;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj2);
                    C1122D c1122d = new C1122D(this.f43234n, obj);
                    c10085q.f43232r = 1;
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj2);
                        return C0900B.f3255a;
                    }
                    AbstractC4759u.m7881Y(obj2);
                }
                c10085q.f43232r = 2;
            }
        }
        c10085q = new C10085q(this, interfaceC2717d);
        Object obj22 = c10085q.f43230p;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c10085q.f43232r;
        if (i8 != 0) {
        }
        c10085q.f43232r = 2;
    }
}
