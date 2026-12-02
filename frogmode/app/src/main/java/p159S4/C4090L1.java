package p159S4;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3699w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p420w4.C11826u;

/* renamed from: S4.L1 */
/* loaded from: classes3.dex */
public final class C4090L1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C3699w f14992q;

    /* renamed from: r */
    public int f14993r;

    /* renamed from: s */
    public int f14994s;

    /* renamed from: t */
    public int f14995t;

    /* renamed from: u */
    public /* synthetic */ Object f14996u;

    /* renamed from: v */
    public final /* synthetic */ boolean f14997v;

    /* renamed from: w */
    public final /* synthetic */ C3699w f14998w;

    /* renamed from: x */
    public final /* synthetic */ C3699w f14999x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f15000y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4090L1(boolean z8, C3699w c3699w, C3699w c3699w2, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f14997v = z8;
        this.f14998w = c3699w;
        this.f14999x = c3699w2;
        this.f15000y = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4090L1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4090L1 c4090l1 = new C4090L1(this.f14997v, this.f14998w, this.f14999x, this.f15000y, interfaceC2717d);
        c4090l1.f14996u = obj;
        return c4090l1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0067, code lost:
    
        if ((r9 instanceof p041E6.C0913l) == false) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0053  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0087 -> B:5:0x008a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C3699w c3699w;
        InterfaceC7631D interfaceC7631D;
        C3699w c3699w2;
        int i8;
        int i9;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f14995t;
        Object obj2 = C0900B.f3255a;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f14996u;
            boolean z8 = this.f14997v;
            InterfaceC5122Z interfaceC5122Z = this.f15000y;
            if (!z8) {
                float f8 = AbstractC4107R1.f15105a;
                if (((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    c3699w = this.f14999x;
                }
                return obj2;
            }
            c3699w = this.f14998w;
            float f9 = AbstractC4107R1.f15105a;
            interfaceC5122Z.setValue(Boolean.FALSE);
            interfaceC7631D = interfaceC7631D2;
            c3699w2 = c3699w;
            i8 = 0;
            i9 = 30;
            if (i8 < i9) {
            }
            return obj2;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i8 = this.f14994s;
        i9 = this.f14993r;
        c3699w2 = this.f14992q;
        interfaceC7631D = (InterfaceC7631D) this.f14996u;
        AbstractC4759u.m7881Y(obj);
        i8++;
        if (i8 < i9) {
            if (c3699w2.m6868a()) {
                try {
                } catch (Throwable th) {
                    m7903z = AbstractC4759u.m7903z(th);
                }
                c3699w2.f13422a.m16366b();
                m7903z = obj2;
            }
            C11826u c11826u = new C11826u(4);
            this.f14996u = interfaceC7631D;
            this.f14992q = c3699w2;
            this.f14993r = i9;
            this.f14994s = i8;
            this.f14995t = 1;
            InterfaceC2723j interfaceC2723j = this.f11112n;
            AbstractC5444k.m9025e(interfaceC2723j);
            if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c11826u, this) == enumC2975a) {
                return enumC2975a;
            }
            i8++;
            if (i8 < i9) {
            }
        }
        return obj2;
    }
}
