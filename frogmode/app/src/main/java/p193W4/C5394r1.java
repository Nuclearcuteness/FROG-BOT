package p193W4;

import java.util.List;
import p041E6.C0900B;
import p057G4.C1285n;
import p100L4.AbstractC2810G;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p219Z4.C5841y;
import p273f5.AbstractC7277l1;
import p273f5.C7283n1;
import p273f5.C7301t1;
import p304j$.time.format.DateTimeFormatter;
import p320k5.C9002A7;
import p320k5.C9056G7;
import p320k5.C9101L7;
import p320k5.C9132P2;
import p320k5.C9181U7;
import p320k5.C9193W1;
import p320k5.C9295g7;
import p320k5.EnumC9176U2;
import p329l5.AbstractC9802X7;
import p423w7.C11862s;

/* renamed from: W4.r1 */
/* loaded from: classes3.dex */
public final class C5394r1 implements InterfaceC5040a {

    /* renamed from: m */
    public final /* synthetic */ int f21927m;

    /* renamed from: n */
    public final /* synthetic */ Object f21928n;

    /* renamed from: o */
    public final /* synthetic */ Object f21929o;

    /* renamed from: p */
    public final /* synthetic */ Object f21930p;

    public /* synthetic */ C5394r1(Object obj, Object obj2, Object obj3, int i8) {
        this.f21927m = i8;
        this.f21928n = obj;
        this.f21929o = obj2;
        this.f21930p = obj3;
    }

    @Override // p186V6.InterfaceC5040a
    /* renamed from: a */
    public final Object mo15a() {
        C0900B c0900b = C0900B.f3255a;
        Object obj = this.f21929o;
        Object obj2 = this.f21928n;
        Object obj3 = this.f21930p;
        switch (this.f21927m) {
            case 0:
                ((InterfaceC5044e) obj2).mo3i((C5399s2) obj, (C5411w) obj3);
                break;
            case 1:
                ((C5841y) obj2).m9623h((C1285n) obj, (String) obj3);
                break;
            case 2:
                String str = ((C7301t1) obj2).f29986a;
                List list = AbstractC7277l1.f29576a;
                ((InterfaceC5122Z) obj).setValue(str);
                ((InterfaceC5122Z) obj3).setValue(null);
                break;
            case 3:
                C11862s c11862s = AbstractC2810G.f9923a;
                AbstractC2810G.m5124c((String) ((InterfaceC5122Z) obj3).getValue());
                ((InterfaceC5042c) obj2).mo350c((C7283n1) obj);
                break;
            case 4:
                C9132P2 c9132p2 = (C9132P2) obj;
                ((C9193W1) obj2).m15341f(c9132p2);
                ((C9181U7) obj3).m15318o(new C9002A7(c9132p2.f38350a));
                break;
            case 5:
                C5399s2 c5399s2 = (C5399s2) obj;
                C9181U7 c9181u7 = (C9181U7) obj2;
                c9181u7.m15318o(new C9056G7(c5399s2.f21975c.f22018b, ((C9132P2) obj3).f38350a, c5399s2.f21974b.f21756b));
                break;
            case 6:
                if (!((Boolean) ((InterfaceC5122Z) obj).getValue()).booleanValue()) {
                    ((InterfaceC5122Z) obj3).setValue((EnumC9176U2) obj2);
                    break;
                }
                break;
            case 7:
                ((C9181U7) obj2).m15318o(new C9101L7(((C9132P2) obj).f38350a, ((C9295g7) obj3).f39192a));
                break;
            default:
                DateTimeFormatter dateTimeFormatter = AbstractC9802X7.f41586a;
                String str2 = (String) obj2;
                ((InterfaceC5122Z) obj3).setValue(str2);
                ((C9181U7) obj).m15326w(str2);
                break;
        }
        return c0900b;
    }

    public C5394r1(C9181U7 c9181u7, C9132P2 c9132p2, C5399s2 c5399s2) {
        this.f21927m = 5;
        this.f21928n = c9181u7;
        this.f21930p = c9132p2;
        this.f21929o = c5399s2;
    }
}
