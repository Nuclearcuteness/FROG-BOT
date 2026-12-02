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

/* renamed from: V4.q1 */
/* loaded from: classes3.dex */
public final class C5009q1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Object f20287q;

    /* renamed from: r */
    public Integer f20288r;

    /* renamed from: s */
    public int f20289s;

    /* renamed from: t */
    public final /* synthetic */ C7368u f20290t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f20291u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f20292v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5009q1(C7368u c7368u, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f20290t = c7368u;
        this.f20291u = interfaceC5122Z;
        this.f20292v = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5009q1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5009q1(this.f20290t, this.f20291u, this.f20292v, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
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
        int i8 = this.f20289s;
        C0900B c0900b = C0900B.f3255a;
        Map map = this.f20290t;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            float f8 = AbstractC4925I1.f19757a;
            media = (Media) this.f20291u.getValue();
            if (media == null || !((Boolean) this.f20292v.getValue()).booleanValue() || map.containsKey(new Integer(media.getId()))) {
                return c0900b;
            }
            this.f20287q = media;
            this.f20289s = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                num = this.f20288r;
                map = (Map) this.f20287q;
                AbstractC4759u.m7881Y(obj);
                map.put(num, obj);
                return c0900b;
            }
            media = (Media) this.f20287q;
            AbstractC4759u.m7881Y(obj);
        }
        Integer num2 = new Integer(media.getId());
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        int id = media.getId();
        this.f20287q = map;
        this.f20288r = num2;
        this.f20289s = 2;
        obj = c12221l1.m19417V(id, this);
        if (obj != enumC2975a) {
            num = num2;
            map.put(num, obj);
            return c0900b;
        }
        return enumC2975a;
    }
}
