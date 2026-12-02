package p091K4;

import android.support.v4.media.session.C6062z;
import com.anilili.data.model.Media;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;

/* renamed from: K4.v3 */
/* loaded from: classes3.dex */
public final class C2647v3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f9492q;

    /* renamed from: r */
    public /* synthetic */ int f9493r;

    /* renamed from: s */
    public final /* synthetic */ C2382c4 f9494s;

    /* renamed from: t */
    public final /* synthetic */ Media f9495t;

    /* renamed from: u */
    public final /* synthetic */ String f9496u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2647v3(C2382c4 c2382c4, Media media, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f9494s = c2382c4;
        this.f9495t = media;
        this.f9496u = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2647v3) mo4m((InterfaceC2717d) obj2, Integer.valueOf(((Number) obj).intValue()))).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C2647v3 c2647v3 = new C2647v3(this.f9494s, this.f9495t, this.f9496u, interfaceC2717d);
        c2647v3.f9493r = ((Number) obj).intValue();
        return c2647v3;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f9492q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                int i9 = this.f9493r;
                C2382c4 c2382c4 = this.f9494s;
                Media media = this.f9495t;
                String str = this.f9496u;
                C6062z c6062z = c2382c4.f8636t;
                int id = media.getId();
                this.f9492q = 1;
                obj = c6062z.m10104r(id, i9, str, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
            m7903z = (Boolean) obj;
            m7903z.getClass();
        } catch (Throwable th) {
            m7903z = AbstractC4759u.m7903z(th);
        }
        Throwable m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null || !(m1988a instanceof CancellationException)) {
            return m7903z instanceof C0913l ? Boolean.FALSE : m7903z;
        }
        throw m1988a;
    }
}
