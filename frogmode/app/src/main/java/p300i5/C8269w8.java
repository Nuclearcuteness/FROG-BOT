package p300i5;

import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p117N4.EnumC3170a;
import p133P4.C3531v;
import p140Q3.AbstractC3656a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p322k7.C9528m0;
import p437y4.C12197d1;
import p437y4.C12221l1;

/* renamed from: i5.w8 */
/* loaded from: classes3.dex */
public final class C8269w8 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public Iterator f35627q;

    /* renamed from: r */
    public String f35628r;

    /* renamed from: s */
    public double f35629s;

    /* renamed from: t */
    public int f35630t;

    /* renamed from: u */
    public /* synthetic */ Object f35631u;

    /* renamed from: v */
    public final /* synthetic */ C7893J8 f35632v;

    /* renamed from: w */
    public final /* synthetic */ double f35633w;

    /* renamed from: x */
    public final /* synthetic */ List f35634x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8269w8(C7893J8 c7893j8, double d8, List list, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35632v = c7893j8;
        this.f35633w = d8;
        this.f35634x = list;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8269w8) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8269w8 c8269w8 = new C8269w8(this.f35632v, this.f35633w, this.f35634x, interfaceC2717d);
        c8269w8.f35631u = obj;
        return c8269w8;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007a, code lost:
    
        if (r5 == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047 A[Catch: all -> 0x0022, TRY_LEAVE, TryCatch #0 {all -> 0x0022, blocks: (B:6:0x001c, B:11:0x0041, B:13:0x0047, B:50:0x0038), top: B:2:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c3  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        char c6;
        Object m7903z;
        C3531v c3531v;
        C7851F6 c7851f6;
        Throwable m1988a;
        Iterator it;
        double d8;
        C7893J8 c7893j8;
        int i8 = 1;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f35630t;
        C0900B c0900b = C0900B.f3255a;
        double d9 = this.f35633w;
        C7893J8 c7893j82 = this.f35632v;
        try {
        } catch (Throwable th) {
            th = th;
            c6 = 1;
        }
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            it = this.f35634x.iterator();
            d8 = d9;
            c7893j8 = c7893j82;
            if (it.hasNext()) {
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d8 = this.f35629s;
            String str = this.f35628r;
            it = this.f35627q;
            c7893j8 = (C7893J8) this.f35631u;
            AbstractC4759u.m7881Y(obj);
            c6 = 1;
            try {
                C3057n0 c3057n0 = C3057n0.f11008a;
                String lowerCase = str.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                c7893j8.getClass();
                c3057n0.m5415e("Watch skip timing reported segment=" + lowerCase + " episode=" + C7893J8.m13486N(d8));
                i8 = 1;
            } catch (Throwable th2) {
                th = th2;
                m7903z = AbstractC4759u.m7903z(th);
                Object value = c7893j82.f32587c.getValue();
                if (!(value instanceof C3531v)) {
                }
                if (c3531v != null) {
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a != null) {
                    }
                    C3531v c3531v2 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, null, m7903z instanceof C0913l ? EnumC7880I5.f32462q : EnumC7880I5.f32463r, 0L, null, 0, null, false, false, false, null, null, 268434431));
                    C9528m0 c9528m0 = c7893j82.f32587c;
                    c9528m0.getClass();
                    c9528m0.m15773k(null, c3531v2);
                }
                return c0900b;
            }
            if (it.hasNext()) {
                C0911j c0911j = (C0911j) it.next();
                String str2 = (String) c0911j.f3268m;
                str = (String) c0911j.f3269n;
                C12221l1 c12221l1 = c7893j8.f32585b;
                this.f35631u = c7893j8;
                this.f35627q = it;
                this.f35628r = str;
                this.f35629s = d8;
                this.f35630t = i8;
                c12221l1.getClass();
                c6 = 1;
                Object m13216H = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C12197d1(c12221l1, str2, null), this);
                if (m13216H == EnumC2975a.f10724m) {
                    if (m13216H == enumC2975a) {
                        return enumC2975a;
                    }
                }
                C3057n0 c3057n02 = C3057n0.f11008a;
                String lowerCase2 = str.toLowerCase(Locale.ROOT);
                AbstractC5444k.m9027g(lowerCase2, "toLowerCase(...)");
                c7893j8.getClass();
                c3057n02.m5415e("Watch skip timing reported segment=" + lowerCase2 + " episode=" + C7893J8.m13486N(d8));
                i8 = 1;
                if (it.hasNext()) {
                    c6 = 1;
                    m7903z = c0900b;
                    Object value2 = c7893j82.f32587c.getValue();
                    c3531v = !(value2 instanceof C3531v) ? (C3531v) value2 : null;
                    if (c3531v != null && (c7851f6 = (C7851F6) c3531v.f12820a) != null && c7851f6.m13462g().getNumber() == d9) {
                        m1988a = C0914m.m1988a(m7903z);
                        if (m1988a != null) {
                            C0911j c0911j2 = new C0911j("episode", C7893J8.m13486N(d9));
                            C0911j c0911j3 = new C0911j("stage", "vote");
                            C0911j[] c0911jArr = new C0911j[2];
                            c0911jArr[0] = c0911j2;
                            c0911jArr[c6] = c0911j3;
                            AbstractC3656a.m6791P(EnumC3170a.f11411d0, new Object[0], null, m1988a, AbstractC1125G.m2226e0(c0911jArr), 2);
                        }
                        C3531v c3531v22 = new C3531v(C7851F6.m13456b(c7851f6, null, 0, null, null, null, null, m7903z instanceof C0913l ? EnumC7880I5.f32462q : EnumC7880I5.f32463r, 0L, null, 0, null, false, false, false, null, null, 268434431));
                        C9528m0 c9528m02 = c7893j82.f32587c;
                        c9528m02.getClass();
                        c9528m02.m15773k(null, c3531v22);
                    }
                    return c0900b;
                }
            }
        }
    }
}
