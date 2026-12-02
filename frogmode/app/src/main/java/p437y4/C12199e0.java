package p437y4;

import com.anilili.data.model.EpisodesResult;
import com.anilili.data.model.Media;
import java.util.List;
import p041E6.C0900B;
import p091K4.C2382c4;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p304j$.util.concurrent.ConcurrentHashMap;
import p329l5.C9950n7;

/* renamed from: y4.e0 */
/* loaded from: classes3.dex */
public final class C12199e0 extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f51489q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51490r;

    /* renamed from: s */
    public final /* synthetic */ int f51491s;

    /* renamed from: t */
    public final /* synthetic */ Media f51492t;

    /* renamed from: u */
    public final /* synthetic */ List f51493u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f51494v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12199e0(C12221l1 c12221l1, int i8, Media media, List list, InterfaceC5042c interfaceC5042c, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51490r = c12221l1;
        this.f51491s = i8;
        this.f51492t = media;
        this.f51493u = list;
        this.f51494v = interfaceC5042c;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        List list = this.f51493u;
        InterfaceC5042c interfaceC5042c = this.f51494v;
        return new C12199e0(this.f51490r, this.f51491s, this.f51492t, list, interfaceC5042c, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51489q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            C2382c4 c2382c4 = this.f51490r.f51590c;
            InterfaceC5042c interfaceC5042c = this.f51494v;
            C9950n7 c9950n7 = interfaceC5042c != null ? new C9950n7(concurrentHashMap, 3, interfaceC5042c) : null;
            this.f51489q = 1;
            obj = C2382c4.m4526C(c2382c4, this.f51491s, this.f51492t, this.f51493u, false, c9950n7, this, 16);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        if (((EpisodesResult) obj).isEmpty()) {
            throw new IllegalStateException("Fast providers returned no episodes");
        }
        return obj;
    }
}
