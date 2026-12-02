package p424x;

import com.google.android.gms.internal.cast.AbstractC6689e;
import p008B.C0208P;
import p009B0.C0281L;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p432y.AbstractC12018j1;

/* renamed from: x.d */
/* loaded from: classes3.dex */
public final class C11873d extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f50196o;

    /* renamed from: p */
    public /* synthetic */ Object f50197p;

    /* renamed from: q */
    public final /* synthetic */ C0208P f50198q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11873d(C0208P c0208p, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f50198q = c0208p;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11873d) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C11873d c11873d = new C11873d(this.f50198q, interfaceC2717d);
        c11873d.f50197p = obj;
        return c11873d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
    
        if (r8 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0030, code lost:
    
        if (r8 == r0) goto L15;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50196o;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c0281l = (C0281L) this.f50197p;
            this.f50197p = c0281l;
            this.f50196o = 1;
            obj = AbstractC6689e.m11938G(c0281l, this);
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                C0305v c0305v = (C0305v) obj;
                if (c0305v != null) {
                    c0305v.m695a();
                }
                return C0900B.f3255a;
            }
            c0281l = (C0281L) this.f50197p;
            AbstractC4759u.m7881Y(obj);
        }
        C0305v c0305v2 = (C0305v) obj;
        c0305v2.m695a();
        C0208P c0208p = this.f50198q;
        ((C11881l) c0208p.f723o).f50217a.setValue(new C11879j(c0305v2.f975c));
        this.f50197p = null;
        this.f50196o = 2;
        obj = AbstractC12018j1.m19211g(c0281l, EnumC0294k.f958n, this);
    }
}
