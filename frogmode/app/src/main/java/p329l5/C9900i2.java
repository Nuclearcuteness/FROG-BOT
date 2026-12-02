package p329l5;

import com.anilili.data.model.StreamItem;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0911j;
import p050F6.AbstractC1125G;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3369d0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p293h7.InterfaceC7631D;
import p320k5.C9144Q5;
import p320k5.C9181U7;
import p320k5.C9215Y5;
import p320k5.C9263d5;
import p320k5.EnumC9062H4;

/* renamed from: l5.i2 */
/* loaded from: classes3.dex */
public final class C9900i2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f42199q;

    /* renamed from: r */
    public final /* synthetic */ String f42200r;

    /* renamed from: s */
    public final /* synthetic */ String f42201s;

    /* renamed from: t */
    public final /* synthetic */ C9181U7 f42202t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f42203u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5122Z f42204v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f42205w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9900i2(String str, String str2, C9181U7 c9181u7, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC5122Z interfaceC5122Z3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f42200r = str;
        this.f42201s = str2;
        this.f42202t = c9181u7;
        this.f42203u = interfaceC5122Z;
        this.f42204v = interfaceC5122Z2;
        this.f42205w = interfaceC5122Z3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9900i2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9900i2(this.f42200r, this.f42201s, this.f42202t, this.f42203u, this.f42204v, this.f42205w, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00b5 A[Catch: CancellationException -> 0x0016, Exception -> 0x00bb, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0016, Exception -> 0x00bb, blocks: (B:5:0x0010, B:7:0x004f, B:8:0x0087, B:11:0x00aa, B:13:0x00b5, B:18:0x0090, B:22:0x009d, B:25:0x00a5, B:29:0x0031, B:31:0x0040, B:34:0x0052), top: B:2:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090 A[Catch: CancellationException -> 0x0016, Exception -> 0x00bb, TryCatch #2 {CancellationException -> 0x0016, Exception -> 0x00bb, blocks: (B:5:0x0010, B:7:0x004f, B:8:0x0087, B:11:0x00aa, B:13:0x00b5, B:18:0x0090, B:22:0x009d, B:25:0x00a5, B:29:0x0031, B:31:0x0040, B:34:0x0052), top: B:2:0x000c }] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C9144Q5 c9144q5;
        Object m15377o;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f42199q;
        C9144Q5 c9144q52 = null;
        InterfaceC5122Z interfaceC5122Z = this.f42204v;
        InterfaceC5122Z interfaceC5122Z2 = this.f42203u;
        try {
        } catch (CancellationException e3) {
            throw e3;
        } catch (Exception unused) {
            interfaceC5122Z.setValue("Couldn't open this video. Check the link and try again.");
        }
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            interfaceC5122Z2.setValue(null);
            interfaceC5122Z.setValue(null);
            this.f42205w.setValue(Boolean.FALSE);
            String str = this.f42200r;
            C9263d5 c9263d5 = new C9263d5("direct-link", "Frog-Source", str, str);
            String str2 = this.f42201s;
            if (str2 != null) {
                c9144q5 = new C9144Q5(c9263d5, AbstractC4759u.m7871M(new StreamItem(this.f42200r, "file", null, null, null, true, null, null, null, AbstractC1125G.m2225d0(new C0911j("X-Frog-Library", str2)), true, 0L, null, null, 14592, null)), (ArrayList) null, 12);
                if (this.f42202t.f38639a == EnumC9062H4.f37937r) {
                    List list = c9144q5.f38433b;
                    List m6018a = AbstractC3369d0.m6018a(list);
                    if (!m6018a.isEmpty()) {
                        c9144q52 = m6018a.equals(list) ? c9144q5 : C9144Q5.m15276a(c9144q5, m6018a);
                    }
                    c9144q5 = c9144q52;
                }
                interfaceC5122Z2.setValue(c9144q5);
                if (((C9144Q5) interfaceC5122Z2.getValue()) == null) {
                    interfaceC5122Z.setValue("English audio is unavailable for this video.");
                }
                return C0900B.f3255a;
            }
            C9215Y5 c9215y5 = C9215Y5.f38841a;
            this.f42199q = 1;
            m15377o = C9215Y5.m15377o(c9263d5, C9215Y5.m15370g(), this);
            if (m15377o == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            m15377o = obj;
        }
        c9144q5 = (C9144Q5) m15377o;
        if (this.f42202t.f38639a == EnumC9062H4.f37937r) {
        }
        interfaceC5122Z2.setValue(c9144q5);
        if (((C9144Q5) interfaceC5122Z2.getValue()) == null) {
        }
        return C0900B.f3255a;
    }
}
