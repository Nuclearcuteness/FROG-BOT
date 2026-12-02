package p228a5;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.List;
import p031D4.C0624m;
import p031D4.EnumC0599M;
import p041E6.C0900B;
import p091K4.C2240R9;
import p091K4.C2254S9;
import p141Q4.C3679c;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p188W.C5136g0;
import p188W.InterfaceC5122Z;
import p273f5.AbstractC7277l1;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p300i5.C8293z2;
import p320k5.C9074I7;
import p320k5.C9181U7;
import p320k5.C9462y6;
import p329l5.C9994s6;
import p340m7.C10207e;
import p446z4.EnumC12436d;

/* renamed from: a5.d0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class C5979d0 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f23719m = 1;

    /* renamed from: n */
    public final /* synthetic */ InterfaceC5122Z f23720n;

    /* renamed from: o */
    public final /* synthetic */ Context f23721o;

    /* renamed from: p */
    public final /* synthetic */ Object f23722p;

    /* renamed from: q */
    public final /* synthetic */ Object f23723q;

    /* renamed from: r */
    public final /* synthetic */ Object f23724r;

    /* renamed from: s */
    public final /* synthetic */ Object f23725s;

    /* renamed from: t */
    public final /* synthetic */ Object f23726t;

    public /* synthetic */ C5979d0(InterfaceC5122Z interfaceC5122Z, C5136g0 c5136g0, C3679c c3679c, Context context, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04) {
        this.f23720n = interfaceC5122Z;
        this.f23722p = c5136g0;
        this.f23723q = c3679c;
        this.f23721o = context;
        this.f23724r = c5136g02;
        this.f23725s = c5136g03;
        this.f23726t = c5136g04;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ce, code lost:
    
        if ((r0 instanceof p041E6.C0913l) == false) goto L30;
     */
    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15a() {
        Object m7903z;
        InterfaceC5122Z interfaceC5122Z = this.f23720n;
        Object obj = C0900B.f3255a;
        Object obj2 = this.f23724r;
        Object obj3 = this.f23726t;
        Object obj4 = this.f23723q;
        Object obj5 = this.f23725s;
        Object obj6 = this.f23722p;
        switch (this.f23719m) {
            case 0:
                interfaceC5122Z.setValue(Boolean.FALSE);
                InterfaceC5122Z interfaceC5122Z2 = (InterfaceC5122Z) obj4;
                interfaceC5122Z2.setValue(Boolean.TRUE);
                InterfaceC7631D interfaceC7631D = (InterfaceC7631D) obj6;
                AbstractC7635F.m13243x(interfaceC7631D, null, null, new C5921A0((C5949O0) obj2, (InterfaceC5040a) obj5, (EnumC12436d) obj3, this.f23721o, interfaceC5122Z2, null), 3);
                break;
            case 1:
                List list = AbstractC7277l1.f29576a;
                if (!((Boolean) interfaceC5122Z.getValue()).booleanValue()) {
                    ((C5136g0) obj2).setValue(null);
                    ((C5136g0) obj5).setValue(null);
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://discord.com"));
                    if (!((C3679c) obj4).m6847i()) {
                        Context context = this.f23721o;
                        if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                            C0624m c0624m = C0624m.f2214a;
                            try {
                                context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(C0624m.m1473c(EnumC0599M.f2144n))).addFlags(268435456));
                                m7903z = obj;
                            } catch (Throwable th) {
                                m7903z = AbstractC4759u.m7903z(th);
                            }
                            break;
                        }
                    }
                    C0624m c0624m2 = C0624m.f2214a;
                    ((C5136g0) obj3).setValue(C0624m.m1473c(EnumC0599M.f2145o));
                    break;
                } else {
                    ((C5136g0) obj6).setValue(Boolean.TRUE);
                    break;
                }
            case 2:
                InterfaceC5122Z interfaceC5122Z3 = this.f23720n;
                if (((String) interfaceC5122Z3.getValue()) == null) {
                    InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) obj6;
                    AbstractC7635F.m13243x(interfaceC7631D2, null, null, new C8293z2((InterfaceC5042c) obj2, interfaceC5122Z3, (InterfaceC5122Z) obj4, this.f23721o, (C2254S9) obj5, (C2240R9) obj3, null), 3);
                    break;
                }
                break;
            default:
                String str = (String) interfaceC5122Z.getValue();
                if (str == null) {
                    C10207e c10207e = (C10207e) obj2;
                    AbstractC7635F.m13243x(c10207e, null, null, new C9994s6(this.f23721o, (C9462y6) obj5, (InterfaceC5122Z) obj4, (InterfaceC5122Z) obj3, null), 3);
                    break;
                } else {
                    ((C9181U7) obj6).m15318o(new C9074I7(str));
                    break;
                }
        }
        return obj;
    }

    public /* synthetic */ C5979d0(InterfaceC7631D interfaceC7631D, InterfaceC5122Z interfaceC5122Z, InterfaceC5042c interfaceC5042c, InterfaceC5122Z interfaceC5122Z2, Context context, C2254S9 c2254s9, C2240R9 c2240r9) {
        this.f23722p = interfaceC7631D;
        this.f23720n = interfaceC5122Z;
        this.f23724r = interfaceC5042c;
        this.f23723q = interfaceC5122Z2;
        this.f23721o = context;
        this.f23725s = c2254s9;
        this.f23726t = c2240r9;
    }

    public /* synthetic */ C5979d0(InterfaceC7631D interfaceC7631D, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, C5949O0 c5949o0, InterfaceC5040a interfaceC5040a, EnumC12436d enumC12436d, Context context) {
        this.f23722p = interfaceC7631D;
        this.f23720n = interfaceC5122Z;
        this.f23723q = interfaceC5122Z2;
        this.f23724r = c5949o0;
        this.f23725s = interfaceC5040a;
        this.f23726t = enumC12436d;
        this.f23721o = context;
    }

    public /* synthetic */ C5979d0(C9181U7 c9181u7, C10207e c10207e, InterfaceC5122Z interfaceC5122Z, Context context, C9462y6 c9462y6, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3) {
        this.f23722p = c9181u7;
        this.f23724r = c10207e;
        this.f23720n = interfaceC5122Z;
        this.f23721o = context;
        this.f23725s = c9462y6;
        this.f23723q = interfaceC5122Z2;
        this.f23726t = interfaceC5122Z3;
    }
}
