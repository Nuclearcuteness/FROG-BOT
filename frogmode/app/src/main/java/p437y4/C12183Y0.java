package p437y4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;

/* renamed from: y4.Y0 */
/* loaded from: classes3.dex */
public final class C12183Y0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10730h f51408q;

    /* renamed from: r */
    public C12221l1 f51409r;

    /* renamed from: s */
    public int f51410s;

    /* renamed from: t */
    public int f51411t;

    /* renamed from: u */
    public /* synthetic */ Object f51412u;

    /* renamed from: v */
    public final /* synthetic */ int f51413v;

    /* renamed from: w */
    public final /* synthetic */ Media f51414w;

    /* renamed from: x */
    public final /* synthetic */ C12221l1 f51415x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12183Y0(int i8, InterfaceC2717d interfaceC2717d, Media media, C12221l1 c12221l1) {
        super(2, interfaceC2717d);
        this.f51413v = i8;
        this.f51414w = media;
        this.f51415x = c12221l1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12183Y0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12183Y0 c12183y0 = new C12183Y0(this.f51413v, interfaceC2717d, this.f51414w, this.f51415x);
        c12183y0.f51412u = obj;
        return c12183y0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (r14 == r0) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object m7903z;
        C10730h c10730h;
        C12221l1 c12221l1;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        ?? r12 = this.f51411t;
        Object obj2 = null;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
            r12 = r12;
        } finally {
        }
        if (r12 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f51412u;
            Media media = this.f51414w;
            int id = media.getId();
            int i9 = this.f51413v;
            if (i9 == id) {
                return media;
            }
            C12221l1 c12221l12 = this.f51415x;
            c10730h = c12221l12.f51599l;
            this.f51412u = interfaceC7631D;
            this.f51408q = c10730h;
            this.f51409r = c12221l12;
            this.f51410s = i9;
            this.f51411t = 1;
            if (c10730h.m17203a(this) != enumC2975a) {
                c12221l1 = c12221l12;
                i8 = i9;
            }
            return enumC2975a;
        }
        if (r12 != 1) {
            if (r12 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC10727e interfaceC10727e = (InterfaceC10727e) this.f51412u;
            AbstractC4759u.m7881Y(obj);
            r12 = interfaceC10727e;
            m7903z = (Media) obj;
            r12 = r12;
            if (!(m7903z instanceof C0913l)) {
                obj2 = m7903z;
            }
            return (Media) obj2;
        }
        int i10 = this.f51410s;
        C12221l1 c12221l13 = this.f51409r;
        c10730h = this.f51408q;
        AbstractC4759u.m7881Y(obj);
        i8 = i10;
        c12221l1 = c12221l13;
        C10730h c10730h2 = c10730h;
        this.f51412u = c10730h2;
        this.f51408q = null;
        this.f51409r = null;
        this.f51411t = 2;
        obj = C12221l1.m19395f(c12221l1, i8, false, null, this, 6);
        r12 = c10730h2;
    }
}
