package p329l5;

import android.os.SystemClock;
import java.util.ArrayList;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.C7636F0;
import p293h7.C7640H0;
import p293h7.InterfaceC7631D;
import p320k5.C9080J4;
import p320k5.C9107M4;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9196W4;
import p320k5.C9261d3;
import p320k5.C9295g7;
import p320k5.C9443w5;
import p320k5.EnumC9062H4;

/* renamed from: l5.G5 */
/* loaded from: classes3.dex */
public final class C9648G5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Integer f40706q;

    /* renamed from: r */
    public final /* synthetic */ C9181U7 f40707r;

    /* renamed from: s */
    public final /* synthetic */ int f40708s;

    /* renamed from: t */
    public final /* synthetic */ C9295g7 f40709t;

    /* renamed from: u */
    public final /* synthetic */ C9132P2 f40710u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9648G5(Integer num, C9181U7 c9181u7, int i8, C9295g7 c9295g7, C9132P2 c9132p2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40706q = num;
        this.f40707r = c9181u7;
        this.f40708s = i8;
        this.f40709t = c9295g7;
        this.f40710u = c9132p2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        C9648G5 c9648g5 = (C9648G5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj);
        C0900B c0900b = C0900B.f3255a;
        c9648g5.mo5p(c0900b);
        return c0900b;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9648G5(this.f40706q, this.f40707r, this.f40708s, this.f40709t, this.f40710u, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0055  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        float f8;
        int i8;
        C9196W4 c9196w4;
        C9080J4 c9080j4;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        C0900B c0900b = C0900B.f3255a;
        Integer num = this.f40706q;
        if (num != null) {
            int intValue = num.intValue();
            C9443w5 c9443w5 = C9443w5.f39873a;
            C9181U7 c9181u7 = this.f40707r;
            EnumC9062H4 enumC9062H4 = c9181u7.f38639a;
            int i9 = this.f40708s;
            ArrayList m15673v = C9443w5.m15673v(enumC9062H4, i9, intValue);
            C9295g7 c9295g7 = this.f40709t;
            if (c9295g7 != null) {
                if (c9295g7.f39192a != intValue) {
                    c9295g7 = null;
                }
                if (c9295g7 != null) {
                    f8 = c9295g7.f39193b;
                    i8 = this.f40710u.f38358i;
                    if (i8 < 0) {
                        i8 = 0;
                    }
                    long j8 = (long) (f8 * i8 * 60000);
                    c9196w4 = (C9196W4) c9181u7.f38642d.getValue();
                    c9080j4 = new C9080J4(i9, intValue, m15673v);
                    c9196w4.getClass();
                    if (c9196w4.m15358a(c9080j4) == null) {
                        C9107M4 c9107m4 = c9196w4.f38761h;
                        if (c9107m4 != null) {
                            C9261d3 c9261d3 = c9107m4.f38228b;
                            C7640H0 c7640h0 = (C7640H0) c9261d3.f39037c;
                            if (c7640h0 != null) {
                                c7640h0.mo13203c(null);
                            }
                            ((C7636F0) c9261d3.f39036b).mo13203c(null);
                        }
                        c9196w4.f38761h = new C9107M4(c9080j4, C9196W4.m15357b(c9196w4, c9080j4, Long.valueOf(j8), false, null, 12), SystemClock.elapsedRealtime());
                    }
                }
            }
            f8 = 0.0f;
            i8 = this.f40710u.f38358i;
            if (i8 < 0) {
            }
            long j82 = (long) (f8 * i8 * 60000);
            c9196w4 = (C9196W4) c9181u7.f38642d.getValue();
            c9080j4 = new C9080J4(i9, intValue, m15673v);
            c9196w4.getClass();
            if (c9196w4.m15358a(c9080j4) == null) {
            }
        }
        return c0900b;
    }
}
