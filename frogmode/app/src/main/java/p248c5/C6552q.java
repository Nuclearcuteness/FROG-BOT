package p248c5;

import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p420w4.C11826u;

/* renamed from: c5.q */
/* loaded from: classes3.dex */
public final class C6552q extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10257p f26475q;

    /* renamed from: r */
    public int f26476r;

    /* renamed from: s */
    public int f26477s;

    /* renamed from: t */
    public int f26478t;

    /* renamed from: u */
    public /* synthetic */ Object f26479u;

    /* renamed from: v */
    public final /* synthetic */ C10257p f26480v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6552q(C10257p c10257p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f26480v = c10257p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6552q) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6552q c6552q = new C6552q(this.f26480v, interfaceC2717d);
        c6552q.f26479u = obj;
        return c6552q;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0060 -> B:5:0x0063). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C10257p c10257p;
        int i8;
        int i9;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f26478t;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f26479u;
            c10257p = this.f26480v;
            i8 = 0;
            i9 = 10;
            Object obj2 = C0900B.f3255a;
            if (i8 < i9) {
            }
            return obj2;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i8 = this.f26477s;
        i9 = this.f26476r;
        c10257p = this.f26475q;
        interfaceC7631D = (InterfaceC7631D) this.f26479u;
        AbstractC4759u.m7881Y(obj);
        i8++;
        Object obj22 = C0900B.f3255a;
        if (i8 < i9) {
            try {
            } catch (Throwable th) {
                m7903z = AbstractC4759u.m7903z(th);
            }
            c10257p.m16366b();
            m7903z = obj22;
            if (m7903z instanceof C0913l) {
                C11826u c11826u = new C11826u(4);
                this.f26479u = interfaceC7631D;
                this.f26475q = c10257p;
                this.f26476r = i9;
                this.f26477s = i8;
                this.f26478t = 1;
                InterfaceC2723j interfaceC2723j = this.f11112n;
                AbstractC5444k.m9025e(interfaceC2723j);
                if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c11826u, this) == enumC2975a) {
                    return enumC2975a;
                }
                i8++;
                Object obj222 = C0900B.f3255a;
                if (i8 < i9) {
                }
            }
        }
        return obj222;
    }
}
