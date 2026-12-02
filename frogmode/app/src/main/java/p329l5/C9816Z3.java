package p329l5;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.C1157z;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p193W4.C5371l2;
import p193W4.C5379n2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9053G4;
import p320k5.AbstractC9300h2;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9245b7;
import p320k5.C9256c8;
import p320k5.C9285f7;
import p322k7.C9511e;

/* renamed from: l5.Z3 */
/* loaded from: classes3.dex */
public final class C9816Z3 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5411w f41667A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f41668B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f41669C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f41670D;

    /* renamed from: E */
    public final /* synthetic */ C5130d0 f41671E;

    /* renamed from: F */
    public final /* synthetic */ InterfaceC5122Z f41672F;

    /* renamed from: G */
    public final /* synthetic */ InterfaceC5122Z f41673G;

    /* renamed from: H */
    public final /* synthetic */ InterfaceC5122Z f41674H;

    /* renamed from: I */
    public final /* synthetic */ InterfaceC5122Z f41675I;

    /* renamed from: q */
    public C5379n2 f41676q;

    /* renamed from: r */
    public C5359i2 f41677r;

    /* renamed from: s */
    public BigDecimal f41678s;

    /* renamed from: t */
    public int f41679t;

    /* renamed from: u */
    public final /* synthetic */ boolean f41680u;

    /* renamed from: v */
    public final /* synthetic */ C9132P2 f41681v;

    /* renamed from: w */
    public final /* synthetic */ C9181U7 f41682w;

    /* renamed from: x */
    public final /* synthetic */ int f41683x;

    /* renamed from: y */
    public final /* synthetic */ boolean f41684y;

    /* renamed from: z */
    public final /* synthetic */ Context f41685z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9816Z3(boolean z8, C9132P2 c9132p2, C9181U7 c9181u7, int i8, boolean z9, Context context, C5411w c5411w, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f41680u = z8;
        this.f41681v = c9132p2;
        this.f41682w = c9181u7;
        this.f41683x = i8;
        this.f41684y = z9;
        this.f41685z = context;
        this.f41667A = c5411w;
        this.f41668B = interfaceC5122Z;
        this.f41669C = interfaceC5122Z2;
        this.f41670D = interfaceC5122Z3;
        this.f41671E = c5130d0;
        this.f41672F = interfaceC5122Z4;
        this.f41673G = interfaceC5122Z5;
        this.f41674H = interfaceC5122Z6;
        this.f41675I = interfaceC5122Z7;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9816Z3) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9816Z3(this.f41680u, this.f41681v, this.f41682w, this.f41683x, this.f41684y, this.f41685z, this.f41667A, this.f41668B, this.f41669C, this.f41670D, this.f41671E, this.f41672F, this.f41673G, this.f41674H, this.f41675I, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0169, code lost:
    
        if (r6.mo5838b(r16, r25) != r0) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x012b A[Catch: Exception -> 0x0018, CancellationException -> 0x001b, TryCatch #2 {CancellationException -> 0x001b, Exception -> 0x0018, blocks: (B:6:0x0013, B:17:0x0125, B:19:0x012b, B:20:0x0130), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x012f  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5359i2 c5359i2;
        String str;
        BigDecimal bigDecimal;
        C5379n2 c5379n2;
        Object m15446c;
        C5379n2 c5379n22;
        C5359i2 c5359i22;
        BigDecimal bigDecimal2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f41679t;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f41668B;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception e8) {
            AbstractC9300h2.m15450a("reader", "discovery", AbstractC9300h2.m15451b(e8));
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            if (!this.f41680u) {
                C9256c8 c9256c8 = C9256c8.f39014a;
                C5379n2 m15400j = C9256c8.m15400j(this.f41681v);
                C5359i2 c5359i23 = (C5359i2) interfaceC5122Z.getValue();
                C9181U7 c9181u7 = this.f41682w;
                int i9 = this.f41683x;
                if (c5359i23 == null) {
                    c5359i23 = (C5359i2) c9181u7.f38643e.get(new Integer(i9));
                }
                BigDecimal bigDecimal3 = (BigDecimal) this.f41669C.getValue();
                Iterable iterable = (List) c9181u7.f38644f.get(new Integer(i9));
                if (iterable == null) {
                    iterable = C1157z.f3959m;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : iterable) {
                    C5371l2 c5371l2 = C5371l2.f21793a;
                    if (C5371l2.m8862b(((C5359i2) obj2).f21757c)) {
                        arrayList.add(obj2);
                    }
                }
                InterfaceC5122Z interfaceC5122Z2 = this.f41670D;
                interfaceC5122Z2.setValue(arrayList);
                if (this.f41671E.m8389f() == 0 && !this.f41684y && c5359i23 != null) {
                    Object obj3 = c9181u7.f38646h.get(new Integer(i9));
                    String str2 = c5359i23.f21756b;
                    if (AbstractC5444k.m9023c(obj3, str2)) {
                        List list = (List) interfaceC5122Z2.getValue();
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (AbstractC5444k.m9023c(((C5359i2) it.next()).f21756b, str2)) {
                                    break;
                                }
                            }
                        }
                    }
                }
                if (bigDecimal3 != null) {
                    C9285f7 m15102b = C9285f7.f39141n.m15102b(this.f41685z);
                    C9245b7 m15185p = AbstractC9053G4.m15185p(i9, bigDecimal3);
                    this.f41676q = m15400j;
                    this.f41677r = c5359i23;
                    this.f41678s = bigDecimal3;
                    this.f41679t = 1;
                    m15446c = m15102b.m15446c(m15185p, this);
                    if (m15446c != enumC2975a) {
                        c5379n22 = m15400j;
                        c5359i22 = c5359i23;
                        bigDecimal2 = bigDecimal3;
                    }
                    return enumC2975a;
                }
                c5359i2 = c5359i23;
                str = null;
                bigDecimal = bigDecimal3;
                c5379n2 = m15400j;
                ArrayList arrayList2 = new ArrayList();
                Context context = this.f41685z;
                C5411w c5411w = this.f41667A;
                C9511e m15180k = AbstractC9053G4.m15180k(context, c5379n2, c5359i2, c5411w == null ? c5411w.f22018b : null, bigDecimal, str, null, 64);
                C9807Y3 c9807y3 = new C9807Y3(arrayList2, this.f41682w, this.f41683x, this.f41670D, this.f41668B, this.f41672F, this.f41673G, this.f41674H);
                this.f41676q = null;
                this.f41677r = null;
                this.f41678s = null;
                this.f41679t = 2;
            }
            return c0900b;
        }
        if (i8 != 1) {
            if (i8 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            if (((C5359i2) interfaceC5122Z.getValue()) == null) {
                this.f41674H.setValue("Frog-Source couldn't find this chapter.");
                AbstractC6689e.m11979w(this.f41675I, false);
            }
            return c0900b;
        }
        bigDecimal2 = this.f41678s;
        C5359i2 c5359i24 = this.f41677r;
        C5379n2 c5379n23 = this.f41676q;
        AbstractC4759u.m7881Y(obj);
        c5379n22 = c5379n23;
        c5359i22 = c5359i24;
        m15446c = obj;
        bigDecimal = bigDecimal2;
        str = (String) m15446c;
        c5359i2 = c5359i22;
        c5379n2 = c5379n22;
        ArrayList arrayList22 = new ArrayList();
        Context context2 = this.f41685z;
        C5411w c5411w2 = this.f41667A;
        C9511e m15180k2 = AbstractC9053G4.m15180k(context2, c5379n2, c5359i2, c5411w2 == null ? c5411w2.f22018b : null, bigDecimal, str, null, 64);
        C9807Y3 c9807y32 = new C9807Y3(arrayList22, this.f41682w, this.f41683x, this.f41670D, this.f41668B, this.f41672F, this.f41673G, this.f41674H);
        this.f41676q = null;
        this.f41677r = null;
        this.f41678s = null;
        this.f41679t = 2;
    }
}
