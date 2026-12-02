package p264e5;

import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p420w4.C11826u;

/* renamed from: e5.F */
/* loaded from: classes3.dex */
public final class C6954F extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10257p f27860q;

    /* renamed from: r */
    public InterfaceC5122Z f27861r;

    /* renamed from: s */
    public int f27862s;

    /* renamed from: t */
    public int f27863t;

    /* renamed from: u */
    public int f27864u;

    /* renamed from: v */
    public /* synthetic */ Object f27865v;

    /* renamed from: w */
    public final /* synthetic */ C3679c f27866w;

    /* renamed from: x */
    public final /* synthetic */ C10257p f27867x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f27868y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6954F(C3679c c3679c, C10257p c10257p, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f27866w = c3679c;
        this.f27867x = c10257p;
        this.f27868y = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6954F) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6954F c6954f = new C6954F(this.f27866w, this.f27867x, this.f27868y, interfaceC2717d);
        c6954f.f27865v = obj;
        return c6954f;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r4).mo3548O(r9, r13) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a4  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x006c -> B:12:0x006f). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        InterfaceC5122Z interfaceC5122Z;
        C10257p c10257p;
        int i8;
        int i9;
        Object m7903z;
        InterfaceC5122Z interfaceC5122Z2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f27864u;
        Object obj2 = C0900B.f3255a;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        InterfaceC5122Z interfaceC5122Z3 = this.f27868y;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f27865v;
            if (this.f27866w.m6847i()) {
                interfaceC7631D = interfaceC7631D2;
                interfaceC5122Z = interfaceC5122Z3;
                c10257p = this.f27867x;
                i8 = 0;
                i9 = 6;
                if (i8 < i9) {
                }
            }
            return obj2;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5122Z2 = (InterfaceC5122Z) this.f27865v;
            AbstractC4759u.m7881Y(obj);
            float f8 = AbstractC7027x0.f28337a;
            interfaceC5122Z2.setValue(Boolean.TRUE);
            return obj2;
        }
        i8 = this.f27863t;
        i9 = this.f27862s;
        InterfaceC5122Z interfaceC5122Z4 = this.f27861r;
        c10257p = this.f27860q;
        interfaceC7631D = (InterfaceC7631D) this.f27865v;
        AbstractC4759u.m7881Y(obj);
        interfaceC5122Z = interfaceC5122Z4;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        c10257p.m16366b();
        m7903z = obj2;
        if (!(m7903z instanceof C0913l)) {
            C11826u c11826u = new C11826u(4);
            this.f27865v = interfaceC5122Z;
            this.f27860q = null;
            this.f27861r = null;
            this.f27864u = 2;
            AbstractC5444k.m9025e(interfaceC2723j);
            if (AbstractC5157r.m8557L(interfaceC2723j).mo3548O(c11826u, this) != enumC2975a) {
                interfaceC5122Z2 = interfaceC5122Z;
                float f82 = AbstractC7027x0.f28337a;
                interfaceC5122Z2.setValue(Boolean.TRUE);
                return obj2;
            }
            return enumC2975a;
        }
        i8++;
        if (i8 < i9) {
            float f9 = AbstractC7027x0.f28337a;
            interfaceC5122Z3.setValue(Boolean.TRUE);
            return obj2;
        }
        C11826u c11826u2 = new C11826u(4);
        this.f27865v = interfaceC7631D;
        this.f27860q = c10257p;
        this.f27861r = interfaceC5122Z;
        this.f27862s = i9;
        this.f27863t = i8;
        this.f27864u = 1;
        AbstractC5444k.m9025e(interfaceC2723j);
    }
}
