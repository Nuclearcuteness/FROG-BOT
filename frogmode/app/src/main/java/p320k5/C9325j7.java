package p320k5;

import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p304j$.util.concurrent.ConcurrentHashMap;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;

/* renamed from: k5.j7 */
/* loaded from: classes3.dex */
public final class C9325j7 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10727e f39287q;

    /* renamed from: r */
    public C9370o4 f39288r;

    /* renamed from: s */
    public ConcurrentHashMap f39289s;

    /* renamed from: t */
    public C9355m7 f39290t;

    /* renamed from: u */
    public int f39291u;

    /* renamed from: v */
    public final /* synthetic */ C10730h f39292v;

    /* renamed from: w */
    public final /* synthetic */ C9370o4 f39293w;

    /* renamed from: x */
    public final /* synthetic */ ConcurrentHashMap f39294x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9325j7(C10730h c10730h, C9370o4 c9370o4, ConcurrentHashMap concurrentHashMap, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39292v = c10730h;
        this.f39293w = c9370o4;
        this.f39294x = concurrentHashMap;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9325j7) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9325j7(this.f39292v, this.f39293w, this.f39294x, interfaceC2717d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0072 A[Catch: all -> 0x0018, TRY_LEAVE, TryCatch #1 {all -> 0x0018, blocks: (B:7:0x0014, B:8:0x0062, B:11:0x0068, B:17:0x0072), top: B:6:0x0014 }] */
    /* JADX WARN: Type inference failed for: r4v2, types: [q7.e] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10730h c10730h;
        C9370o4 c9370o4;
        ConcurrentHashMap concurrentHashMap;
        InterfaceC10727e interfaceC10727e;
        Throwable th;
        C9370o4 c9370o42;
        C9355m7 c9355m7;
        String str;
        String m15584c;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39291u;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c10730h = this.f39292v;
                this.f39287q = c10730h;
                C9370o4 c9370o43 = this.f39293w;
                this.f39288r = c9370o43;
                ConcurrentHashMap concurrentHashMap2 = this.f39294x;
                this.f39289s = concurrentHashMap2;
                this.f39291u = 1;
                if (c10730h.m17203a(this) != enumC2975a) {
                    c9370o4 = c9370o43;
                    concurrentHashMap = concurrentHashMap2;
                }
                return enumC2975a;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c9355m7 = this.f39290t;
                concurrentHashMap = this.f39289s;
                c9370o42 = this.f39288r;
                interfaceC10727e = this.f39287q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    str = (String) obj;
                    if (str == null) {
                        str = "";
                    }
                    c9355m7.getClass();
                    m15584c = C9355m7.m15584c(str);
                    if (m15584c == null) {
                        C9379p4 c9379p4 = C9379p4.f39575a;
                        C9379p4.m15598a(m15584c, c9370o42);
                        concurrentHashMap.put(c9370o42, m15584c);
                    }
                    ((C10730h) interfaceC10727e).m17205c();
                    return C0900B.f3255a;
                } catch (Throwable th2) {
                    th = th2;
                    ((C10730h) interfaceC10727e).m17205c();
                    throw th;
                }
            }
            concurrentHashMap = this.f39289s;
            c9370o4 = this.f39288r;
            ?? r42 = this.f39287q;
            AbstractC4759u.m7881Y(obj);
            c10730h = r42;
            C9355m7 c9355m72 = C9355m7.f39447a;
            String str2 = c9370o4.f39537c;
            this.f39287q = c10730h;
            this.f39288r = c9370o4;
            this.f39289s = concurrentHashMap;
            this.f39290t = c9355m72;
            this.f39291u = 2;
            Object m15585a = c9355m72.m15585a(str2, this);
            if (m15585a != enumC2975a) {
                C9370o4 c9370o44 = c9370o4;
                interfaceC10727e = c10730h;
                obj = m15585a;
                c9370o42 = c9370o44;
                c9355m7 = c9355m72;
                str = (String) obj;
                if (str == null) {
                }
                c9355m7.getClass();
                m15584c = C9355m7.m15584c(str);
                if (m15584c == null) {
                }
                ((C10730h) interfaceC10727e).m17205c();
                return C0900B.f3255a;
            }
            return enumC2975a;
        } catch (Throwable th3) {
            interfaceC10727e = c10730h;
            th = th3;
            ((C10730h) interfaceC10727e).m17205c();
            throw th;
        }
    }
}
