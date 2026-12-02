package p273f5;

import java.util.Iterator;
import java.util.List;
import p005A4.C0162j;
import p005A4.C0170r;
import p005A4.C0172t;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p167T4.EnumC4526A;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p266e7.AbstractC7049p;
import p293h7.InterfaceC7631D;

/* renamed from: f5.T0 */
/* loaded from: classes3.dex */
public final class C7229T0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f29368q;

    /* renamed from: r */
    public final /* synthetic */ C0162j f29369r;

    /* renamed from: s */
    public final /* synthetic */ String f29370s;

    /* renamed from: t */
    public final /* synthetic */ C5136g0 f29371t;

    /* renamed from: u */
    public final /* synthetic */ C5136g0 f29372u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f29373v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f29374w;

    /* renamed from: x */
    public final /* synthetic */ C5136g0 f29375x;

    /* renamed from: y */
    public final /* synthetic */ C5136g0 f29376y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7229T0(C0162j c0162j, String str, C5136g0 c5136g0, C5136g0 c5136g02, C5136g0 c5136g03, C5136g0 c5136g04, C5136g0 c5136g05, C5136g0 c5136g06, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f29369r = c0162j;
        this.f29370s = str;
        this.f29371t = c5136g0;
        this.f29372u = c5136g02;
        this.f29373v = c5136g03;
        this.f29374w = c5136g04;
        this.f29375x = c5136g05;
        this.f29376y = c5136g06;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7229T0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5136g0 c5136g0 = this.f29376y;
        return new C7229T0(this.f29369r, this.f29370s, this.f29371t, this.f29372u, this.f29373v, this.f29374w, this.f29375x, c5136g0, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f29368q;
        C5136g0 c5136g0 = this.f29371t;
        C0162j c0162j = this.f29369r;
        C5136g0 c5136g02 = this.f29376y;
        C5136g0 c5136g03 = this.f29374w;
        C5136g0 c5136g04 = this.f29373v;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C0170r c0170r = C0170r.f609a;
                    String str = this.f29370s;
                    if (AbstractC7049p.m12354c1(str)) {
                        str = null;
                    }
                    this.f29368q = 1;
                    obj = c0170r.m418d(c0162j, str, this);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                C0172t c0172t = (C0172t) obj;
                List list = AbstractC7277l1.f29576a;
                c5136g0.setValue(null);
                this.f29372u.setValue("");
                c5136g04.setValue(c0172t.f620h.isEmpty() ? EnumC4526A.f17483p : EnumC4526A.f17481n);
                StringBuilder sb = new StringBuilder();
                sb.append((c0172t.f613a == 0 && c0172t.f614b == 0 && c0172t.f615c == 0 && c0172t.f616d == 0 && c0172t.f617e == 0 && c0172t.f618f == 0 && c0172t.f619g == 0) ? "This device already matches that backup" : "Restored ".concat(c0172t.m419a()));
                Iterator it = c0172t.f620h.iterator();
                while (it.hasNext()) {
                    sb.append(". " + ((String) it.next()));
                }
                c5136g03.setValue(sb.toString());
            } catch (Exception e3) {
                String str2 = "Restore failed";
                if (c0162j.f583k != null) {
                    C5136g0 c5136g05 = this.f29375x;
                    String message = e3.getMessage();
                    if (message != null) {
                        str2 = message;
                    }
                    List list2 = AbstractC7277l1.f29576a;
                    c5136g05.setValue(str2);
                } else {
                    List list3 = AbstractC7277l1.f29576a;
                    c5136g0.setValue(null);
                    c5136g04.setValue(EnumC4526A.f17482o);
                    String message2 = e3.getMessage();
                    if (message2 != null) {
                        str2 = message2;
                    }
                    c5136g03.setValue(str2);
                }
            }
            c5136g02.setValue(Boolean.FALSE);
            return C0900B.f3255a;
        } catch (Throwable th) {
            List list4 = AbstractC7277l1.f29576a;
            c5136g02.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
