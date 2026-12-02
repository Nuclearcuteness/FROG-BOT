package p125O4;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import p005A4.C0163k;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3097c;
import p111M6.AbstractC3103i;
import p117N4.C3173d;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.AbstractC5147m;
import p195W6.AbstractC5444k;
import p259d7.AbstractC6904o;
import p259d7.C6911v;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.C7047n;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;

/* renamed from: O4.Z0 */
/* loaded from: classes3.dex */
public final class C3350Z0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public int f12052A;

    /* renamed from: B */
    public /* synthetic */ Object f12053B;

    /* renamed from: C */
    public final /* synthetic */ String f12054C;

    /* renamed from: D */
    public final /* synthetic */ Context f12055D;

    /* renamed from: E */
    public final /* synthetic */ C3389h0 f12056E;

    /* renamed from: F */
    public final /* synthetic */ C3374e0 f12057F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC3294L f12058G;

    /* renamed from: H */
    public final /* synthetic */ String f12059H;

    /* renamed from: q */
    public String f12060q;

    /* renamed from: r */
    public Set f12061r;

    /* renamed from: s */
    public Object f12062s;

    /* renamed from: t */
    public Object f12063t;

    /* renamed from: u */
    public Object f12064u;

    /* renamed from: v */
    public Object f12065v;

    /* renamed from: w */
    public Object f12066w;

    /* renamed from: x */
    public Object f12067x;

    /* renamed from: y */
    public C3456v1 f12068y;

    /* renamed from: z */
    public File f12069z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3350Z0(String str, Context context, C3389h0 c3389h0, C3374e0 c3374e0, InterfaceC3294L interfaceC3294L, String str2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12054C = str;
        this.f12055D = context;
        this.f12056E = c3389h0;
        this.f12057F = c3374e0;
        this.f12058G = interfaceC3294L;
        this.f12059H = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m5941s(Set set, Context context, InterfaceC3294L interfaceC3294L, String str, String str2, File file, String str3, String str4, String str5, String str6, AbstractC3097c abstractC3097c) {
        C3346Y0 c3346y0;
        int i8;
        String str7;
        String str8;
        String str9 = str4;
        if (abstractC3097c instanceof C3346Y0) {
            c3346y0 = (C3346Y0) abstractC3097c;
            int i9 = c3346y0.f12043t;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                c3346y0.f12043t = i9 - Integer.MIN_VALUE;
                Object obj = c3346y0.f12042s;
                EnumC2975a enumC2975a = EnumC2975a.f10724m;
                i8 = c3346y0.f12043t;
                if (i8 != 0) {
                    AbstractC4759u.m7881Y(obj);
                    C6911v m12210w0 = AbstractC6904o.m12210w0(AbstractC6904o.m12207t0(new Integer(0), new C3173d(12)), new C0163k(10, str3, str2));
                    Iterator it = m12210w0.f27721a.iterator();
                    while (it.hasNext()) {
                        String str10 = (String) m12210w0.f27722b.mo350c(it.next());
                        if (!set.contains(str10)) {
                            set.add(str10);
                            C3355a1 c3355a1 = C3355a1.f12085a;
                            String m8428G = AbstractC5147m.m8428G(str10, ".", str9);
                            String m5971a = C3355a1.m5971a(str9);
                            c3346y0.f12039p = str9;
                            str7 = str5;
                            c3346y0.f12040q = str7;
                            str8 = str6;
                            c3346y0.f12041r = str8;
                            c3346y0.f12043t = 1;
                            obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C3318R0(context, file, interfaceC3294L, str, m8428G, m5971a, null), c3346y0);
                            if (obj == enumC2975a) {
                                return enumC2975a;
                            }
                        }
                    }
                    throw new NoSuchElementException("Sequence contains no element matching the predicate.");
                }
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str8 = c3346y0.f12041r;
                String str11 = c3346y0.f12040q;
                String str12 = c3346y0.f12039p;
                AbstractC4759u.m7881Y(obj);
                str7 = str11;
                str9 = str12;
                String uri = ((C3469y2) obj).f12567a.toString();
                AbstractC5444k.m9027g(uri, "toString(...)");
                return new C3410l1(uri, str7, str8, C3355a1.m5971a(str9));
            }
        }
        c3346y0 = new C3346Y0(abstractC3097c);
        Object obj2 = c3346y0.f12042s;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        i8 = c3346y0.f12043t;
        if (i8 != 0) {
        }
        String uri2 = ((C3469y2) obj2).f12567a.toString();
        AbstractC5444k.m9027g(uri2, "toString(...)");
        return new C3410l1(uri2, str7, str8, C3355a1.m5971a(str9));
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3350Z0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C3350Z0 c3350z0 = new C3350Z0(this.f12054C, this.f12055D, this.f12056E, this.f12057F, this.f12058G, this.f12059H, interfaceC2717d);
        c3350z0.f12053B = obj;
        return c3350z0;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:25|26|27|28|29|30|31|32|33|34|35|36|(1:39)(13:38|10|11|12|13|(0)|16|(0)|19|(0)|22|23|(2:52|53)(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:93|(1:94)|95|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|(13:117|78|79|80|81|(0)(0)|84|(0)|87|(0)|90|91|(8:137|(2:140|138)|141|142|(3:144|(3:146|147|148)(1:150)|149)|151|152|(7:154|62|(1:63)|72|73|23|(0)(0)))(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:93|94|95|97|98|99|100|101|102|103|104|105|106|107|108|109|110|111|112|113|(13:117|78|79|80|81|(0)(0)|84|(0)|87|(0)|90|91|(8:137|(2:140|138)|141|142|(3:144|(3:146|147|148)(1:150)|149)|151|152|(7:154|62|(1:63)|72|73|23|(0)(0)))(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01b0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01b1, code lost:
    
        r6 = r34;
        r10 = r3;
        r9 = r4;
        r3 = r5;
        r7 = r16;
        r8 = r17;
        r17 = r1;
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01bf, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01c0, code lost:
    
        r16 = r3;
        r17 = r4;
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x01c5, code lost:
    
        r3 = r9;
        r4 = r10;
        r34 = r12;
        r12 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x01cf, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01d0, code lost:
    
        r24 = r1;
        r16 = r3;
        r17 = r4;
        r1 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x01cb, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x01cc, code lost:
    
        r24 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01d8, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x01d9, code lost:
    
        r24 = r1;
        r16 = r3;
        r17 = r4;
        r1 = r6;
        r21 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x039e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x03b6, code lost:
    
        r7 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x03a0, code lost:
    
        r9 = r2;
        r8 = r3;
        r3 = r4;
        r4 = r12;
        r10 = r15;
        r15 = r18;
        r2 = r19;
        r12 = r1;
        r1 = r6;
        r6 = r14;
        r14 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x03ae, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x03af, code lost:
    
        r1 = r34;
        r18 = r6;
        r19 = r7;
        r6 = r8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x013a  */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v19, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v38, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v28, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x0193 -> B:73:0x01a0). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:115:0x01ee -> B:75:0x01a2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0385 -> B:10:0x0392). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x03c5 -> B:12:0x0394). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        LinkedHashSet linkedHashSet;
        ArrayList arrayList;
        String str;
        Iterator it;
        InterfaceC7631D interfaceC7631D;
        String str2;
        InterfaceC3294L interfaceC3294L;
        InterfaceC3294L interfaceC3294L2;
        Context context;
        C0911j c0911j;
        String str3;
        InterfaceC3294L interfaceC3294L3;
        InterfaceC7631D interfaceC7631D2;
        Throwable th;
        Object m7903z;
        String str4;
        InterfaceC3294L interfaceC3294L4;
        ArrayList arrayList2;
        Set m2337w1;
        Object obj2;
        Object m13216H;
        Set set;
        String str5;
        InterfaceC7631D interfaceC7631D3;
        Iterator it2;
        ArrayList arrayList3;
        LinkedHashSet linkedHashSet2;
        Object m5941s;
        LinkedHashSet linkedHashSet3;
        ArrayList arrayList4;
        Object obj3;
        Throwable m1988a;
        String str6;
        C3410l1 c3410l1;
        Iterator it3;
        Object obj4;
        List list;
        Set set2;
        String str7;
        InterfaceC7631D interfaceC7631D4;
        Context context2;
        InterfaceC3294L interfaceC3294L5;
        String str8;
        ArrayList arrayList5;
        EnumC2975a enumC2975a;
        String str9;
        Throwable th2;
        Object m7903z2;
        Set set3;
        InterfaceC7631D interfaceC7631D5;
        C3456v1 c3456v1;
        File file;
        Object m5941s2;
        ArrayList arrayList6;
        Object obj5;
        Throwable m1988a2;
        C3410l1 c3410l12;
        C3350Z0 c3350z0 = this;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        int i8 = c3350z0.f12052A;
        Context context3 = c3350z0.f12055D;
        String str10 = c3350z0.f12059H;
        InterfaceC3294L interfaceC3294L6 = c3350z0.f12058G;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D6 = (InterfaceC7631D) c3350z0.f12053B;
            String str11 = c3350z0.f12054C;
            String m12330B1 = AbstractC7049p.m12330B1('.', str11, str11);
            linkedHashSet = new LinkedHashSet();
            C3467y0 c3467y0 = C3467y0.f12539a;
            C3389h0 c3389h0 = c3350z0.f12056E;
            AbstractC5444k.m9028h(c3389h0, "metadata");
            c3467y0.m6273p(context3);
            File m6252A = C3467y0.m6252A();
            List<C3414m0> list2 = c3389h0.f12246o;
            ArrayList arrayList7 = new ArrayList();
            for (C3414m0 c3414m0 : list2) {
                String str12 = c3414m0.f12325d;
                if (str12 != null) {
                    File file2 = new File(m6252A, str12);
                    if (!file2.isFile()) {
                        file2 = null;
                    }
                    if (file2 != null) {
                        c0911j = new C0911j(c3414m0, file2);
                        if (c0911j == null) {
                            arrayList7.add(c0911j);
                        }
                    }
                }
                c0911j = null;
                if (c0911j == null) {
                }
            }
            arrayList = new ArrayList();
            str = m12330B1;
            it = arrayList7.iterator();
            interfaceC7631D = interfaceC7631D6;
            str2 = str10;
            interfaceC3294L = interfaceC3294L6;
            interfaceC3294L2 = interfaceC3294L;
            context = context3;
            if (!it.hasNext()) {
            }
            return enumC2975a2;
        }
        if (i8 == 1) {
            C3414m0 c3414m02 = (C3414m0) c3350z0.f12067x;
            Iterator it4 = (Iterator) c3350z0.f12066w;
            ?? r8 = (Collection) c3350z0.f12065v;
            String str13 = (String) c3350z0.f12064u;
            InterfaceC3294L interfaceC3294L7 = (InterfaceC3294L) c3350z0.f12063t;
            Context context4 = (Context) c3350z0.f12062s;
            Set set4 = c3350z0.f12061r;
            String str14 = c3350z0.f12060q;
            InterfaceC7631D interfaceC7631D7 = (InterfaceC7631D) c3350z0.f12053B;
            try {
                AbstractC4759u.m7881Y(obj);
                m5941s = obj;
                str3 = str10;
                interfaceC3294L3 = interfaceC3294L6;
                interfaceC7631D2 = interfaceC7631D7;
                r8 = r8;
                set4 = set4;
            } catch (Throwable th3) {
                th = th3;
                str3 = str10;
                interfaceC3294L3 = interfaceC3294L6;
                interfaceC7631D2 = interfaceC7631D7;
                m7903z = AbstractC4759u.m7903z(th);
                arrayList4 = r8;
                linkedHashSet3 = set4;
                InterfaceC3294L interfaceC3294L8 = interfaceC3294L7;
                str2 = str13;
                interfaceC3294L2 = interfaceC3294L8;
                obj3 = m7903z;
                String str15 = str14;
                it = it4;
                arrayList = arrayList4;
                interfaceC7631D = interfaceC7631D2;
                context = context4;
                m1988a = C0914m.m1988a(obj3);
                if (m1988a != null) {
                }
                if (obj3 instanceof C0913l) {
                }
                c3410l1 = (C3410l1) obj3;
                if (c3410l1 != null) {
                }
                str = str6;
                linkedHashSet = linkedHashSet3;
                interfaceC3294L = interfaceC3294L3;
                str10 = str3;
                if (!it.hasNext()) {
                }
                return enumC2975a2;
            }
            try {
            } catch (Throwable th4) {
                th = th4;
                m7903z = AbstractC4759u.m7903z(th);
                arrayList4 = r8;
                linkedHashSet3 = set4;
                InterfaceC3294L interfaceC3294L82 = interfaceC3294L7;
                str2 = str13;
                interfaceC3294L2 = interfaceC3294L82;
                obj3 = m7903z;
                String str152 = str14;
                it = it4;
                arrayList = arrayList4;
                interfaceC7631D = interfaceC7631D2;
                context = context4;
                m1988a = C0914m.m1988a(obj3);
                if (m1988a != null) {
                }
                if (obj3 instanceof C0913l) {
                }
                c3410l1 = (C3410l1) obj3;
                if (c3410l1 != null) {
                }
                str = str6;
                linkedHashSet = linkedHashSet3;
                interfaceC3294L = interfaceC3294L3;
                str10 = str3;
                if (!it.hasNext()) {
                }
                return enumC2975a2;
            }
            m7903z = (C3410l1) m5941s;
            arrayList4 = r8;
            linkedHashSet3 = set4;
            InterfaceC3294L interfaceC3294L822 = interfaceC3294L7;
            str2 = str13;
            interfaceC3294L2 = interfaceC3294L822;
            obj3 = m7903z;
            String str1522 = str14;
            it = it4;
            arrayList = arrayList4;
            interfaceC7631D = interfaceC7631D2;
            context = context4;
            m1988a = C0914m.m1988a(obj3);
            if (m1988a != null) {
                str6 = str1522;
                C3057n0.f11008a.m5419t("Episode export subtitle copy failed language=" + c3414m02.f12324c, m1988a);
            } else {
                str6 = str1522;
            }
            if (obj3 instanceof C0913l) {
                obj3 = null;
            }
            c3410l1 = (C3410l1) obj3;
            if (c3410l1 != null) {
                arrayList.add(c3410l1);
            }
            str = str6;
            linkedHashSet = linkedHashSet3;
            interfaceC3294L = interfaceC3294L3;
            str10 = str3;
            if (!it.hasNext()) {
                C0911j c0911j2 = (C0911j) it.next();
                C3414m0 c3414m03 = (C3414m0) c0911j2.f3268m;
                File file3 = (File) c0911j2.f3269n;
                try {
                } catch (Throwable th5) {
                    th = th5;
                    str3 = str10;
                    it2 = it;
                    arrayList3 = arrayList;
                    linkedHashSet2 = linkedHashSet;
                    interfaceC3294L3 = interfaceC3294L;
                }
                C3467y0 c3467y02 = C3467y0.f12539a;
                String m6253B = C3467y0.m6253B(c3414m03);
                interfaceC3294L3 = interfaceC3294L;
                String m7146w0 = AbstractC4000l.m7146w0(file3);
                String str16 = c3414m03.f12323b;
                String str17 = c3414m03.f12324c;
                c3350z0.f12053B = interfaceC7631D;
                c3350z0.f12060q = str;
                c3350z0.f12061r = linkedHashSet;
                c3350z0.f12062s = context;
                c3350z0.f12063t = interfaceC3294L2;
                c3350z0.f12064u = str2;
                c3350z0.f12065v = arrayList;
                c3350z0.f12066w = it;
                c3350z0.f12067x = c3414m03;
                str3 = str10;
                c3350z0.f12052A = 1;
                it2 = it;
                arrayList3 = arrayList;
                linkedHashSet2 = linkedHashSet;
                InterfaceC3294L interfaceC3294L9 = interfaceC3294L2;
                String str18 = str2;
                C3414m0 c3414m04 = c3414m03;
                interfaceC7631D2 = interfaceC7631D;
                m5941s = m5941s(linkedHashSet2, context, interfaceC3294L9, str18, str, file3, m6253B, m7146w0, str16, str17, c3350z0);
                if (m5941s != enumC2975a2) {
                    c3414m02 = c3414m04;
                    interfaceC3294L7 = interfaceC3294L9;
                    str13 = str18;
                    str14 = str;
                    it4 = it2;
                    r8 = arrayList3;
                    set4 = linkedHashSet2;
                    context4 = context;
                    m7903z = (C3410l1) m5941s;
                    arrayList4 = r8;
                    linkedHashSet3 = set4;
                    InterfaceC3294L interfaceC3294L8222 = interfaceC3294L7;
                    str2 = str13;
                    interfaceC3294L2 = interfaceC3294L8222;
                    obj3 = m7903z;
                    String str15222 = str14;
                    it = it4;
                    arrayList = arrayList4;
                    interfaceC7631D = interfaceC7631D2;
                    context = context4;
                    m1988a = C0914m.m1988a(obj3);
                    if (m1988a != null) {
                    }
                    if (obj3 instanceof C0913l) {
                    }
                    c3410l1 = (C3410l1) obj3;
                    if (c3410l1 != null) {
                    }
                    str = str6;
                    linkedHashSet = linkedHashSet3;
                    interfaceC3294L = interfaceC3294L3;
                    str10 = str3;
                    if (!it.hasNext()) {
                        str4 = str10;
                        LinkedHashSet linkedHashSet4 = linkedHashSet;
                        InterfaceC7631D interfaceC7631D8 = interfaceC7631D;
                        interfaceC3294L4 = interfaceC3294L;
                        arrayList2 = arrayList;
                        ArrayList arrayList8 = arrayList2;
                        ArrayList arrayList9 = new ArrayList(AbstractC1149r.m2354q0(arrayList8, 10));
                        Iterator it5 = arrayList8.iterator();
                        while (it5.hasNext()) {
                            String lowerCase = AbstractC7049p.m12333E1(((C3410l1) it5.next()).f12304c).toString().toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                            arrayList9.add(lowerCase);
                        }
                        ArrayList arrayList10 = new ArrayList();
                        int size = arrayList9.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj6 = arrayList9.get(i9);
                            i9++;
                            if (!AbstractC7049p.m12354c1((String) obj6)) {
                                arrayList10.add(obj6);
                            }
                        }
                        m2337w1 = AbstractC1147p.m2337w1(arrayList10);
                        c3350z0.f12053B = interfaceC7631D8;
                        c3350z0.f12060q = str;
                        c3350z0.f12061r = linkedHashSet4;
                        c3350z0.f12062s = arrayList2;
                        c3350z0.f12063t = m2337w1;
                        obj2 = null;
                        c3350z0.f12064u = null;
                        c3350z0.f12065v = null;
                        c3350z0.f12066w = null;
                        c3350z0.f12067x = null;
                        c3350z0.f12052A = 2;
                        C7047n c7047n = AbstractC3280H1.f11821a;
                        m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C3276G1(c3350z0.f12057F, context3, null), c3350z0);
                        if (m13216H != enumC2975a2) {
                            set = linkedHashSet4;
                            str5 = str;
                            interfaceC7631D3 = interfaceC7631D8;
                            ArrayList arrayList11 = new ArrayList();
                            while (r3.hasNext()) {
                            }
                            ArrayList arrayList12 = new ArrayList();
                            it3 = arrayList11.iterator();
                            obj4 = obj2;
                            list = arrayList2;
                            set2 = set;
                            str7 = str5;
                            interfaceC7631D4 = interfaceC7631D3;
                            context2 = context3;
                            interfaceC3294L5 = interfaceC3294L4;
                            str8 = str4;
                            arrayList5 = arrayList12;
                            if (it3.hasNext()) {
                            }
                        }
                    }
                }
            }
            return enumC2975a2;
        }
        if (i8 == 2) {
            m2337w1 = (Set) c3350z0.f12063t;
            arrayList2 = (List) c3350z0.f12062s;
            set = c3350z0.f12061r;
            str5 = c3350z0.f12060q;
            interfaceC7631D3 = (InterfaceC7631D) c3350z0.f12053B;
            AbstractC4759u.m7881Y(obj);
            m13216H = obj;
            str4 = str10;
            interfaceC3294L4 = interfaceC3294L6;
            obj2 = null;
            ArrayList arrayList112 = new ArrayList();
            for (Object obj7 : (Iterable) m13216H) {
                String lowerCase2 = AbstractC7049p.m12333E1(((C3456v1) obj7).f12475b).toString().toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                if (!m2337w1.contains(lowerCase2)) {
                    arrayList112.add(obj7);
                }
            }
            ArrayList arrayList122 = new ArrayList();
            it3 = arrayList112.iterator();
            obj4 = obj2;
            list = arrayList2;
            set2 = set;
            str7 = str5;
            interfaceC7631D4 = interfaceC7631D3;
            context2 = context3;
            interfaceC3294L5 = interfaceC3294L4;
            str8 = str4;
            arrayList5 = arrayList122;
            if (it3.hasNext()) {
            }
        } else {
            if (i8 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            File file4 = c3350z0.f12069z;
            C3456v1 c3456v12 = c3350z0.f12068y;
            Iterator it6 = (Iterator) c3350z0.f12067x;
            ?? r62 = (Collection) c3350z0.f12066w;
            String str19 = (String) c3350z0.f12065v;
            InterfaceC3294L interfaceC3294L10 = (InterfaceC3294L) c3350z0.f12064u;
            Context context5 = (Context) c3350z0.f12063t;
            List list3 = (List) c3350z0.f12062s;
            Set set5 = c3350z0.f12061r;
            String str20 = c3350z0.f12060q;
            InterfaceC7631D interfaceC7631D9 = (InterfaceC7631D) c3350z0.f12053B;
            try {
                AbstractC4759u.m7881Y(obj);
                m5941s2 = obj;
                str9 = str19;
                enumC2975a = enumC2975a2;
                obj4 = null;
                r62 = r62;
            } catch (Throwable th6) {
                th2 = th6;
                str9 = str19;
                enumC2975a = enumC2975a2;
                obj4 = null;
                m7903z2 = AbstractC4759u.m7903z(th2);
                arrayList6 = r62;
                obj5 = m7903z2;
                Iterator it7 = it6;
                str8 = str9;
                interfaceC3294L5 = interfaceC3294L10;
                ArrayList arrayList13 = arrayList6;
                interfaceC7631D4 = interfaceC7631D9;
                list = list3;
                m1988a2 = C0914m.m1988a(obj5);
                if (m1988a2 != null) {
                }
                file4.delete();
                if (obj5 instanceof C0913l) {
                }
                c3410l12 = (C3410l1) obj5;
                if (c3410l12 != null) {
                }
                c3350z0 = this;
                enumC2975a2 = enumC2975a;
                context2 = context5;
                set2 = set5;
                str7 = str20;
                it3 = it7;
                arrayList5 = arrayList13;
                if (it3.hasNext()) {
                }
            }
            try {
            } catch (Throwable th7) {
                th2 = th7;
                m7903z2 = AbstractC4759u.m7903z(th2);
                arrayList6 = r62;
                obj5 = m7903z2;
                Iterator it72 = it6;
                str8 = str9;
                interfaceC3294L5 = interfaceC3294L10;
                ArrayList arrayList132 = arrayList6;
                interfaceC7631D4 = interfaceC7631D9;
                list = list3;
                m1988a2 = C0914m.m1988a(obj5);
                if (m1988a2 != null) {
                }
                file4.delete();
                if (obj5 instanceof C0913l) {
                }
                c3410l12 = (C3410l1) obj5;
                if (c3410l12 != null) {
                }
                c3350z0 = this;
                enumC2975a2 = enumC2975a;
                context2 = context5;
                set2 = set5;
                str7 = str20;
                it3 = it72;
                arrayList5 = arrayList132;
                if (it3.hasNext()) {
                }
            }
            m7903z2 = (C3410l1) m5941s2;
            arrayList6 = r62;
            obj5 = m7903z2;
            Iterator it722 = it6;
            str8 = str9;
            interfaceC3294L5 = interfaceC3294L10;
            ArrayList arrayList1322 = arrayList6;
            interfaceC7631D4 = interfaceC7631D9;
            list = list3;
            m1988a2 = C0914m.m1988a(obj5);
            if (m1988a2 != null) {
                C3057n0.f11008a.m5419t("Episode export subtitle flatten failed language=".concat(c3456v12.f12475b), m1988a2);
            }
            file4.delete();
            if (obj5 instanceof C0913l) {
                obj5 = obj4;
            }
            c3410l12 = (C3410l1) obj5;
            if (c3410l12 != null) {
                arrayList1322.add(c3410l12);
            }
            c3350z0 = this;
            enumC2975a2 = enumC2975a;
            context2 = context5;
            set2 = set5;
            str7 = str20;
            it3 = it722;
            arrayList5 = arrayList1322;
            if (it3.hasNext()) {
                C3456v1 c3456v13 = (C3456v1) it3.next();
                Set set6 = set2;
                EnumC2975a enumC2975a3 = enumC2975a2;
                File file5 = new File(context2.getCacheDir(), AbstractC0203L.m512m(System.nanoTime(), "export-subtitle-", ".vtt"));
                try {
                } catch (Throwable th8) {
                    th2 = th8;
                    set3 = set6;
                    interfaceC7631D5 = interfaceC7631D4;
                    c3456v1 = c3456v13;
                    file = file5;
                    enumC2975a = enumC2975a3;
                }
                AbstractC4000l.m7140B0(file5, c3456v13.f12476c, AbstractC7034a.f28352a);
                C3355a1 c3355a1 = C3355a1.f12085a;
                String str21 = c3456v13.f12475b;
                String str22 = c3456v13.f12474a;
                C3467y0 c3467y03 = C3467y0.f12539a;
                String m6253B2 = C3467y0.m6253B(new C3414m0("", str22, str21, (String) null, (Map) null, (String) null, 120));
                c3350z0.f12053B = interfaceC7631D4;
                c3350z0.f12060q = str7;
                c3350z0.f12061r = set6;
                c3350z0.f12062s = list;
                c3350z0.f12063t = context2;
                c3350z0.f12064u = interfaceC3294L5;
                c3350z0.f12065v = str8;
                c3350z0.f12066w = arrayList5;
                c3350z0.f12067x = it3;
                c3350z0.f12068y = c3456v13;
                c3350z0.f12069z = file5;
                c3350z0.f12052A = 3;
                interfaceC7631D5 = interfaceC7631D4;
                c3456v1 = c3456v13;
                file = file5;
                set3 = set6;
                m5941s2 = m5941s(set3, context2, interfaceC3294L5, str8, str7, file, m6253B2, "vtt", str22, str21, c3350z0);
                enumC2975a = enumC2975a3;
                if (m5941s2 == enumC2975a) {
                    return enumC2975a;
                }
                context5 = context2;
                interfaceC3294L10 = interfaceC3294L5;
                str9 = str8;
                it6 = it3;
                list3 = list;
                interfaceC7631D9 = interfaceC7631D5;
                c3456v12 = c3456v1;
                set5 = set3;
                file4 = file;
                r62 = arrayList5;
                str20 = str7;
                m7903z2 = (C3410l1) m5941s2;
                arrayList6 = r62;
                obj5 = m7903z2;
                Iterator it7222 = it6;
                str8 = str9;
                interfaceC3294L5 = interfaceC3294L10;
                ArrayList arrayList13222 = arrayList6;
                interfaceC7631D4 = interfaceC7631D9;
                list = list3;
                m1988a2 = C0914m.m1988a(obj5);
                if (m1988a2 != null) {
                }
                file4.delete();
                if (obj5 instanceof C0913l) {
                }
                c3410l12 = (C3410l1) obj5;
                if (c3410l12 != null) {
                }
                c3350z0 = this;
                enumC2975a2 = enumC2975a;
                context2 = context5;
                set2 = set5;
                str7 = str20;
                it3 = it7222;
                arrayList5 = arrayList13222;
                if (it3.hasNext()) {
                    return AbstractC1147p.m2317c1(list, arrayList5);
                }
            }
        }
    }
}
