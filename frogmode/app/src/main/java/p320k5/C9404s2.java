package p320k5;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1149r;
import p059G6.C1325c;
import p059G6.C1326d;
import p091K4.C2339Z2;
import p091K4.C2591r3;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p293h7.InterfaceC7692l0;
import p313j7.C8947e;
import p313j7.InterfaceC8951i;
import p313j7.InterfaceC8962t;

/* renamed from: k5.s2 */
/* loaded from: classes3.dex */
public final class C9404s2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public int f39709A;

    /* renamed from: B */
    public /* synthetic */ Object f39710B;

    /* renamed from: C */
    public final /* synthetic */ int f39711C;

    /* renamed from: D */
    public final /* synthetic */ String f39712D;

    /* renamed from: E */
    public final /* synthetic */ String f39713E;

    /* renamed from: F */
    public final /* synthetic */ Context f39714F;

    /* renamed from: G */
    public final /* synthetic */ C9330k2 f39715G;

    /* renamed from: H */
    public final /* synthetic */ String f39716H;

    /* renamed from: I */
    public final /* synthetic */ String f39717I;

    /* renamed from: q */
    public Object f39718q;

    /* renamed from: r */
    public String f39719r;

    /* renamed from: s */
    public Context f39720s;

    /* renamed from: t */
    public C9330k2 f39721t;

    /* renamed from: u */
    public String f39722u;

    /* renamed from: v */
    public String f39723v;

    /* renamed from: w */
    public C1326d f39724w;

    /* renamed from: x */
    public C1326d f39725x;

    /* renamed from: y */
    public int f39726y;

    /* renamed from: z */
    public int f39727z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9404s2(int i8, String str, String str2, Context context, C9330k2 c9330k2, String str3, String str4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39711C = i8;
        this.f39712D = str;
        this.f39713E = str2;
        this.f39714F = context;
        this.f39715G = c9330k2;
        this.f39716H = str3;
        this.f39717I = str4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9404s2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C9404s2 c9404s2 = new C9404s2(this.f39711C, this.f39712D, this.f39713E, this.f39714F, this.f39715G, this.f39716H, this.f39717I, interfaceC2717d);
        c9404s2.f39710B = obj;
        return c9404s2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x017f, code lost:
    
        if (r7 == r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0163 A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:7:0x001b, B:9:0x0182, B:21:0x0163, B:51:0x015b), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01a2  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x017f -> B:9:0x0182). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        String str;
        C9330k2 c9330k2;
        String str2;
        Object m13216H;
        C1326d c1326d;
        String str3;
        String str4;
        Context context;
        InterfaceC7631D interfaceC7631D;
        int i8;
        C1326d c1326d2;
        int size;
        int i9;
        InterfaceC8962t interfaceC8962t;
        List list;
        InterfaceC8962t interfaceC8962t2;
        List list2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i10 = this.f39709A;
        CancellationException cancellationException = null;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        CancellationException cancellationException2 = null;
        try {
            if (i10 == 0) {
                AbstractC4759u.m7881Y(obj);
                InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f39710B;
                C1326d m7859A = AbstractC4759u.m7859A();
                C9235a7 c9235a7 = C9235a7.f38924a;
                this.f39710B = interfaceC7631D2;
                str = this.f39712D;
                this.f39718q = str;
                String str5 = this.f39713E;
                this.f39719r = str5;
                Context context2 = this.f39714F;
                this.f39720s = context2;
                c9330k2 = this.f39715G;
                this.f39721t = c9330k2;
                str2 = this.f39716H;
                this.f39722u = str2;
                String str6 = this.f39717I;
                this.f39723v = str6;
                this.f39724w = m7859A;
                this.f39725x = m7859A;
                int i11 = this.f39711C;
                this.f39726y = i11;
                this.f39709A = 1;
                m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9216Y6(2, null), this);
                if (m13216H != enumC2975a) {
                    c1326d = m7859A;
                    str3 = str6;
                    str4 = str5;
                    context = context2;
                    interfaceC7631D = interfaceC7631D2;
                    i8 = i11;
                    c1326d2 = c1326d;
                }
                return enumC2975a;
            }
            if (i10 == 1) {
                int i12 = this.f39726y;
                C1326d c1326d3 = this.f39725x;
                C1326d c1326d4 = this.f39724w;
                String str7 = this.f39723v;
                str2 = this.f39722u;
                c9330k2 = this.f39721t;
                Context context3 = this.f39720s;
                String str8 = this.f39719r;
                str = (String) this.f39718q;
                InterfaceC7631D interfaceC7631D3 = (InterfaceC7631D) this.f39710B;
                AbstractC4759u.m7881Y(obj);
                c1326d = c1326d4;
                str3 = str7;
                str4 = str8;
                m13216H = obj;
                context = context3;
                interfaceC7631D = interfaceC7631D3;
                i8 = i12;
                c1326d2 = c1326d3;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i9 = this.f39727z;
                size = this.f39726y;
                List list3 = (List) this.f39718q;
                InterfaceC8962t interfaceC8962t3 = (InterfaceC8951i) this.f39710B;
                AbstractC4759u.m7881Y(obj);
                Object mo14930d = obj;
                list2 = list3;
                interfaceC8962t2 = interfaceC8962t3;
                C9321j3 c9321j3 = (C9321j3) mo14930d;
                if (c9321j3 != null) {
                    return c9321j3;
                }
                i9++;
                list = list2;
                interfaceC8962t = interfaceC8962t2;
                if (i9 < size) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC7692l0) it.next()).mo13203c(null);
                    }
                    interfaceC8962t.mo14929c(null);
                    return null;
                }
                this.f39710B = interfaceC8962t;
                this.f39718q = list;
                this.f39719r = null;
                this.f39720s = null;
                this.f39721t = null;
                this.f39722u = null;
                this.f39723v = null;
                this.f39724w = null;
                this.f39725x = null;
                this.f39726y = size;
                this.f39727z = i9;
                this.f39709A = 2;
                mo14930d = interfaceC8962t.mo14930d(this);
                list2 = list;
                interfaceC8962t2 = interfaceC8962t;
            }
            String str9 = str2;
            String str10 = str;
            C9330k2 c9330k22 = c9330k2;
            Iterator it2 = ((Iterable) m13216H).iterator();
            while (it2.hasNext()) {
                String str11 = str4;
                String str12 = str10;
                C2591r3 c2591r3 = new C2591r3((C9167T2) it2.next(), str12, str11, z11 ? 1 : 0, 7);
                str4 = str11;
                c1326d2.add(c2591r3);
                str10 = str12;
            }
            String str13 = str10;
            InterfaceC7631D interfaceC7631D4 = interfaceC7631D;
            int i13 = i8;
            c1326d2.add(new C2339Z2(context, c9330k22, i8, str9, (InterfaceC2717d) null));
            c1326d2.add(new C2339Z2(i13, (InterfaceC2717d) null, str3, str4, str13));
            c1326d2.add(new C9386q2(str13, str4, i13, z10 ? 1 : 0, 0));
            String str14 = str4;
            c1326d2.add(new C9386q2(str14, str13, i13, z9 ? 1 : 0, 1));
            if (i13 > 0) {
                c1326d2.add(new C9395r2(c9330k22, i13, str9, (InterfaceC2717d) null));
            }
            if (i13 > 0) {
                c1326d2.add(new C9386q2(str13, str14, i13, z8 ? 1 : 0, 2));
            }
            C1326d m7898t = AbstractC4759u.m7898t(c1326d);
            C8947e m6384a = AbstractC3488b.m6384a(m7898t.mo2246a(), 6, null);
            ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m7898t, 10));
            ListIterator listIterator = m7898t.listIterator(0);
            while (true) {
                C1325c c1325c = (C1325c) listIterator;
                if (!c1325c.hasNext()) {
                    break;
                }
                arrayList.add(AbstractC7635F.m13243x(interfaceC7631D4, null, null, new C9377p2(m6384a, (InterfaceC5042c) c1325c.next(), null), 3));
            }
            size = arrayList.size();
            i9 = 0;
            list = arrayList;
            interfaceC8962t = m6384a;
            if (i9 < size) {
            }
        } finally {
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                ((InterfaceC7692l0) it3.next()).mo13203c(null);
            }
            interfaceC8962t2.mo14929c(null);
        }
    }
}
