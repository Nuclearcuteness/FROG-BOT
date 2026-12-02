package p300i5;

import com.anilili.data.model.EpisodesResult;
import java.util.Set;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p437y4.C12221l1;

/* renamed from: i5.G8 */
/* loaded from: classes3.dex */
public final class C7863G8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32366q;

    /* renamed from: r */
    public /* synthetic */ Object f32367r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f32368s;

    /* renamed from: t */
    public final /* synthetic */ int f32369t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7863G8(int i8, InterfaceC2717d interfaceC2717d, C7893J8 c7893j8) {
        super(2, interfaceC2717d);
        this.f32368s = c7893j8;
        this.f32369t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7863G8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7863G8 c7863g8 = new C7863G8(this.f32369t, interfaceC2717d, this.f32368s);
        c7863g8.f32367r = obj;
        return c7863g8;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32366q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C7893J8 c7893j8 = this.f32368s;
                int i9 = this.f32369t;
                C12221l1 c12221l1 = c7893j8.f32585b;
                this.f32366q = 1;
                Set set = C12221l1.f51585q;
                obj = c12221l1.m19407F(i9, false, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (EpisodesResult) obj;
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null || !(m1988a instanceof CancellationException)) {
            return new C0914m(m7903z);
        }
        throw m1988a;
    }
}
