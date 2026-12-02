package p167T4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p415w.C11633D0;
import p420w4.C11826u;
import p432y.InterfaceC12023l0;

/* renamed from: T4.v */
/* loaded from: classes3.dex */
public final class C4578v extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f17771q;

    /* renamed from: r */
    public int f17772r;

    /* renamed from: s */
    public int f17773s;

    /* renamed from: t */
    public /* synthetic */ Object f17774t;

    /* renamed from: u */
    public final /* synthetic */ int f17775u;

    /* renamed from: v */
    public final /* synthetic */ C11633D0 f17776v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4578v(int i8, C11633D0 c11633d0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f17775u = i8;
        this.f17776v = c11633d0;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4578v) mo4m((InterfaceC2717d) obj2, (InterfaceC12023l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4578v c4578v = new C4578v(this.f17775u, this.f17776v, interfaceC2717d);
        c4578v.f17774t = obj;
        return c4578v;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0034  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:8:0x004d -> B:5:0x0050). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        int i8;
        int i9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f17773s;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            ((InterfaceC12023l0) this.f17774t).mo19180a(this.f17775u - this.f17776v.f49301a.m8389f());
            i8 = 0;
            i9 = 6;
            if (i8 < i9) {
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = this.f17772r;
            i9 = this.f17771q;
            AbstractC4759u.m7881Y(obj);
            i8++;
            if (i8 < i9) {
                C11826u c11826u = new C11826u(4);
                this.f17771q = i9;
                this.f17772r = i8;
                this.f17773s = 1;
                InterfaceC2723j interfaceC2723j = this.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j);
                if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c11826u, this) == enumC2975a) {
                    return enumC2975a;
                }
                i8++;
                if (i8 < i9) {
                    return C0900B.f3255a;
                }
            }
        }
    }
}
