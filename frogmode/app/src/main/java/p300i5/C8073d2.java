package p300i5;

import com.anilili.data.model.EpisodeItem;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p017C.C0396I;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p093K6.InterfaceC2723j;
import p100L4.EnumC2938t;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3934p1;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p244c1.AbstractC6463r;
import p293h7.InterfaceC7631D;
import p342n0.C10257p;
import p420w4.C11826u;

/* renamed from: i5.d2 */
/* loaded from: classes3.dex */
public final class C8073d2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f34112A;

    /* renamed from: B */
    public final /* synthetic */ C10257p f34113B;

    /* renamed from: q */
    public int f34114q;

    /* renamed from: r */
    public /* synthetic */ Object f34115r;

    /* renamed from: s */
    public final /* synthetic */ List f34116s;

    /* renamed from: t */
    public final /* synthetic */ int f34117t;

    /* renamed from: u */
    public final /* synthetic */ List f34118u;

    /* renamed from: v */
    public final /* synthetic */ C0396I f34119v;

    /* renamed from: w */
    public final /* synthetic */ Map f34120w;

    /* renamed from: x */
    public final /* synthetic */ int f34121x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f34122y;

    /* renamed from: z */
    public final /* synthetic */ C10257p f34123z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8073d2(List list, int i8, List list2, C0396I c0396i, Map map, int i9, InterfaceC5122Z interfaceC5122Z, C10257p c10257p, InterfaceC5122Z interfaceC5122Z2, C10257p c10257p2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f34116s = list;
        this.f34117t = i8;
        this.f34118u = list2;
        this.f34119v = c0396i;
        this.f34120w = map;
        this.f34121x = i9;
        this.f34122y = interfaceC5122Z;
        this.f34123z = c10257p;
        this.f34112A = interfaceC5122Z2;
        this.f34113B = c10257p2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8073d2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8073d2 c8073d2 = new C8073d2(this.f34116s, this.f34117t, this.f34118u, this.f34119v, this.f34120w, this.f34121x, this.f34122y, this.f34123z, this.f34112A, this.f34113B, interfaceC2717d);
        c8073d2.f34115r = obj;
        return c8073d2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00df, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r2).mo3548O(r14, r13) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e1, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bd, code lost:
    
        if (p188W.AbstractC5157r.m8557L(r2).mo3548O(r14, r13) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a5, code lost:
    
        if (p017C.C0396I.m958j(r9 + r10, r13.f34119v, r13) == r0) goto L48;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f34114q;
        InterfaceC2723j interfaceC2723j = this.f11112n;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f34115r;
            List list = this.f34116s;
            int i9 = this.f34117t;
            C3934p1 c3934p1 = (C3934p1) AbstractC1147p.m2302N0(i9, list);
            List list2 = c3934p1 != null ? c3934p1.f14394b : this.f34118u;
            Iterator it = list2.iterator();
            int i10 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i10 = -1;
                    break;
                }
                Integer num = (Integer) this.f34120w.get(((EpisodeItem) it.next()).getPipeId());
                if (num != null && num.intValue() == this.f34121x) {
                    break;
                }
                i10++;
            }
            if (i10 >= 0) {
                int size = list.size();
                int size2 = list2.size();
                EnumC2938t enumC2938t = (EnumC2938t) this.f34122y.getValue();
                int i11 = size > 1 ? i9 + 1 : 0;
                if (AbstractC6463r.m11172F(size2, enumC2938t)) {
                    i10 /= 5;
                }
                this.f34115r = interfaceC7631D;
                this.f34114q = 1;
            }
        } else if (i8 == 1) {
            interfaceC7631D = (InterfaceC7631D) this.f34115r;
            AbstractC4759u.m7881Y(obj);
        } else {
            if (i8 != 2) {
                if (i8 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
                if (!((Boolean) this.f34112A.getValue()).booleanValue()) {
                    try {
                        this.f34113B.m16366b();
                    } catch (Throwable th) {
                        AbstractC4759u.m7903z(th);
                    }
                }
                return C0900B.f3255a;
            }
            interfaceC7631D = (InterfaceC7631D) this.f34115r;
            AbstractC4759u.m7881Y(obj);
            try {
                this.f34123z.m16366b();
            } catch (Throwable th2) {
                AbstractC4759u.m7903z(th2);
            }
            C11826u c11826u = new C11826u(4);
            this.f34115r = interfaceC7631D;
            this.f34114q = 3;
            AbstractC5444k.m9025e(interfaceC2723j);
        }
        C11826u c11826u2 = new C11826u(4);
        this.f34115r = interfaceC7631D;
        this.f34114q = 2;
        AbstractC5444k.m9025e(interfaceC2723j);
    }
}
