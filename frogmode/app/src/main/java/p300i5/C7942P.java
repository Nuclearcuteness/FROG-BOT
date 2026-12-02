package p300i5;

import com.anilili.data.model.Media;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3389h0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p195W6.AbstractC5444k;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: i5.P */
/* loaded from: classes3.dex */
public final class C7942P extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f33152q;

    /* renamed from: r */
    public /* synthetic */ Object f33153r;

    /* renamed from: s */
    public final /* synthetic */ boolean f33154s;

    /* renamed from: t */
    public final /* synthetic */ C7827D2 f33155t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7942P(boolean z8, C7827D2 c7827d2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33154s = z8;
        this.f33155t = c7827d2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7942P) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7942P c7942p = new C7942P(this.f33154s, this.f33155t, interfaceC2717d);
        c7942p.f33153r = obj;
        return c7942p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [W.l0] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        ?? r12;
        C7827D2 c7827d2;
        C3389h0 c3389h0;
        C5146l0 c5146l0;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33152q;
        C0900B c0900b = C0900B.f3255a;
        Integer num = null;
        try {
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
            r12 = i8;
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5146l0 c5146l02 = (C5146l0) this.f33153r;
            if (!this.f33154s && (c7827d2 = this.f33155t) != null && (c3389h0 = c7827d2.f32078c) != null) {
                int i9 = c3389h0.f12232a;
                C12221l1 c12221l1 = AbstractC10102f.f43269a;
                if (c12221l1 == null) {
                    AbstractC5444k.m9032l("repository");
                    throw null;
                }
                this.f33153r = c5146l02;
                this.f33152q = 1;
                obj = C12221l1.m19395f(c12221l1, i9, false, null, this, 6);
                c5146l0 = c5146l02;
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C5146l0 c5146l03 = (C5146l0) this.f33153r;
        AbstractC4759u.m7881Y(obj);
        c5146l0 = c5146l03;
        Media media = (Media) obj;
        if (media != null) {
            m7903z = media.getEpisodes();
            r12 = c5146l0;
        } else {
            m7903z = null;
            r12 = c5146l0;
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a != null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        if (m7903z instanceof C0913l) {
            m7903z = null;
        }
        Integer num2 = (Integer) m7903z;
        if (num2 != null && num2.intValue() > 0) {
            num = num2;
        }
        r12.setValue(num);
        return c0900b;
    }
}
