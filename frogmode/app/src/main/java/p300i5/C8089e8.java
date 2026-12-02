package p300i5;

import com.anilili.data.model.EpisodesResult;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7641I;
import p349o.AbstractC10303E;

/* renamed from: i5.e8 */
/* loaded from: classes3.dex */
public final class C8089e8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f34208q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC7641I f34209r;

    /* renamed from: s */
    public final /* synthetic */ C7893J8 f34210s;

    /* renamed from: t */
    public final /* synthetic */ int f34211t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8089e8(InterfaceC7641I interfaceC7641I, C7893J8 c7893j8, int i8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34209r = interfaceC7641I;
        this.f34210s = c7893j8;
        this.f34211t = i8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8089e8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8089e8(this.f34209r, this.f34210s, this.f34211t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34208q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7641I interfaceC7641I = this.f34209r;
                this.f34208q = 1;
                obj = interfaceC7641I.mo13253A(this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = ((C0914m) obj).f3271m;
        } catch (Exception e3) {
            if (e3 instanceof CancellationException) {
                throw e3;
            }
            m7903z = AbstractC4759u.m7903z(e3);
        }
        EpisodesResult episodesResult = (EpisodesResult) (m7903z instanceof C0913l ? null : m7903z);
        C0900B c0900b = C0900B.f3255a;
        int i9 = this.f34211t;
        C7893J8 c7893j8 = this.f34210s;
        if (episodesResult != null && !episodesResult.isEmpty()) {
            c7893j8.m13510J(i9, episodesResult, "late", true);
            return c0900b;
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null) {
            AbstractC10303E.m16440D("Watch miruro late catalog failed id=", i9, C3057n0.f11008a, m1988a);
        }
        C7893J8.m13503t(c7893j8, i9, "late catalog failed");
        return c0900b;
    }
}
