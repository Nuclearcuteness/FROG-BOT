package p047F3;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.concurrent.Callable;
import p008B.AbstractC0203L;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p059G6.C1332j;
import p090K3.C1985b;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.C6494c;
import p293h7.InterfaceC7631D;
import p313j7.C8944b;
import p313j7.C8947e;
import p376r.C10735c;
import p376r.C10738f;
import p442z0.AbstractC12295c;

/* renamed from: F3.b */
/* loaded from: classes.dex */
public final class C1063b extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C8944b f3745q;

    /* renamed from: r */
    public int f3746r;

    /* renamed from: s */
    public final /* synthetic */ WorkDatabase_Impl f3747s;

    /* renamed from: t */
    public final /* synthetic */ C6494c f3748t;

    /* renamed from: u */
    public final /* synthetic */ C8947e f3749u;

    /* renamed from: v */
    public final /* synthetic */ Callable f3750v;

    /* renamed from: w */
    public final /* synthetic */ C8947e f3751w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1063b(WorkDatabase_Impl workDatabase_Impl, C6494c c6494c, C8947e c8947e, Callable callable, C8947e c8947e2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f3747s = workDatabase_Impl;
        this.f3748t = c6494c;
        this.f3749u = c8947e;
        this.f3750v = callable;
        this.f3751w = c8947e2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C1063b) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C1063b(this.f3747s, this.f3748t, this.f3749u, this.f3750v, this.f3751w, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0134, code lost:
    
        if (r6.mo14928a(r14, r15) == r0) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0121 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #1 {all -> 0x0019, blocks: (B:7:0x0014, B:8:0x010e, B:13:0x0119, B:15:0x0121, B:23:0x0026, B:59:0x0107), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0137  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0134 -> B:8:0x010e). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object obj2;
        C1072k c1072k;
        C8944b c8944b;
        WorkDatabase_Impl workDatabase_Impl;
        C1985b c1985b;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f3746r;
        C6494c c6494c = this.f3748t;
        C1073l c1073l = this.f3747s.f25402e;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c1073l.getClass();
                String[] strArr = (String[]) c6494c.f26220m;
                C1332j c1332j = new C1332j();
                for (String str : strArr) {
                    Locale locale = Locale.US;
                    String m516q = AbstractC0203L.m516q(locale, "US", str, locale, "this as java.lang.String).toLowerCase(locale)");
                    HashMap hashMap = c1073l.f3789c;
                    if (hashMap.containsKey(m516q)) {
                        String lowerCase = str.toLowerCase(locale);
                        AbstractC5444k.m9027g(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        Object obj3 = hashMap.get(lowerCase);
                        AbstractC5444k.m9025e(obj3);
                        c1332j.addAll((Collection) obj3);
                    } else {
                        c1332j.add(str);
                    }
                }
                String[] strArr2 = (String[]) AbstractC12295c.m19531h(c1332j).toArray(new String[0]);
                ArrayList arrayList = new ArrayList(strArr2.length);
                for (String str2 : strArr2) {
                    LinkedHashMap linkedHashMap = c1073l.f3790d;
                    Locale locale2 = Locale.US;
                    Integer num = (Integer) linkedHashMap.get(AbstractC0203L.m516q(locale2, "US", str2, locale2, "this as java.lang.String).toLowerCase(locale)"));
                    if (num == null) {
                        throw new IllegalArgumentException("There is no table with name ".concat(str2));
                    }
                    arrayList.add(num);
                }
                int[] m2331q1 = AbstractC1147p.m2331q1(arrayList);
                C1072k c1072k2 = new C1072k(c6494c, m2331q1, strArr2);
                synchronized (c1073l.f3796j) {
                    C10738f c10738f = c1073l.f3796j;
                    C10735c mo17206a = c10738f.mo17206a(c6494c);
                    if (mo17206a != null) {
                        obj2 = mo17206a.f45686n;
                    } else {
                        C10735c c10735c = new C10735c(c6494c, c1072k2);
                        c10738f.f45695p++;
                        C10735c c10735c2 = c10738f.f45693n;
                        if (c10735c2 == null) {
                            c10738f.f45692m = c10735c;
                            c10738f.f45693n = c10735c;
                        } else {
                            c10735c2.f45687o = c10735c;
                            c10735c.f45688p = c10735c2;
                            c10738f.f45693n = c10735c;
                        }
                        obj2 = null;
                    }
                    c1072k = (C1072k) obj2;
                }
                if (c1072k == null && c1073l.f3795i.m1187i(Arrays.copyOf(m2331q1, m2331q1.length)) && (c1985b = (workDatabase_Impl = c1073l.f3787a).f25398a) != null && c1985b.f7173m.isOpen()) {
                    c1073l.m2153d(workDatabase_Impl.m10818h().getWritableDatabase());
                }
                c8944b = new C8944b(this.f3749u);
            } else if (i8 == 1) {
                c8944b = this.f3745q;
                AbstractC4759u.m7881Y(obj);
                if (((Boolean) obj).booleanValue()) {
                    c1073l.m2151b(c6494c);
                    return C0900B.f3255a;
                }
                c8944b.m14913c();
                Object call = this.f3750v.call();
                C8947e c8947e = this.f3751w;
                this.f3745q = c8944b;
                this.f3746r = 2;
            } else {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c8944b = this.f3745q;
                AbstractC4759u.m7881Y(obj);
            }
            this.f3745q = c8944b;
            this.f3746r = 1;
            obj = c8944b.m14912b(this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th) {
            c1073l.m2151b(c6494c);
            throw th;
        }
    }
}
