package p273f5;

import java.util.ArrayList;
import java.util.List;
import p041E6.C0900B;
import p041E6.C0913l;
import p050F6.AbstractC1149r;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5146l0;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7049p;
import p333m0.AbstractC10102f;
import p437y4.C12173T1;
import p437y4.C12221l1;

/* renamed from: f5.f */
/* loaded from: classes3.dex */
public final class C7257f extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public String f29502q;

    /* renamed from: r */
    public int f29503r;

    /* renamed from: s */
    public /* synthetic */ Object f29504s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f29505t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7257f(InterfaceC5122Z interfaceC5122Z, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29505t = interfaceC5122Z;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7257f) mo4m((InterfaceC2717d) obj2, (C5146l0) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7257f c7257f = new C7257f(this.f29505t, interfaceC2717d);
        c7257f.f29504s = obj;
        return c7257f;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(1:(1:(11:5|6|7|8|9|(1:11)|12|(2:15|13)|16|17|18)(2:23|24))(1:25))(2:37|(2:39|40)(1:41))|26|27|(3:29|(9:32|8|9|(0)|12|(1:13)|16|17|18)|31)(2:33|34)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0079, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        r0 = r10;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x005c, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(150, r9) == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2 A[LOOP:0: B:13:0x009c->B:15:0x00a2, LOOP_END] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5146l0 c5146l0;
        String obj2;
        C5146l0 c5146l02;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29503r;
        C0900B c0900b = C0900B.f3255a;
        Object obj3 = C1157z.f3959m;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            c5146l0 = (C5146l0) this.f29504s;
            obj2 = AbstractC7049p.m12333E1((String) this.f29505t.getValue()).toString();
            if (obj2.length() == 0) {
                c5146l0.setValue(obj3);
                return c0900b;
            }
            this.f29504s = c5146l0;
            this.f29502q = obj2;
            this.f29503r = 1;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5146l02 = (C5146l0) this.f29504s;
                try {
                    AbstractC4759u.m7881Y(obj);
                    m7903z = (List) obj;
                } catch (Throwable th) {
                    Throwable th2 = th;
                    m7903z = AbstractC4759u.m7903z(th2);
                    if (!(m7903z instanceof C0913l)) {
                    }
                    C1157z<C12173T1> c1157z = (Iterable) obj3;
                    ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(c1157z, 10));
                    while (r1.hasNext()) {
                    }
                    c5146l02.setValue(arrayList);
                    return c0900b;
                }
                if (!(m7903z instanceof C0913l)) {
                    obj3 = m7903z;
                }
                C1157z<C12173T1> c1157z2 = (Iterable) obj3;
                ArrayList arrayList2 = new ArrayList(AbstractC1149r.m2354q0(c1157z2, 10));
                for (C12173T1 c12173t1 : c1157z2) {
                    arrayList2.add(new C7272k(c12173t1.f51360b, c12173t1.f51359a, null));
                }
                c5146l02.setValue(arrayList2);
                return c0900b;
            }
            obj2 = this.f29502q;
            C5146l0 c5146l03 = (C5146l0) this.f29504s;
            AbstractC4759u.m7881Y(obj);
            c5146l0 = c5146l03;
        }
        C12221l1 c12221l1 = AbstractC10102f.f43269a;
        if (c12221l1 == null) {
            AbstractC5444k.m9032l("repository");
            throw null;
        }
        this.f29504s = c5146l0;
        this.f29502q = null;
        this.f29503r = 2;
        Object m19427d0 = c12221l1.m19427d0(obj2, this);
        if (m19427d0 != enumC2975a) {
            c5146l02 = c5146l0;
            obj = m19427d0;
            m7903z = (List) obj;
            if (!(m7903z instanceof C0913l)) {
            }
            C1157z<C12173T1> c1157z22 = (Iterable) obj3;
            ArrayList arrayList22 = new ArrayList(AbstractC1149r.m2354q0(c1157z22, 10));
            while (r1.hasNext()) {
            }
            c5146l02.setValue(arrayList22);
            return c0900b;
        }
        return enumC2975a;
    }
}
