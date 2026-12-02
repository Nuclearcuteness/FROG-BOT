package p264e5;

import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3679c;
import p141Q4.C3699w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5157r;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p420w4.C11826u;

/* renamed from: e5.g0 */
/* loaded from: classes3.dex */
public final class C6993g0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C3699w f28166q;

    /* renamed from: r */
    public InterfaceC5122Z f28167r;

    /* renamed from: s */
    public int f28168s;

    /* renamed from: t */
    public int f28169t;

    /* renamed from: u */
    public int f28170u;

    /* renamed from: v */
    public /* synthetic */ Object f28171v;

    /* renamed from: w */
    public final /* synthetic */ C3679c f28172w;

    /* renamed from: x */
    public final /* synthetic */ boolean f28173x;

    /* renamed from: y */
    public final /* synthetic */ C3699w f28174y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f28175z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6993g0(C3679c c3679c, boolean z8, C3699w c3699w, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f28172w = c3679c;
        this.f28173x = z8;
        this.f28174y = c3699w;
        this.f28175z = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6993g0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C6993g0 c6993g0 = new C6993g0(this.f28172w, this.f28173x, this.f28174y, this.f28175z, interfaceC2717d);
        c6993g0.f28171v = obj;
        return c6993g0;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0056  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0093 -> B:5:0x0096). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C3699w c3699w;
        InterfaceC7631D interfaceC7631D;
        InterfaceC5122Z interfaceC5122Z;
        C3699w c3699w2;
        int i8;
        int i9;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f28170u;
        Object obj2 = C0900B.f3255a;
        if (i10 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f28171v;
            if (this.f28172w.m6847i() && this.f28173x) {
                InterfaceC5122Z interfaceC5122Z2 = this.f28175z;
                float f8 = AbstractC7027x0.f28337a;
                if (((Boolean) interfaceC5122Z2.getValue()).booleanValue() && (c3699w = this.f28174y) != null) {
                    interfaceC7631D = interfaceC7631D2;
                    interfaceC5122Z = interfaceC5122Z2;
                    c3699w2 = c3699w;
                    i8 = 0;
                    i9 = 6;
                    if (i8 < i9) {
                    }
                }
            }
            return obj2;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i8 = this.f28169t;
        i9 = this.f28168s;
        interfaceC5122Z = this.f28167r;
        c3699w2 = this.f28166q;
        interfaceC7631D = (InterfaceC7631D) this.f28171v;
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
                if (!(m7903z instanceof C0913l)) {
                    float f9 = AbstractC7027x0.f28337a;
                    interfaceC5122Z.setValue(Boolean.FALSE);
                }
            }
            C11826u c11826u = new C11826u(4);
            this.f28171v = interfaceC7631D;
            this.f28166q = c3699w2;
            this.f28167r = interfaceC5122Z;
            this.f28168s = i9;
            this.f28169t = i8;
            this.f28170u = 1;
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
