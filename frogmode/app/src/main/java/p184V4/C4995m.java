package p184V4;

import p041E6.C0900B;
import p052G.C1168c;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p420w4.C11826u;

/* renamed from: V4.m */
/* loaded from: classes3.dex */
public final class C4995m extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20184q;

    /* renamed from: r */
    public final /* synthetic */ C1168c f20185r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4995m(C1168c c1168c, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20185r = c1168c;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4995m) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4995m(this.f20185r, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x005d, code lost:
    
        if (r6.f20185r.m2386a(null, r6) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005f, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r2).mo3548O(r7, r6) == r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r2).mo3548O(r7, r6) == r0) goto L20;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20184q;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C11826u c11826u = new C11826u(4);
            this.f20184q = 1;
            AbstractC5444k.m9025e(interfaceC2723j);
        } else if (i8 == 1) {
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                return C0900B.f3255a;
            }
            AbstractC4759u.m7881Y(obj);
            this.f20184q = 3;
        }
        C11826u c11826u2 = new C11826u(4);
        this.f20184q = 2;
        AbstractC5444k.m9025e(interfaceC2723j);
    }
}
