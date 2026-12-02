package p329l5;

import android.content.Context;
import com.google.android.gms.internal.cast.AbstractC6689e;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0917p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p193W4.C5359i2;
import p193W4.C5411w;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p320k5.C9181U7;

/* renamed from: l5.e4 */
/* loaded from: classes3.dex */
public final class C9866e4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ InterfaceC5122Z f42004A;

    /* renamed from: B */
    public final /* synthetic */ Context f42005B;

    /* renamed from: C */
    public final /* synthetic */ C9181U7 f42006C;

    /* renamed from: D */
    public final /* synthetic */ int f42007D;

    /* renamed from: E */
    public final /* synthetic */ InterfaceC5122Z f42008E;

    /* renamed from: q */
    public Integer f42009q;

    /* renamed from: r */
    public boolean f42010r;

    /* renamed from: s */
    public int f42011s;

    /* renamed from: t */
    public final /* synthetic */ C5411w f42012t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42013u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42014v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f42015w;

    /* renamed from: x */
    public final /* synthetic */ C5130d0 f42016x;

    /* renamed from: y */
    public final /* synthetic */ boolean f42017y;

    /* renamed from: z */
    public final /* synthetic */ InterfaceC5122Z f42018z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9866e4(C5411w c5411w, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, boolean z8, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, Context context, C9181U7 c9181u7, int i8, InterfaceC5122Z interfaceC5122Z6, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42012t = c5411w;
        this.f42013u = interfaceC5122Z;
        this.f42014v = interfaceC5122Z2;
        this.f42015w = interfaceC5122Z3;
        this.f42016x = c5130d0;
        this.f42017y = z8;
        this.f42018z = interfaceC5122Z4;
        this.f42004A = interfaceC5122Z5;
        this.f42005B = context;
        this.f42006C = c9181u7;
        this.f42007D = i8;
        this.f42008E = interfaceC5122Z6;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9866e4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9866e4(this.f42012t, this.f42013u, this.f42014v, this.f42015w, this.f42016x, this.f42017y, this.f42018z, this.f42004A, this.f42005B, this.f42006C, this.f42007D, this.f42008E, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x00b5, code lost:
    
        if (r0 != r6.intValue()) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0089  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C5411w c5411w;
        Integer num;
        boolean m9023c;
        Object m11936E;
        Integer num2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42011s;
        C0900B c0900b = C0900B.f3255a;
        InterfaceC5122Z interfaceC5122Z = this.f42013u;
        C5130d0 c5130d0 = this.f42016x;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C5359i2 c5359i2 = (C5359i2) interfaceC5122Z.getValue();
            if (c5359i2 != null && (c5411w = this.f42012t) != null) {
                C0917p c0917p = (C0917p) this.f42014v.getValue();
                String str = c5359i2.f21756b;
                String str2 = c5411w.f22018b;
                if (c0917p != null) {
                    if (!AbstractC5444k.m9023c(c0917p.f3278m, str) || !AbstractC5444k.m9023c(c0917p.f3279n, str2)) {
                        c0917p = null;
                    }
                    if (c0917p != null) {
                        num = (Integer) c0917p.f3280o;
                        m9023c = AbstractC5444k.m9023c((C0911j) this.f42015w.getValue(), new C0911j(str, str2));
                        if (!m9023c || (num != null && c5130d0.m8389f() == num.intValue())) {
                            int intValue = num == null ? num.intValue() : 0;
                            this.f42009q = num;
                            this.f42010r = m9023c;
                            this.f42011s = 1;
                            m11936E = AbstractC6689e.m11936E(this.f42017y, this.f42018z, this.f42004A, this.f42005B, c5359i2, c5411w, intValue, this);
                            if (m11936E != enumC2975a) {
                                return enumC2975a;
                            }
                            num2 = num;
                        }
                    }
                }
                num = null;
                m9023c = AbstractC5444k.m9023c((C0911j) this.f42015w.getValue(), new C0911j(str, str2));
                if (!m9023c) {
                }
                if (num == null) {
                }
                this.f42009q = num;
                this.f42010r = m9023c;
                this.f42011s = 1;
                m11936E = AbstractC6689e.m11936E(this.f42017y, this.f42018z, this.f42004A, this.f42005B, c5359i2, c5411w, intValue, this);
                if (m11936E != enumC2975a) {
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        boolean z8 = this.f42010r;
        Integer num3 = this.f42009q;
        AbstractC4759u.m7881Y(obj);
        m9023c = z8;
        num2 = num3;
        m11936E = obj;
        C0911j c0911j = (C0911j) m11936E;
        if (c0911j != null) {
            if (!m9023c) {
                int m8389f = c5130d0.m8389f();
                if (num2 != null) {
                }
            }
            AbstractC6689e.m11937F(this.f42006C, this.f42007D, this.f42008E, interfaceC5122Z, c0911j, num2);
            return c0900b;
        }
        return c0900b;
    }
}
