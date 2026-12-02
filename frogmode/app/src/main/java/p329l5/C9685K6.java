package p329l5;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5130d0;
import p188W.InterfaceC5122Z;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.AbstractC7655P;
import p293h7.InterfaceC7631D;
import p320k5.C9047F7;
import p320k5.C9141Q2;
import p320k5.C9158S2;
import p320k5.C9181U7;
import p320k5.C9198W6;
import p320k5.C9235a7;
import p320k5.EnumC9062H4;

/* renamed from: l5.K6 */
/* loaded from: classes3.dex */
public final class C9685K6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f40911q;

    /* renamed from: r */
    public final /* synthetic */ C9047F7 f40912r;

    /* renamed from: s */
    public final /* synthetic */ C9181U7 f40913s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f40914t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f40915u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f40916v;

    /* renamed from: w */
    public final /* synthetic */ C5130d0 f40917w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f40918x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5122Z f40919y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9685K6(C9047F7 c9047f7, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, C5130d0 c5130d0, InterfaceC5122Z interfaceC5122Z4, InterfaceC5122Z interfaceC5122Z5, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f40912r = c9047f7;
        this.f40913s = c9181u7;
        this.f40914t = interfaceC5122Z;
        this.f40915u = interfaceC5122Z2;
        this.f40916v = interfaceC5122Z3;
        this.f40917w = c5130d0;
        this.f40918x = interfaceC5122Z4;
        this.f40919y = interfaceC5122Z5;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9685K6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9685K6(this.f40912r, this.f40913s, this.f40914t, this.f40915u, this.f40916v, this.f40917w, this.f40918x, this.f40919y, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        if (r15 == r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0041, code lost:
    
        if (p293h7.AbstractC7635F.m13231l(250, r14) == r1) goto L23;
     */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f40911q;
        InterfaceC5122Z interfaceC5122Z = this.f40914t;
        InterfaceC5122Z interfaceC5122Z2 = this.f40916v;
        InterfaceC5122Z interfaceC5122Z3 = this.f40915u;
        try {
            try {
                try {
                } catch (Exception unused) {
                    interfaceC5122Z2.setValue(Boolean.TRUE);
                }
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    if (((String) interfaceC5122Z.getValue()).length() > 0) {
                        this.f40911q = 1;
                    }
                } else {
                    if (i8 != 1) {
                        if (i8 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC4759u.m7881Y(obj);
                        C9158S2 c9158s2 = (C9158S2) obj;
                        InterfaceC5122Z interfaceC5122Z4 = this.f40918x;
                        ArrayList m2317c1 = AbstractC1147p.m2317c1((List) interfaceC5122Z4.getValue(), c9158s2.f38503a);
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        int size = m2317c1.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj2 = m2317c1.get(i9);
                            i9++;
                            if (hashSet.add(((C9141Q2) obj2).f38400a)) {
                                arrayList.add(obj2);
                            }
                        }
                        interfaceC5122Z4.setValue(arrayList);
                        this.f40919y.setValue(c9158s2.f38504b);
                        interfaceC5122Z3.setValue(Boolean.FALSE);
                        return C0900B.f3255a;
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                interfaceC5122Z3.setValue(Boolean.TRUE);
                interfaceC5122Z2.setValue(Boolean.FALSE);
                C9235a7 c9235a7 = C9235a7.f38924a;
                C9047F7 c9047f7 = this.f40912r;
                String str = c9047f7.f37878a;
                String str2 = c9047f7.f37879b;
                String obj3 = AbstractC7049p.m12333E1((String) interfaceC5122Z.getValue()).toString();
                int m8389f = this.f40917w.m8389f();
                EnumC9062H4 enumC9062H4 = this.f40913s.f38639a;
                this.f40911q = 2;
                obj = AbstractC7635F.m13216H(AbstractC7655P.f31476b, new C9198W6(str, str2, obj3, m8389f, enumC9062H4, null), this);
            } catch (CancellationException e3) {
                throw e3;
            }
        } catch (Throwable th) {
            interfaceC5122Z3.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
