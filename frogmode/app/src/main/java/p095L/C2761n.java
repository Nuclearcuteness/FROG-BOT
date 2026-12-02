package p095L;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;

/* renamed from: L.n */
/* loaded from: classes3.dex */
public final class C2761n extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9785q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC7692l0 f9786r;

    /* renamed from: s */
    public final /* synthetic */ C2763p f9787s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2761n(InterfaceC7692l0 interfaceC7692l0, C2763p c2763p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9786r = interfaceC7692l0;
        this.f9787s = c2763p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        ((C2761n) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
        return EnumC2975a.f10724m;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2761n(this.f9786r, this.f9787s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(500, r9) != r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0037, code lost:
    
        if (p293h7.AbstractC7635F.m13229j(r10, r9) == r0) goto L26;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0055 -> B:8:0x003a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9785q;
        C2763p c2763p = this.f9787s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7692l0 interfaceC7692l0 = this.f9786r;
                if (interfaceC7692l0 != null) {
                    this.f9785q = 1;
                }
            } else if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
            } else if (i8 == 2) {
                AbstractC4759u.m7881Y(obj);
                c2763p.f9791b.m8387g(0.0f);
                this.f9785q = 3;
            } else {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            c2763p.f9791b.m8387g(1.0f);
            this.f9785q = 2;
            if (AbstractC7635F.m13231l(500L, this) == enumC2975a) {
                return enumC2975a;
            }
            c2763p.f9791b.m8387g(0.0f);
            this.f9785q = 3;
        } catch (Throwable th) {
            c2763p.f9791b.m8387g(0.0f);
            throw th;
        }
    }
}
