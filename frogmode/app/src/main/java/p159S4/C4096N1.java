package p159S4;

import com.anilili.data.model.EpisodeItem;
import java.util.Iterator;
import java.util.List;
import p017C.C0396I;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p141Q4.C3699w;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p420w4.C11826u;

/* renamed from: S4.N1 */
/* loaded from: classes3.dex */
public final class C4096N1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f15017q;

    /* renamed from: r */
    public int f15018r;

    /* renamed from: s */
    public /* synthetic */ Object f15019s;

    /* renamed from: t */
    public final /* synthetic */ String f15020t;

    /* renamed from: u */
    public final /* synthetic */ C0396I f15021u;

    /* renamed from: v */
    public final /* synthetic */ int f15022v;

    /* renamed from: w */
    public final /* synthetic */ List f15023w;

    /* renamed from: x */
    public final /* synthetic */ List f15024x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f15025y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4096N1(String str, C0396I c0396i, int i8, List list, List list2, InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f15020t = str;
        this.f15021u = c0396i;
        this.f15022v = i8;
        this.f15023w = list;
        this.f15024x = list2;
        this.f15025y = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C4096N1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C4096N1 c4096n1 = new C4096N1(this.f15020t, this.f15021u, this.f15022v, this.f15023w, this.f15024x, this.f15025y, interfaceC2717d);
        c4096n1.f15019s = obj;
        return c4096n1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r2).mo3548O(r11, r10) == r1) goto L29;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        int i8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f15018r;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f15025y;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f15019s;
            int i10 = -1;
            String str = this.f15020t;
            if (str != null) {
                Iterator it = this.f15024x.iterator();
                int i11 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (AbstractC5444k.m9023c(((EpisodeItem) it.next()).getPipeId(), str)) {
                        i10 = i11;
                        break;
                    }
                    i11++;
                }
            }
            if (i10 >= 0) {
                float f8 = AbstractC4107R1.f15105a;
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    int i12 = this.f15022v + i10;
                    this.f15019s = interfaceC7631D;
                    this.f15017q = i10;
                    this.f15018r = 1;
                    if (C0396I.m958j(i12, this.f15021u, this) != enumC2975a) {
                        i8 = i10;
                    }
                    return enumC2975a;
                }
            }
            return c0900b;
        }
        if (i9 != 1) {
            if (i9 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i8 = this.f15017q;
            AbstractC4759u.m7881Y(obj);
            C3699w c3699w = (C3699w) AbstractC1147p.m2302N0(i8, this.f15023w);
            if (c3699w != null) {
                if (!c3699w.m6868a()) {
                    c3699w = null;
                }
                if (c3699w != null) {
                    try {
                        c3699w.f13422a.m16366b();
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                    }
                    float f9 = AbstractC4107R1.f15105a;
                    interfaceC5122Z.setValue(Boolean.TRUE);
                }
            }
            return c0900b;
        }
        i8 = this.f15017q;
        interfaceC7631D = (InterfaceC7631D) this.f15019s;
        AbstractC4759u.m7881Y(obj);
        C11826u c11826u = new C11826u(4);
        this.f15019s = interfaceC7631D;
        this.f15017q = i8;
        this.f15018r = 2;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        AbstractC5444k.m9025e(interfaceC2723j);
    }
}
