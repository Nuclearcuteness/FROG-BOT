package p184V4;

import com.anilili.data.model.Media;
import java.util.Map;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p277g0.C7368u;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: V4.A1 */
/* loaded from: classes3.dex */
public final class C4901A1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f19615q;

    /* renamed from: r */
    public Integer f19616r;

    /* renamed from: s */
    public int f19617s;

    /* renamed from: t */
    public final /* synthetic */ C7368u f19618t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f19619u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4901A1(C7368u c7368u, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f19618t = c7368u;
        this.f19619u = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4901A1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C4901A1(this.f19618t, this.f19619u, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005c, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(600, r7) == r0) goto L25;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Media media;
        Integer num;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f19617s;
        C0900B c0900b = C0900B.f3255a;
        Map map = this.f19618t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            float f8 = AbstractC4925I1.f19757a;
            media = (Media) this.f19619u.getValue();
            if (media == null || media.getBannerImage() != null || map.containsKey(new Integer(media.getId()))) {
                return c0900b;
            }
            this.f19615q = media;
            this.f19617s = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                num = this.f19616r;
                map = (Map) this.f19615q;
                AbstractC4759u.m7881Y(obj);
                map.put(num, obj);
                return c0900b;
            }
            media = (Media) this.f19615q;
            AbstractC4759u.m7881Y(obj);
        }
        Integer num2 = new Integer(media.getId());
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f19615q = map;
        this.f19616r = num2;
        this.f19617s = 2;
        obj = c12221l1.m19446t(media, this);
        if (obj != enumC2975a) {
            num = num2;
            map.put(num, obj);
            return c0900b;
        }
        return enumC2975a;
    }
}
