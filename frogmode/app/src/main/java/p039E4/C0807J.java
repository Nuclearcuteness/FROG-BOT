package p039E4;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p446z4.EnumC12436d;

/* renamed from: E4.J */
/* loaded from: classes3.dex */
public final class C0807J extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10723a f2885q;

    /* renamed from: r */
    public EnumC12436d f2886r;

    /* renamed from: s */
    public Collection f2887s;

    /* renamed from: t */
    public Iterator f2888t;

    /* renamed from: u */
    public int f2889u;

    /* renamed from: v */
    public int f2890v;

    /* renamed from: w */
    public int f2891w;

    /* renamed from: x */
    public /* synthetic */ Object f2892x;

    /* renamed from: y */
    public final /* synthetic */ EnumC12436d f2893y;

    /* renamed from: z */
    public final /* synthetic */ List f2894z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0807J(EnumC12436d enumC12436d, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f2893y = enumC12436d;
        this.f2894z = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0807J) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C0807J c0807j = new C0807J(this.f2893y, this.f2894z, interfaceC2717d);
        c0807j.f2892x = obj;
        return c0807j;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|2|(1:(1:(15:6|7|8|9|10|(1:12)|13|(3:15|(1:17)(1:19)|18)|20|21|(4:23|(3:33|(3:36|(1:38)(1:40)|34)|41)|27|28)(4:42|(1:44)|46|47)|62|63|58|59)(2:50|51))(1:52))(1:60)|53|54|55|21|(0)(0)|62|63|58|59) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00fd, code lost:
    
        if (r0 == r2) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ff, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e3, code lost:
    
        r9 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x018c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0065, code lost:
    
        if (r12 == r2) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00aa A[Catch: all -> 0x00cb, TryCatch #0 {all -> 0x00cb, blocks: (B:10:0x0106, B:12:0x010a, B:13:0x0118, B:15:0x011e, B:18:0x0127, B:21:0x00a4, B:23:0x00aa, B:25:0x00c0, B:33:0x00cf, B:34:0x00d3, B:36:0x00d9, B:42:0x0149, B:44:0x0152, B:49:0x0102, B:8:0x0026, B:28:0x00e4), top: B:2:0x000c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0149 A[Catch: all -> 0x00cb, TryCatch #0 {all -> 0x00cb, blocks: (B:10:0x0106, B:12:0x010a, B:13:0x0118, B:15:0x011e, B:18:0x0127, B:21:0x00a4, B:23:0x00aa, B:25:0x00c0, B:33:0x00cf, B:34:0x00d3, B:36:0x00d9, B:42:0x0149, B:44:0x0152, B:49:0x0102, B:8:0x0026, B:28:0x00e4), top: B:2:0x000c, inners: #1 }] */
    /* JADX WARN: Type inference failed for: r9v13, types: [int] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00fd -> B:9:0x0100). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0102 -> B:10:0x0106). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC10723a interfaceC10723a;
        InterfaceC10723a interfaceC10723a2;
        InterfaceC7631D interfaceC7631D;
        EnumC12436d enumC12436d;
        List list;
        Set linkedHashSet;
        EnumC12436d enumC12436d2;
        InterfaceC7631D interfaceC7631D2;
        Iterator it;
        Object m7903z;
        boolean z8;
        boolean z9;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f2891w;
        C0900B c0900b = C0900B.f3255a;
        int i9 = 2;
        try {
        } catch (Throwable th) {
            th = th;
            interfaceC10723a2 = interfaceC10723a;
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC7631D = (InterfaceC7631D) this.f2892x;
            C10725c c10725c = C0812O.f2918f;
            this.f2892x = interfaceC7631D;
            this.f2885q = c10725c;
            enumC12436d = this.f2893y;
            this.f2886r = enumC12436d;
            list = this.f2894z;
            this.f2887s = list;
            this.f2891w = 1;
            Object m17199d = c10725c.m17199d(this);
            interfaceC10723a2 = c10725c;
        } else {
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r9 = this.f2890v;
                int i10 = this.f2889u;
                it = this.f2888t;
                linkedHashSet = (Set) this.f2887s;
                enumC12436d2 = this.f2886r;
                interfaceC10723a = this.f2885q;
                interfaceC7631D2 = (InterfaceC7631D) this.f2892x;
                try {
                    AbstractC4759u.m7881Y(obj);
                    z9 = r9;
                } catch (Throwable th2) {
                    m7903z = AbstractC4759u.m7903z(th2);
                    z8 = r9;
                }
                m7903z = c0900b;
                z8 = z9;
                if (!(m7903z instanceof C0913l)) {
                    linkedHashSet.add(new Integer(i10));
                }
                Throwable m1988a = C0914m.m1988a(m7903z);
                if (m1988a != null) {
                    C3057n0.f11008a.m5419t(enumC12436d2.f52431m + " saved sync retry failed id=" + i10 + " saved=" + (z8), m1988a);
                }
                i9 = 2;
                if (it.hasNext()) {
                    if (!linkedHashSet.isEmpty()) {
                        C0812O c0812o = C0812O.f2913a;
                        C0812O.m1845a(linkedHashSet);
                        C3057n0.f11008a.m5415e(enumC12436d2.f52431m + " saved sync retry delivered titles=" + linkedHashSet.size() + " outstanding=" + C0812O.f2930r.size());
                        c0812o.m1868q(true);
                    }
                    ((C10725c) interfaceC10723a).m17201f(null);
                    return c0900b;
                }
                i10 = ((Number) it.next()).intValue();
                Iterable iterable = (Iterable) C0812O.f2923k.getValue();
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        if (((C0854p0) it2.next()).f3045a == i10) {
                            break;
                        }
                    }
                }
                r9 = 0;
                C0812O c0812o2 = C0812O.f2913a;
                this.f2892x = interfaceC7631D2;
                this.f2885q = interfaceC10723a;
                this.f2886r = enumC12436d2;
                this.f2887s = linkedHashSet;
                this.f2888t = it;
                this.f2889u = i10;
                this.f2890v = r9;
                this.f2891w = i9;
                Object m1846b = C0812O.m1846b(enumC12436d2, i10, r9, this);
                z9 = r9;
                th = th;
                interfaceC10723a2 = interfaceC10723a;
                ((C10725c) interfaceC10723a2).m17201f(null);
                throw th;
            }
            list = (List) this.f2887s;
            enumC12436d = this.f2886r;
            InterfaceC10723a interfaceC10723a3 = this.f2885q;
            interfaceC7631D = (InterfaceC7631D) this.f2892x;
            AbstractC4759u.m7881Y(obj);
            interfaceC10723a2 = interfaceC10723a3;
        }
        C3057n0.f11008a.m5415e(enumC12436d.f52431m + " saved sync retry starting titles=" + list.size() + " outstanding=" + C0812O.f2930r.size());
        linkedHashSet = new LinkedHashSet();
        enumC12436d2 = enumC12436d;
        interfaceC10723a = interfaceC10723a2;
        interfaceC7631D2 = interfaceC7631D;
        it = list.iterator();
        if (it.hasNext()) {
        }
        th = th;
        interfaceC10723a2 = interfaceC10723a;
        ((C10725c) interfaceC10723a2).m17201f(null);
        throw th;
    }
}
