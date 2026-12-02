package p013B4;

import kotlinx.serialization.KSerializer;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p293h7.InterfaceC7631D;

/* renamed from: B4.k */
/* loaded from: classes3.dex */
public final class C0349k extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f1171q;

    /* renamed from: r */
    public final /* synthetic */ C0358t f1172r;

    /* renamed from: s */
    public final /* synthetic */ String f1173s;

    /* renamed from: t */
    public final /* synthetic */ KSerializer f1174t;

    /* renamed from: u */
    public final /* synthetic */ long f1175u;

    /* renamed from: v */
    public final /* synthetic */ InterfaceC5042c f1176v;

    /* renamed from: w */
    public final /* synthetic */ InterfaceC5042c f1177w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC5044e f1178x;

    /* renamed from: y */
    public final /* synthetic */ InterfaceC5042c f1179y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0349k(C0358t c0358t, String str, KSerializer kSerializer, long j8, InterfaceC5042c interfaceC5042c, InterfaceC5042c interfaceC5042c2, InterfaceC5044e interfaceC5044e, InterfaceC5042c interfaceC5042c3, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f1172r = c0358t;
        this.f1173s = str;
        this.f1174t = kSerializer;
        this.f1175u = j8;
        this.f1176v = interfaceC5042c;
        this.f1177w = interfaceC5042c2;
        this.f1178x = interfaceC5044e;
        this.f1179y = interfaceC5042c3;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C0349k) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C0349k(this.f1172r, this.f1173s, this.f1174t, this.f1175u, this.f1176v, this.f1177w, this.f1178x, this.f1179y, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f1171q;
        try {
            if (i8 == 0) {
                AbstractC4759u.m7881Y(obj);
                C0358t c0358t = this.f1172r;
                String str = this.f1173s;
                KSerializer kSerializer = this.f1174t;
                long j8 = this.f1175u;
                InterfaceC5042c interfaceC5042c = this.f1176v;
                InterfaceC5042c interfaceC5042c2 = this.f1177w;
                InterfaceC5044e interfaceC5044e = this.f1178x;
                InterfaceC5042c interfaceC5042c3 = this.f1179y;
                this.f1171q = 1;
                if (c0358t.m862l(str, kSerializer, j8, false, interfaceC5042c, interfaceC5042c2, interfaceC5044e, null, interfaceC5042c3, this) == enumC2975a) {
                    return enumC2975a;
                }
            } else {
                if (i8 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC4759u.m7881Y(obj);
            }
        } catch (Exception unused) {
        }
        return C0900B.f3255a;
    }
}
