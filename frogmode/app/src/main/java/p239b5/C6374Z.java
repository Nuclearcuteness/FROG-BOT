package p239b5;

import android.content.Context;
import java.util.List;
import java.util.concurrent.CancellationException;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p109M4.C3057n0;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p188W.InterfaceC5122Z;
import p228a5.AbstractC5944M;
import p293h7.InterfaceC7631D;
import p446z4.C12434c;
import p446z4.C12447k;

/* renamed from: b5.Z */
/* loaded from: classes3.dex */
public final class C6374Z extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f25765q;

    /* renamed from: r */
    public final /* synthetic */ String f25766r;

    /* renamed from: s */
    public final /* synthetic */ Context f25767s;

    /* renamed from: t */
    public final /* synthetic */ InterfaceC5122Z f25768t;

    /* renamed from: u */
    public final /* synthetic */ InterfaceC5122Z f25769u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6374Z(InterfaceC2717d interfaceC2717d, InterfaceC5122Z interfaceC5122Z, InterfaceC5122Z interfaceC5122Z2, Context context, String str) {
        super(2, interfaceC2717d);
        this.f25766r = str;
        this.f25767s = context;
        this.f25768t = interfaceC5122Z;
        this.f25769u = interfaceC5122Z2;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C6374Z) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C6374Z(interfaceC2717d, this.f25768t, this.f25769u, this.f25767s, this.f25766r);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f25765q;
        InterfaceC5122Z interfaceC5122Z = this.f25769u;
        try {
            try {
                if (i8 == 0) {
                    AbstractC4759u.m7881Y(obj);
                    C12434c c12434c = C12434c.f52426a;
                    String str = this.f25766r;
                    this.f25765q = 1;
                    if (c12434c.m19664a(str, this) == enumC2975a) {
                        return enumC2975a;
                    }
                } else {
                    if (i8 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC4759u.m7881Y(obj);
                }
                AbstractC5944M.m9846g(this.f25767s, "MyAnimeList");
                List list = AbstractC6426z0.f25929a;
            } catch (Exception e3) {
                if (e3 instanceof CancellationException) {
                    throw e3;
                }
                C12447k c12447k = C12447k.f52458a;
                C12447k.m19684i();
                C3057n0.f11008a.m5419t("Profiles MAL sign-in failed", e3);
                InterfaceC5122Z interfaceC5122Z2 = this.f25768t;
                List list2 = AbstractC6426z0.f25929a;
                interfaceC5122Z2.setValue("MyAnimeList sign-in did not finish. Try again, or skip for now.");
            }
            interfaceC5122Z.setValue(Boolean.FALSE);
            return C0900B.f3255a;
        } catch (Throwable th) {
            List list3 = AbstractC6426z0.f25929a;
            interfaceC5122Z.setValue(Boolean.FALSE);
            throw th;
        }
    }
}
