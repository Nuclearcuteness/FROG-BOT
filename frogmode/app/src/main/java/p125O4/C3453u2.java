package p125O4;

import android.content.Context;
import com.anilili.data.model.StreamItem;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p293h7.InterfaceC7631D;

/* renamed from: O4.u2 */
/* loaded from: classes3.dex */
public final class C3453u2 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f12468q;

    /* renamed from: r */
    public final /* synthetic */ Context f12469r;

    /* renamed from: s */
    public final /* synthetic */ StreamItem f12470s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3453u2(Context context, StreamItem streamItem, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f12469r = context;
        this.f12470s = streamItem;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C3453u2) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C3453u2(this.f12469r, this.f12470s, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f12468q;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            C3461w2 c3461w2 = C3461w2.f12496a;
            Context context = this.f12469r;
            AbstractC5444k.m9025e(context);
            this.f12468q = 1;
            if (c3461w2.m6250a(context, this.f12470s, this) == enumC2975a) {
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
