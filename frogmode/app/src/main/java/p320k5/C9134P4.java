package p320k5;

import android.content.Context;
import com.anilili.data.model.StreamItem;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.C3437q3;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: k5.P4 */
/* loaded from: classes3.dex */
public final class C9134P4 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f38378q;

    /* renamed from: r */
    public final /* synthetic */ C9196W4 f38379r;

    /* renamed from: s */
    public final /* synthetic */ C9144Q5 f38380s;

    /* renamed from: t */
    public final /* synthetic */ Long f38381t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9134P4(C9196W4 c9196w4, C9144Q5 c9144q5, Long l8, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38379r = c9196w4;
        this.f38380s = c9144q5;
        this.f38381t = l8;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9134P4) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9134P4(this.f38379r, this.f38380s, this.f38381t, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f38378q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C3437q3 c3437q3 = C3437q3.f12417a;
            Context context = this.f38379r.f38756c;
            AbstractC5444k.m9027g(context, "access$getApplication$p(...)");
            StreamItem m15279c = this.f38380s.m15279c();
            long longValue = this.f38381t.longValue();
            this.f38378q = 1;
            if (c3437q3.m6232f(context, m15279c, longValue, this) == enumC2975a) {
                return enumC2975a;
            }
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
        }
        return C0900B.f3255a;
    }
}
