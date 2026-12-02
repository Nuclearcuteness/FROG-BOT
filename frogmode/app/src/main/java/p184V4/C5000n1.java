package p184V4;

import java.util.ArrayList;
import java.util.List;
import org.chromium.net.UrlRequest;
import p025C7.C0471c;
import p041E6.C0900B;
import p062H0.C1351G;
import p091K4.C1995A1;
import p093K6.C2715b;
import p095L.C2770w;
import p119N6.InterfaceC3207a;
import p150R4.C3870c2;
import p186V6.InterfaceC5042c;
import p188W.AbstractC5147m;
import p189W0.C5175A;
import p189W0.C5187a;
import p189W0.C5193g;
import p189W0.C5194h;
import p189W0.C5195i;
import p189W0.C5198l;
import p189W0.C5211y;
import p189W0.C5212z;
import p189W0.InterfaceC5196j;
import p193W4.C5325a0;
import p195W6.AbstractC5444k;
import p195W6.AbstractC5445l;
import p195W6.AbstractC5458y;
import p210Y3.AbstractC5746c;
import p228a5.C5963W;
import p264e5.C6976W;
import p273f5.C7264h0;
import p278g1.C7379f;
import p278g1.C7392s;
import p278g1.InterfaceC7395v;
import p293h7.C7636F0;
import p293h7.C7691l;
import p295i0.InterfaceC7738q;
import p300i5.C8077d6;
import p313j7.C8959q;
import p313j7.InterfaceC8960r;
import p442z0.AbstractC12295c;

/* renamed from: V4.n1 */
/* loaded from: classes3.dex */
public final class C5000n1 extends AbstractC5445l implements InterfaceC5042c {

    /* renamed from: n */
    public final /* synthetic */ int f20213n;

    /* renamed from: o */
    public final /* synthetic */ Object f20214o;

    /* renamed from: p */
    public final /* synthetic */ Object f20215p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5000n1(Object obj, int i8, Object obj2) {
        super(1);
        this.f20213n = i8;
        this.f20215p = obj;
        this.f20214o = obj2;
    }

    @Override // p186V6.InterfaceC5042c
    /* renamed from: c */
    public final Object mo350c(Object obj) {
        String concat;
        switch (this.f20213n) {
            case 0:
                int intValue = ((Number) obj).intValue();
                return ((C2715b) this.f20215p).mo3i(Integer.valueOf(intValue), ((List) this.f20214o).get(intValue));
            case 1:
                int intValue2 = ((Number) obj).intValue();
                return ((C2715b) this.f20215p).mo3i(Integer.valueOf(intValue2), ((List) this.f20214o).get(intValue2));
            case 2:
                C0471c c0471c = (C0471c) this.f20215p;
                Object obj2 = c0471c.f1651c;
                C7691l c7691l = (C7691l) this.f20214o;
                synchronized (obj2) {
                    ((ArrayList) c0471c.f1649a).remove(c7691l);
                }
                return C0900B.f3255a;
            case 3:
                InterfaceC5196j interfaceC5196j = (InterfaceC5196j) obj;
                String str = ((InterfaceC5196j) this.f20215p) == interfaceC5196j ? " > " : "   ";
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                ((C2770w) this.f20214o).getClass();
                if (interfaceC5196j instanceof C5187a) {
                    StringBuilder sb2 = new StringBuilder("CommitTextCommand(text.length=");
                    C5187a c5187a = (C5187a) interfaceC5196j;
                    sb2.append(c5187a.f20901a.f13147m.length());
                    sb2.append(", newCursorPosition=");
                    concat = AbstractC5147m.m8446q(sb2, c5187a.f20902b, ')');
                } else if (interfaceC5196j instanceof C5212z) {
                    StringBuilder sb3 = new StringBuilder("SetComposingTextCommand(text.length=");
                    C5212z c5212z = (C5212z) interfaceC5196j;
                    sb3.append(c5212z.f20961a.f13147m.length());
                    sb3.append(", newCursorPosition=");
                    concat = AbstractC5147m.m8446q(sb3, c5212z.f20962b, ')');
                } else if (interfaceC5196j instanceof C5211y) {
                    concat = interfaceC5196j.toString();
                } else if (interfaceC5196j instanceof C5194h) {
                    concat = interfaceC5196j.toString();
                } else if (interfaceC5196j instanceof C5195i) {
                    concat = interfaceC5196j.toString();
                } else if (interfaceC5196j instanceof C5175A) {
                    concat = interfaceC5196j.toString();
                } else if (interfaceC5196j instanceof C5198l) {
                    ((C5198l) interfaceC5196j).getClass();
                    concat = "FinishComposingTextCommand()";
                } else if (interfaceC5196j instanceof C5193g) {
                    ((C5193g) interfaceC5196j).getClass();
                    concat = "DeleteAllCommand()";
                } else {
                    String m9017c = AbstractC5458y.m9035a(interfaceC5196j.getClass()).m9017c();
                    if (m9017c == null) {
                        m9017c = "{anonymous EditCommand}";
                    }
                    concat = "Unknown EditCommand: ".concat(m9017c);
                }
                sb.append(concat);
                return sb.toString();
            case 4:
                return ((C5325a0) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 5:
                return ((C5325a0) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 6:
                return ((C5325a0) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 7:
                return ((C5325a0) this.f20215p).mo350c(((ArrayList) this.f20214o).get(((Number) obj).intValue()));
            case 8:
                AbstractC5746c abstractC5746c = (AbstractC5746c) obj;
                AbstractC5444k.m9028h(abstractC5746c, "it");
                ((C7636F0) this.f20215p).mo13203c(null);
                ((C8959q) ((InterfaceC8960r) this.f20214o)).mo14943s(abstractC5746c);
                return C0900B.f3255a;
            case 9:
                return ((C5325a0) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 10:
                return ((InterfaceC5042c) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 11:
                return ((C5963W) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case UrlRequest.Status.SENDING_REQUEST /* 12 */:
                return ((C5963W) this.f20215p).mo350c(((ArrayList) this.f20214o).get(((Number) obj).intValue()));
            case UrlRequest.Status.WAITING_FOR_RESPONSE /* 13 */:
                int intValue3 = ((Number) obj).intValue();
                return ((C2715b) this.f20215p).mo3i(Integer.valueOf(intValue3), ((ArrayList) this.f20214o).get(intValue3));
            case UrlRequest.Status.READING_RESPONSE /* 14 */:
                int intValue4 = ((Number) obj).intValue();
                return ((C3870c2) this.f20215p).mo3i(Integer.valueOf(intValue4), ((ArrayList) this.f20214o).get(intValue4));
            case AbstractC12295c.f51960e /* 15 */:
                return ((C5963W) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 16:
                return ((C5963W) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 17:
                int intValue5 = ((Number) obj).intValue();
                return ((C6976W) this.f20215p).mo3i(Integer.valueOf(intValue5), ((List) this.f20214o).get(intValue5));
            case 18:
                return ((C5963W) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 19:
                return ((C5963W) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 20:
                return ((C5963W) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 21:
                ((C1351G) this.f20215p).m2862Z(((InterfaceC7738q) obj).mo483j((InterfaceC7738q) this.f20214o));
                return C0900B.f3255a;
            case 22:
                return ((C7264h0) this.f20215p).mo350c(((ArrayList) this.f20214o).get(((Number) obj).intValue()));
            case 23:
                return ((C7264h0) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 24:
                return ((C7264h0) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            case 25:
                return ((C7264h0) this.f20215p).mo350c(((InterfaceC3207a) this.f20214o).get(((Number) obj).intValue()));
            case 26:
                C7392s c7392s = (C7392s) this.f20215p;
                c7392s.setPositionProvider((InterfaceC7395v) this.f20214o);
                c7392s.m12773o();
                return new C7379f();
            case 27:
                return ((C1995A1) this.f20215p).mo350c(((ArrayList) this.f20214o).get(((Number) obj).intValue()));
            case 28:
                return ((C1995A1) this.f20215p).mo350c(((List) this.f20214o).get(((Number) obj).intValue()));
            default:
                return ((C8077d6) this.f20215p).mo350c(((ArrayList) this.f20214o).get(((Number) obj).intValue()));
        }
    }
}
