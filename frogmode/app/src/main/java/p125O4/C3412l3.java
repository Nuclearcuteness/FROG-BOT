package p125O4;

import android.content.Context;
import com.anilili.data.model.StreamItem;
import com.anilili.data.model.VerifiedProgressiveFile;
import p041E6.C0900B;
import p059G6.C1329g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p236b2.C6319e;
import p236b2.InterfaceC6316b;
import p247c4.C6491A;
import p247c4.C6494c;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p357o7.ExecutorC10362d;
import p375q7.C10730h;
import p375q7.InterfaceC10727e;
import p449z7.C12470D;

/* renamed from: O4.l3 */
/* loaded from: classes3.dex */
public final class C3412l3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public InterfaceC10727e f12306q;

    /* renamed from: r */
    public StreamItem f12307r;

    /* renamed from: s */
    public Object f12308s;

    /* renamed from: t */
    public C1329g f12309t;

    /* renamed from: u */
    public C6319e f12310u;

    /* renamed from: v */
    public long f12311v;

    /* renamed from: w */
    public int f12312w;

    /* renamed from: x */
    public final /* synthetic */ StreamItem f12313x;

    /* renamed from: y */
    public final /* synthetic */ Context f12314y;

    /* renamed from: z */
    public final /* synthetic */ long f12315z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3412l3(StreamItem streamItem, Context context, long j8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12313x = streamItem;
        this.f12314y = context;
        this.f12315z = j8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3412l3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3412l3(this.f12313x, this.f12314y, this.f12315z, interfaceC2717d);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:0|1|(1:(3:(6:(1:(1:(1:8)(2:19|20))(8:21|22|23|24|25|(3:27|(1:29)(1:34)|30)|12|13))(1:38)|9|10|11|12|13)(8:39|40|41|42|43|44|(6:46|(1:48)|32|11|12|13)(4:49|(2:51|(1:53)(3:54|25|(0)))|12|13)|33)|17|18)(1:58))(3:67|(1:69)|33)|59|60|(2:62|33)(5:63|43|44|(0)(0)|33)) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x015d, code lost:
    
        if (p125O4.C3437q3.m6229c(r0, r3, 0, 1572864, r2, r18) == r8) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x010a, code lost:
    
        r1 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0136 A[Catch: all -> 0x010c, TryCatch #1 {all -> 0x010c, blocks: (B:25:0x012c, B:27:0x0136, B:29:0x0142, B:30:0x0148, B:44:0x00ca, B:46:0x00ee, B:49:0x010e, B:51:0x0115, B:60:0x0094), top: B:59:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ee A[Catch: all -> 0x010c, TryCatch #1 {all -> 0x010c, blocks: (B:25:0x012c, B:27:0x0136, B:29:0x0142, B:30:0x0148, B:44:0x00ca, B:46:0x00ee, B:49:0x010e, B:51:0x0115, B:60:0x0094), top: B:59:0x0094 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010e A[Catch: all -> 0x010c, TryCatch #1 {all -> 0x010c, blocks: (B:25:0x012c, B:27:0x0136, B:29:0x0142, B:30:0x0148, B:44:0x00ca, B:46:0x00ee, B:49:0x010e, B:51:0x0115, B:60:0x0094), top: B:59:0x0094 }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        StreamItem streamItem;
        InterfaceC10727e interfaceC10727e;
        Context context;
        long j8;
        InterfaceC10727e interfaceC10727e2;
        Object m13216H;
        C1329g c1329g;
        Context context2;
        StreamItem streamItem2;
        C6319e c6319e;
        StreamItem streamItem3;
        C6319e c6319e2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12312w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C10730h c10730h = C3437q3.f12418b;
            this.f12306q = c10730h;
            StreamItem streamItem4 = this.f12313x;
            this.f12307r = streamItem4;
            Context context3 = this.f12314y;
            this.f12308s = context3;
            long j9 = this.f12315z;
            this.f12311v = j9;
            this.f12312w = 1;
            if (c10730h.m17203a(this) != enumC2975a) {
                streamItem = streamItem4;
                interfaceC10727e = c10730h;
                context = context3;
                j8 = j9;
            }
            return enumC2975a;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                try {
                    if (i8 == 3) {
                        interfaceC10727e2 = this.f12306q;
                    } else if (i8 == 4) {
                        c6319e2 = (C6319e) this.f12308s;
                        streamItem3 = this.f12307r;
                        InterfaceC10727e interfaceC10727e3 = this.f12306q;
                        try {
                            AbstractC4759u.m7881Y(obj);
                            interfaceC10727e = interfaceC10727e3;
                            if (streamItem3.getClipStartMs() == 0) {
                                C3437q3 c3437q3 = C3437q3.f12417a;
                                String url = streamItem3.getUrl();
                                VerifiedProgressiveFile verifiedFile = streamItem3.getVerifiedFile();
                                String cacheKey = verifiedFile != null ? verifiedFile.getCacheKey() : null;
                                this.f12306q = interfaceC10727e;
                                this.f12307r = null;
                                this.f12308s = null;
                                this.f12312w = 5;
                            }
                            ((C10730h) interfaceC10727e).m17205c();
                            return C0900B.f3255a;
                        } catch (Throwable th) {
                            th = th;
                            interfaceC10727e2 = interfaceC10727e3;
                        }
                    } else {
                        if (i8 != 5) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        interfaceC10727e2 = this.f12306q;
                    }
                    AbstractC4759u.m7881Y(obj);
                    interfaceC10727e = interfaceC10727e2;
                    ((C10730h) interfaceC10727e).m17205c();
                    return C0900B.f3255a;
                } catch (Throwable th2) {
                    th = th2;
                }
            } else {
                long j10 = this.f12311v;
                C6319e c6319e3 = this.f12310u;
                C1329g c1329g2 = this.f12309t;
                Context context4 = (Context) this.f12308s;
                StreamItem streamItem5 = this.f12307r;
                InterfaceC10727e interfaceC10727e4 = this.f12306q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    c1329g = c1329g2;
                    m13216H = obj;
                    c6319e = c6319e3;
                    streamItem2 = streamItem5;
                    interfaceC10727e = interfaceC10727e4;
                    context2 = context4;
                    j8 = j10;
                    c6319e.f25517m = (InterfaceC6316b) m13216H;
                    C3437q3 c3437q32 = C3437q3.f12417a;
                    C6491A c6491a = new C6491A((C12470D) C3437q3.f12419c.getValue(), 16);
                    ((C6494c) c6491a.f26214n).m11313a(c1329g);
                    c6319e.f25519o = c6491a;
                    if (!streamItem2.isHls()) {
                        String url2 = streamItem2.getUrl();
                        this.f12306q = interfaceC10727e;
                        this.f12307r = null;
                        this.f12308s = null;
                        this.f12309t = null;
                        this.f12310u = null;
                        this.f12312w = 3;
                        if (C3437q3.m6227a(context2, url2, c1329g, j8, c6319e, this) == enumC2975a) {
                        }
                        interfaceC10727e2 = interfaceC10727e;
                        interfaceC10727e = interfaceC10727e2;
                        ((C10730h) interfaceC10727e).m17205c();
                        return C0900B.f3255a;
                    }
                    Context context5 = context2;
                    if (streamItem2.isProgressive()) {
                        C3461w2 c3461w2 = C3461w2.f12496a;
                        this.f12306q = interfaceC10727e;
                        this.f12307r = streamItem2;
                        this.f12308s = c6319e;
                        this.f12309t = null;
                        this.f12310u = null;
                        this.f12312w = 4;
                        if (c3461w2.m6250a(context5, streamItem2, this) != enumC2975a) {
                            streamItem3 = streamItem2;
                            c6319e2 = c6319e;
                            if (streamItem3.getClipStartMs() == 0) {
                            }
                        }
                    }
                    ((C10730h) interfaceC10727e).m17205c();
                    return C0900B.f3255a;
                    return enumC2975a;
                } catch (Throwable th3) {
                    th = th3;
                    interfaceC10727e2 = interfaceC10727e4;
                }
            }
            ((C10730h) interfaceC10727e2).m17205c();
            throw th;
        }
        j8 = this.f12311v;
        context = (Context) this.f12308s;
        streamItem = this.f12307r;
        interfaceC10727e = this.f12306q;
        AbstractC4759u.m7881Y(obj);
        C1329g m5788S = AbstractC3265D2.m5788S(streamItem.getReferer(), "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/137.0.0.0 Mobile Safari/537.36", streamItem.getHeaders(), false);
        C6319e c6319e4 = new C6319e();
        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
        C3407k3 c3407k3 = new C3407k3(context, null);
        this.f12306q = interfaceC10727e;
        this.f12307r = streamItem;
        this.f12308s = context;
        this.f12309t = m5788S;
        this.f12310u = c6319e4;
        this.f12311v = j8;
        this.f12312w = 2;
        m13216H = AbstractC7635F.m13216H(executorC10362d, c3407k3, this);
        if (m13216H == enumC2975a) {
            return enumC2975a;
        }
        c1329g = m5788S;
        context2 = context;
        streamItem2 = streamItem;
        c6319e = c6319e4;
        c6319e.f25517m = (InterfaceC6316b) m13216H;
        C3437q3 c3437q322 = C3437q3.f12417a;
        C6491A c6491a2 = new C6491A((C12470D) C3437q3.f12419c.getValue(), 16);
        ((C6494c) c6491a2.f26214n).m11313a(c1329g);
        c6319e.f25519o = c6491a2;
        if (!streamItem2.isHls()) {
        }
        return enumC2975a;
    }
}
