package p320k5;

import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;
import p304j$.util.concurrent.ConcurrentHashMap;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;
import p449z7.C12470D;

/* renamed from: k5.o3 */
/* loaded from: classes3.dex */
public final class C9369o3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10727e f39525q;

    /* renamed from: r */
    public String f39526r;

    /* renamed from: s */
    public LocalDate f39527s;

    /* renamed from: t */
    public C12470D f39528t;

    /* renamed from: u */
    public long f39529u;

    /* renamed from: v */
    public int f39530v;

    /* renamed from: w */
    public final /* synthetic */ String f39531w;

    /* renamed from: x */
    public final /* synthetic */ LocalDate f39532x;

    /* renamed from: y */
    public final /* synthetic */ long f39533y;

    /* renamed from: z */
    public final /* synthetic */ C12470D f39534z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9369o3(String str, LocalDate localDate, long j8, C12470D c12470d, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f39531w = str;
        this.f39532x = localDate;
        this.f39533y = j8;
        this.f39534z = c12470d;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9369o3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9369o3(this.f39531w, this.f39532x, this.f39533y, this.f39534z, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        String str;
        InterfaceC10727e interfaceC10727e;
        LocalDate localDate;
        C12470D c12470d;
        long j8;
        InterfaceC10727e interfaceC10727e2;
        Object m15622a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f39530v;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C10730h c10730h = C9396r3.f39653b;
                this.f39525q = c10730h;
                str = this.f39531w;
                this.f39526r = str;
                LocalDate localDate2 = this.f39532x;
                this.f39527s = localDate2;
                C12470D c12470d2 = this.f39534z;
                this.f39528t = c12470d2;
                long j9 = this.f39533y;
                this.f39529u = j9;
                this.f39530v = 1;
                if (c10730h.m17203a(this) != enumC2975a) {
                    interfaceC10727e = c10730h;
                    localDate = localDate2;
                    c12470d = c12470d2;
                    j8 = j9;
                }
                return enumC2975a;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC10727e2 = this.f39525q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    m15622a = obj;
                    List list = (List) m15622a;
                    ((C10730h) interfaceC10727e2).m17205c();
                    return list;
                } catch (Throwable th) {
                    th = th;
                    ((C10730h) interfaceC10727e2).m17205c();
                    throw th;
                }
            }
            j8 = this.f39529u;
            C12470D c12470d3 = this.f39528t;
            LocalDate localDate3 = this.f39527s;
            str = this.f39526r;
            interfaceC10727e = this.f39525q;
            AbstractC4759u.m7881Y(obj);
            c12470d = c12470d3;
            localDate = localDate3;
            ConcurrentHashMap concurrentHashMap = C9396r3.f39652a;
            AbstractC5444k.m9025e(localDate);
            this.f39525q = interfaceC10727e;
            this.f39526r = null;
            this.f39527s = null;
            this.f39528t = null;
            this.f39530v = 2;
            m15622a = C9396r3.m15622a(str, localDate, j8, c12470d, this);
            if (m15622a != enumC2975a) {
                interfaceC10727e2 = interfaceC10727e;
                List list2 = (List) m15622a;
                ((C10730h) interfaceC10727e2).m17205c();
                return list2;
            }
            return enumC2975a;
        } catch (Throwable th2) {
            th = th2;
            interfaceC10727e2 = interfaceC10727e;
            ((C10730h) interfaceC10727e2).m17205c();
            throw th;
        }
    }
}
