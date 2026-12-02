package p329l5;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6689e;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5257D0;
import p193W4.C5359i2;
import p193W4.C5411w;
import p193W4.C5414x;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9300h2;
import p320k5.C9132P2;
import p357o7.ExecutorC10362d;

/* renamed from: l5.g4 */
/* loaded from: classes3.dex */
public final class C9884g4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f42127A;

    /* renamed from: B */
    public final /* synthetic */ InterfaceC5122Z f42128B;

    /* renamed from: C */
    public final /* synthetic */ InterfaceC5122Z f42129C;

    /* renamed from: D */
    public final /* synthetic */ InterfaceC5122Z f42130D;

    /* renamed from: E */
    public final /* synthetic */ Context f42131E;

    /* renamed from: F */
    public final /* synthetic */ C9132P2 f42132F;

    /* renamed from: q */
    public C5359i2 f42133q;

    /* renamed from: r */
    public C5411w f42134r;

    /* renamed from: s */
    public int f42135s;

    /* renamed from: t */
    public final /* synthetic */ C5411w f42136t;

    /* renamed from: u */
    public final /* synthetic */ List f42137u;

    /* renamed from: v */
    public final /* synthetic */ boolean f42138v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f42139w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f42140x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f42141y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f42142z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9884g4(C5411w c5411w, List list, boolean z8, InterfaceC5122Z interfaceC5122Z, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC5122Z interfaceC5122Z6, InterfaceC5122Z interfaceC5122Z7, Context context, C9132P2 c9132p2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42136t = c5411w;
        this.f42137u = list;
        this.f42138v = z8;
        this.f42139w = interfaceC5122Z;
        this.f42140x = c5130d0;
        this.f42141y = interfaceC5122Z2;
        this.f42142z = interfaceC5122Z3;
        this.f42127A = interfaceC5122Z4;
        this.f42128B = interfaceC5122Z5;
        this.f42129C = interfaceC5122Z6;
        this.f42130D = interfaceC5122Z7;
        this.f42131E = context;
        this.f42132F = c9132p2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9884g4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9884g4(this.f42136t, this.f42137u, this.f42138v, this.f42139w, this.f42140x, this.f42141y, this.f42142z, this.f42127A, this.f42128B, this.f42129C, this.f42130D, this.f42131E, this.f42132F, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0104 A[Catch: CancellationException -> 0x002c, Exception -> 0x0042, TryCatch #1 {CancellationException -> 0x002c, blocks: (B:8:0x0022, B:10:0x00f5, B:12:0x00fa, B:14:0x0104, B:19:0x0115, B:20:0x0131, B:28:0x003b, B:30:0x00c5, B:32:0x00d0, B:33:0x00d7, B:35:0x00db, B:38:0x00e5, B:43:0x0132, B:44:0x0139, B:59:0x009f, B:62:0x00a3, B:65:0x00af, B:68:0x00b6), top: B:2:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0115 A[Catch: CancellationException -> 0x002c, Exception -> 0x0042, TryCatch #1 {CancellationException -> 0x002c, blocks: (B:8:0x0022, B:10:0x00f5, B:12:0x00fa, B:14:0x0104, B:19:0x0115, B:20:0x0131, B:28:0x003b, B:30:0x00c5, B:32:0x00d0, B:33:0x00d7, B:35:0x00db, B:38:0x00e5, B:43:0x0132, B:44:0x0139, B:59:0x009f, B:62:0x00a3, B:65:0x00af, B:68:0x00b6), top: B:2:0x0018 }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5411w c5411w;
        C5359i2 c5359i2;
        C5411w c5411w2;
        C5411w c5411w3;
        C5359i2 c5359i22;
        C9875f4 c9875f4;
        Object m13216H;
        C5359i2 c5359i23;
        Object m8775t;
        C5414x c5414x;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42135s;
        InterfaceC5122Z interfaceC5122Z = this.f42129C;
        InterfaceC5122Z interfaceC5122Z2 = this.f42128B;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z3 = this.f42127A;
        InterfaceC5122Z interfaceC5122Z4 = this.f42142z;
        C5130d0 c5130d0 = this.f42140x;
        InterfaceC5122Z interfaceC5122Z5 = this.f42141y;
        boolean z8 = true;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C5359i2 c5359i24 = (C5359i2) this.f42139w.getValue();
                if (c5359i24 != null && (c5411w = this.f42136t) != null && (c5130d0.m8389f() != 0 || !AbstractC5444k.m9023c((C0911j) interfaceC5122Z5.getValue(), new C0911j(c5359i24.f21756b, c5411w.f22018b)) || this.f42137u.isEmpty())) {
                    AbstractC6689e.m11979w(interfaceC5122Z4, true);
                    interfaceC5122Z3.setValue(null);
                    interfaceC5122Z2.setValue(new C5414x(3, (List) null));
                    interfaceC5122Z5.setValue(null);
                    interfaceC5122Z.setValue(null);
                    this.f42130D.setValue(null);
                    try {
                        ExecutorC10362d executorC10362d = AbstractC7655P.f31476b;
                        try {
                            try {
                                c9875f4 = new C9875f4(this.f42131E, this.f42132F, c5359i24, c5411w, null);
                                c5359i2 = c5359i24;
                                c5411w2 = c5411w;
                            } catch (Exception e3) {
                                e = e3;
                                c5359i2 = c5359i24;
                                c5411w2 = c5411w;
                                c5411w3 = c5411w2;
                                c5359i22 = c5359i2;
                                interfaceC5122Z.setValue(new C0911j(c5359i22.f21756b, c5411w3.f22018b));
                                AbstractC9300h2.m15450a("reader", c5359i22.f21757c, AbstractC9300h2.m15451b(e));
                                interfaceC5122Z3.setValue("Pages could not be loaded.");
                                AbstractC6689e.m11979w(interfaceC5122Z4, false);
                                return c0900b;
                            }
                            try {
                                this.f42133q = c5359i2;
                                this.f42134r = c5411w2;
                                z8 = true;
                                this.f42135s = 1;
                                m13216H = AbstractC7635F.m13216H(executorC10362d, c9875f4, this);
                                if (m13216H != enumC2975a) {
                                    c5359i23 = c5359i2;
                                }
                                return enumC2975a;
                            } catch (Exception e8) {
                                e = e8;
                                c5411w3 = c5411w2;
                                c5359i22 = c5359i2;
                                interfaceC5122Z.setValue(new C0911j(c5359i22.f21756b, c5411w3.f22018b));
                                AbstractC9300h2.m15450a("reader", c5359i22.f21757c, AbstractC9300h2.m15451b(e));
                                interfaceC5122Z3.setValue("Pages could not be loaded.");
                                AbstractC6689e.m11979w(interfaceC5122Z4, false);
                                return c0900b;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            c5359i2 = c5359i24;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        c5359i2 = c5359i24;
                        c5411w2 = c5411w;
                    }
                }
                return c0900b;
            }
            if (i8 != 1) {
                if (i8 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c5411w3 = this.f42134r;
                c5359i22 = this.f42133q;
                try {
                    AbstractC4759u.m7881Y(obj);
                    m8775t = obj;
                    c5359i23 = c5359i22;
                    c5411w2 = c5411w3;
                    c5414x = (C5414x) m8775t;
                } catch (Exception e11) {
                    e = e11;
                    interfaceC5122Z.setValue(new C0911j(c5359i22.f21756b, c5411w3.f22018b));
                    AbstractC9300h2.m15450a("reader", c5359i22.f21757c, AbstractC9300h2.m15451b(e));
                    interfaceC5122Z3.setValue("Pages could not be loaded.");
                    AbstractC6689e.m11979w(interfaceC5122Z4, false);
                    return c0900b;
                }
                if (!c5414x.f22029a.isEmpty()) {
                    interfaceC5122Z2.setValue(c5414x);
                    interfaceC5122Z5.setValue(new C0911j(c5359i23.f21756b, c5411w2.f22018b));
                    AbstractC6689e.m11979w(interfaceC5122Z4, false);
                    return c0900b;
                }
                throw new IllegalStateException(("No pages were returned for " + c5411w2.f22017a + ".").toString());
            }
            c5411w2 = this.f42134r;
            c5359i23 = this.f42133q;
            try {
                AbstractC4759u.m7881Y(obj);
                m13216H = obj;
            } catch (Exception e12) {
                e = e12;
                c5411w3 = c5411w2;
                c5359i22 = c5359i23;
                interfaceC5122Z.setValue(new C0911j(c5359i22.f21756b, c5411w3.f22018b));
                AbstractC9300h2.m15450a("reader", c5359i22.f21757c, AbstractC9300h2.m15451b(e));
                interfaceC5122Z3.setValue("Pages could not be loaded.");
                AbstractC6689e.m11979w(interfaceC5122Z4, false);
                return c0900b;
            }
            List list = (List) m13216H;
            if (list.isEmpty()) {
                if (this.f42138v) {
                    throw new IllegalStateException("This saved chapter is missing pages on this device.");
                }
                C5257D0 c5257d0 = C5257D0.f21180a;
                if (c5130d0.m8389f() <= 0) {
                    z8 = false;
                }
                this.f42133q = c5359i23;
                this.f42134r = c5411w2;
                this.f42135s = 2;
                m8775t = c5257d0.m8775t(c5359i23, c5411w2, z8, this);
                if (m8775t != enumC2975a) {
                    c5411w3 = c5411w2;
                    c5359i22 = c5359i23;
                    c5359i23 = c5359i22;
                    c5411w2 = c5411w3;
                    c5414x = (C5414x) m8775t;
                    if (!c5414x.f22029a.isEmpty()) {
                    }
                }
                return enumC2975a;
            }
            c5414x = new C5414x(2, list);
            if (!c5414x.f22029a.isEmpty()) {
            }
        } catch (CancellationException e13) {
            throw e13;
        }
    }
}
