package p091K4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;

/* renamed from: K4.f0 */
/* loaded from: classes3.dex */
public final class C2420f0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ C2434g0 f8766q;

    /* renamed from: r */
    public final /* synthetic */ Media f8767r;

    /* renamed from: s */
    public final /* synthetic */ String f8768s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2420f0(C2434g0 c2434g0, Media media, String str, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f8766q = c2434g0;
        this.f8767r = media;
        this.f8768s = str;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C2420f0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C2420f0(this.f8766q, this.f8767r, this.f8768s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C2434g0 c2434g0 = this.f8766q;
        ConcurrentHashMap concurrentHashMap = c2434g0.f8814g;
        Media media = this.f8767r;
        String str = (String) concurrentHashMap.get(new Integer(media.getId()));
        if (str != null) {
            return str;
        }
        String m4414b = c2434g0.m4637n(this.f8768s, media).m4414b();
        c2434g0.f8814g.put(new Integer(media.getId()), m4414b);
        return m4414b;
    }
}
