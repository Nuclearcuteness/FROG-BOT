package p437y4;

import com.anilili.data.model.Media;
import p041E6.C0900B;
import p041E6.C0913l;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;

/* renamed from: y4.e1 */
/* loaded from: classes.dex */
public final class C12200e1 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C10730h f51495q;

    /* renamed from: r */
    public C12221l1 f51496r;

    /* renamed from: s */
    public Media f51497s;

    /* renamed from: t */
    public int f51498t;

    /* renamed from: u */
    public /* synthetic */ Object f51499u;

    /* renamed from: v */
    public final /* synthetic */ Media f51500v;

    /* renamed from: w */
    public final /* synthetic */ Media f51501w;

    /* renamed from: x */
    public final /* synthetic */ C12221l1 f51502x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C12200e1(Media media, Media media2, C12221l1 c12221l1, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f51500v = media;
        this.f51501w = media2;
        this.f51502x = c12221l1;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C12200e1) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C12200e1 c12200e1 = new C12200e1(this.f51500v, this.f51501w, this.f51502x, interfaceC2717d);
        c12200e1.f51499u = obj;
        return c12200e1;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|1|(1:(1:(9:5|6|7|8|9|(1:11)(1:23)|12|13|(1:18)(2:15|16))(2:29|30))(1:31))(2:40|(3:45|(1:47)|35)(1:44))|32|33|(7:36|8|9|(0)(0)|12|13|(0)(0))|35|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x008c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008d, code lost:
    
        r14 = r0;
        r1 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0098  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10730h c10730h;
        C12221l1 c12221l1;
        Media media;
        InterfaceC10727e interfaceC10727e;
        Object m7903z;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f51498t;
        Object obj2 = null;
        Media media2 = this.f51500v;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f51499u;
            if (media2.getId() == this.f51501w.getId() && !media2.getRelations().getEdges().isEmpty()) {
                return media2;
            }
            C12221l1 c12221l12 = this.f51502x;
            c10730h = c12221l12.f51599l;
            this.f51499u = interfaceC7631D;
            this.f51495q = c10730h;
            this.f51496r = c12221l12;
            this.f51497s = media2;
            this.f51498t = 1;
            if (c10730h.m17203a(this) != enumC2975a) {
                c12221l1 = c12221l12;
                media = media2;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC10727e = (InterfaceC10727e) this.f51499u;
            try {
                AbstractC4759u.m7881Y(obj);
                m7903z = (Media) obj;
            } catch (Throwable th) {
                Throwable th2 = th;
                try {
                    m7903z = AbstractC4759u.m7903z(th2);
                    if (m7903z instanceof C0913l) {
                    }
                    Media media3 = (Media) obj2;
                    if (media3 != null) {
                    }
                } finally {
                    ((C10730h) interfaceC10727e).m17205c();
                }
            }
            if (m7903z instanceof C0913l) {
                obj2 = m7903z;
            }
            Media media32 = (Media) obj2;
            return media32 != null ? media2 : media32;
        }
        media = this.f51497s;
        C12221l1 c12221l13 = this.f51496r;
        c10730h = this.f51495q;
        AbstractC4759u.m7881Y(obj);
        c12221l1 = c12221l13;
        int id = media.getId();
        this.f51499u = c10730h;
        this.f51495q = null;
        this.f51496r = null;
        this.f51497s = null;
        this.f51498t = 2;
        obj = C12221l1.m19395f(c12221l1, id, false, null, this, 6);
        if (obj != enumC2975a) {
            interfaceC10727e = c10730h;
            m7903z = (Media) obj;
            if (m7903z instanceof C0913l) {
            }
            Media media322 = (Media) obj2;
            if (media322 != null) {
            }
        }
        return enumC2975a;
    }
}
