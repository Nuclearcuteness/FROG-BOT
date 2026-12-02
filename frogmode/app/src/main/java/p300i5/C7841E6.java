package p300i5;

import com.anilili.data.model.Category;
import com.anilili.data.model.EpisodesResult;
import p041E6.C0900B;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.C7643J;
import p293h7.InterfaceC7631D;
import p366p7.C10647a;
import p366p7.C10649c;
import p437y4.C12263z1;
import p437y4.EnumC12257x1;

/* renamed from: i5.E6 */
/* loaded from: classes3.dex */
public final class C7841E6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32195q;

    /* renamed from: r */
    public final /* synthetic */ String f32196r;

    /* renamed from: s */
    public final /* synthetic */ C7643J f32197s;

    /* renamed from: t */
    public final /* synthetic */ C7643J f32198t;

    /* renamed from: u */
    public final /* synthetic */ Category f32199u;

    /* renamed from: v */
    public final /* synthetic */ Double f32200v;

    /* renamed from: w */
    public final /* synthetic */ boolean f32201w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7841E6(String str, C7643J c7643j, C7643J c7643j2, Category category, Double d8, boolean z8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32196r = str;
        this.f32197s = c7643j;
        this.f32198t = c7643j2;
        this.f32199u = category;
        this.f32200v = d8;
        this.f32201w = z8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7841E6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C7841E6(this.f32196r, this.f32197s, this.f32198t, this.f32199u, this.f32200v, this.f32201w, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r13 == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0083, code lost:
    
        if (r13 == r0) goto L22;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32195q;
        if (i8 != 0) {
            if (i8 == 1) {
                AbstractC4759u.m7881Y(obj);
                return new C8183o2((C0914m) obj, (EpisodesResult) null, 6);
            }
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return (C8183o2) obj;
        }
        AbstractC4759u.m7881Y(obj);
        C12263z1 c12263z1 = C12263z1.f51811a;
        EnumC12257x1 m19482j = C12263z1.m19482j(this.f32196r);
        EnumC12257x1 enumC12257x1 = EnumC12257x1.f51790n;
        C7643J c7643j = this.f32197s;
        if (m19482j != enumC12257x1) {
            this.f32195q = 1;
            obj = c7643j.m13329C(this);
        } else {
            InterfaceC2723j interfaceC2723j = this.f11112n;
            AbstractC5444k.m9025e(interfaceC2723j);
            C10649c c10649c = new C10649c(interfaceC2723j);
            c10649c.m17141f(c7643j.m13337S(), new C7821C6(2, null));
            c10649c.m17141f(this.f32198t.m13337S(), new C7831D6(this.f32196r, this.f32199u, this.f32200v, this.f32201w, c7643j, null));
            this.f32195q = 2;
            obj = C10649c.f45384r.get(c10649c) instanceof C10647a ? c10649c.m17138b(this) : c10649c.m17139d(this);
        }
        return enumC2975a;
    }
}
