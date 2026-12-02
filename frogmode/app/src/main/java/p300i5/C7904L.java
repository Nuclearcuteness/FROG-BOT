package p300i5;

import com.anilili.data.model.PipeModelsKt;
import com.anilili.data.model.SkipTimes;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p041E6.C0913l;
import p041E6.C0914m;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p125O4.C3389h0;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;
import p333m0.AbstractC10102f;
import p437y4.C12221l1;

/* renamed from: i5.L */
/* loaded from: classes3.dex */
public final class C7904L extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f32713q;

    /* renamed from: r */
    public /* synthetic */ Object f32714r;

    /* renamed from: s */
    public final /* synthetic */ C3389h0 f32715s;

    /* renamed from: t */
    public final /* synthetic */ String f32716t;

    /* renamed from: u */
    public final /* synthetic */ Double f32717u;

    /* renamed from: v */
    public final /* synthetic */ double f32718v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5122Z f32719w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5122Z f32720x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7904L(C3389h0 c3389h0, String str, Double d8, double d9, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f32715s = c3389h0;
        this.f32716t = str;
        this.f32717u = d8;
        this.f32718v = d9;
        this.f32719w = interfaceC5122Z;
        this.f32720x = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C7904L) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C7904L c7904l = new C7904L(this.f32715s, this.f32716t, this.f32717u, this.f32718v, this.f32719w, this.f32720x, interfaceC2717d);
        c7904l.f32714r = obj;
        return c7904l;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ad  */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Throwable th;
        C7904L c7904l;
        Object m7903z;
        Throwable m1988a;
        SkipTimes skipTimes;
        boolean z8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f32713q;
        C3389h0 c3389h0 = this.f32715s;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                Double d8 = this.f32717u;
                double d9 = this.f32718v;
                try {
                    C12221l1 c12221l1 = AbstractC10102f.f43269a;
                    if (c12221l1 == null) {
                        AbstractC5444k.m9032l("repository");
                        throw null;
                    }
                    int i9 = c3389h0.f12232a;
                    double doubleValue = d8.doubleValue();
                    this.f32713q = 1;
                    c7904l = this;
                    obj = c12221l1.m19421Z(i9, doubleValue, d9, c7904l);
                    if (obj == enumC2975a) {
                        return enumC2975a;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c7904l = this;
                    th = th;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a == null) {
                    }
                    skipTimes = (SkipTimes) (m7903z instanceof C0913l ? null : m7903z);
                    C3057n0 c3057n0 = C3057n0.f11008a;
                    z8 = false;
                    if (skipTimes != null) {
                    }
                    c3057n0.m5415e("Offline skip lookup anilist=" + c3389h0.f12232a + " episode=" + c3389h0.f12234c + " found=" + z8);
                    if (skipTimes != null) {
                    }
                    return C0900B.f3255a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    AbstractC4759u.m7881Y(obj);
                    c7904l = this;
                } catch (Throwable th3) {
                    th = th3;
                    c7904l = this;
                    m7903z = AbstractC4759u.m7903z(th);
                    m1988a = C0914m.m1988a(m7903z);
                    if (m1988a == null) {
                    }
                    skipTimes = (SkipTimes) (m7903z instanceof C0913l ? null : m7903z);
                    C3057n0 c3057n02 = C3057n0.f11008a;
                    z8 = false;
                    if (skipTimes != null) {
                        z8 = true;
                    }
                    c3057n02.m5415e("Offline skip lookup anilist=" + c3389h0.f12232a + " episode=" + c3389h0.f12234c + " found=" + z8);
                    if (skipTimes != null) {
                        if (AbstractC5444k.m9023c(c7904l.f32716t, (String) c7904l.f32719w.getValue())) {
                        }
                    }
                    return C0900B.f3255a;
                }
            }
            m7903z = (SkipTimes) obj;
        } catch (Throwable th4) {
            th = th4;
        }
        m1988a = C0914m.m1988a(m7903z);
        if (m1988a == null && (m1988a instanceof CancellationException)) {
            throw m1988a;
        }
        skipTimes = (SkipTimes) (m7903z instanceof C0913l ? null : m7903z);
        C3057n0 c3057n022 = C3057n0.f11008a;
        z8 = false;
        if (skipTimes != null && PipeModelsKt.hasUsableWindow(skipTimes)) {
            z8 = true;
        }
        c3057n022.m5415e("Offline skip lookup anilist=" + c3389h0.f12232a + " episode=" + c3389h0.f12234c + " found=" + z8);
        if (skipTimes != null && PipeModelsKt.hasUsableWindow(skipTimes)) {
            if (AbstractC5444k.m9023c(c7904l.f32716t, (String) c7904l.f32719w.getValue())) {
                c7904l.f32720x.setValue(skipTimes);
            }
        }
        return C0900B.f3255a;
    }
}
