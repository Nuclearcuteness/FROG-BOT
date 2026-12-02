package p184V4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p420w4.C11826u;

/* renamed from: V4.w */
/* loaded from: classes3.dex */
public final class C5025w extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f20402q;

    /* renamed from: r */
    public final /* synthetic */ boolean f20403r;

    /* renamed from: s */
    public final /* synthetic */ C4902B f20404s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5025w(boolean z8, C4902B c4902b, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20403r = z8;
        this.f20404s = c4902b;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5025w) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5025w(this.f20403r, this.f20404s, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0040, code lost:
    
        if (r4.f20404s.m8158a(r4) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0035, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r1).mo3548O(r5, r4) == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        return r0;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0040 -> B:11:0x001c). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f20402q;
        if (i8 != 0) {
            if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
                this.f20402q = 2;
            } else if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
        AbstractC4759u.m7881Y(obj);
        if (!this.f20403r) {
            return C0900B.f3255a;
        }
        C11826u c11826u = new C11826u(4);
        this.f20402q = 1;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j);
    }
}
