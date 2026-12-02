package p437y4;

import com.anilili.data.model.Media;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.C1120B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: y4.h1 */
/* loaded from: classes3.dex */
public final class C12209h1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C12221l1 f51538q;

    /* renamed from: r */
    public int f51539r;

    /* renamed from: s */
    public /* synthetic */ Object f51540s;

    /* renamed from: t */
    public final /* synthetic */ C12221l1 f51541t;

    /* renamed from: u */
    public final /* synthetic */ int f51542u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12209h1(C12221l1 c12221l1, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51541t = c12221l1;
        this.f51542u = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12209h1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12209h1 c12209h1 = new C12209h1(this.f51541t, this.f51542u, interfaceC2717d);
        c12209h1.f51540s = obj;
        return c12209h1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (r11 == r0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Throwable th;
        C12221l1 c12221l1;
        Integer num;
        C12209h1 c12209h1;
        Object m7903z;
        Throwable th2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51539r;
        if (i8 != 0) {
            try {
            } catch (Throwable th3) {
                th = th3;
                m7903z = AbstractC4759u.m7903z(th);
                if (!(m7903z instanceof C0913l)) {
                }
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                m7903z = (Set) obj;
                return !(m7903z instanceof C0913l) ? C1120B.f3914m : m7903z;
            }
            c12221l1 = this.f51538q;
            num = (Integer) this.f51540s;
            AbstractC4759u.m7881Y(obj);
            c12209h1 = this;
        } else {
            AbstractC4759u.m7881Y(obj);
            C12221l1 c12221l12 = this.f51541t;
            int i9 = this.f51542u;
            try {
                Integer num2 = new Integer(i9);
                this.f51540s = num2;
                this.f51538q = c12221l12;
                this.f51539r = 1;
                c12209h1 = this;
                try {
                    Object m19395f = C12221l1.m19395f(c12221l12, i9, false, null, c12209h1, 6);
                    if (m19395f == enumC2975a) {
                        return enumC2975a;
                    }
                    num = num2;
                    obj = m19395f;
                    c12221l1 = c12221l12;
                } catch (Throwable th4) {
                    th2 = th4;
                    th = th2;
                    m7903z = AbstractC4759u.m7903z(th);
                    if (!(m7903z instanceof C0913l)) {
                    }
                }
            } catch (Throwable th5) {
                th2 = th5;
                th = th2;
                m7903z = AbstractC4759u.m7903z(th);
                if (!(m7903z instanceof C0913l)) {
                }
            }
        }
        Media media = (Media) obj;
        Integer idMal = media != null ? media.getIdMal() : null;
        c12209h1.f51540s = null;
        c12209h1.f51538q = null;
        c12209h1.f51539r = 2;
        obj = c12221l1.m19445r(num, idMal, this);
    }
}
