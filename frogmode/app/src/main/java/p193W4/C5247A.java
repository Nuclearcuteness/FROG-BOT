package p193W4;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p041E6.C0900B;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.LocalDate;

/* renamed from: W4.A */
/* loaded from: classes3.dex */
public final class C5247A extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public int f21135q;

    /* renamed from: r */
    public /* synthetic */ Object f21136r;

    /* renamed from: s */
    public final /* synthetic */ long f21137s;

    /* renamed from: t */
    public final /* synthetic */ SharedPreferences f21138t;

    /* renamed from: u */
    public final /* synthetic */ LocalDate f21139u;

    /* renamed from: v */
    public final /* synthetic */ Context f21140v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5247A(long j8, SharedPreferences sharedPreferences, LocalDate localDate, Context context, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21137s = j8;
        this.f21138t = sharedPreferences;
        this.f21139u = localDate;
        this.f21140v = context;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5247A) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C5247A c5247a = new C5247A(this.f21137s, this.f21138t, this.f21139u, this.f21140v, interfaceC2717d);
        c5247a.f21136r = obj;
        return c5247a;
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21135q;
        if (i8 != 0) {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC4759u.m7881Y(obj);
            return obj;
        }
        AbstractC4759u.m7881Y(obj);
        InterfaceC7631D interfaceC7631D = (InterfaceC7631D) this.f21136r;
        List m2345h0 = AbstractC1148q.m2345h0("MangaDex", "MangaUpdates");
        ArrayList arrayList = new ArrayList(AbstractC1149r.m2354q0(m2345h0, 10));
        Iterator it = m2345h0.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC7635F.m13224e(interfaceC7631D, null, null, new C5420z((String) it.next(), this.f21137s, this.f21138t, this.f21139u, this.f21140v, null), 3));
        }
        this.f21135q = 1;
        Object m13225f = AbstractC7635F.m13225f(arrayList, this);
        return m13225f == enumC2975a ? enumC2975a : m13225f;
    }
}
