package p300i5;

import android.os.SystemClock;
import com.anilili.data.model.StreamItem;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p172U1.C4662M;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.C5136g0;
import p195W6.AbstractC5444k;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p396t3.C11122w;

/* renamed from: i5.Z4 */
/* loaded from: classes3.dex */
public final class C8036Z4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C11122w f33799q;

    /* renamed from: r */
    public long f33800r;

    /* renamed from: s */
    public int f33801s;

    /* renamed from: t */
    public /* synthetic */ Object f33802t;

    /* renamed from: u */
    public final /* synthetic */ boolean f33803u;

    /* renamed from: v */
    public final /* synthetic */ C5136g0 f33804v;

    /* renamed from: w */
    public final /* synthetic */ C5136g0 f33805w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8036Z4(boolean z8, C5136g0 c5136g0, C5136g0 c5136g02, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f33803u = z8;
        this.f33804v = c5136g0;
        this.f33805w = c5136g02;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8036Z4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C8036Z4 c8036z4 = new C8036Z4(this.f33803u, this.f33804v, this.f33805w, interfaceC2717d);
        c8036z4.f33802t = obj;
        return c8036z4;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x005d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0054 -> B:5:0x0057). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        InterfaceC7631D interfaceC7631D;
        C11122w c11122w;
        long j8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f33801s;
        C0900B c0900b = C0900B.f3255a;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D2 = (InterfaceC7631D) this.f33802t;
            List list = AbstractC8276x5.f35673a;
            C11122w c11122w2 = (C11122w) this.f33804v.getValue();
            if (c11122w2 != null && this.f33803u) {
                interfaceC7631D = interfaceC7631D2;
                c11122w = c11122w2;
                j8 = 0;
                if (AbstractC7635F.m13242w(interfaceC7631D)) {
                }
            }
            return c0900b;
        }
        if (i8 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j8 = this.f33800r;
        c11122w = this.f33799q;
        interfaceC7631D = (InterfaceC7631D) this.f33802t;
        AbstractC4759u.m7881Y(obj);
        C4662M mo5676O0 = c11122w.mo5676O0();
        String str = mo5676O0 == null ? mo5676O0.f18120a : null;
        List list2 = AbstractC8276x5.f35673a;
        if (!AbstractC5444k.m9023c(str, ((StreamItem) this.f33805w.getValue()).getUrl())) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long mo5670L0 = c11122w.mo5670L0();
            long mo5731q0 = c11122w.mo5731q0();
            int mo5700b = c11122w.mo5700b();
            boolean mo5653D = c11122w.mo5653D();
            long j9 = elapsedRealtime - j8;
            if (mo5670L0 < -500 && mo5731q0 > 0 && mo5653D && mo5700b == 2 && j9 >= 5000) {
                C3057n0.f11008a.m5415e("PlayerSurface resynced expired live window positionMs=" + c11122w.mo5670L0());
                c11122w.mo5691W();
                c11122w.mo5728p(true);
                j8 = elapsedRealtime;
            }
        }
        if (AbstractC7635F.m13242w(interfaceC7631D)) {
            this.f33802t = interfaceC7631D;
            this.f33799q = c11122w;
            this.f33800r = j8;
            this.f33801s = 1;
            if (AbstractC7635F.m13231l(500L, this) == enumC2975a) {
                return enumC2975a;
            }
            C4662M mo5676O02 = c11122w.mo5676O0();
            if (mo5676O02 == null) {
            }
            List list22 = AbstractC8276x5.f35673a;
            if (!AbstractC5444k.m9023c(str, ((StreamItem) this.f33805w.getValue()).getUrl())) {
            }
            if (AbstractC7635F.m13242w(interfaceC7631D)) {
            }
        }
        return c0900b;
    }
}
