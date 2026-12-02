package p432y;

import java.util.concurrent.CancellationException;
import p009B0.AbstractC0277H;
import p009B0.C0281L;
import p009B0.C0305v;
import p009B0.EnumC0294k;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3102h;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p350o0.C10333c;

/* renamed from: y.E */
/* loaded from: classes3.dex */
public final class C11946E extends AbstractC3102h implements InterfaceC5044e {

    /* renamed from: o */
    public int f50465o;

    /* renamed from: p */
    public /* synthetic */ Object f50466p;

    /* renamed from: q */
    public final /* synthetic */ InterfaceC5042c f50467q;

    /* renamed from: r */
    public final /* synthetic */ InterfaceC5040a f50468r;

    /* renamed from: s */
    public final /* synthetic */ InterfaceC5040a f50469s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5044e f50470t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11946E(InterfaceC2717d interfaceC2717d, InterfaceC5040a interfaceC5040a, InterfaceC5040a interfaceC5040a2, InterfaceC5042c interfaceC5042c, InterfaceC5044e interfaceC5044e) {
        super(2, interfaceC2717d);
        this.f50467q = interfaceC5042c;
        this.f50468r = interfaceC5040a;
        this.f50469s = interfaceC5040a2;
        this.f50470t = interfaceC5044e;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C11946E) mo4m((InterfaceC2717d) obj2, (C0281L) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        InterfaceC5040a interfaceC5040a = this.f50469s;
        InterfaceC5044e interfaceC5044e = this.f50470t;
        C11946E c11946e = new C11946E(interfaceC2717d, this.f50468r, interfaceC5040a, this.f50467q, interfaceC5044e);
        c11946e.f50466p = obj;
        return c11946e;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0084 A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:9:0x007c, B:11:0x0084, B:13:0x0091, B:15:0x009d, B:17:0x00a0, B:20:0x00a3, B:24:0x00a9, B:28:0x0028, B:29:0x0056, B:31:0x005a, B:36:0x0030, B:37:0x0047, B:41:0x003c), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a9 A[Catch: CancellationException -> 0x0019, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:9:0x007c, B:11:0x0084, B:13:0x0091, B:15:0x009d, B:17:0x00a0, B:20:0x00a3, B:24:0x00a9, B:28:0x0028, B:29:0x0056, B:31:0x005a, B:36:0x0030, B:37:0x0047, B:41:0x003c), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a A[Catch: CancellationException -> 0x0019, TryCatch #0 {CancellationException -> 0x0019, blocks: (B:8:0x0015, B:9:0x007c, B:11:0x0084, B:13:0x0091, B:15:0x009d, B:17:0x00a0, B:20:0x00a3, B:24:0x00a9, B:28:0x0028, B:29:0x0056, B:31:0x005a, B:36:0x0030, B:37:0x0047, B:41:0x003c), top: B:2:0x0009 }] */
    /* JADX WARN: Type inference failed for: r9v17, types: [java.lang.Object, java.util.List] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C0281L c0281l;
        C0305v c0305v;
        C0281L c0281l2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f50465o;
        InterfaceC5040a interfaceC5040a = this.f50469s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                c0281l = (C0281L) this.f50466p;
                this.f50466p = c0281l;
                this.f50465o = 1;
                obj = AbstractC12018j1.m19206b(c0281l, (r3 & 1) != 0, EnumC0294k.f958n, this);
                if (obj == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    if (i8 == 2) {
                        c0281l = (C0281L) this.f50466p;
                        AbstractC4759u.m7881Y(obj);
                        c0305v = (C0305v) obj;
                        if (c0305v != null) {
                            this.f50467q.mo350c(new C10333c(c0305v.f975c));
                            long j8 = c0305v.f973a;
                            C11944D c11944d = new C11944D(this.f50470t, 0);
                            this.f50466p = c0281l;
                            this.f50465o = 3;
                            obj = AbstractC11956J.m19187g(c0281l, j8, c11944d, this);
                            if (obj != enumC2975a) {
                                c0281l2 = c0281l;
                                if (((Boolean) obj).booleanValue()) {
                                }
                            }
                            return enumC2975a;
                        }
                        return C0900B.f3255a;
                    }
                    if (i8 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c0281l2 = (C0281L) this.f50466p;
                    AbstractC4759u.m7881Y(obj);
                    if (((Boolean) obj).booleanValue()) {
                        interfaceC5040a.mo15a();
                    } else {
                        ?? r9 = c0281l2.f916q.f923E.f953a;
                        int size = r9.size();
                        for (int i9 = 0; i9 < size; i9++) {
                            C0305v c0305v2 = (C0305v) r9.get(i9);
                            if (AbstractC0277H.m598c(c0305v2)) {
                                c0305v2.m695a();
                            }
                        }
                        this.f50468r.mo15a();
                    }
                    return C0900B.f3255a;
                }
                c0281l = (C0281L) this.f50466p;
                AbstractC4759u.m7881Y(obj);
            }
            long j9 = ((C0305v) obj).f973a;
            this.f50466p = c0281l;
            this.f50465o = 2;
            obj = AbstractC11956J.m19184d(c0281l, j9, this);
            if (obj == enumC2975a) {
                return enumC2975a;
            }
            c0305v = (C0305v) obj;
            if (c0305v != null) {
            }
            return C0900B.f3255a;
        } catch (CancellationException e3) {
            interfaceC5040a.mo15a();
            throw e3;
        }
    }
}
