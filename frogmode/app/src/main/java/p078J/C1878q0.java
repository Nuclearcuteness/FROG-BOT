package p078J;

import p009B0.C0281L;
import p009B0.C0293j;
import p009B0.C0304u;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p432y.AbstractC12018j1;

/* renamed from: J.q0 */
/* loaded from: classes3.dex */
public final class C1878q0 extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public C0305v f6744o;

    /* renamed from: p */
    public int f6745p;

    /* renamed from: q */
    public /* synthetic */ Object f6746q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC1886u0 f6747r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1878q0(InterfaceC1886u0 interfaceC1886u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f6747r = interfaceC1886u0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1878q0) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C1878q0 c1878q0 = new C1878q0(this.f6747r, interfaceC2717d);
        c1878q0.f6746q = obj;
        return c1878q0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004e, code lost:
    
        if (r13 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0038, code lost:
    
        if (r13 == r0) goto L16;
     */
    /* JADX WARN: Type inference failed for: r13v8, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004e -> B:6:0x0051). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        C0281L c0281l2;
        C0305v c0305v;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f6745p;
        InterfaceC1886u0 interfaceC1886u0 = this.f6747r;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f6746q;
            this.f6746q = c0281l;
            this.f6745p = 1;
            obj = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c0305v = this.f6744o;
                c0281l2 = (C0281L) this.f6746q;
                AbstractC4759u.m7881Y(obj);
                ?? r13 = ((C0293j) obj).f953a;
                int size = r13.size();
                for (int i9 = 0; i9 < size; i9++) {
                    C0305v c0305v2 = (C0305v) r13.get(i9);
                    if (C0304u.m692a(c0305v2.f973a, c0305v.f973a) && c0305v2.f976d) {
                        this.f6746q = c0281l2;
                        this.f6744o = c0305v;
                        this.f6745p = 2;
                        obj = c0281l2.m614a(EnumC0294k.f958n, this);
                    }
                }
                interfaceC1886u0.mo3928b();
                return C0900B.f3255a;
            }
            c0281l = (C0281L) this.f6746q;
            AbstractC4759u.m7881Y(obj);
        }
        C0305v c0305v3 = (C0305v) obj;
        long j8 = c0305v3.f975c;
        interfaceC1886u0.mo3930d();
        c0281l2 = c0281l;
        c0305v = c0305v3;
        this.f6746q = c0281l2;
        this.f6744o = c0305v;
        this.f6745p = 2;
        obj = c0281l2.m614a(EnumC0294k.f958n, this);
    }
}
