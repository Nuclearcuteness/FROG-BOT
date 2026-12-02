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

/* renamed from: y4.U */
/* loaded from: classes3.dex */
public final class C12174U extends AbstractC3103i implements InterfaceC5042c {

    /* renamed from: q */
    public int f51361q;

    /* renamed from: r */
    public final /* synthetic */ C12221l1 f51362r;

    /* renamed from: s */
    public final /* synthetic */ int f51363s;

    /* renamed from: t */
    public final /* synthetic */ Media f51364t;

    /* renamed from: u */
    public final /* synthetic */ List f51365u;

    /* renamed from: v */
    public final /* synthetic */ boolean f51366v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12174U(C12221l1 c12221l1, int i8, Media media, List list, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(1, interfaceC2717d);
        this.f51362r = c12221l1;
        this.f51363s = i8;
        this.f51364t = media;
        this.f51365u = list;
        this.f51366v = z8;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        List list = this.f51365u;
        boolean z8 = this.f51366v;
        return new C12174U(this.f51362r, this.f51363s, this.f51364t, list, z8, (InterfaceC2717d) obj).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51361q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C2382c4 c2382c4 = this.f51362r.f51590c;
            this.f51361q = 1;
            obj = C2382c4.m4526C(c2382c4, this.f51363s, this.f51364t, this.f51365u, this.f51366v, null, this, 40);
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
            throw new IllegalStateException("Anivexa returned no episode providers");
        }
        return obj;
    }
}
